package com.oplus.keyguard.security.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKsState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OplusKsState[] $VALUES;
    public static final OplusKsState STATE_BIOMETRIC;
    public static final OplusKsState STATE_LOCKOUT;
    public static final OplusKsState STATE_NORMAL;
    public static final OplusKsState STATE_OLOCK;

    static {
        OplusKsState oplusKsState = new OplusKsState("STATE_NORMAL", 0);
        STATE_NORMAL = oplusKsState;
        OplusKsState oplusKsState2 = new OplusKsState("STATE_BIOMETRIC", 1);
        STATE_BIOMETRIC = oplusKsState2;
        OplusKsState oplusKsState3 = new OplusKsState("STATE_LOCKOUT", 2);
        STATE_LOCKOUT = oplusKsState3;
        OplusKsState oplusKsState4 = new OplusKsState("STATE_OLOCK", 3);
        STATE_OLOCK = oplusKsState4;
        OplusKsState[] oplusKsStateArr = {oplusKsState, oplusKsState2, oplusKsState3, oplusKsState4};
        $VALUES = oplusKsStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(oplusKsStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OplusKsState valueOf(String str) {
        return (OplusKsState) Enum.valueOf(OplusKsState.class, str);
    }

    public static OplusKsState[] values() {
        return (OplusKsState[]) $VALUES.clone();
    }
}
