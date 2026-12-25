package com.android.systemui.statusbar.policy.bluetooth.domain.interactor;

import com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BluetoothConnectionStatusInteractor {
    private final Flow isBluetoothConnected;
    private final Flow maxConnectionState;

    public BluetoothConnectionStatusInteractor(BluetoothRepository bluetoothRepository) {
        StateFlow connectedDevices = bluetoothRepository.getConnectedDevices();
        BluetoothConnectionStatusInteractor$special$$inlined$map$1 bluetoothConnectionStatusInteractor$special$$inlined$map$1 = new BluetoothConnectionStatusInteractor$special$$inlined$map$1();
        bluetoothConnectionStatusInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = connectedDevices;
        bluetoothConnectionStatusInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.maxConnectionState = bluetoothConnectionStatusInteractor$special$$inlined$map$1;
        BluetoothConnectionStatusInteractor$special$$inlined$map$2 bluetoothConnectionStatusInteractor$special$$inlined$map$2 = new BluetoothConnectionStatusInteractor$special$$inlined$map$2();
        bluetoothConnectionStatusInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = bluetoothConnectionStatusInteractor$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.isBluetoothConnected = bluetoothConnectionStatusInteractor$special$$inlined$map$2;
    }

    public final Flow isBluetoothConnected() {
        return this.isBluetoothConnected;
    }
}
