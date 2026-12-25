package com.android.systemui.keyguard.ui.binder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.systemui.util.ui.AnimatedValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ AnimatedValue $isVisible;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardRootViewBinder$setAodPromotedNotifIsVisible$animatorListener$1(AnimatedValue animatedValue, int i) {
        this.$r8$classId = i;
        this.$isVisible = animatedValue;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                AnimatedValue animatedValue = this.$isVisible;
                if (animatedValue instanceof AnimatedValue.Animating) {
                    ((AnimatedValue.Animating) animatedValue).getOnStopAnimating().invoke();
                    break;
                }
                break;
            default:
                AnimatedValue animatedValue2 = this.$isVisible;
                if (animatedValue2 instanceof AnimatedValue.Animating) {
                    ((AnimatedValue.Animating) animatedValue2).getOnStopAnimating().invoke();
                    break;
                }
                break;
        }
    }
}
