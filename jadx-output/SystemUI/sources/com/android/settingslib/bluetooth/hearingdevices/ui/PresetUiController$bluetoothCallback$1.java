package com.android.settingslib.bluetooth.hearingdevices.ui;

import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PresetUiController$bluetoothCallback$1 implements BluetoothCallback {
    public /* synthetic */ PresetUiController this$0;

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        PresetUiController presetUiController = this.this$0;
        if (i2 == 28 && i == 2 && presetUiController.cachedDevices.contains(cachedBluetoothDevice)) {
            Executor mainExecutor = presetUiController.context.getMainExecutor();
            PresetUiController$$ExternalSyntheticLambda2 presetUiController$$ExternalSyntheticLambda2 = new PresetUiController$$ExternalSyntheticLambda2(5);
            presetUiController$$ExternalSyntheticLambda2.f$0 = presetUiController;
            VarHandle.storeStoreFence();
            mainExecutor.execute(presetUiController$$ExternalSyntheticLambda2);
        }
    }
}
