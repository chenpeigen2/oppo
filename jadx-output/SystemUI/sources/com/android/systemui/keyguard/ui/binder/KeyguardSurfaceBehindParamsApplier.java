package com.android.systemui.keyguard.ui.binder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.view.SyncRtSurfaceTransactionApplier;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.keyguard.domain.interactor.KeyguardSurfaceBehindInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardSurfaceBehindModel;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSurfaceBehindParamsApplier {
    public final ValueAnimator alphaAnimator;
    public float animatedAlpha;
    private FloatValueHolder animatedTranslationY;
    public float animatingFromTranslationY;
    private final SpringForce defaultSpring;
    private final Executor executor;
    private final KeyguardSurfaceBehindInteractor interactor;
    private final KeyguardViewController keyguardViewController;
    public final float roundedCornerRadius;
    private AnimatedSurface surfaceBehind;
    private final SpringAnimation translateYSpring;
    private KeyguardSurfaceBehindModel viewParams;
    private final Matrix matrix = new Matrix();
    private final float[] tmpFloat = new float[9];

    public KeyguardSurfaceBehindParamsApplier(Executor executor, KeyguardViewController keyguardViewController, KeyguardSurfaceBehindInteractor keyguardSurfaceBehindInteractor, Context context) {
        this.executor = executor;
        this.keyguardViewController = keyguardViewController;
        this.interactor = keyguardSurfaceBehindInteractor;
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(675.0f);
        this.defaultSpring = springForce;
        this.animatingFromTranslationY = Float.NaN;
        FloatValueHolder floatValueHolder = new FloatValueHolder();
        this.animatedTranslationY = floatValueHolder;
        SpringAnimation springAnimation = new SpringAnimation(floatValueHolder);
        springAnimation.setSpring(springForce);
        KeyguardSurfaceBehindParamsApplier$translateYSpring$1$1 keyguardSurfaceBehindParamsApplier$translateYSpring$1$1 = new KeyguardSurfaceBehindParamsApplier$translateYSpring$1$1();
        keyguardSurfaceBehindParamsApplier$translateYSpring$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        springAnimation.addUpdateListener(keyguardSurfaceBehindParamsApplier$translateYSpring$1$1);
        KeyguardSurfaceBehindParamsApplier$translateYSpring$1$2 keyguardSurfaceBehindParamsApplier$translateYSpring$1$2 = new KeyguardSurfaceBehindParamsApplier$translateYSpring$1$2();
        keyguardSurfaceBehindParamsApplier$translateYSpring$1$2.this$0 = this;
        VarHandle.storeStoreFence();
        springAnimation.addEndListener(keyguardSurfaceBehindParamsApplier$translateYSpring$1$2);
        this.translateYSpring = springAnimation;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(125L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.ALPHA_IN);
        KeyguardSurfaceBehindParamsApplier$alphaAnimator$1$1 keyguardSurfaceBehindParamsApplier$alphaAnimator$1$1 = new KeyguardSurfaceBehindParamsApplier$alphaAnimator$1$1();
        keyguardSurfaceBehindParamsApplier$alphaAnimator$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(keyguardSurfaceBehindParamsApplier$alphaAnimator$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.keyguard.ui.binder.KeyguardSurfaceBehindParamsApplier$alphaAnimator$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.updateIsAnimatingSurface();
            }
        });
        this.alphaAnimator = valueAnimatorOfFloat;
        this.roundedCornerRadius = context.getResources().getDimensionPixelSize(17105756);
        this.viewParams = new KeyguardSurfaceBehindModel(0.0f, 31);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SyncRtSurfaceTransactionApplier getSurfaceTransactionApplier() {
        return new SyncRtSurfaceTransactionApplier(this.keyguardViewController.getViewRootImpl().getView());
    }

    private final void setSurfaceBehind(AnimatedSurface animatedSurface) {
        this.surfaceBehind = animatedSurface;
        this.interactor.setSurfaceRemoteAnimationTargetAvailable(animatedSurface != null);
    }

    public final void applyParamsToSurface(AnimatedSurface animatedSurface) {
        setSurfaceBehind(animatedSurface);
        startOrUpdateAnimators();
        applyToSurfaceBehind();
    }

    public final void applyToSurfaceBehind() {
        AnimatedSurface animatedSurface = this.surfaceBehind;
        if (animatedSurface != null) {
            Executor executor = this.executor;
            KeyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1 keyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1 = new KeyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1();
            keyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1.this$0 = this;
            keyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1.$surface = animatedSurface;
            VarHandle.storeStoreFence();
            executor.execute(keyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1);
        }
    }

    public final KeyguardSurfaceBehindModel getViewParams() {
        return this.viewParams;
    }

    public final void notifySurfaceReleased() {
        setSurfaceBehind(null);
        if (this.alphaAnimator.isRunning()) {
            this.alphaAnimator.cancel();
        }
        SpringAnimation springAnimation = this.translateYSpring;
        if (springAnimation.mRunning) {
            springAnimation.cancel();
        }
    }

    public final void setViewParams(KeyguardSurfaceBehindModel keyguardSurfaceBehindModel) {
        this.viewParams = keyguardSurfaceBehindModel;
        startOrUpdateAnimators();
        applyToSurfaceBehind();
    }

    public final void startOrUpdateAnimators() {
        if (this.surfaceBehind == null) {
            return;
        }
        KeyguardSurfaceBehindModel keyguardSurfaceBehindModel = this.viewParams;
        if (keyguardSurfaceBehindModel.animateFromAlpha != keyguardSurfaceBehindModel.alpha) {
            float animateFromAlpha = keyguardSurfaceBehindModel.getAnimateFromAlpha();
            if (this.alphaAnimator.isRunning()) {
                this.alphaAnimator.cancel();
                animateFromAlpha = this.animatedAlpha;
            }
            this.alphaAnimator.setFloatValues(animateFromAlpha, this.viewParams.getAlpha());
            this.alphaAnimator.start();
        }
        KeyguardSurfaceBehindModel keyguardSurfaceBehindModel2 = this.viewParams;
        if (keyguardSurfaceBehindModel2.animateFromTranslationY != keyguardSurfaceBehindModel2.translationY) {
            if (!this.translateYSpring.mRunning) {
                this.animatedTranslationY.setValue(keyguardSurfaceBehindModel2.getAnimateFromTranslationY());
                this.animatingFromTranslationY = this.viewParams.getAnimateFromTranslationY();
                this.translateYSpring.setStartVelocity(Math.max(-21500.0f, this.viewParams.getStartVelocity()));
                SpringAnimation springAnimation = this.translateYSpring;
                SpringForce springForce = this.defaultSpring;
                springForce.setDampingRatio(this.viewParams.getStartVelocity() > 0.0f ? 0.992f : 1.0f);
                springAnimation.setSpring(springForce);
            }
            this.translateYSpring.animateToFinalPosition(this.viewParams.getTranslationY());
        }
        updateIsAnimatingSurface();
    }

    public final void updateIsAnimatingSurface() {
        this.interactor.setAnimatingSurface(this.translateYSpring.mRunning || this.alphaAnimator.isRunning());
    }
}
