package com.android.systemui.statusbar.policy;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothProfile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BluetoothControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BluetoothControllerImpl f$0;

    public /* synthetic */ BluetoothControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BluetoothControllerImpl bluetoothControllerImpl = this.f$0;
        switch (i) {
            case 0:
                bluetoothControllerImpl.updateActive();
                bluetoothControllerImpl.mHandler.sendEmptyMessage(2);
                break;
            case 1:
                boolean z = false;
                boolean z2 = false;
                for (CachedBluetoothDevice cachedBluetoothDevice : bluetoothControllerImpl.getDevices()) {
                    for (LocalBluetoothProfile localBluetoothProfile : cachedBluetoothDevice.getProfiles()) {
                        int profileId = localBluetoothProfile.getProfileId();
                        boolean zIsConnectedProfile = cachedBluetoothDevice.isConnectedProfile(localBluetoothProfile);
                        if (profileId == 1 || profileId == 2 || profileId == 21 || profileId == 22) {
                            z |= zIsConnectedProfile;
                        } else {
                            z2 |= zIsConnectedProfile;
                        }
                    }
                }
                boolean z3 = z && !z2;
                if (z3 != bluetoothControllerImpl.mAudioProfileOnly) {
                    bluetoothControllerImpl.mAudioProfileOnly = z3;
                    bluetoothControllerImpl.mHandler.sendEmptyMessage(2);
                    break;
                }
                break;
            case 2:
                bluetoothControllerImpl.updateConnected();
                bluetoothControllerImpl.mHandler.sendEmptyMessage(1);
                break;
            case 3:
                bluetoothControllerImpl.updateConnected();
                bluetoothControllerImpl.mHandler.sendEmptyMessage(2);
                break;
            case 4:
                bluetoothControllerImpl.updateConnected();
                bluetoothControllerImpl.mHandler.sendEmptyMessage(1);
                break;
            case 5:
                bluetoothControllerImpl.updateConnected();
                bluetoothControllerImpl.mHandler.sendEmptyMessage(1);
                break;
            default:
                bluetoothControllerImpl.updateConnected();
                bluetoothControllerImpl.mHandler.sendEmptyMessage(2);
                break;
        }
    }
}
