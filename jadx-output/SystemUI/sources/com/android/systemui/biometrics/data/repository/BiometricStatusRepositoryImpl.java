package com.android.systemui.biometrics.data.repository;

import android.hardware.biometrics.BiometricManager;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricStatusRepositoryImpl implements BiometricStatusRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BiometricStatusRepositoryImpl";
    private final CoroutineScope applicationScope;
    private final Flow authenticationState;
    private final BiometricManager biometricManager;
    private final Flow fingerprintAcquiredStatus;
    private final Flow fingerprintAuthenticationReason;
    private final Flow fingerprintAuthenticationState;
    private final Flow fingerprintRunningState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BiometricStatusRepositoryImpl(CoroutineScope coroutineScope, BiometricManager biometricManager) {
        this.applicationScope = coroutineScope;
        this.biometricManager = biometricManager;
        int i = 1;
        SharedFlow sharedFlowShareIn = FlowKt.shareIn(FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new BiometricStatusRepositoryImpl$authenticationState$1(this, null))), coroutineScope, SharingStarted.Companion.getEagerly(), 1);
        this.authenticationState = sharedFlowShareIn;
        BiometricStatusRepositoryImpl$special$$inlined$map$2 biometricStatusRepositoryImpl$special$$inlined$map$2 = new BiometricStatusRepositoryImpl$special$$inlined$map$2(i);
        biometricStatusRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = sharedFlowShareIn;
        VarHandle.storeStoreFence();
        Flow flowOnEach = FlowKt.onEach(biometricStatusRepositoryImpl$special$$inlined$map$2, new BiometricStatusRepositoryImpl$fingerprintAuthenticationState$2(2, null));
        this.fingerprintAuthenticationState = flowOnEach;
        BiometricStatusRepositoryImpl$special$$inlined$map$1 biometricStatusRepositoryImpl$special$$inlined$map$1 = new BiometricStatusRepositoryImpl$special$$inlined$map$1(i);
        biometricStatusRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnEach;
        VarHandle.storeStoreFence();
        Flow flowOnEach2 = FlowKt.onEach(biometricStatusRepositoryImpl$special$$inlined$map$1, new BiometricStatusRepositoryImpl$fingerprintRunningState$2(2, null));
        this.fingerprintRunningState = flowOnEach2;
        int i2 = 0;
        BiometricStatusRepositoryImpl$special$$inlined$map$1 biometricStatusRepositoryImpl$special$$inlined$map$12 = new BiometricStatusRepositoryImpl$special$$inlined$map$1(i2);
        biometricStatusRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowOnEach2;
        VarHandle.storeStoreFence();
        this.fingerprintAuthenticationReason = FlowKt.onEach(biometricStatusRepositoryImpl$special$$inlined$map$12, new BiometricStatusRepositoryImpl$fingerprintAuthenticationReason$2(2, null));
        BiometricStatusRepositoryImpl$special$$inlined$map$1 biometricStatusRepositoryImpl$special$$inlined$map$13 = new BiometricStatusRepositoryImpl$special$$inlined$map$1(2);
        biometricStatusRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = flowOnEach;
        VarHandle.storeStoreFence();
        BiometricStatusRepositoryImpl$special$$inlined$map$2 biometricStatusRepositoryImpl$special$$inlined$map$22 = new BiometricStatusRepositoryImpl$special$$inlined$map$2(i2);
        biometricStatusRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = biometricStatusRepositoryImpl$special$$inlined$map$13;
        VarHandle.storeStoreFence();
        this.fingerprintAcquiredStatus = biometricStatusRepositoryImpl$special$$inlined$map$22;
    }

    @Override // com.android.systemui.biometrics.data.repository.BiometricStatusRepository
    public Flow getFingerprintAcquiredStatus() {
        return this.fingerprintAcquiredStatus;
    }

    @Override // com.android.systemui.biometrics.data.repository.BiometricStatusRepository
    public Flow getFingerprintAuthenticationReason() {
        return this.fingerprintAuthenticationReason;
    }
}
