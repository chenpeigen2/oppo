package com.android.settingslib.bluetooth;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class LocalBluetoothLeBroadcastCallbackExtKt {
    public static final Flow getOnBroadcastMetadataChanged(LocalBluetoothLeBroadcast localBluetoothLeBroadcast) {
        return FlowKt.buffer$default(-1, 2, FlowKt.callbackFlow(new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1(localBluetoothLeBroadcast, null)));
    }

    public static final Flow getOnBroadcastStartedOrStopped(LocalBluetoothLeBroadcast localBluetoothLeBroadcast) {
        return FlowKt.buffer$default(-1, 2, FlowKt.callbackFlow(new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1(localBluetoothLeBroadcast, null)));
    }
}
