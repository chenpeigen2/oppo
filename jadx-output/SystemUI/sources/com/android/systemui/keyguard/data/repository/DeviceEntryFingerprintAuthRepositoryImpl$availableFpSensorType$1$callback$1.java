package com.android.systemui.keyguard.data.repository;

import com.android.systemui.biometrics.AuthController;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryFingerprintAuthRepositoryImpl$availableFpSensorType$1$callback$1 implements AuthController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceEntryFingerprintAuthRepositoryImpl this$0;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onAllAuthenticatorsRegistered(int i) {
        if (i == 2) {
            ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, this.this$0.getFpSensorType(), DeviceEntryFingerprintAuthRepositoryImpl.TAG, "onAllAuthenticatorsRegistered, emitting fpSensorType");
        }
    }
}
