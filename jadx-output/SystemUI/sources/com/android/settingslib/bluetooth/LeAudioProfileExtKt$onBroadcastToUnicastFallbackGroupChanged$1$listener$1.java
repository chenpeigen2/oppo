package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeAudio;
import android.bluetooth.BluetoothLeAudioCodecStatus;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LeAudioProfileExtKt$onBroadcastToUnicastFallbackGroupChanged$1$listener$1 implements BluetoothLeAudio.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onBroadcastToUnicastFallbackGroupChanged(int i) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(Integer.valueOf(i));
    }

    public final void onCodecConfigChanged(int i, BluetoothLeAudioCodecStatus bluetoothLeAudioCodecStatus) {
    }

    public final void onGroupNodeAdded(BluetoothDevice bluetoothDevice, int i) {
    }

    public final void onGroupNodeRemoved(BluetoothDevice bluetoothDevice, int i) {
    }

    public final void onGroupStatusChanged(int i, int i2) {
    }
}
