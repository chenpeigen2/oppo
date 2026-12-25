package com.android.systemui.statusbar.policy;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BluetoothControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ BluetoothControllerImpl f$0;
    public /* synthetic */ CachedBluetoothDevice f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BluetoothControllerImpl bluetoothControllerImpl = this.f$0;
        CachedBluetoothDevice cachedBluetoothDevice = this.f$1;
        ((CopyOnWriteArrayList) cachedBluetoothDevice.mCallbacks).add(bluetoothControllerImpl);
        cachedBluetoothDevice.registerMainDeviceBatteryMetadataListener();
        bluetoothControllerImpl.updateConnected();
        bluetoothControllerImpl.mHandler.sendEmptyMessage(1);
    }
}
