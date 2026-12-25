package com.android.systemui.controls.management;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Interpolator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.android.app.animation.Interpolators;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsAnimations {
    public static final ControlsAnimations INSTANCE = new ControlsAnimations();
    public static float translationY = -1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlsAnimations$ensureViewTransitionAlpha$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ View $view;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$view.getTransitionAlpha() == 0.0f) {
                this.$view.setTransitionAlpha(1.0f);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlsAnimations$observerForAnimations$1, reason: invalid class name and case insensitive filesystem */
    public final class C13041 implements LifecycleObserver {
        public /* synthetic */ ViewGroup $view;
        public /* synthetic */ Window $window;
        public boolean showAnimation;

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void enterAnimation() {
            if (this.showAnimation) {
                ControlsAnimations.INSTANCE.enterAnimation(this.$view).start();
                this.showAnimation = false;
            }
        }

        public final boolean getShowAnimation() {
            return this.showAnimation;
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public final void resetAnimation() {
            this.$view.setTranslationY(0.0f);
        }

        public final void setShowAnimation(boolean z) {
            this.showAnimation = z;
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public final void setup() {
            Window window = this.$window;
            ViewGroup viewGroup = this.$view;
            window.setAllowEnterTransitionOverlap(true);
            ControlsAnimations controlsAnimations = ControlsAnimations.INSTANCE;
            window.setEnterTransition(controlsAnimations.enterWindowTransition(viewGroup.getId()));
            window.setExitTransition(controlsAnimations.exitWindowTransition(viewGroup.getId()));
            window.setReenterTransition(controlsAnimations.enterWindowTransition(viewGroup.getId()));
            window.setReturnTransition(controlsAnimations.exitWindowTransition(viewGroup.getId()));
        }
    }

    public static final Animator exitAnimation(View view, final Runnable runnable) {
        Log.d("ControlsUiController", "Exit animation for " + view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "transitionAlpha", 0.0f);
        Interpolator interpolator = Interpolators.ACCELERATE;
        objectAnimatorOfFloat.setInterpolator(interpolator);
        objectAnimatorOfFloat.setDuration(183L);
        view.setTranslationY(0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, -translationY);
        objectAnimatorOfFloat2.setInterpolator(interpolator);
        objectAnimatorOfFloat2.setDuration(183L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        if (runnable != null) {
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.controls.management.ControlsAnimations$exitAnimation$1$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    runnable.run();
                }
            });
        }
        return animatorSet;
    }

    public final void ensureViewTransitionAlpha(View view) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$view = view;
        VarHandle.storeStoreFence();
        view.postDelayed(anonymousClass1, 167L);
    }

    public final Animator enterAnimation(View view) {
        Log.d("ControlsUiController", "Enter animation for " + view);
        view.setTransitionAlpha(0.0f);
        view.setAlpha(1.0f);
        view.setTranslationY(translationY);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "transitionAlpha", 0.0f, 1.0f);
        Interpolator interpolator = Interpolators.DECELERATE_QUINT;
        objectAnimatorOfFloat.setInterpolator(interpolator);
        objectAnimatorOfFloat.setStartDelay(183L);
        objectAnimatorOfFloat.setDuration(167L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, 0.0f);
        objectAnimatorOfFloat2.setInterpolator(interpolator);
        objectAnimatorOfFloat2.setStartDelay(217L);
        objectAnimatorOfFloat2.setDuration(217L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    public final WindowTransition enterWindowTransition(int i) {
        WindowTransition windowTransition = new WindowTransition(new ControlsAnimations$$ExternalSyntheticLambda0(0));
        windowTransition.addTarget(i);
        return windowTransition;
    }

    public final WindowTransition exitWindowTransition(int i) {
        WindowTransition windowTransition = new WindowTransition(new ControlsAnimations$$ExternalSyntheticLambda0(1));
        windowTransition.addTarget(i);
        return windowTransition;
    }

    public final LifecycleObserver observerForAnimations(ViewGroup viewGroup, Window window, Intent intent, boolean z) {
        C13041 c13041 = new C13041();
        c13041.$view = viewGroup;
        c13041.$window = window;
        c13041.showAnimation = intent.getBooleanExtra("extra_animate", false);
        viewGroup.setTransitionGroup(true);
        viewGroup.setTransitionAlpha(0.0f);
        if (translationY != -1.0f) {
            VarHandle.storeStoreFence();
            return c13041;
        }
        if (z) {
            translationY = viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.global_actions_controls_y_translation);
        } else {
            translationY = 0.0f;
        }
        VarHandle.storeStoreFence();
        return c13041;
    }
}
