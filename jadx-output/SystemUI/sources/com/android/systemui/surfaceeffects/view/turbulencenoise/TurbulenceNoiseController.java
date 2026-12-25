package com.android.systemui.surfaceeffects.view.turbulencenoise;

import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseAnimationConfig;
import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TurbulenceNoiseController {
    public static final Companion Companion = new Companion();
    private Companion.AnimationState state = Companion.AnimationState.NOT_PLAYING;
    private final TurbulenceNoiseView turbulenceNoiseView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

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
    }

    public TurbulenceNoiseController(TurbulenceNoiseView turbulenceNoiseView) {
        this.turbulenceNoiseView = turbulenceNoiseView;
        turbulenceNoiseView.setVisibility(4);
    }

    public static final void access$playFadeOutAnimation(TurbulenceNoiseController turbulenceNoiseController) {
        if (turbulenceNoiseController.state != Companion.AnimationState.MAIN) {
            return;
        }
        turbulenceNoiseController.setState(Companion.AnimationState.FADE_OUT);
        TurbulenceNoiseView turbulenceNoiseView = turbulenceNoiseController.turbulenceNoiseView;
        TurbulenceNoiseController$playMainAnimation$1 turbulenceNoiseController$playMainAnimation$1 = new TurbulenceNoiseController$playMainAnimation$1(2);
        turbulenceNoiseController$playMainAnimation$1.$tmp0 = turbulenceNoiseController;
        VarHandle.storeStoreFence();
        turbulenceNoiseView.playFadeOut(turbulenceNoiseController$playMainAnimation$1);
    }

    public static final void access$playMainAnimation(TurbulenceNoiseController turbulenceNoiseController) {
        if (turbulenceNoiseController.state != Companion.AnimationState.FADE_IN) {
            return;
        }
        turbulenceNoiseController.setState(Companion.AnimationState.MAIN);
        TurbulenceNoiseView turbulenceNoiseView = turbulenceNoiseController.turbulenceNoiseView;
        TurbulenceNoiseController$playMainAnimation$1 turbulenceNoiseController$playMainAnimation$1 = new TurbulenceNoiseController$playMainAnimation$1(0);
        turbulenceNoiseController$playMainAnimation$1.$tmp0 = turbulenceNoiseController;
        VarHandle.storeStoreFence();
        turbulenceNoiseView.play(turbulenceNoiseController$playMainAnimation$1);
    }

    public static /* synthetic */ void getState$annotations() {
    }

    public final Companion.AnimationState getState() {
        return this.state;
    }

    public final void play(TurbulenceNoiseShader.Companion.Type type, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig) {
        Companion.AnimationState animationState = this.state;
        Companion.AnimationState animationState2 = Companion.AnimationState.NOT_PLAYING;
        if (animationState != animationState2) {
            return;
        }
        this.turbulenceNoiseView.initShader(type, turbulenceNoiseAnimationConfig);
        if (this.state != animationState2) {
            return;
        }
        setState(Companion.AnimationState.FADE_IN);
        TurbulenceNoiseView turbulenceNoiseView = this.turbulenceNoiseView;
        TurbulenceNoiseController$playMainAnimation$1 turbulenceNoiseController$playMainAnimation$1 = new TurbulenceNoiseController$playMainAnimation$1(1);
        turbulenceNoiseController$playMainAnimation$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        turbulenceNoiseView.playFadeIn(turbulenceNoiseController$playMainAnimation$1);
    }

    public final void setState(Companion.AnimationState animationState) {
        this.state = animationState;
        Companion.AnimationState animationState2 = Companion.AnimationState.NOT_PLAYING;
        TurbulenceNoiseView turbulenceNoiseView = this.turbulenceNoiseView;
        if (animationState != animationState2) {
            turbulenceNoiseView.setVisibility(0);
        } else {
            turbulenceNoiseView.setVisibility(4);
            this.turbulenceNoiseView.clearConfig$frameworks__libs__systemui__surfaceeffects__view__android_common__SurfaceEffectsViewLib();
        }
    }

    public final void updateNoiseColor(int i) {
        if (this.state == Companion.AnimationState.NOT_PLAYING) {
            return;
        }
        this.turbulenceNoiseView.updateColor$frameworks__libs__systemui__surfaceeffects__view__android_common__SurfaceEffectsViewLib(i);
    }
}
