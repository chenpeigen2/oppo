package com.android.systemui.display.data.repository;

import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceStateRepositoryImpl$state$1$callback$1 implements DeviceStateManager.DeviceStateCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceStateRepositoryImpl this$0;

    public final void onDeviceStateChanged(DeviceState deviceState) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(DeviceStateRepositoryImpl.access$deviceStateToPosture(this.this$0, deviceState.getIdentifier()));
    }
}
