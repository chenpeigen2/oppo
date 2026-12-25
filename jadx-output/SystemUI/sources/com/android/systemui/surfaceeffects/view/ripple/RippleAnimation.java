package com.android.systemui.surfaceeffects.view.ripple;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.surfaceeffects.core.ripple.RippleAnimationConfig;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RippleAnimation {
    private final ValueAnimator animator = ValueAnimator.ofFloat(0.0f, 1.0f);
    private final RippleAnimationConfig config;
    private final RippleShader rippleShader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.surfaceeffects.view.ripple.RippleAnimation$play$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ RippleAnimation this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            long currentPlayTime = valueAnimator.getCurrentPlayTime();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.this$0.getRippleShader().setRawProgress(fFloatValue);
            this.this$0.getRippleShader().setDistortionStrength(this.this$0.config.getShouldDistort() ? 1.0f - fFloatValue : 0.0f);
            this.this$0.getRippleShader().setTime(currentPlayTime);
        }
    }

    public RippleAnimation(RippleAnimationConfig rippleAnimationConfig) {
        this.config = rippleAnimationConfig;
        this.rippleShader = new RippleShader(rippleAnimationConfig.getRippleShape());
        applyConfigToShader();
    }

    public static void assignFadeParams(RippleShader.FadeParams fadeParams, RippleShader.FadeParams fadeParams2) {
        if (fadeParams2 != null) {
            fadeParams.setFadeInStart(fadeParams2.getFadeInStart());
            fadeParams.setFadeInEnd(fadeParams2.getFadeInEnd());
            fadeParams.setFadeOutStart(fadeParams2.getFadeOutStart());
            fadeParams.setFadeOutEnd(fadeParams2.getFadeOutEnd());
        }
    }

    public static /* synthetic */ void getRippleShader$annotations() {
    }

    public final void applyConfigToShader() {
        RippleShader rippleShader = this.rippleShader;
        rippleShader.setFloatUniform("in_center", this.config.getCenterX(), this.config.getCenterY());
        rippleShader.getRippleSize().setMaxSize(this.config.getMaxWidth(), this.config.getMaxHeight());
        rippleShader.setPixelDensity(this.config.getPixelDensity());
        rippleShader.setColor(ColorUtils.setAlphaComponent(this.config.getColor(), this.config.getOpacity()));
        rippleShader.setSparkleStrength(this.config.getSparkleStrength());
        assignFadeParams(rippleShader.getBaseRingFadeParams(), this.config.getBaseRingFadeParams());
        assignFadeParams(rippleShader.getSparkleRingFadeParams(), this.config.getSparkleRingFadeParams());
        assignFadeParams(rippleShader.getCenterFillFadeParams(), this.config.getCenterFillFadeParams());
    }

    public final RippleShader getRippleShader() {
        return this.rippleShader;
    }

    public final boolean isPlaying() {
        return this.animator.isRunning();
    }

    public final void play(final Runnable runnable) {
        if (this.animator.isRunning()) {
            return;
        }
        this.animator.setDuration(this.config.getDuration());
        ValueAnimator valueAnimator = this.animator;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(anonymousClass1);
        this.animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.surfaceeffects.view.ripple.RippleAnimation.play.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        this.animator.start();
    }

    public final void updateColor(int i) {
        this.config.setColor(i);
        applyConfigToShader();
    }
}
