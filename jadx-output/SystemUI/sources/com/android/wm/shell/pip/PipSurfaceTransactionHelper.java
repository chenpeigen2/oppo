package com.android.wm.shell.pip;

import android.annotation.NonNull;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.gui.BorderSettings;
import android.gui.BoxShadowSettings;
import android.util.Log;
import android.view.Choreographer;
import android.view.SurfaceControl;
import com.android.wm.shell.R;
import com.android.wm.shell.common.BoxShadowHelper;
import com.android.wm.shell.common.pip.IPipAnimationListener;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipSurfaceTransactionHelper {
    private static final String TAG = "PipTransition";
    private BorderSettings mBorderSettings;
    private BoxShadowSettings mBoxShadowSettings;
    private int mCornerRadius;
    private int mShadowRadius;
    private final Matrix mTmpTransform = new Matrix();
    private final float[] mTmpFloat9 = new float[9];
    private final RectF mTmpSourceRectF = new RectF();
    private final RectF mTmpDestinationRectF = new RectF();
    private final Rect mTmpDestinationRect = new Rect();
    private boolean mIsKeyguardShow = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SurfaceControlTransactionFactory {
        SurfaceControl.Transaction getTransaction();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class VsyncSurfaceControlTransactionFactory implements SurfaceControlTransactionFactory {
        @Override // com.android.wm.shell.pip.PipSurfaceTransactionHelper.SurfaceControlTransactionFactory
        public SurfaceControl.Transaction getTransaction() {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
            return transaction;
        }
    }

    public PipSurfaceTransactionHelper(Context context) {
        onDensityOrFontScaleChanged(context);
        onThemeChanged(context);
    }

    public PipSurfaceTransactionHelper alpha(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f) {
        transaction.setAlpha(surfaceControl, f);
        return this;
    }

    public PipSurfaceTransactionHelper crop(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl surfaceControl, @NonNull Rect rect) {
        transaction.setCrop(surfaceControl, rect);
        return this;
    }

    public PipSurfaceTransactionHelper cropAndPosition(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl surfaceControl, @NonNull Rect rect) {
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.setWindowCrop(surfaceControl, rect.width(), rect.height()).setPosition(surfaceControl, rect.left, rect.top);
        }
        return this;
    }

    public boolean getKeyguardShow() {
        return this.mIsKeyguardShow;
    }

    public IPipAnimationListener.PipResources getResources() {
        IPipAnimationListener.PipResources pipResources = new IPipAnimationListener.PipResources();
        pipResources.cornerRadius = this.mCornerRadius;
        pipResources.shadowRadius = this.mShadowRadius;
        pipResources.boxShadowSettings = this.mBoxShadowSettings;
        pipResources.borderSettings = this.mBorderSettings;
        return pipResources;
    }

    public void onDensityOrFontScaleChanged(Context context) {
        this.mCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.pip_corner_radius);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.pip_shadow_radius);
        this.mShadowRadius = dimensionPixelSize;
        if (this.mCornerRadius == 0 || dimensionPixelSize == 0) {
            Log.e(TAG, "onDensityOrFontScaleChanged: Fail to find pip_corner_radius or pip_shadow_radius, try to use oplus_radius");
            this.mCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.oplus_pip_corner_radius);
            this.mShadowRadius = context.getResources().getDimensionPixelSize(R.dimen.oplus_pip_shadow_radius);
        }
    }

    public void onThemeChanged(Context context) {
        if (PipUtils.isDarkSystemTheme(context)) {
            this.mBoxShadowSettings = BoxShadowHelper.getBoxShadowSettings(context, new int[]{R.style.BoxShadowParamsPIPDark1, R.style.BoxShadowParamsPIPDark2});
            this.mBorderSettings = BoxShadowHelper.getBorderSettings(context, R.style.BorderSettingsPIPDark);
        } else {
            this.mBoxShadowSettings = BoxShadowHelper.getBoxShadowSettings(context, new int[]{R.style.BoxShadowParamsPIPLight1, R.style.BoxShadowParamsPIPLight2});
            this.mBorderSettings = BoxShadowHelper.getBorderSettings(context, R.style.BorderSettingsPIPLight);
        }
    }

    public void resetCornerShadowRadius() {
        this.mCornerRadius = 0;
    }

    public PipSurfaceTransactionHelper resetScale(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect) {
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.setMatrix(surfaceControl, Matrix.IDENTITY_MATRIX, this.mTmpFloat9).setPosition(surfaceControl, rect.left, rect.top);
        }
        return this;
    }

    public PipSurfaceTransactionHelper rotateAndScaleWithCrop(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl surfaceControl, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3, float f, float f2, float f3, boolean z, boolean z2, Rect rect4) {
        int i;
        this.mTmpDestinationRect.set(rect);
        this.mTmpDestinationRect.inset(rect3);
        int iWidth = this.mTmpDestinationRect.width();
        int iHeight = this.mTmpDestinationRect.height();
        int iWidth2 = rect2.width();
        int iHeight2 = rect2.height();
        float f4 = iWidth <= iHeight ? iWidth2 / iWidth : iHeight2 / iHeight;
        Rect rect5 = this.mTmpDestinationRect;
        if (!z || rect4 == null) {
            boolean z3 = Transitions.SHELL_TRANSITIONS_ROTATION;
            int i2 = z3 ? iHeight2 : iWidth2;
            if (!z3) {
                iWidth2 = iHeight2;
            }
            rect5.set(0, 0, i2, iWidth2);
            rect5.scale(1.0f / f4);
            rect5.offset(rect3.left, rect3.top);
            if (z) {
                f2 -= rect3.left * f4;
                i = rect3.top;
            } else {
                int i3 = rect3.top;
                if (z2) {
                    f2 -= i3 * f4;
                    f3 += rect3.left * f4;
                } else {
                    f2 += i3 * f4;
                    i = rect3.left;
                }
            }
            f3 -= i * f4;
        } else {
            rect5.set(rect4);
        }
        this.mTmpTransform.setScale(f4, f4);
        this.mTmpTransform.postRotate(f);
        this.mTmpTransform.postTranslate(f2, f3);
        transaction.setMatrix(surfaceControl, this.mTmpTransform, this.mTmpFloat9).setCrop(surfaceControl, rect5);
        return this;
    }

    public PipSurfaceTransactionHelper round(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, Rect rect2) {
        transaction.setCornerRadius(surfaceControl, this.mCornerRadius * ((float) (Math.hypot(rect.width(), rect.height()) / Math.hypot(rect2.width(), rect2.height()))));
        return this;
    }

    public PipSurfaceTransactionHelper scale(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl surfaceControl, @NonNull Rect rect, @NonNull RectF rectF, float f, boolean z) {
        this.mTmpSourceRectF.set(rect);
        if (z) {
            this.mTmpSourceRectF.offsetTo(0.0f, 0.0f);
        }
        this.mTmpDestinationRectF.set(rectF);
        this.mTmpTransform.setRectToRect(this.mTmpSourceRectF, this.mTmpDestinationRectF, Matrix.ScaleToFit.FILL);
        this.mTmpTransform.postRotate(f, this.mTmpDestinationRectF.centerX(), this.mTmpDestinationRectF.centerY());
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.setMatrix(surfaceControl, this.mTmpTransform, this.mTmpFloat9);
        }
        return this;
    }

    public PipSurfaceTransactionHelper scaleAndCrop(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl surfaceControl, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3, @NonNull Rect rect4, boolean z, float f, @NonNull Point point) {
        float fMax;
        float fHeight;
        int iHeight;
        float fHeight2;
        int iHeight2;
        this.mTmpDestinationRect.set(rect2);
        this.mTmpDestinationRect.offset(-point.x, -point.y);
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
            float f2 = fHeight / iHeight;
            if (rect2.width() <= rect2.height()) {
                fHeight2 = rect3.width();
                iHeight2 = rect2.width();
            } else {
                fHeight2 = rect3.height();
                iHeight2 = rect2.height();
            }
            fMax = (f * f2) + ((1.0f - f) * (fHeight2 / iHeight2));
        }
        float f3 = rect3.left;
        Rect rect5 = this.mTmpDestinationRect;
        float f4 = f3 - (rect5.left * fMax);
        float f5 = rect3.top - (rect5.top * fMax);
        if (fMax == 1.0f) {
            f4 = point.x;
            f5 = point.y;
        }
        this.mTmpTransform.setScale(fMax, fMax);
        transaction.setMatrix(surfaceControl, this.mTmpTransform, this.mTmpFloat9).setCrop(surfaceControl, this.mTmpDestinationRect).setPosition(surfaceControl, f4, f5);
        return this;
    }

    public boolean setCornerShadowRadius(Context context) {
        this.mCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.oplus_pip_corner_radius);
        return true;
    }

    public void setKeyguardShow(boolean z) {
        this.mIsKeyguardShow = z;
    }

    public PipSurfaceTransactionHelper shadow(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, boolean z) {
        transaction.setShadowRadius(surfaceControl, z ? this.mShadowRadius : 0.0f);
        return this;
    }

    public PipSurfaceTransactionHelper round(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, boolean z) {
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.setCornerRadius(surfaceControl, z ? this.mCornerRadius : 0.0f);
        }
        return this;
    }

    public PipSurfaceTransactionHelper scale(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl surfaceControl, @NonNull Rect rect, @NonNull RectF rectF) {
        return scale(transaction, surfaceControl, rect, rectF, 0.0f, true);
    }

    public PipSurfaceTransactionHelper scale(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl surfaceControl, @NonNull Rect rect, @NonNull Rect rect2, boolean z) {
        this.mTmpDestinationRectF.set(rect2);
        return scale(transaction, surfaceControl, rect, this.mTmpDestinationRectF, 0.0f, z);
    }

    public PipSurfaceTransactionHelper scale(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl surfaceControl, @NonNull Rect rect, @NonNull Rect rect2, float f) {
        return scale(transaction, surfaceControl, rect, rect2, f, true);
    }

    public PipSurfaceTransactionHelper scale(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl surfaceControl, @NonNull Rect rect, @NonNull Rect rect2, float f, boolean z) {
        this.mTmpDestinationRectF.set(rect2);
        return scale(transaction, surfaceControl, rect, this.mTmpDestinationRectF, f, z);
    }

    public PipSurfaceTransactionHelper scale(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, Rect rect2) {
        this.mTmpDestinationRectF.set(rect2);
        return scale(transaction, surfaceControl, rect, this.mTmpDestinationRectF, 0.0f, true);
    }
}
