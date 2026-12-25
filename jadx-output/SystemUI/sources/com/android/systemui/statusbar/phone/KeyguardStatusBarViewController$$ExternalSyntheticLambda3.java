package com.android.systemui.statusbar.phone;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda3 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        int i = KeyguardStatusBarViewController.$r8$clinit;
        keyguardStatusBarViewController.mKeyguardStatusBarAnimateAlpha = ((Float) ((ValueAnimator) animator).getAnimatedValue()).floatValue();
        keyguardStatusBarViewController.updateViewState$1();
    }
}
