package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DeviceItemInteractor$deviceItemUpdateRequest$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DeviceItemInteractor f$0;
    public /* synthetic */ DeviceItemInteractor$deviceItemUpdateRequest$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BluetoothEventManager eventManager;
        DeviceItemInteractor deviceItemInteractor = this.f$0;
        DeviceItemInteractor$deviceItemUpdateRequest$1$listener$1 deviceItemInteractor$deviceItemUpdateRequest$1$listener$1 = this.f$1;
        LocalBluetoothManager localBluetoothManager = deviceItemInteractor.localBluetoothManager;
        if (localBluetoothManager != null && (eventManager = localBluetoothManager.getEventManager()) != null) {
            eventManager.unregisterCallback(deviceItemInteractor$deviceItemUpdateRequest$1$listener$1);
        }
        return Unit.INSTANCE;
    }
}
