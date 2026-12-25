package com.android.systemui.keyguard.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockAfterDelayTimerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LockAfterDelayTimerState[] $VALUES;
    public static final LockAfterDelayTimerState ELAPSED;
    public static final LockAfterDelayTimerState INACTIVE;
    public static final LockAfterDelayTimerState RUNNING;

    static {
        LockAfterDelayTimerState lockAfterDelayTimerState = new LockAfterDelayTimerState("INACTIVE", 0);
        INACTIVE = lockAfterDelayTimerState;
        LockAfterDelayTimerState lockAfterDelayTimerState2 = new LockAfterDelayTimerState("RUNNING", 1);
        RUNNING = lockAfterDelayTimerState2;
        LockAfterDelayTimerState lockAfterDelayTimerState3 = new LockAfterDelayTimerState("ELAPSED", 2);
        ELAPSED = lockAfterDelayTimerState3;
        LockAfterDelayTimerState[] lockAfterDelayTimerStateArr = {lockAfterDelayTimerState, lockAfterDelayTimerState2, lockAfterDelayTimerState3};
        $VALUES = lockAfterDelayTimerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lockAfterDelayTimerStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LockAfterDelayTimerState valueOf(String str) {
        return (LockAfterDelayTimerState) Enum.valueOf(LockAfterDelayTimerState.class, str);
    }

    public static LockAfterDelayTimerState[] values() {
        return (LockAfterDelayTimerState[]) $VALUES.clone();
    }
}
