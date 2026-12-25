package com.android.wm.shell.pip2;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.gui.BorderSettings;
import android.gui.BoxShadowSettings;
import android.view.Choreographer;
import android.view.SurfaceControl;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.IPipAnimationListener;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.sysui.ShellInit;
import com.oplus.view.OplusSmoothRoundedManager;
import com.oplus.wrapper.view.SurfaceControl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipSurfaceTransactionHelper implements PipDisplayLayoutState.DisplayIdListener {
    public static final float PIP_CONER_WEIGHT = 3.0f;
    private BorderSettings mBorderSettings;
    private BoxShadowSettings mBoxShadowSettings;
    private Context mContext;
    private int mCornerRadius;
    private float mMirrorOpacity;
    private PipDisplayLayoutState mPipDisplayLayoutState;
    private int mShadowRadius;
    private final Matrix mTmpTransform = new Matrix();
    private final float[] mTmpFloat9 = new float[9];
    private final Rect mTmpDestinationRect = new Rect();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SurfaceControlTransactionFactory {
        SurfaceControl.Transaction getTransaction();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public class VsyncSurfaceControlTransactionFactory implements SurfaceControlTransactionFactory {
        @Override // com.android.wm.shell.pip2.PipSurfaceTransactionHelper.SurfaceControlTransactionFactory
        public SurfaceControl.Transaction getTransaction() {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
            return transaction;
        }
    }

    public PipSurfaceTransactionHelper(Context context, ShellInit shellInit, PipDisplayLayoutState pipDisplayLayoutState) {
        this.mContext = context;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        PipSurfaceTransactionHelper$$ExternalSyntheticLambda0 pipSurfaceTransactionHelper$$ExternalSyntheticLambda0 = new PipSurfaceTransactionHelper$$ExternalSyntheticLambda0();
        pipSurfaceTransactionHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipSurfaceTransactionHelper$$ExternalSyntheticLambda0, this);
    }

    public static float getFlexibleDefaultWeight() {
        if (FlexibleTaskTransitionUtils.DEBUG_FLEXIBLE_TASK_CONER_TYPE == OplusSmoothRoundedManager.getG2CornerType()) {
            return 3.0f;
        }
        return OplusSmoothRoundedManager.getDefaultWeight();
    }

    private void reloadResources() {
        boolean zIsSmoothRadiusOn = OplusSmoothRoundedManager.isSmoothRadiusOn();
        Context context = this.mContext;
        if (zIsSmoothRadiusOn) {
            this.mCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.oplus_pip_corner_radius);
        } else {
            this.mCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.oplus_pip_nonsmooth_corner_radius);
        }
        this.mShadowRadius = this.mContext.getResources().getDimensionPixelSize(R.dimen.pip_shadow_radius);
        this.mMirrorOpacity = this.mContext.getResources().getFloat(R.dimen.config_pipDraggingAcrossDisplaysOpacity);
    }

    public int getCornerRadius() {
        return this.mCornerRadius;
    }

    public IPipAnimationListener.PipResources getPipResources() {
        IPipAnimationListener.PipResources pipResources = new IPipAnimationListener.PipResources();
        pipResources.cornerRadius = this.mCornerRadius;
        pipResources.shadowRadius = this.mShadowRadius;
        pipResources.boxShadowSettings = this.mBoxShadowSettings;
        pipResources.borderSettings = this.mBorderSettings;
        return pipResources;
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(Context context) {
        this.mContext = context;
        reloadResources();
    }

    public void onInit() {
        this.mPipDisplayLayoutState.addDisplayIdListener(this);
        onThemeChanged(this.mContext);
        reloadResources();
    }

    public void onThemeChanged(Context context) {
    }

    public PipSurfaceTransactionHelper rotateAndScaleWithCrop(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, Rect rect2, Rect rect3, float f, float f2, float f3, boolean z, boolean z2) {
        float f4;
        int i;
        float f5;
        this.mTmpDestinationRect.set(rect);
        this.mTmpDestinationRect.inset(rect3);
        int iWidth = this.mTmpDestinationRect.width();
        int iHeight = this.mTmpDestinationRect.height();
        int iWidth2 = rect2.width();
        int iHeight2 = rect2.height();
        float f6 = iWidth <= iHeight ? iWidth2 / iWidth : iHeight2 / iHeight;
        Rect rect4 = this.mTmpDestinationRect;
        rect4.set(0, 0, iWidth2, iHeight2);
        rect4.scale(1.0f / f6);
        rect4.offset(rect3.left, rect3.top);
        if (z) {
            f4 = f2 - (rect3.left * f6);
            i = rect3.top;
        } else {
            int i2 = rect3.top;
            if (z2) {
                f4 = f2 - (i2 * f6);
                f5 = f3 + (rect3.left * f6);
                this.mTmpTransform.setScale(f6, f6);
                this.mTmpTransform.postTranslate(f4, f5);
                this.mTmpTransform.postRotate(f);
                transaction.setMatrix(surfaceControl, this.mTmpTransform, this.mTmpFloat9).setCrop(surfaceControl, rect4);
                return this;
            }
            f4 = f2 + (i2 * f6);
            i = rect3.left;
        }
        f5 = f3 - (i * f6);
        this.mTmpTransform.setScale(f6, f6);
        this.mTmpTransform.postTranslate(f4, f5);
        this.mTmpTransform.postRotate(f);
        transaction.setMatrix(surfaceControl, this.mTmpTransform, this.mTmpFloat9).setCrop(surfaceControl, rect4);
        return this;
    }

    public PipSurfaceTransactionHelper round(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, Rect rect2) {
        setSmoothCornerRadius(transaction, surfaceControl, this.mCornerRadius * ((float) (Math.hypot(rect.width(), rect.height()) / Math.hypot(rect2.width(), rect2.height()))));
        return this;
    }

    public PipSurfaceTransactionHelper scaleAndCrop(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, Rect rect2, Rect rect3, Rect rect4, boolean z, float f, float f2) {
        float fMax;
        float fHeight;
        int iHeight;
        float fHeight2;
        int iHeight2;
        this.mTmpDestinationRect.set(rect2);
        this.mTmpDestinationRect.offsetTo(0, 0);
        this.mTmpDestinationRect.inset(rect4);
        if (!z || rect == null || rect.width() >= rect2.width()) {
            fMax = Math.max(rect3.width() / rect2.width(), rect3.height() / rect2.height());
        } else {
            if (rect2.width() <= rect2.height()) {
                fHeight = rect3.width();
                iHeight = rect.width();
            } else {
                fHeight = rect3.height();
                iHeight = rect.height();
            }
            float f3 = fHeight / iHeight;
            if (rect2.width() <= rect2.height()) {
                fHeight2 = rect3.width();
                iHeight2 = rect2.width();
            } else {
                fHeight2 = rect3.height();
                iHeight2 = rect2.height();
            }
            fMax = (f * f3) + ((1.0f - f) * (fHeight2 / iHeight2));
        }
        float f4 = rect3.left - (rect4.left * fMax);
        float f5 = rect3.top - (rect4.top * fMax);
        float f6 = fMax * f2;
        this.mTmpTransform.setScale(f6, f6);
        transaction.setMatrix(surfaceControl, this.mTmpTransform, this.mTmpFloat9).setCrop(surfaceControl, this.mTmpDestinationRect).setPosition(surfaceControl, f4, f5);
        return this;
    }

    public PipSurfaceTransactionHelper setMirrorTransformations(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        transaction.setAlpha(surfaceControl, this.mMirrorOpacity);
        transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
        transaction.show(surfaceControl);
        return this;
    }

    public PipSurfaceTransactionHelper setPipTransformations(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Rect rect, Rect rect2, float f) {
        float fWidth = rect2.width() / rect.width();
        this.mTmpTransform.setScale(fWidth, fWidth);
        this.mTmpTransform.postTranslate(rect2.left, rect2.top);
        this.mTmpTransform.postRotate(f, rect2.centerX(), rect2.centerY());
        round(transaction, surfaceControl, rect, rect2);
        transaction.setMatrix(surfaceControl, this.mTmpTransform, this.mTmpFloat9);
        transaction.setLayer(surfaceControl, 2147483645);
        return this;
    }

    public SurfaceControl.Transaction setSmoothCornerRadius(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f) {
        if (surfaceControl != null && surfaceControl.isValid()) {
            SurfaceControl.Transaction.setSmoothCornerRadius(transaction, surfaceControl, f, getFlexibleDefaultWeight(), FlexibleTaskTransitionUtils.DEBUG_FLEXIBLE_TASK_CONER_TYPE);
        }
        return transaction;
    }

    public PipSurfaceTransactionHelper shadow(SurfaceControl.Transaction transaction, android.view.SurfaceControl surfaceControl, boolean z) {
        transaction.setShadowRadius(surfaceControl, z ? this.mShadowRadius : 0.0f);
        return this;
    }

    public PipSurfaceTransactionHelper round(SurfaceControl.Transaction transaction, android.view.SurfaceControl surfaceControl, boolean z) {
        setSmoothCornerRadius(transaction, surfaceControl, z ? this.mCornerRadius : 0.0f);
        return this;
    }
}
