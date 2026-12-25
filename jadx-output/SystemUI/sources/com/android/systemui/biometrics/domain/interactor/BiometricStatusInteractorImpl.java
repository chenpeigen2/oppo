package com.android.systemui.biometrics.domain.interactor;

import android.app.ActivityTaskManager;
import com.android.systemui.biometrics.data.repository.BiometricStatusRepository;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricStatusInteractorImpl implements BiometricStatusInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BiometricStatusInteractor";
    private final ActivityTaskManager activityTaskManager;
    private final Flow fingerprintAcquiredStatus;
    private final Flow sfpsAuthenticationReason;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BiometricStatusInteractorImpl(ActivityTaskManager activityTaskManager, BiometricStatusRepository biometricStatusRepository, FingerprintPropertyRepository fingerprintPropertyRepository) {
        this.activityTaskManager = activityTaskManager;
        this.sfpsAuthenticationReason = FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.combine(biometricStatusRepository.getFingerprintAuthenticationReason(), fingerprintPropertyRepository.getSensorType(), new BiometricStatusInteractorImpl$sfpsAuthenticationReason$1(this, null))), new BiometricStatusInteractorImpl$sfpsAuthenticationReason$2(2, null));
        this.fingerprintAcquiredStatus = biometricStatusRepository.getFingerprintAcquiredStatus();
    }

    @Override // com.android.systemui.biometrics.domain.interactor.BiometricStatusInteractor
    public Flow getFingerprintAcquiredStatus() {
        return this.fingerprintAcquiredStatus;
    }

    @Override // com.android.systemui.biometrics.domain.interactor.BiometricStatusInteractor
    public Flow getSfpsAuthenticationReason() {
        return this.sfpsAuthenticationReason;
    }
}
