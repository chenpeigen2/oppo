package com.android.systemui.shade;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelType[] $VALUES;
    public static final PanelType NOTIFICATION_PANEL;
    public static final PanelType QS_PANEL;
    public static final PanelType SHADE_PANEL;

    static {
        PanelType panelType = new PanelType("NOTIFICATION_PANEL", 0);
        NOTIFICATION_PANEL = panelType;
        PanelType panelType2 = new PanelType("QS_PANEL", 1);
        QS_PANEL = panelType2;
        PanelType panelType3 = new PanelType("SHADE_PANEL", 2);
        SHADE_PANEL = panelType3;
        PanelType[] panelTypeArr = {panelType, panelType2, panelType3};
        $VALUES = panelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PanelType valueOf(String str) {
        return (PanelType) Enum.valueOf(PanelType.class, str);
    }

    public static PanelType[] values() {
        return (PanelType[]) $VALUES.clone();
    }
}
