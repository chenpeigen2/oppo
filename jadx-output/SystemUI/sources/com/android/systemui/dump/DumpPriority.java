package com.android.systemui.dump;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DumpPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DumpPriority[] $VALUES;
    public static final DumpPriority CRITICAL;
    public static final DumpPriority NORMAL;

    static {
        DumpPriority dumpPriority = new DumpPriority(DumpHandler.PRIORITY_ARG_CRITICAL, 0);
        CRITICAL = dumpPriority;
        DumpPriority dumpPriority2 = new DumpPriority(DumpHandler.PRIORITY_ARG_NORMAL, 1);
        NORMAL = dumpPriority2;
        DumpPriority[] dumpPriorityArr = {dumpPriority, dumpPriority2};
        $VALUES = dumpPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dumpPriorityArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DumpPriority valueOf(String str) {
        return (DumpPriority) Enum.valueOf(DumpPriority.class, str);
    }

    public static DumpPriority[] values() {
        return (DumpPriority[]) $VALUES.clone();
    }
}
