package com.android.systemui.keyguard.data.repository;

import com.android.systemui.biometrics.AuthController;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1 implements AuthController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ KeyguardRepositoryImpl this$0;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onFingerprintLocationChanged() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, this.this$0.authController.getFingerprintSensorLocation(), "KeyguardRepositoryImpl", "AuthController.Callback#onFingerprintLocationChanged");
    }
}
