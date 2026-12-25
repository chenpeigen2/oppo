package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeBroadcastAssistant;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import android.bluetooth.BluetoothLeBroadcastReceiveState;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1 implements BluetoothLeBroadcastAssistant.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onReceiveStateChanged(BluetoothDevice bluetoothDevice, int i, BluetoothLeBroadcastReceiveState bluetoothLeBroadcastReceiveState) {
    }

    public final void onSearchStartFailed(int i) {
    }

    public final void onSearchStarted(int i) {
    }

    public final void onSearchStopFailed(int i) {
    }

    public final void onSearchStopped(int i) {
    }

    public final void onSourceAddFailed(BluetoothDevice bluetoothDevice, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata, int i) {
    }

    public final void onSourceAdded(BluetoothDevice bluetoothDevice, int i, int i2) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1$onSourceAdded$1(producerScope, null), 3);
    }

    public final void onSourceFound(BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
    }

    public final void onSourceModified(BluetoothDevice bluetoothDevice, int i, int i2) {
    }

    public final void onSourceModifyFailed(BluetoothDevice bluetoothDevice, int i, int i2) {
    }

    public final void onSourceRemoveFailed(BluetoothDevice bluetoothDevice, int i, int i2) {
    }

    public final void onSourceRemoved(BluetoothDevice bluetoothDevice, int i, int i2) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1$onSourceRemoved$1(producerScope, null), 3);
    }
}
