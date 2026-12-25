package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import android.bluetooth.BluetoothDevice;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import java.util.Collection;
import java.util.Set;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BluetoothRepository {
    void fetchConnectionStatusInBackground(Collection<? extends CachedBluetoothDevice> collection, Set<BluetoothDevice> set, ConnectionStatusFetchedCallback connectionStatusFetchedCallback);

    StateFlow getConnectedDevices();
}
