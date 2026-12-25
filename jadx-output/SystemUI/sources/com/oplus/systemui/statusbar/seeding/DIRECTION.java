package com.oplus.systemui.statusbar.seeding;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DIRECTION {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DIRECTION[] $VALUES;
    public static final DIRECTION LEFT;
    public static final DIRECTION RIGHT;
    private final int value;

    static {
        DIRECTION direction = new DIRECTION("LEFT", 0, 1);
        LEFT = direction;
        DIRECTION direction2 = new DIRECTION("RIGHT", 1, -1);
        RIGHT = direction2;
        DIRECTION[] directionArr = {direction, direction2};
        $VALUES = directionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
    }

    public DIRECTION(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DIRECTION valueOf(String str) {
        return (DIRECTION) Enum.valueOf(DIRECTION.class, str);
    }

    public static DIRECTION[] values() {
        return (DIRECTION[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
