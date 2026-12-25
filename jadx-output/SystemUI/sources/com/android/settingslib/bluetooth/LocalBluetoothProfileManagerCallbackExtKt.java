package com.android.settingslib.bluetooth;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LocalBluetoothProfileManagerCallbackExtKt {
    public static final Flow getOnServiceStateChanged(LocalBluetoothProfileManager localBluetoothProfileManager) {
        return FlowKt.buffer$default(-1, 2, FlowKt.callbackFlow(new LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1(localBluetoothProfileManager, null)));
    }
}
