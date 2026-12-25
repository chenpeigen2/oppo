package com.android.systemui.dreams.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WhenToDream {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WhenToDream[] $VALUES;
    public static final WhenToDream NEVER;
    public static final WhenToDream WHILE_CHARGING;
    public static final WhenToDream WHILE_DOCKED;
    public static final WhenToDream WHILE_POSTURED;

    static {
        WhenToDream whenToDream = new WhenToDream("NEVER", 0);
        NEVER = whenToDream;
        WhenToDream whenToDream2 = new WhenToDream("WHILE_CHARGING", 1);
        WHILE_CHARGING = whenToDream2;
        WhenToDream whenToDream3 = new WhenToDream("WHILE_DOCKED", 2);
        WHILE_DOCKED = whenToDream3;
        WhenToDream whenToDream4 = new WhenToDream("WHILE_POSTURED", 3);
        WHILE_POSTURED = whenToDream4;
        WhenToDream[] whenToDreamArr = {whenToDream, whenToDream2, whenToDream3, whenToDream4};
        $VALUES = whenToDreamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(whenToDreamArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static WhenToDream valueOf(String str) {
        return (WhenToDream) Enum.valueOf(WhenToDream.class, str);
    }

    public static WhenToDream[] values() {
        return (WhenToDream[]) $VALUES.clone();
    }
}
