package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothAutoOnRepository$isAutoOn$1$1$listener$1 implements BluetoothCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onAutoOnStateChanged(int i) {
        if (i == 1 || i == 2) {
            ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Boolean.valueOf(i == 2), BluetoothAutoOnRepository.TAG, "onAutoOnStateChanged");
        }
    }
}
