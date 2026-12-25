package com.android.systemui.statusbar.pipeline.shared.ui.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WifiToggleState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WifiToggleState[] $VALUES;
    public static final WifiToggleState Normal;
    public static final WifiToggleState Pausing;
    public static final WifiToggleState Scanning;

    static {
        WifiToggleState wifiToggleState = new WifiToggleState("Normal", 0);
        Normal = wifiToggleState;
        WifiToggleState wifiToggleState2 = new WifiToggleState("Pausing", 1);
        Pausing = wifiToggleState2;
        WifiToggleState wifiToggleState3 = new WifiToggleState("Scanning", 2);
        Scanning = wifiToggleState3;
        WifiToggleState[] wifiToggleStateArr = {wifiToggleState, wifiToggleState2, wifiToggleState3};
        $VALUES = wifiToggleStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(wifiToggleStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static WifiToggleState valueOf(String str) {
        return (WifiToggleState) Enum.valueOf(WifiToggleState.class, str);
    }

    public static WifiToggleState[] values() {
        return (WifiToggleState[]) $VALUES.clone();
    }
}
