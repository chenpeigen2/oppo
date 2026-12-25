package com.android.systemui.keyguard.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatusBarState[] $VALUES;
    public static final StatusBarState KEYGUARD;
    public static final StatusBarState SHADE;
    public static final StatusBarState SHADE_LOCKED;

    static {
        StatusBarState statusBarState = new StatusBarState("SHADE", 0);
        SHADE = statusBarState;
        StatusBarState statusBarState2 = new StatusBarState("KEYGUARD", 1);
        KEYGUARD = statusBarState2;
        StatusBarState statusBarState3 = new StatusBarState("SHADE_LOCKED", 2);
        SHADE_LOCKED = statusBarState3;
        StatusBarState[] statusBarStateArr = {statusBarState, statusBarState2, statusBarState3};
        $VALUES = statusBarStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusBarStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static StatusBarState valueOf(String str) {
        return (StatusBarState) Enum.valueOf(StatusBarState.class, str);
    }

    public static StatusBarState[] values() {
        return (StatusBarState[]) $VALUES.clone();
    }
}
