package com.android.systemui.statusbar.policy.ui.dialog.composable;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ModeTileType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ModeTileType[] $VALUES;
    public static final ModeTileType DEFAULT;
    public static final ModeTileType END_TILE;
    public static final ModeTileType MIDDLE_TILE;
    public static final ModeTileType ONLY_TILE;
    public static final ModeTileType START_TILE;

    static {
        ModeTileType modeTileType = new ModeTileType("DEFAULT", 0);
        DEFAULT = modeTileType;
        ModeTileType modeTileType2 = new ModeTileType("START_TILE", 1);
        START_TILE = modeTileType2;
        ModeTileType modeTileType3 = new ModeTileType("MIDDLE_TILE", 2);
        MIDDLE_TILE = modeTileType3;
        ModeTileType modeTileType4 = new ModeTileType("END_TILE", 3);
        END_TILE = modeTileType4;
        ModeTileType modeTileType5 = new ModeTileType("ONLY_TILE", 4);
        ONLY_TILE = modeTileType5;
        ModeTileType[] modeTileTypeArr = {modeTileType, modeTileType2, modeTileType3, modeTileType4, modeTileType5};
        $VALUES = modeTileTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modeTileTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ModeTileType valueOf(String str) {
        return (ModeTileType) Enum.valueOf(ModeTileType.class, str);
    }

    public static ModeTileType[] values() {
        return (ModeTileType[]) $VALUES.clone();
    }
}
