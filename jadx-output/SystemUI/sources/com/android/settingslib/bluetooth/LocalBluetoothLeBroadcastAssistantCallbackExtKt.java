package com.android.settingslib.bluetooth;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class LocalBluetoothLeBroadcastAssistantCallbackExtKt {
    public static final Flow getOnSourceConnectedOrRemoved(LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant) {
        return FlowKt.callbackFlow(new LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1(localBluetoothLeBroadcastAssistant, null));
    }
}
