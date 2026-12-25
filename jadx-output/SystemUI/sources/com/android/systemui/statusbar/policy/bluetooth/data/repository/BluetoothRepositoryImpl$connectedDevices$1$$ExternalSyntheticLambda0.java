package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BluetoothRepositoryImpl$connectedDevices$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BluetoothRepositoryImpl f$0;
    public /* synthetic */ BluetoothRepositoryImpl$connectedDevices$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BluetoothEventManager eventManager;
        BluetoothRepositoryImpl bluetoothRepositoryImpl = this.f$0;
        BluetoothRepositoryImpl$connectedDevices$1$callback$1 bluetoothRepositoryImpl$connectedDevices$1$callback$1 = this.f$1;
        LocalBluetoothManager localBluetoothManager = bluetoothRepositoryImpl.localBluetoothManager;
        if (localBluetoothManager != null && (eventManager = localBluetoothManager.getEventManager()) != null) {
            eventManager.unregisterCallback(bluetoothRepositoryImpl$connectedDevices$1$callback$1);
        }
        return Unit.INSTANCE;
    }
}
