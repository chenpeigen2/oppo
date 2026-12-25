package com.android.systemui.biometrics.data.repository;

import android.hardware.biometrics.AuthenticationStateListener;
import android.hardware.biometrics.BiometricManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ BiometricStatusRepositoryImpl f$0;
    public /* synthetic */ BiometricStatusRepositoryImpl$authenticationState$1$authenticationStateListener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BiometricStatusRepositoryImpl biometricStatusRepositoryImpl = this.f$0;
        AuthenticationStateListener authenticationStateListener = this.f$1;
        BiometricManager biometricManager = biometricStatusRepositoryImpl.biometricManager;
        if (biometricManager != null) {
            biometricManager.unregisterAuthenticationStateListener(authenticationStateListener);
        }
        return Unit.INSTANCE;
    }
}
