package com.oplus.deviceplugin.sdk.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PanelState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelState[] $VALUES;
    public static final PanelState ADD_DEVICE;
    public static final PanelState DEVICE_HOME;
    public static final PanelState DEVICE_LIST;
    public static final PanelState INIT;
    public static final PanelState PRIVACY;

    static {
        PanelState panelState = new PanelState("INIT", 0);
        INIT = panelState;
        PanelState panelState2 = new PanelState("PRIVACY", 1);
        PRIVACY = panelState2;
        PanelState panelState3 = new PanelState("ADD_DEVICE", 2);
        ADD_DEVICE = panelState3;
        PanelState panelState4 = new PanelState("DEVICE_HOME", 3);
        DEVICE_HOME = panelState4;
        PanelState panelState5 = new PanelState("DEVICE_LIST", 4);
        DEVICE_LIST = panelState5;
        PanelState[] panelStateArr = {panelState, panelState2, panelState3, panelState4, panelState5};
        $VALUES = panelStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PanelState valueOf(String str) {
        return (PanelState) Enum.valueOf(PanelState.class, str);
    }

    public static PanelState[] values() {
        return (PanelState[]) $VALUES.clone();
    }
}
