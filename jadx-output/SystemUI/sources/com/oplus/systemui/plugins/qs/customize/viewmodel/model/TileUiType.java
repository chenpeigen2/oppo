package com.oplus.systemui.plugins.qs.customize.viewmodel.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TileUiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TileUiType[] $VALUES;
    public static final TileUiType DEFAULT;
    public static final TileUiType THREE_STAGE;

    static {
        TileUiType tileUiType = new TileUiType("DEFAULT", 0);
        DEFAULT = tileUiType;
        TileUiType tileUiType2 = new TileUiType("THREE_STAGE", 1);
        THREE_STAGE = tileUiType2;
        TileUiType[] tileUiTypeArr = {tileUiType, tileUiType2};
        $VALUES = tileUiTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tileUiTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TileUiType valueOf(String str) {
        return (TileUiType) Enum.valueOf(TileUiType.class, str);
    }

    public static TileUiType[] values() {
        return (TileUiType[]) $VALUES.clone();
    }
}
