package com.oplus.systemui.volume.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PanelEntranceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelEntranceType[] $VALUES;
    public static final PanelEntranceType ADD;
    public static final PanelEntranceType MOVE;

    static {
        PanelEntranceType panelEntranceType = new PanelEntranceType("ADD", 0);
        ADD = panelEntranceType;
        PanelEntranceType panelEntranceType2 = new PanelEntranceType("MOVE", 1);
        MOVE = panelEntranceType2;
        PanelEntranceType[] panelEntranceTypeArr = {panelEntranceType, panelEntranceType2};
        $VALUES = panelEntranceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelEntranceTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PanelEntranceType valueOf(String str) {
        return (PanelEntranceType) Enum.valueOf(PanelEntranceType.class, str);
    }

    public static PanelEntranceType[] values() {
        return (PanelEntranceType[]) $VALUES.clone();
    }
}
