package com.android.systemui.biometrics;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AuthPanelController$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AuthPanelController f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        AuthPanelController authPanelController = this.f$0;
        switch (i) {
            case 0:
                authPanelController.mMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                break;
            case 1:
                authPanelController.mCornerRadius = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                authPanelController.mContentHeight = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                authPanelController.mPanelView.invalidateOutline();
                break;
            default:
                authPanelController.mContentWidth = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                break;
        }
    }
}
