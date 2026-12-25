package com.android.launcher3.icons;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ComputationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComputationType[] $VALUES;
    public static final ComputationType AVERAGE;
    public static final ComputationType SPREAD;

    static {
        ComputationType computationType = new ComputationType("MEDIAN", 0);
        ComputationType computationType2 = new ComputationType("AVERAGE", 1);
        AVERAGE = computationType2;
        ComputationType computationType3 = new ComputationType("SPREAD", 2);
        SPREAD = computationType3;
        ComputationType[] computationTypeArr = {computationType, computationType2, computationType3};
        $VALUES = computationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(computationTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ComputationType valueOf(String str) {
        return (ComputationType) Enum.valueOf(ComputationType.class, str);
    }

    public static ComputationType[] values() {
        return (ComputationType[]) $VALUES.clone();
    }
}
