package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryBiometricAuthInteractor {
    private final Flow biometricMode;
    private final Flow faceOnly;
    private final Flow faceOnlyFaceFailure;

    public DeviceEntryBiometricAuthInteractor(BiometricSettingsRepository biometricSettingsRepository, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor) {
        Flow flowCombine = FlowKt.combine(biometricSettingsRepository.isFingerprintEnrolledAndEnabled(), biometricSettingsRepository.isFaceAuthEnrolledAndEnabled(), new DeviceEntryBiometricAuthInteractor$biometricMode$1(3, null));
        this.biometricMode = flowCombine;
        DeviceEntryBiometricAuthInteractor$special$$inlined$map$1 deviceEntryBiometricAuthInteractor$special$$inlined$map$1 = new DeviceEntryBiometricAuthInteractor$special$$inlined$map$1(0);
        deviceEntryBiometricAuthInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.faceOnly = deviceEntryBiometricAuthInteractor$special$$inlined$map$1;
        this.faceOnlyFaceFailure = FlowKt.transformLatest(deviceEntryBiometricAuthInteractor$special$$inlined$map$1, new DeviceEntryBiometricAuthInteractor$special$$inlined$flatMapLatest$1(null, deviceEntryFaceAuthInteractor));
    }

    public final Flow getFaceOnlyFaceFailure() {
        return this.faceOnlyFaceFailure;
    }
}
