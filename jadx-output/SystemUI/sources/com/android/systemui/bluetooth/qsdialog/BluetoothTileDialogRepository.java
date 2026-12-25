package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothTileDialogRepository {
    private final BluetoothAdapter bluetoothAdapter;
    private final LocalBluetoothManager localBluetoothManager;

    public BluetoothTileDialogRepository(LocalBluetoothManager localBluetoothManager, BluetoothAdapter bluetoothAdapter) {
        this.localBluetoothManager = localBluetoothManager;
        this.bluetoothAdapter = bluetoothAdapter;
    }

    public final Collection<CachedBluetoothDevice> getCachedDevices$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        BluetoothAdapter bluetoothAdapter;
        if (this.localBluetoothManager == null || (bluetoothAdapter = this.bluetoothAdapter) == null || !bluetoothAdapter.isEnabled()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Collection<CachedBluetoothDevice> cachedDevicesCopy = this.localBluetoothManager.getCachedDeviceManager().getCachedDevicesCopy();
        cachedDevicesCopy.getClass();
        return cachedDevicesCopy;
    }
}
