package com.android.systemui.surfaceeffects.view.loadingeffect;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel;
import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseAnimationConfig;
import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader;
import com.android.systemui.surfaceeffects.view.PaintDrawCallback;
import com.android.systemui.surfaceeffects.view.RenderEffectDrawCallback;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LoadingEffect {
    private static final Companion Companion = new Companion();
    private final AnimationStateChangedCallback animationStateChangedCallback;
    private final TurbulenceNoiseAnimationConfig config;
    private ValueAnimator currentAnimator;
    private final Paint paint;
    private final PaintDrawCallback paintCallback;
    private final RenderEffectDrawCallback renderEffectCallback;
    private AnimationState state;
    private final TurbulenceNoiseShader turbulenceNoiseShader;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimationState[] $VALUES;
        public static final AnimationState FADE_IN;
        public static final AnimationState FADE_OUT;
        public static final AnimationState MAIN;
        public static final AnimationState NOT_PLAYING;

        static {
            AnimationState animationState = new AnimationState("FADE_IN", 0);
            FADE_IN = animationState;
            AnimationState animationState2 = new AnimationState("MAIN", 1);
            MAIN = animationState2;
            AnimationState animationState3 = new AnimationState("FADE_OUT", 2);
            FADE_OUT = animationState3;
            AnimationState animationState4 = new AnimationState("NOT_PLAYING", 3);
            NOT_PLAYING = animationState4;
            AnimationState[] animationStateArr = {animationState, animationState2, animationState3, animationState4};
            $VALUES = animationStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animationStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AnimationState valueOf(String str) {
            return (AnimationState) Enum.valueOf(AnimationState.class, str);
        }

        public static AnimationState[] values() {
            return (AnimationState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AnimationStateChangedCallback {
        default void onStateChanged(AnimationState animationState, AnimationState animationState2) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LoadingEffect(TurbulenceNoiseShader.Companion.Type type, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, PaintDrawCallback paintDrawCallback, AnimationStateChangedCallback animationStateChangedCallback, int i) {
        Paint paint;
        this.config = turbulenceNoiseAnimationConfig;
        this.paintCallback = paintDrawCallback;
        this.animationStateChangedCallback = animationStateChangedCallback;
        TurbulenceNoiseShader turbulenceNoiseShader = new TurbulenceNoiseShader(type);
        turbulenceNoiseShader.applyConfig(turbulenceNoiseAnimationConfig);
        this.turbulenceNoiseShader = turbulenceNoiseShader;
        this.state = AnimationState.NOT_PLAYING;
        if (paintDrawCallback != null) {
            paint = new Paint();
            paint.setShader(turbulenceNoiseShader);
        } else {
            paint = null;
        }
        this.paint = paint;
    }

    public static final void access$draw(LoadingEffect loadingEffect) {
        PaintDrawCallback paintDrawCallback = loadingEffect.paintCallback;
        if (paintDrawCallback != null) {
            Paint paint = loadingEffect.paint;
            paint.getClass();
            paintDrawCallback.onDraw(paint);
        }
    }

    public static final void access$playMain(LoadingEffect loadingEffect) {
        if (loadingEffect.state != AnimationState.FADE_IN) {
            return;
        }
        loadingEffect.setState(AnimationState.MAIN);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) loadingEffect.config.getMaxDuration());
        float noiseOffsetX = loadingEffect.turbulenceNoiseShader.getNoiseOffsetX();
        float noiseOffsetY = loadingEffect.turbulenceNoiseShader.getNoiseOffsetY();
        float noiseOffsetZ = loadingEffect.turbulenceNoiseShader.getNoiseOffsetZ();
        loadingEffect.turbulenceNoiseShader.setOpacity(loadingEffect.config.getLuminosityMultiplier());
        int i = 0;
        LoadingEffect$playMain$1 loadingEffect$playMain$1 = new LoadingEffect$playMain$1(i);
        loadingEffect$playMain$1.this$0 = loadingEffect;
        loadingEffect$playMain$1.$initialX = noiseOffsetX;
        loadingEffect$playMain$1.$initialY = noiseOffsetY;
        loadingEffect$playMain$1.$initialZ = noiseOffsetZ;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(loadingEffect$playMain$1);
        valueAnimatorOfFloat.addListener(new LoadingEffect$playMain$2(loadingEffect, i));
        valueAnimatorOfFloat.start();
        loadingEffect.currentAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(AnimationState animationState) {
        AnimationState animationState2 = this.state;
        if (animationState2 != animationState) {
            AnimationStateChangedCallback animationStateChangedCallback = this.animationStateChangedCallback;
            if (animationStateChangedCallback != null) {
                ((MediaControlPanel.AnonymousClass1) animationStateChangedCallback).onStateChanged(animationState2, animationState);
            }
            this.state = animationState;
        }
    }

    public final void finish() {
        if (this.state == AnimationState.MAIN) {
            ValueAnimator valueAnimator = this.currentAnimator;
            if (valueAnimator != null) {
                valueAnimator.pause();
            }
            this.currentAnimator = null;
            playFadeOut();
        }
    }

    public final Float[] getNoiseOffset() {
        return new Float[]{Float.valueOf(this.turbulenceNoiseShader.getNoiseOffsetX()), Float.valueOf(this.turbulenceNoiseShader.getNoiseOffsetY()), Float.valueOf(this.turbulenceNoiseShader.getNoiseOffsetZ())};
    }

    public final void play() {
        AnimationState animationState = this.state;
        AnimationState animationState2 = AnimationState.NOT_PLAYING;
        if (animationState == animationState2 && animationState == animationState2) {
            setState(AnimationState.FADE_IN);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration((long) this.config.getFadeInDuration());
            float noiseOffsetX = this.turbulenceNoiseShader.getNoiseOffsetX();
            float noiseOffsetY = this.turbulenceNoiseShader.getNoiseOffsetY();
            float noiseOffsetZ = this.turbulenceNoiseShader.getNoiseOffsetZ();
            int i = 1;
            LoadingEffect$playMain$1 loadingEffect$playMain$1 = new LoadingEffect$playMain$1(i);
            loadingEffect$playMain$1.this$0 = this;
            loadingEffect$playMain$1.$initialX = noiseOffsetX;
            loadingEffect$playMain$1.$initialY = noiseOffsetY;
            loadingEffect$playMain$1.$initialZ = noiseOffsetZ;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(loadingEffect$playMain$1);
            valueAnimatorOfFloat.addListener(new LoadingEffect$playMain$2(this, i));
            valueAnimatorOfFloat.start();
            this.currentAnimator = valueAnimatorOfFloat;
        }
    }

    public final void playFadeOut() {
        if (this.state != AnimationState.MAIN) {
            return;
        }
        setState(AnimationState.FADE_OUT);
        int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) this.config.getFadeOutDuration());
        float noiseOffsetX = this.turbulenceNoiseShader.getNoiseOffsetX();
        float noiseOffsetY = this.turbulenceNoiseShader.getNoiseOffsetY();
        float noiseOffsetZ = this.turbulenceNoiseShader.getNoiseOffsetZ();
        LoadingEffect$playMain$1 loadingEffect$playMain$1 = new LoadingEffect$playMain$1(i);
        loadingEffect$playMain$1.this$0 = this;
        loadingEffect$playMain$1.$initialX = noiseOffsetX;
        loadingEffect$playMain$1.$initialY = noiseOffsetY;
        loadingEffect$playMain$1.$initialZ = noiseOffsetZ;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(loadingEffect$playMain$1);
        valueAnimatorOfFloat.addListener(new LoadingEffect$playMain$2(this, i));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void updateColor(int i) {
        this.turbulenceNoiseShader.setColor(i);
    }

    public LoadingEffect(TurbulenceNoiseShader.Companion.Type type, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, PaintDrawCallback paintDrawCallback, AnimationStateChangedCallback animationStateChangedCallback) {
        this(type, turbulenceNoiseAnimationConfig, paintDrawCallback, animationStateChangedCallback, 0);
    }

    public LoadingEffect(TurbulenceNoiseShader.Companion.Type type, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, RenderEffectDrawCallback renderEffectDrawCallback, AnimationStateChangedCallback animationStateChangedCallback) {
        this(type, turbulenceNoiseAnimationConfig, null, animationStateChangedCallback, 0);
    }
}
