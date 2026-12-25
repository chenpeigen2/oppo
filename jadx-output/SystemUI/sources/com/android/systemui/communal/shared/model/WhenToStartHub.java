package com.android.systemui.communal.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WhenToStartHub {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WhenToStartHub[] $VALUES;
    public static final WhenToStartHub NEVER;
    public static final WhenToStartHub WHILE_CHARGING;
    public static final WhenToStartHub WHILE_CHARGING_AND_POSTURED;
    public static final WhenToStartHub WHILE_DOCKED;

    static {
        WhenToStartHub whenToStartHub = new WhenToStartHub("NEVER", 0);
        NEVER = whenToStartHub;
        WhenToStartHub whenToStartHub2 = new WhenToStartHub("WHILE_CHARGING", 1);
        WHILE_CHARGING = whenToStartHub2;
        WhenToStartHub whenToStartHub3 = new WhenToStartHub("WHILE_CHARGING_AND_POSTURED", 2);
        WHILE_CHARGING_AND_POSTURED = whenToStartHub3;
        WhenToStartHub whenToStartHub4 = new WhenToStartHub("WHILE_DOCKED", 3);
        WHILE_DOCKED = whenToStartHub4;
        WhenToStartHub[] whenToStartHubArr = {whenToStartHub, whenToStartHub2, whenToStartHub3, whenToStartHub4};
        $VALUES = whenToStartHubArr;
        $ENTRIES = EnumEntriesKt.enumEntries(whenToStartHubArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static WhenToStartHub valueOf(String str) {
        return (WhenToStartHub) Enum.valueOf(WhenToStartHub.class, str);
    }

    public static WhenToStartHub[] values() {
        return (WhenToStartHub[]) $VALUES.clone();
    }
}
