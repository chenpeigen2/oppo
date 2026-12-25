package com.android.systemui.statusbar.policy;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BluetoothControllerImpl$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BluetoothControllerImpl f$0;
    public /* synthetic */ CachedBluetoothDevice f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ BluetoothControllerImpl$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BluetoothControllerImpl bluetoothControllerImpl = this.f$0;
                CachedBluetoothDevice cachedBluetoothDevice = this.f$1;
                int i = this.f$2;
                if (i == 0 || i == 2) {
                    bluetoothControllerImpl.updateBondDevice(cachedBluetoothDevice);
                }
                bluetoothControllerImpl.updateConnected();
                bluetoothControllerImpl.mHandler.sendEmptyMessage(2);
                break;
            case 1:
                BluetoothControllerImpl bluetoothControllerImpl2 = this.f$0;
                CachedBluetoothDevice cachedBluetoothDevice2 = this.f$1;
                int i2 = this.f$2;
                if (i2 == 0 || i2 == 2) {
                    bluetoothControllerImpl2.updateBondDevice(cachedBluetoothDevice2);
                }
                bluetoothControllerImpl2.updateConnected();
                bluetoothControllerImpl2.mHandler.sendEmptyMessage(2);
                break;
            default:
                BluetoothControllerImpl bluetoothControllerImpl3 = this.f$0;
                bluetoothControllerImpl3.onDeviceBondState(this.f$1, this.f$2);
                bluetoothControllerImpl3.updateConnected();
                bluetoothControllerImpl3.mHandler.sendEmptyMessage(1);
                break;
        }
    }
}
