package com.oplus.systemui.qs.customize;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSDetailClipper$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSDetailClipper f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        OplusQSDetailClipper oplusQSDetailClipper = this.f$0;
        switch (i) {
            case 0:
                oplusQSDetailClipper.mDetail.setAlpha(((Float) oplusQSDetailClipper.mAlphaOutAnimator.getAnimatedValue()).floatValue());
                float fFloatValue = ((Float) oplusQSDetailClipper.mAlphaOutAnimator.getAnimatedValue()).floatValue();
                if (oplusQSDetailClipper.mIsScaleMode) {
                    float f = (0.100000024f * fFloatValue) + 0.9f;
                    oplusQSDetailClipper.mDetail.setScaleX(f);
                    oplusQSDetailClipper.mDetail.setScaleY(f);
                    break;
                }
                break;
            case 1:
                oplusQSDetailClipper.updateFadePosition(((Float) oplusQSDetailClipper.mFadeOutAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                oplusQSDetailClipper.mDetail.setAlpha(((Float) oplusQSDetailClipper.mFadeInAnimator.getAnimatedValue()).floatValue());
                float fFloatValue2 = ((Float) oplusQSDetailClipper.mFadeInAnimator.getAnimatedValue()).floatValue();
                if (oplusQSDetailClipper.mIsScaleMode) {
                    float f2 = (0.100000024f * fFloatValue2) + 0.9f;
                    oplusQSDetailClipper.mDetail.setScaleX(f2);
                    oplusQSDetailClipper.mDetail.setScaleY(f2);
                    break;
                }
                break;
            default:
                oplusQSDetailClipper.updateFadePosition(((Float) oplusQSDetailClipper.mAlphaInAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
