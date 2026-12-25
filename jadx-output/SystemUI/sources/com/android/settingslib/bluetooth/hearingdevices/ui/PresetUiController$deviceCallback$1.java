package com.android.settingslib.bluetooth.hearingdevices.ui;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.utils.ThreadUtils;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PresetUiController$deviceCallback$1 implements CachedBluetoothDevice.Callback {
    public /* synthetic */ PresetUiController this$0;

    @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
    public final void onDeviceAttributesChanged() {
        PresetUiController presetUiController = this.this$0;
        Iterator it = presetUiController.cachedDevices.iterator();
        while (it.hasNext()) {
            ((CachedBluetoothDevice) it.next()).unregisterCallback(this);
        }
        presetUiController.loadDevice(presetUiController.cachedDevice);
        Iterator it2 = presetUiController.cachedDevices.iterator();
        while (it2.hasNext()) {
            ((CachedBluetoothDevice) it2.next()).registerCallback(ThreadUtils.getBackgroundExecutor(), this);
        }
    }
}
