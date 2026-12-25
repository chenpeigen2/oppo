package com.coui.appcompat.passworddial.gesture;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediumFoldAlignShiftDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediumFoldAlignShiftDirection[] $VALUES;
    public static final MediumFoldAlignShiftDirection NONE;
    public static final MediumFoldAlignShiftDirection TOWARD_LEFT;
    public static final MediumFoldAlignShiftDirection TOWARD_RIGHT;

    static {
        MediumFoldAlignShiftDirection mediumFoldAlignShiftDirection = new MediumFoldAlignShiftDirection("TOWARD_LEFT", 0);
        TOWARD_LEFT = mediumFoldAlignShiftDirection;
        MediumFoldAlignShiftDirection mediumFoldAlignShiftDirection2 = new MediumFoldAlignShiftDirection("TOWARD_RIGHT", 1);
        TOWARD_RIGHT = mediumFoldAlignShiftDirection2;
        MediumFoldAlignShiftDirection mediumFoldAlignShiftDirection3 = new MediumFoldAlignShiftDirection("NONE", 2);
        NONE = mediumFoldAlignShiftDirection3;
        MediumFoldAlignShiftDirection[] mediumFoldAlignShiftDirectionArr = {mediumFoldAlignShiftDirection, mediumFoldAlignShiftDirection2, mediumFoldAlignShiftDirection3};
        $VALUES = mediumFoldAlignShiftDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediumFoldAlignShiftDirectionArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MediumFoldAlignShiftDirection valueOf(String str) {
        return (MediumFoldAlignShiftDirection) Enum.valueOf(MediumFoldAlignShiftDirection.class, str);
    }

    public static MediumFoldAlignShiftDirection[] values() {
        return (MediumFoldAlignShiftDirection[]) $VALUES.clone();
    }
}
