package com.android.systemui.surfaceeffects.view.glowboxeffect;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import com.android.systemui.surfaceeffects.core.glowboxeffect.GlowBoxConfig;
import com.android.systemui.surfaceeffects.core.glowboxeffect.GlowBoxShader;
import com.android.systemui.surfaceeffects.view.PaintDrawCallback;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GlowBoxEffect {
    private ValueAnimator animator;
    private GlowBoxConfig config;
    private final GlowBoxShader glowBoxShader;
    private final Paint paint;
    private final PaintDrawCallback paintDrawCallback;
    private AnimationState state;
    private final AnimationStateChangedCallback stateChangedCallback;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimationState[] $VALUES;
        public static final AnimationState NOT_PLAYING;

        static {
            AnimationState animationState = new AnimationState("FADE_IN", 0);
            AnimationState animationState2 = new AnimationState("MAIN", 1);
            AnimationState animationState3 = new AnimationState("FADE_OUT", 2);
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
    }

    public GlowBoxEffect(GlowBoxConfig glowBoxConfig, PaintDrawCallback paintDrawCallback, AnimationStateChangedCallback animationStateChangedCallback) {
        this.config = glowBoxConfig;
        this.paintDrawCallback = paintDrawCallback;
        this.stateChangedCallback = animationStateChangedCallback;
        GlowBoxShader glowBoxShader = new GlowBoxShader("\n                float sdBox(vec2 p, vec2 size) {\n                    size = size * 0.5;\n                    vec2 d = abs(p) - size;\n                    return length(max(d, 0.)) + min(max(d.x, d.y), 0.) / size.y;\n                }\n            \n            float soften(float d, float blur) {\n                float blurHalf = blur * 0.5;\n                return smoothstep(-blurHalf, blurHalf, d);\n            }\n\n            float subtract(float outer, float inner) {\n                return max(outer, -inner);\n            }\n        \n            uniform half2 in_center;\n            uniform half2 in_size;\n            uniform half in_blur;\n            layout(color) uniform half4 in_color;\n\n            float4 main(float2 fragcoord) {\n                half glow = soften(sdBox(fragcoord - in_center, in_size), in_blur);\n                return in_color * (1. - glow);\n            }\n        ");
        glowBoxShader.setFloatUniform("in_size", this.config.getWidth(), this.config.getHeight());
        glowBoxShader.setFloatUniform("in_center", this.config.getStartCenterX(), this.config.getStartCenterY());
        glowBoxShader.setBlur(this.config.getBlurAmount());
        glowBoxShader.setColor(this.config.getColor());
        this.glowBoxShader = glowBoxShader;
        this.state = AnimationState.NOT_PLAYING;
        Paint paint = new Paint();
        paint.setShader(glowBoxShader);
        this.paint = paint;
    }

    public static /* synthetic */ void getState$annotations() {
    }

    public final AnimationState getState() {
        return this.state;
    }

    public final void setState(AnimationState animationState) {
        this.state = animationState;
    }

    public final void updateConfig(GlowBoxConfig glowBoxConfig) {
        this.config = glowBoxConfig;
        GlowBoxShader glowBoxShader = this.glowBoxShader;
        glowBoxShader.setFloatUniform("in_size", glowBoxConfig.getWidth(), this.config.getHeight());
        glowBoxShader.setFloatUniform("in_center", this.config.getStartCenterX(), this.config.getStartCenterY());
        glowBoxShader.setBlur(this.config.getBlurAmount());
        glowBoxShader.setColor(this.config.getColor());
    }
}
