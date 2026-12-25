package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class RowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RowType[] $VALUES;
    public static final RowType CHECKBOX;
    public static final RowType CLICK;
    public static final RowType RADIO;
    public static final RowType TOGGLE;

    static {
        RowType rowType = new RowType("CHECKBOX", 0);
        CHECKBOX = rowType;
        RowType rowType2 = new RowType("RADIO", 1);
        RADIO = rowType2;
        RowType rowType3 = new RowType("TOGGLE", 2);
        TOGGLE = rowType3;
        RowType rowType4 = new RowType("CLICK", 3);
        CLICK = rowType4;
        RowType[] rowTypeArr = {rowType, rowType2, rowType3, rowType4};
        $VALUES = rowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rowTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RowType valueOf(String str) {
        return (RowType) Enum.valueOf(RowType.class, str);
    }

    public static RowType[] values() {
        return (RowType[]) $VALUES.clone();
    }
}
