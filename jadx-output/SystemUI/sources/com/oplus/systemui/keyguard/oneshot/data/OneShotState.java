package com.oplus.systemui.keyguard.oneshot.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OneShotState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OneShotState[] $VALUES;
    public static final OneShotState IDLE;
    public static final OneShotState LOCK_ANIM_KEYGUARD;
    public static final OneShotState LOCK_ANIM_LAUNCHER;
    public static final OneShotState LOCK_PENDING_READY;
    public static final OneShotState LOCK_PENDING_RELEASE;
    public static final OneShotState UNLOCK_ANIM_KEYGUARD;
    public static final OneShotState UNLOCK_ANIM_LAUNCHER;
    public static final OneShotState UNLOCK_PENDING_READY;
    public static final OneShotState UNLOCK_PENDING_RELEASE;

    static {
        OneShotState oneShotState = new OneShotState("IDLE", 0);
        IDLE = oneShotState;
        OneShotState oneShotState2 = new OneShotState("UNLOCK_PENDING_READY", 1);
        UNLOCK_PENDING_READY = oneShotState2;
        OneShotState oneShotState3 = new OneShotState("UNLOCK_ANIM_KEYGUARD", 2);
        UNLOCK_ANIM_KEYGUARD = oneShotState3;
        OneShotState oneShotState4 = new OneShotState("UNLOCK_ANIM_LAUNCHER", 3);
        UNLOCK_ANIM_LAUNCHER = oneShotState4;
        OneShotState oneShotState5 = new OneShotState("UNLOCK_PENDING_RELEASE", 4);
        UNLOCK_PENDING_RELEASE = oneShotState5;
        OneShotState oneShotState6 = new OneShotState("LOCK_PENDING_READY", 5);
        LOCK_PENDING_READY = oneShotState6;
        OneShotState oneShotState7 = new OneShotState("LOCK_ANIM_KEYGUARD", 6);
        LOCK_ANIM_KEYGUARD = oneShotState7;
        OneShotState oneShotState8 = new OneShotState("LOCK_ANIM_LAUNCHER", 7);
        LOCK_ANIM_LAUNCHER = oneShotState8;
        OneShotState oneShotState9 = new OneShotState("LOCK_PENDING_RELEASE", 8);
        LOCK_PENDING_RELEASE = oneShotState9;
        OneShotState[] oneShotStateArr = {oneShotState, oneShotState2, oneShotState3, oneShotState4, oneShotState5, oneShotState6, oneShotState7, oneShotState8, oneShotState9};
        $VALUES = oneShotStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(oneShotStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OneShotState valueOf(String str) {
        return (OneShotState) Enum.valueOf(OneShotState.class, str);
    }

    public static OneShotState[] values() {
        return (OneShotState[]) $VALUES.clone();
    }

    public final boolean isAnimScene() {
        return this == UNLOCK_ANIM_KEYGUARD || this == LOCK_ANIM_KEYGUARD || this == UNLOCK_ANIM_LAUNCHER || this == LOCK_ANIM_LAUNCHER;
    }
}
