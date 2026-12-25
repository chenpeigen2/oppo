package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothStateInteractor$bluetoothStateUpdate$1$listener$1 implements BluetoothCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ BluetoothStateInteractor this$0;

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onBluetoothStateChanged(int i) {
        if (i == 10 || i == 12) {
            this.this$0.logger.logBluetoothState(BluetoothStateStage.BLUETOOTH_STATE_CHANGE_RECEIVED, BluetoothAdapter.nameForState(i));
            ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Boolean.valueOf(i == 12), "BtStateInteractor", "onBluetoothStateChanged");
        }
    }
}
