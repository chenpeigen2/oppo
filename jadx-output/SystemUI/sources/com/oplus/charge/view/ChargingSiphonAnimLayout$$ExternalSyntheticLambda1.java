package com.oplus.charge.view;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ChargingSiphonAnimLayout$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ChargingSiphonAnimLayout f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        ChargingSiphonAnimLayout chargingSiphonAnimLayout = this.f$0;
        switch (i) {
            case 0:
                int i2 = ChargingSiphonAnimLayout.$r8$clinit;
                chargingSiphonAnimLayout.mVoocAnimationView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                int i3 = ChargingSiphonAnimLayout.$r8$clinit;
                chargingSiphonAnimLayout.mAnimationView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
