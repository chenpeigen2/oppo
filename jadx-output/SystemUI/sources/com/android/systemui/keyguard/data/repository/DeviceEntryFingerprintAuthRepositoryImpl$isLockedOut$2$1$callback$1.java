package com.android.systemui.keyguard.data.repository;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryFingerprintAuthRepositoryImpl$isLockedOut$2$1$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 $sendLockoutUpdate;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onLockedOutStateChanged(BiometricSourceType biometricSourceType) {
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            this.$sendLockoutUpdate.invoke();
        }
    }
}
