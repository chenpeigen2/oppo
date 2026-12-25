package com.android.systemui.power.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WakefulnessState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WakefulnessState[] $VALUES;
    public static final WakefulnessState ASLEEP;
    public static final WakefulnessState AWAKE;
    public static final WakefulnessState STARTING_TO_SLEEP;
    public static final WakefulnessState STARTING_TO_WAKE;

    static {
        WakefulnessState wakefulnessState = new WakefulnessState("ASLEEP", 0);
        ASLEEP = wakefulnessState;
        WakefulnessState wakefulnessState2 = new WakefulnessState("STARTING_TO_WAKE", 1);
        STARTING_TO_WAKE = wakefulnessState2;
        WakefulnessState wakefulnessState3 = new WakefulnessState("AWAKE", 2);
        AWAKE = wakefulnessState3;
        WakefulnessState wakefulnessState4 = new WakefulnessState("STARTING_TO_SLEEP", 3);
        STARTING_TO_SLEEP = wakefulnessState4;
        WakefulnessState[] wakefulnessStateArr = {wakefulnessState, wakefulnessState2, wakefulnessState3, wakefulnessState4};
        $VALUES = wakefulnessStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(wakefulnessStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static WakefulnessState valueOf(String str) {
        return (WakefulnessState) Enum.valueOf(WakefulnessState.class, str);
    }

    public static WakefulnessState[] values() {
        return (WakefulnessState[]) $VALUES.clone();
    }
}
