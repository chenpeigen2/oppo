package com.android.systemui.keyguard.data.repository;

import android.hardware.biometrics.BiometricSourceType;
import android.os.SystemClock;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.keyguard.shared.model.AcquiredFingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.ErrorFingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.FailFingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.FingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.HelpFingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.SuccessFingerprintAuthenticationStatus;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryFingerprintAuthRepositoryImpl$authenticationStatus$1$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
        sendUpdateIfFingerprint(biometricSourceType, new AcquiredFingerprintAuthenticationStatus(AuthenticationReason.DeviceEntryAuthentication.INSTANCE, i));
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
        sendUpdateIfFingerprint(biometricSourceType, FailFingerprintAuthenticationStatus.INSTANCE);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        sendUpdateIfFingerprint(biometricSourceType, new SuccessFingerprintAuthenticationStatus(i, z));
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
        sendUpdateIfFingerprint(biometricSourceType, new ErrorFingerprintAuthenticationStatus(i, str, SystemClock.elapsedRealtime()));
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricHelp(int i, String str, BiometricSourceType biometricSourceType) {
        sendUpdateIfFingerprint(biometricSourceType, new HelpFingerprintAuthenticationStatus(i, str));
    }

    public final void sendUpdateIfFingerprint(BiometricSourceType biometricSourceType, FingerprintAuthenticationStatus fingerprintAuthenticationStatus) {
        if (biometricSourceType != BiometricSourceType.FINGERPRINT) {
            return;
        }
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, fingerprintAuthenticationStatus, DeviceEntryFingerprintAuthRepositoryImpl.TAG, "new fingerprint authentication status");
    }
}
