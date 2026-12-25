package com.android.systemui.keyguard.data.repository;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$$ExternalSyntheticLambda0 $sendShouldUpdateIndicatorVisibility;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
        this.$sendShouldUpdateIndicatorVisibility.invoke(Boolean.TRUE);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) {
        this.$sendShouldUpdateIndicatorVisibility.invoke(Boolean.TRUE);
    }
}
