package com.android.systemui.bluetooth.qsdialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothStateStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BluetoothStateStage[] $VALUES;
    public static final BluetoothStateStage BLUETOOTH_STATE_CHANGE_RECEIVED;
    public static final BluetoothStateStage BLUETOOTH_STATE_VALUE_SET;
    public static final BluetoothStateStage USER_TOGGLED;

    static {
        BluetoothStateStage bluetoothStateStage = new BluetoothStateStage("USER_TOGGLED", 0);
        USER_TOGGLED = bluetoothStateStage;
        BluetoothStateStage bluetoothStateStage2 = new BluetoothStateStage("BLUETOOTH_STATE_VALUE_SET", 1);
        BLUETOOTH_STATE_VALUE_SET = bluetoothStateStage2;
        BluetoothStateStage bluetoothStateStage3 = new BluetoothStateStage("BLUETOOTH_STATE_CHANGE_RECEIVED", 2);
        BLUETOOTH_STATE_CHANGE_RECEIVED = bluetoothStateStage3;
        BluetoothStateStage[] bluetoothStateStageArr = {bluetoothStateStage, bluetoothStateStage2, bluetoothStateStage3};
        $VALUES = bluetoothStateStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bluetoothStateStageArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BluetoothStateStage valueOf(String str) {
        return (BluetoothStateStage) Enum.valueOf(BluetoothStateStage.class, str);
    }

    public static BluetoothStateStage[] values() {
        return (BluetoothStateStage[]) $VALUES.clone();
    }
}
