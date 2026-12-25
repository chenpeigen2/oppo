package com.android.systemui.securelockdevice.data.repository;

import android.security.authenticationpolicy.AuthenticationPolicyManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ AuthenticationPolicyManager f$0;
    public /* synthetic */ SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AuthenticationPolicyManager authenticationPolicyManager = this.f$0;
        SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 = this.f$1;
        if (authenticationPolicyManager != null) {
            authenticationPolicyManager.unregisterSecureLockDeviceStatusListener(secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1);
        }
        return Unit.INSTANCE;
    }
}
