package com.oplus.systemui.notification.row.stacking;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardStackingBackgroundControl$restartAnimation$1$1 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardStackingBackgroundControl this$0;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        this.this$0.currentAlpha = ((Integer) ((ValueAnimator) animator).getAnimatedValue()).intValue();
    }
}
