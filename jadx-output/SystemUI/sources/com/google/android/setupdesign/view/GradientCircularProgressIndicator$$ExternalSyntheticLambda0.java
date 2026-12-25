package com.google.android.setupdesign.view;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class GradientCircularProgressIndicator$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GradientCircularProgressIndicator f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        GradientCircularProgressIndicator gradientCircularProgressIndicator = this.f$0;
        switch (i) {
            case 0:
                String str = GradientCircularProgressIndicator.STATE_SUPER_STATE;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gradientCircularProgressIndicator.indeterminateOffset = 720.0f * fFloatValue;
                gradientCircularProgressIndicator.indeterminateSweep = (float) ((((Math.sin(((fFloatValue * 3.141592653589793d) * 2.0d) - 1.5707963267948966d) + 1.0d) / 2.0d) * 280.0d) + 20.0d);
                gradientCircularProgressIndicator.invalidate();
                break;
            default:
                String str2 = GradientCircularProgressIndicator.STATE_SUPER_STATE;
                gradientCircularProgressIndicator.gradientRotation = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (gradientCircularProgressIndicator.isMultiColor && gradientCircularProgressIndicator.isAttachedToWindow() && gradientCircularProgressIndicator.getVisibility() == 0) {
                    gradientCircularProgressIndicator.invalidate();
                    break;
                }
                break;
        }
    }
}
