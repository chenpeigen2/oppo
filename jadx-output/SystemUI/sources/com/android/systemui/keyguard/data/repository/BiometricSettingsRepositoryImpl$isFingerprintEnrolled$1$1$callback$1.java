package com.android.systemui.keyguard.data.repository;

import com.android.systemui.biometrics.AuthController;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1 implements AuthController.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ int $currentUserId;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onEnrollmentsChanged(BiometricType biometricType, int i, boolean z) {
        if (biometricType.isFingerprint() && i == this.$currentUserId) {
            ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$callbackFlow, Boolean.valueOf(z), "BiometricsRepositoryImpl", "update fpEnrollment");
        }
    }
}
