package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import android.util.ArraySet;
import com.android.settingslib.bluetooth.hearingdevices.AmbientVolumeController$$ExternalSyntheticLambda4;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda20 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientVolumeUiController f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ AmbientVolumeUiController$$ExternalSyntheticLambda20(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AmbientVolumeUiController ambientVolumeUiController = this.f$0;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f$1;
                int i = this.f$2;
                List ambientControls = ambientVolumeUiController.mVolumeController.getAmbientControls(bluetoothDevice);
                AmbientVolumeController$$ExternalSyntheticLambda4 ambientVolumeController$$ExternalSyntheticLambda4 = new AmbientVolumeController$$ExternalSyntheticLambda4();
                ambientVolumeController$$ExternalSyntheticLambda4.f$0 = i;
                VarHandle.storeStoreFence();
                ambientControls.forEach(ambientVolumeController$$ExternalSyntheticLambda4);
                break;
            case 1:
                AmbientVolumeUiController ambientVolumeUiController2 = this.f$0;
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) this.f$1;
                int i2 = this.f$2;
                if (!((AmbientVolumeLayout) ambientVolumeUiController2.mAmbientLayout).mExpanded) {
                    AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(4);
                    ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = ambientVolumeUiController2;
                    VarHandle.storeStoreFence();
                    ambientVolumeUiController2.postDelayedOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda1, 1200L);
                    break;
                } else {
                    ambientVolumeUiController2.setVolumeIfValid(((Integer) ambientVolumeUiController2.mSideToDeviceMap.inverse().getOrDefault(bluetoothDevice2, -1)).intValue(), i2);
                    break;
                }
            default:
                AmbientVolumeUiController ambientVolumeUiController3 = this.f$0;
                Set set = (Set) this.f$1;
                int i3 = this.f$2;
                ambientVolumeUiController3.getClass();
                AmbientVolumeUiController$$ExternalSyntheticLambda21 ambientVolumeUiController$$ExternalSyntheticLambda21 = new AmbientVolumeUiController$$ExternalSyntheticLambda21();
                ambientVolumeUiController$$ExternalSyntheticLambda21.f$0 = ambientVolumeUiController3;
                ambientVolumeUiController$$ExternalSyntheticLambda21.f$1 = i3;
                VarHandle.storeStoreFence();
                ((ArraySet) set).forEach(ambientVolumeUiController$$ExternalSyntheticLambda21);
                break;
        }
    }
}
