package com.android.systemui.securelockdevice.data.repository;

import android.security.authenticationpolicy.AuthenticationPolicyManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 implements AuthenticationPolicyManager.SecureLockDeviceStatusListener {
    public /* synthetic */ SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0 $updateSecureLockDeviceEnabledState;

    public final void onSecureLockDeviceAvailableStatusChanged(int i) {
    }

    public final void onSecureLockDeviceEnabledStatusChanged(boolean z) {
        this.$updateSecureLockDeviceEnabledState.invoke(Boolean.valueOf(z));
    }
}
