package com.oplus.deviceplugin.sdk.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ConnectState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConnectState[] $VALUES;
    public static final ConnectState COORDINATED;

    static {
        ConnectState connectState = new ConnectState("CONNECTING", 0);
        ConnectState connectState2 = new ConnectState("CONNECTED", 1);
        ConnectState connectState3 = new ConnectState("DISCONNECTED", 2);
        ConnectState connectState4 = new ConnectState("DISCONNECTING", 3);
        ConnectState connectState5 = new ConnectState("UNAUTHORIZED", 4);
        ConnectState connectState6 = new ConnectState("UNDISCOVERED", 5);
        ConnectState connectState7 = new ConnectState("DISCOVERED", 6);
        ConnectState connectState8 = new ConnectState("COORDINATED", 7);
        COORDINATED = connectState8;
        ConnectState[] connectStateArr = {connectState, connectState2, connectState3, connectState4, connectState5, connectState6, connectState7, connectState8, new ConnectState("ON_LINE", 8), new ConnectState("OFF_LINE", 9)};
        $VALUES = connectStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(connectStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ConnectState valueOf(String str) {
        return (ConnectState) Enum.valueOf(ConnectState.class, str);
    }

    public static ConnectState[] values() {
        return (ConnectState[]) $VALUES.clone();
    }
}
