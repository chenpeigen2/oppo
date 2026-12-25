package com.oplus.keyguard.security.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimatorWrapper {
    public static final AnimatorWrapper INSTANCE = new AnimatorWrapper();

    public Animator getAlphaAnimator(final View view, final AnimationOption animationOption, boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "Alpha", animationOption.getStartValue(), animationOption.getEndValue());
        objectAnimatorOfFloat.setStartDelay(animationOption.getDelay());
        objectAnimatorOfFloat.setDuration(animationOption.getDuration());
        objectAnimatorOfFloat.setInterpolator(animationOption.getInterpolator());
        if (z) {
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.keyguard.security.anim.AnimatorWrapper.getAlphaAnimator.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    View view2 = view;
                    view2.setVisibility(view2.getAlpha() == 0.0f ? 4 : 0);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator, boolean z2) {
                    if (animationOption.getEndValue() > 0.0f) {
                        view.setVisibility(0);
                    }
                }
            });
        }
        return objectAnimatorOfFloat;
    }

    public Animator getScaleAnimator(View view, AnimationOption animationOption) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("ScaleX", animationOption.getStartValue(), animationOption.getEndValue()), PropertyValuesHolder.ofFloat("ScaleY", animationOption.getStartValue(), animationOption.getEndValue()));
        objectAnimatorOfPropertyValuesHolder.setStartDelay(animationOption.getDelay());
        objectAnimatorOfPropertyValuesHolder.setDuration(animationOption.getDuration());
        objectAnimatorOfPropertyValuesHolder.setInterpolator(animationOption.getInterpolator());
        return objectAnimatorOfPropertyValuesHolder;
    }

    public Animator getTranslationYAnimator(View view, AnimationOption animationOption) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "TranslationY", animationOption.getStartValue(), animationOption.getEndValue());
        objectAnimatorOfFloat.setStartDelay(animationOption.getDelay());
        objectAnimatorOfFloat.setDuration(animationOption.getDuration());
        objectAnimatorOfFloat.setInterpolator(animationOption.getInterpolator());
        return objectAnimatorOfFloat;
    }
}
