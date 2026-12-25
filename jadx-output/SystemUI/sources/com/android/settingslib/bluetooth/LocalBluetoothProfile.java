package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LocalBluetoothProfile {
    boolean accessProfileEnabled();

    int getConnectionPolicy(BluetoothDevice bluetoothDevice);

    int getConnectionStatus(BluetoothDevice bluetoothDevice);

    default int getDrawableResource(BluetoothClass bluetoothClass) {
        return -1;
    }

    default String getDrawableResourceName(BluetoothClass bluetoothClass) {
        return null;
    }

    int getOrdinal();

    int getProfileId();

    boolean isEnabled(BluetoothDevice bluetoothDevice);

    boolean isProfileReady();
}
