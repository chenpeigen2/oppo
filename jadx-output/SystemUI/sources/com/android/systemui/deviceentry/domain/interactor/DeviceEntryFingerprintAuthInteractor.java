package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository;
import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryFingerprintAuthInteractor {
    private final CoroutineScope applicationScope;
    private final Flow authenticationStatus;
    private final Flow fingerprintError;
    private final Flow fingerprintFailure;
    private final Flow fingerprintHelp;
    private final Flow fingerprintSuccess;
    private final StateFlow isEngaged;
    private final StateFlow isLockedOut;
    private final Flow isRunning;
    private final StateFlow isSensorUnderDisplay;

    public DeviceEntryFingerprintAuthInteractor(DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository, FingerprintPropertyRepository fingerprintPropertyRepository, CoroutineScope coroutineScope) {
        this.applicationScope = coroutineScope;
        this.isRunning = deviceEntryFingerprintAuthRepository.isRunning();
        this.isEngaged = deviceEntryFingerprintAuthRepository.isEngaged();
        this.authenticationStatus = deviceEntryFingerprintAuthRepository.getAuthenticationStatus();
        this.isLockedOut = deviceEntryFingerprintAuthRepository.isLockedOut();
        Flow authenticationStatus = deviceEntryFingerprintAuthRepository.getAuthenticationStatus();
        DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$1 = new DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1(1);
        deviceEntryFingerprintAuthInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = authenticationStatus;
        VarHandle.storeStoreFence();
        this.fingerprintFailure = deviceEntryFingerprintAuthInteractor$special$$inlined$map$1;
        Flow authenticationStatus2 = deviceEntryFingerprintAuthRepository.getAuthenticationStatus();
        DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$12 = new DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1(2);
        deviceEntryFingerprintAuthInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = authenticationStatus2;
        VarHandle.storeStoreFence();
        this.fingerprintError = deviceEntryFingerprintAuthInteractor$special$$inlined$map$12;
        Flow authenticationStatus3 = deviceEntryFingerprintAuthRepository.getAuthenticationStatus();
        DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$13 = new DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1(3);
        deviceEntryFingerprintAuthInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = authenticationStatus3;
        VarHandle.storeStoreFence();
        this.fingerprintHelp = deviceEntryFingerprintAuthInteractor$special$$inlined$map$13;
        Flow authenticationStatus4 = deviceEntryFingerprintAuthRepository.getAuthenticationStatus();
        DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$14 = new DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1(4);
        deviceEntryFingerprintAuthInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = authenticationStatus4;
        VarHandle.storeStoreFence();
        this.fingerprintSuccess = deviceEntryFingerprintAuthInteractor$special$$inlined$map$14;
        StateFlow sensorType = fingerprintPropertyRepository.getSensorType();
        DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$15 = new DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1(0);
        deviceEntryFingerprintAuthInteractor$special$$inlined$map$15.$this_unsafeTransform$inlined = sensorType;
        VarHandle.storeStoreFence();
        this.isSensorUnderDisplay = FlowKt.stateIn(deviceEntryFingerprintAuthInteractor$special$$inlined$map$15, coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.valueOf(((FingerprintSensorType) fingerprintPropertyRepository.getSensorType().getValue()).isUdfps()));
    }

    public final Flow getAuthenticationStatus() {
        return this.authenticationStatus;
    }

    public final Flow getFingerprintError() {
        return this.fingerprintError;
    }

    public final Flow getFingerprintFailure() {
        return this.fingerprintFailure;
    }

    public final Flow getFingerprintHelp() {
        return this.fingerprintHelp;
    }

    public final Flow getFingerprintSuccess() {
        return this.fingerprintSuccess;
    }

    public final StateFlow isEngaged() {
        return this.isEngaged;
    }

    public final StateFlow isLockedOut() {
        return this.isLockedOut;
    }

    public final Flow isRunning() {
        return this.isRunning;
    }

    public final StateFlow isSensorUnderDisplay() {
        return this.isSensorUnderDisplay;
    }
}
