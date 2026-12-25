package com.oplus.systemui.aod.aodclock.off;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.zenmode.ZenAodData;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BaseRootLayout extends FrameLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mHide;
    public final BaseRootLayout$$ExternalSyntheticLambda0 mHideRunnable;

    public BaseRootLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        BaseRootLayout$$ExternalSyntheticLambda0 baseRootLayout$$ExternalSyntheticLambda0 = new BaseRootLayout$$ExternalSyntheticLambda0();
        baseRootLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideRunnable = baseRootLayout$$ExternalSyntheticLambda0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.mHide) {
            canvas.drawColor(-16777216);
        } else {
            super.dispatchDraw(canvas);
        }
    }

    public final void hideAllViewOrNot(boolean z) {
        if (this.mHide != z) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("hideAllViewOrNot ", LogUtil.TAG_AOD, "AodRootLayout", z);
            }
            this.mHide = z;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                invalidate();
            } else {
                postInvalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        onInvalidated();
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        onInvalidated();
        super.onDescendantInvalidated(view, view2);
    }

    public final void onInvalidated() {
        if (AodData.getInstance(((FrameLayout) this).mContext).mAodIsInShow || ZenAodData.getInstance(((FrameLayout) this).mContext).mIsZenAodInShow) {
            AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 3, true);
        } else {
            AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 1, true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            this.mHide = false;
            setAlpha(1.0f);
        }
    }

    public BaseRootLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseRootLayout(Context context) {
        this(context, null);
    }
}
