package com.coui.animatekit.progressive.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimationPhase {
    public static final /* synthetic */ AnimationPhase[] $VALUES;
    public static final AnimationPhase DRAG;
    public static final AnimationPhase IDLE;
    public static final AnimationPhase RELEASE;
    public static final AnimationPhase RUBBERBAND_DRAG;
    public static final AnimationPhase RUBBERBAND_RELEASE;

    static {
        AnimationPhase animationPhase = new AnimationPhase("IDLE", 0);
        IDLE = animationPhase;
        AnimationPhase animationPhase2 = new AnimationPhase("DRAG", 1);
        DRAG = animationPhase2;
        AnimationPhase animationPhase3 = new AnimationPhase("RELEASE", 2);
        RELEASE = animationPhase3;
        AnimationPhase animationPhase4 = new AnimationPhase("RUBBERBAND_DRAG", 3);
        RUBBERBAND_DRAG = animationPhase4;
        AnimationPhase animationPhase5 = new AnimationPhase("RUBBERBAND_RELEASE", 4);
        RUBBERBAND_RELEASE = animationPhase5;
        $VALUES = new AnimationPhase[]{animationPhase, animationPhase2, animationPhase3, animationPhase4, animationPhase5};
    }

    public static AnimationPhase valueOf(String str) {
        return (AnimationPhase) Enum.valueOf(AnimationPhase.class, str);
    }

    public static AnimationPhase[] values() {
        return (AnimationPhase[]) $VALUES.clone();
    }

    public final boolean isRelease() {
        return this == RELEASE || this == RUBBERBAND_RELEASE;
    }

    public final boolean isRubberband() {
        return this == RUBBERBAND_DRAG || this == RUBBERBAND_RELEASE;
    }
}
