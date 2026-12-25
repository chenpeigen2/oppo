package com.android.systemui.statusbar.chips.ui;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusChipBackgroundAnimator {
    public static final Companion Companion = new Companion();
    public float animationProgress;
    private View backgroundView;
    private final COUISpringAnimation transitionAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusChipBackgroundAnimator() {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new OplusChipBackgroundAnimator$transitionAnimation$1("animationProgress"), this);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setResponse(0.2f);
        cOUISpringForce.setBounce(1.0f);
        cOUISpringAnimation.setMinimumVisibleChange(0.002f);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMaxValue(1.0f);
        cOUISpringAnimation.setMinValue(0.0f);
        this.transitionAnimation = cOUISpringAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAnimationProgress(float f) {
        this.animationProgress = f;
        View view = this.backgroundView;
        if (view != null) {
            float f2 = 1.0f - (0.39999998f * f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            view.setAlpha(1.0f - f);
        }
    }

    public final void startTransitionAnimation(View view, boolean z) {
        this.backgroundView = view;
        float f = z ? 0.0f : 1.0f;
        COUISpringAnimation cOUISpringAnimation = this.transitionAnimation;
        cOUISpringAnimation.cancel();
        cOUISpringAnimation.animateToFinalPosition(f);
    }
}
