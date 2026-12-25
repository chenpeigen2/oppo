package com.oplus.systemui.media.output.data;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OutputBluetoothScanner$collectBluetoothDeviceIcon$2$1 implements FlowCollector {
    public /* synthetic */ OutputBluetoothScanner $this_runCatching;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        OutputBluetoothScanner outputBluetoothScanner = this.$this_runCatching;
        Iterator it = outputBluetoothScanner.tempDevices.entrySet().iterator();
        while (it.hasNext()) {
            BluetoothWrapper bluetoothWrapper = (BluetoothWrapper) ((Map.Entry) it.next()).getValue();
            if (bluetoothWrapper.getIcon() != null) {
                arrayList.add(bluetoothWrapper);
            }
        }
        outputBluetoothScanner._devices.setValue(arrayList);
        return Unit.INSTANCE;
    }
}
