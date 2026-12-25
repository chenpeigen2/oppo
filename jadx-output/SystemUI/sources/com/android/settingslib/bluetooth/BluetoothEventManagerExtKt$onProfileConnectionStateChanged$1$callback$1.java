package com.android.settingslib.bluetooth;

import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BluetoothEventManagerExtKt$onProfileConnectionStateChanged$1$callback$1 implements BluetoothCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new BluetoothEventManagerExtKt$onProfileConnectionStateChanged$1$callback$1$onProfileConnectionStateChanged$1(producerScope, cachedBluetoothDevice, i, i2, null), 3);
    }
}
