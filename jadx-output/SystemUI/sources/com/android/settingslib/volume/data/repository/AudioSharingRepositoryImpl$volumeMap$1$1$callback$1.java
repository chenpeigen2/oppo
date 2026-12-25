package com.android.settingslib.volume.data.repository;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothVolumeControl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AudioSharingRepositoryImpl$volumeMap$1$1$callback$1 implements BluetoothVolumeControl.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onDeviceVolumeChanged(BluetoothDevice bluetoothDevice, int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new AudioSharingRepositoryImpl$volumeMap$1$1$callback$1$onDeviceVolumeChanged$1(producerScope, bluetoothDevice, i, null), 3);
    }
}
