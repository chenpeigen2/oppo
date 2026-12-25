package com.oplus.charge.view;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ChargingBaseAnimationView$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ChargingBaseAnimationView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ChargingBaseAnimationView chargingBaseAnimationView = this.f$0;
        int i = ChargingBaseAnimationView.$r8$clinit;
        chargingBaseAnimationView.getClass();
        chargingBaseAnimationView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
