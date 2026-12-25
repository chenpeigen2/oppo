package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BluetoothStateInteractor$bluetoothStateUpdate$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BluetoothStateInteractor f$0;
    public /* synthetic */ BluetoothStateInteractor$bluetoothStateUpdate$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BluetoothEventManager eventManager;
        BluetoothStateInteractor bluetoothStateInteractor = this.f$0;
        BluetoothStateInteractor$bluetoothStateUpdate$1$listener$1 bluetoothStateInteractor$bluetoothStateUpdate$1$listener$1 = this.f$1;
        LocalBluetoothManager localBluetoothManager = bluetoothStateInteractor.localBluetoothManager;
        if (localBluetoothManager != null && (eventManager = localBluetoothManager.getEventManager()) != null) {
            eventManager.unregisterCallback(bluetoothStateInteractor$bluetoothStateUpdate$1$listener$1);
        }
        return Unit.INSTANCE;
    }
}
