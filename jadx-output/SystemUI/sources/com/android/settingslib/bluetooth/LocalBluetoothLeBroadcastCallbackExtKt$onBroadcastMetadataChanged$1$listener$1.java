package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcast;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import kotlin.Unit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1 implements BluetoothLeBroadcast.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public final /* synthetic */ int $r8$classId;

    private final void onBroadcastMetadataChanged$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1(int i, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
    }

    private final void onBroadcastStartFailed$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1(int i) {
    }

    private final void onBroadcastStarted$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1(int i, int i2) {
    }

    private final void onBroadcastStopFailed$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1(int i) {
    }

    private final void onBroadcastStopped$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1(int i, int i2) {
    }

    private final void onBroadcastUpdateFailed$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1(int i, int i2) {
    }

    private final void onBroadcastUpdateFailed$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1(int i, int i2) {
    }

    private final void onBroadcastUpdated$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1(int i, int i2) {
    }

    private final void onBroadcastUpdated$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1(int i, int i2) {
    }

    private final void onPlaybackStarted$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1(int i, int i2) {
    }

    private final void onPlaybackStarted$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1(int i, int i2) {
    }

    private final void onPlaybackStopped$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1(int i, int i2) {
    }

    private final void onPlaybackStopped$com$android$settingslib$bluetooth$LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1(int i, int i2) {
    }

    public final void onBroadcastMetadataChanged(int i, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
        switch (this.$r8$classId) {
            case 0:
                this.$$this$callbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
                break;
        }
    }

    public final void onBroadcastStartFailed(int i) {
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                ProducerScope producerScope = this.$$this$callbackFlow;
                BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStartFailed$1(producerScope, null), 3);
                break;
        }
    }

    public final void onBroadcastStarted(int i, int i2) {
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                ProducerScope producerScope = this.$$this$callbackFlow;
                BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStarted$1(producerScope, null), 3);
                break;
        }
    }

    public final void onBroadcastStopFailed(int i) {
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                ProducerScope producerScope = this.$$this$callbackFlow;
                BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStopFailed$1(producerScope, null), 3);
                break;
        }
    }

    public final void onBroadcastStopped(int i, int i2) {
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                ProducerScope producerScope = this.$$this$callbackFlow;
                BuildersKt.launch$default(producerScope, null, null, new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStopped$1(producerScope, null), 3);
                break;
        }
    }

    public final void onBroadcastUpdateFailed(int i, int i2) {
        int i3 = this.$r8$classId;
    }

    public final void onBroadcastUpdated(int i, int i2) {
        int i3 = this.$r8$classId;
    }

    public final void onPlaybackStarted(int i, int i2) {
        int i3 = this.$r8$classId;
    }

    public final void onPlaybackStopped(int i, int i2) {
        int i3 = this.$r8$classId;
    }
}
