package com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor;

import com.android.systemui.statusbar.policy.BluetoothController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HearingDevicesTileDataInteractor$tileData$1$callback$1 implements BluetoothController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ HearingDevicesTileDataInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.BluetoothController.Callback
    public final void onBluetoothDevicesChanged() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(this.this$0.getModel());
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController.Callback
    public final void onBluetoothStateChange(boolean z) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(this.this$0.getModel());
    }
}
