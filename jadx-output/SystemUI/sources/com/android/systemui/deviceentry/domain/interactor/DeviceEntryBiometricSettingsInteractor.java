package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryBiometricSettingsInteractor {
    private final StateFlow authenticationFlags;
    private final Flow faceAuthCurrentlyAllowed;
    private final Flow fingerprintAndFaceEnrolledAndEnabled;
    private final StateFlow fingerprintAuthCurrentlyAllowed;
    private final StateFlow isFaceAuthEnrolledAndEnabled;
    private final StateFlow isFingerprintAuthEnrolledAndEnabled;

    public DeviceEntryBiometricSettingsInteractor(BiometricSettingsRepository biometricSettingsRepository) {
        this.authenticationFlags = biometricSettingsRepository.getAuthenticationFlags();
        this.isFingerprintAuthEnrolledAndEnabled = biometricSettingsRepository.isFingerprintEnrolledAndEnabled();
        this.fingerprintAuthCurrentlyAllowed = biometricSettingsRepository.isFingerprintAuthCurrentlyAllowed();
        this.isFaceAuthEnrolledAndEnabled = biometricSettingsRepository.isFaceAuthEnrolledAndEnabled();
        this.faceAuthCurrentlyAllowed = biometricSettingsRepository.isFaceAuthCurrentlyAllowed();
        this.fingerprintAndFaceEnrolledAndEnabled = FlowKt.combine(biometricSettingsRepository.isFingerprintEnrolledAndEnabled(), biometricSettingsRepository.isFaceAuthEnrolledAndEnabled(), new DeviceEntryBiometricSettingsInteractor$fingerprintAndFaceEnrolledAndEnabled$1(3, null));
    }

    public final StateFlow getAuthenticationFlags() {
        return this.authenticationFlags;
    }

    public final Flow getFaceAuthCurrentlyAllowed() {
        return this.faceAuthCurrentlyAllowed;
    }

    public final Flow getFingerprintAndFaceEnrolledAndEnabled() {
        return this.fingerprintAndFaceEnrolledAndEnabled;
    }

    public final StateFlow getFingerprintAuthCurrentlyAllowed() {
        return this.fingerprintAuthCurrentlyAllowed;
    }

    public final StateFlow isFaceAuthEnrolledAndEnabled() {
        return this.isFaceAuthEnrolledAndEnabled;
    }

    public final StateFlow isFingerprintAuthEnrolledAndEnabled() {
        return this.isFingerprintAuthEnrolledAndEnabled;
    }
}
