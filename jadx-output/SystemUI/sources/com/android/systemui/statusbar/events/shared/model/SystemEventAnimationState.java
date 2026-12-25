package com.android.systemui.statusbar.events.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemEventAnimationState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SystemEventAnimationState[] $VALUES;
    public static final SystemEventAnimationState AnimatingIn;
    public static final SystemEventAnimationState AnimatingOut;
    public static final SystemEventAnimationState AnimationQueued;
    public static final SystemEventAnimationState Idle;
    public static final SystemEventAnimationState RunningChipAnim;
    public static final SystemEventAnimationState ShowingPersistentDot;

    static {
        SystemEventAnimationState systemEventAnimationState = new SystemEventAnimationState("Idle", 0);
        Idle = systemEventAnimationState;
        SystemEventAnimationState systemEventAnimationState2 = new SystemEventAnimationState("AnimationQueued", 1);
        AnimationQueued = systemEventAnimationState2;
        SystemEventAnimationState systemEventAnimationState3 = new SystemEventAnimationState("AnimatingIn", 2);
        AnimatingIn = systemEventAnimationState3;
        SystemEventAnimationState systemEventAnimationState4 = new SystemEventAnimationState("RunningChipAnim", 3);
        RunningChipAnim = systemEventAnimationState4;
        SystemEventAnimationState systemEventAnimationState5 = new SystemEventAnimationState("AnimatingOut", 4);
        AnimatingOut = systemEventAnimationState5;
        SystemEventAnimationState systemEventAnimationState6 = new SystemEventAnimationState("ShowingPersistentDot", 5);
        ShowingPersistentDot = systemEventAnimationState6;
        SystemEventAnimationState[] systemEventAnimationStateArr = {systemEventAnimationState, systemEventAnimationState2, systemEventAnimationState3, systemEventAnimationState4, systemEventAnimationState5, systemEventAnimationState6};
        $VALUES = systemEventAnimationStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(systemEventAnimationStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SystemEventAnimationState valueOf(String str) {
        return (SystemEventAnimationState) Enum.valueOf(SystemEventAnimationState.class, str);
    }

    public static SystemEventAnimationState[] values() {
        return (SystemEventAnimationState[]) $VALUES.clone();
    }
}
