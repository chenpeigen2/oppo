package com.oplus.posteffect.drawable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PositionState {
    public static final /* synthetic */ PositionState[] $VALUES;
    public static final PositionState IN_SCREEN;
    public static final PositionState LOST;
    public static final PositionState OUT_SCREEN;

    static {
        PositionState positionState = new PositionState("LOST", 0);
        LOST = positionState;
        PositionState positionState2 = new PositionState("IN_SCREEN", 1);
        IN_SCREEN = positionState2;
        PositionState positionState3 = new PositionState("OUT_SCREEN", 2);
        OUT_SCREEN = positionState3;
        $VALUES = new PositionState[]{positionState, positionState2, positionState3};
    }

    public static PositionState valueOf(String str) {
        return (PositionState) Enum.valueOf(PositionState.class, str);
    }

    public static PositionState[] values() {
        return (PositionState[]) $VALUES.clone();
    }
}
