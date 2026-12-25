package com.android.systemui.keyguard.domain.interactor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import com.android.app.animation.Interpolators;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.ShadeFoldAnimator;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ToAodFoldTransitionInteractor$foldAnimator$1 implements ShadeFoldAnimator {
    public /* synthetic */ ToAodFoldTransitionInteractor this$0;

    @Override // com.android.systemui.shade.ShadeFoldAnimator
    public final void cancelFoldToAodAnimation() {
        NotificationPanelViewController.ShadeFoldAnimatorImpl shadeFoldAnimatorImpl = this.this$0.parentAnimator;
        if (shadeFoldAnimatorImpl != null) {
            shadeFoldAnimatorImpl.cancelFoldToAodAnimation();
        }
    }

    @Override // com.android.systemui.shade.ShadeFoldAnimator
    public final void prepareFoldToAodAnimation() {
        NotificationPanelViewController.ShadeFoldAnimatorImpl shadeFoldAnimatorImpl = this.this$0.parentAnimator;
        if (shadeFoldAnimatorImpl != null) {
            shadeFoldAnimatorImpl.prepareFoldToAodAnimation();
        }
    }

    @Override // com.android.systemui.shade.ShadeFoldAnimator
    public final void startFoldToAodAnimation(Runnable runnable, Runnable runnable2, Runnable runnable3) {
        ToAodFoldTransitionInteractor toAodFoldTransitionInteractor = this.this$0;
        NotificationPanelViewController.ShadeFoldAnimatorImpl shadeFoldAnimatorImpl = toAodFoldTransitionInteractor.parentAnimator;
        if (shadeFoldAnimatorImpl != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = shadeFoldAnimatorImpl.this$0.mView.animate();
            viewPropertyAnimatorAnimate.cancel();
            ViewPropertyAnimator listener = viewPropertyAnimatorAnimate.translationX(0.0f).alpha(1.0f).setDuration(600L).setInterpolator(Interpolators.EMPHASIZED_DECELERATE).setListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.shade.NotificationPanelViewController.ShadeFoldAnimatorImpl.1
                public final /* synthetic */ Runnable val$cancelAction;
                public final /* synthetic */ Runnable val$endAction;
                public final /* synthetic */ Runnable val$startAction;
                public final /* synthetic */ ViewPropertyAnimator val$viewAnimator;

                public AnonymousClass1(Runnable runnable4, Runnable runnable32, Runnable runnable22, ViewPropertyAnimator viewPropertyAnimatorAnimate2) {
                    runnable = runnable4;
                    runnable = runnable32;
                    runnable = runnable22;
                    viewPropertyAnimator = viewPropertyAnimatorAnimate2;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    runnable.run();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    runnable.run();
                    viewPropertyAnimator.setListener(null);
                    viewPropertyAnimator.setUpdateListener(null);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    runnable.run();
                }
            });
            ToAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1 toAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1 = new ToAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1();
            toAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1.this$0 = toAodFoldTransitionInteractor;
            VarHandle.storeStoreFence();
            listener.setUpdateListener(toAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1).start();
        }
    }
}
