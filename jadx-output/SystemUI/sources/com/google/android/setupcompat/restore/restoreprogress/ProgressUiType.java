package com.google.android.setupcompat.restore.restoreprogress;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ProgressUiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProgressUiType[] $VALUES;
    public static final ProgressUiType ERROR_SOLID;
    public static final ProgressUiType NONE;
    public static final ProgressUiType UNKNOWN;

    static {
        ProgressUiType progressUiType = new ProgressUiType("UNKNOWN", 0);
        UNKNOWN = progressUiType;
        ProgressUiType progressUiType2 = new ProgressUiType("DEFAULT_SOLID", 1);
        ProgressUiType progressUiType3 = new ProgressUiType("DEFAULT_GRADIENT", 2);
        ProgressUiType progressUiType4 = new ProgressUiType("ACTIONABLE_GRADIENT", 3);
        ProgressUiType progressUiType5 = new ProgressUiType("ERROR_SOLID", 4);
        ERROR_SOLID = progressUiType5;
        ProgressUiType progressUiType6 = new ProgressUiType("NONE", 5);
        NONE = progressUiType6;
        ProgressUiType[] progressUiTypeArr = {progressUiType, progressUiType2, progressUiType3, progressUiType4, progressUiType5, progressUiType6};
        $VALUES = progressUiTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(progressUiTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ProgressUiType valueOf(String str) {
        return (ProgressUiType) Enum.valueOf(ProgressUiType.class, str);
    }

    public static ProgressUiType[] values() {
        return (ProgressUiType[]) $VALUES.clone();
    }
}
