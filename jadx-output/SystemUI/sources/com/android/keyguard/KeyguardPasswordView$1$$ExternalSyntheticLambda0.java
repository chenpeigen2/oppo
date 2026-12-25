package com.android.keyguard;

import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.view.WindowInsetsAnimationController;
import com.android.keyguard.KeyguardPasswordView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPasswordView$1$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardPasswordView.AnonymousClass1 f$0;
    public /* synthetic */ WindowInsetsAnimationController f$1;
    public /* synthetic */ ValueAnimator f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        KeyguardPasswordView.AnonymousClass1 anonymousClass1 = this.f$0;
        WindowInsetsAnimationController windowInsetsAnimationController = this.f$1;
        ValueAnimator valueAnimator2 = this.f$2;
        if (windowInsetsAnimationController.isCancelled()) {
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float animatedFraction = valueAnimator2.getAnimatedFraction();
        int i = (int) (((-r2.bottom) / 4) * animatedFraction);
        Insets insetsAdd = Insets.add(windowInsetsAnimationController.getShownStateInsets(), Insets.of(0, 0, 0, i));
        KeyguardPasswordView.DisappearAnimationListener disappearAnimationListener = anonymousClass1.this$0.mDisappearAnimationListener;
        if (disappearAnimationListener != null) {
            ((KeyguardSecurityContainer$$ExternalSyntheticLambda5) disappearAnimationListener).setTranslationY(-i);
        }
        windowInsetsAnimationController.setInsetsAndAlpha(insetsAdd, fFloatValue, animatedFraction);
        anonymousClass1.this$0.setAlpha(fFloatValue);
    }
}
