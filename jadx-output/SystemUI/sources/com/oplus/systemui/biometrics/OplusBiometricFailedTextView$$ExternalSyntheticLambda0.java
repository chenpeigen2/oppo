package com.oplus.systemui.biometrics;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusBiometricFailedTextView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ OplusBiometricFailedTextView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        OplusBiometricFailedTextView oplusBiometricFailedTextView = this.f$0;
        int i = OplusBiometricFailedTextView.$r8$clinit;
        oplusBiometricFailedTextView.getClass();
        oplusBiometricFailedTextView.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
        oplusBiometricFailedTextView.invalidate();
    }
}
