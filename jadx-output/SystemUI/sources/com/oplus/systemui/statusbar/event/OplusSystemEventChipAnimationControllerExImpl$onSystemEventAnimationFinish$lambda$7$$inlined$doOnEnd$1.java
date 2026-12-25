package com.oplus.systemui.statusbar.event;

import android.widget.FrameLayout;
import androidx.core.animation.Animator;
import com.android.systemui.statusbar.events.BackgroundAnimatableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$lambda$7$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ OplusSystemEventChipAnimationControllerExImpl this$0;

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        FrameLayout frameLayout;
        OplusSystemEventChipAnimationControllerExImpl oplusSystemEventChipAnimationControllerExImpl = this.this$0;
        BackgroundAnimatableView backgroundAnimatableView = oplusSystemEventChipAnimationControllerExImpl.currentAnimatedView;
        if (backgroundAnimatableView == null || (frameLayout = oplusSystemEventChipAnimationControllerExImpl.animationWindowView) == null) {
            return;
        }
        frameLayout.removeView(backgroundAnimatableView.getView());
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
