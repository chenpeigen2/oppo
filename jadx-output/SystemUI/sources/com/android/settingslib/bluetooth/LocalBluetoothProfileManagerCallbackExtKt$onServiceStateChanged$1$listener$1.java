package com.android.settingslib.bluetooth;

import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1 implements LocalBluetoothProfileManager.ServiceListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceConnected() {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1$onServiceConnected$1(producerScope, null), 3);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceDisconnected() {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1$onServiceDisconnected$1(producerScope, null), 3);
    }
}
