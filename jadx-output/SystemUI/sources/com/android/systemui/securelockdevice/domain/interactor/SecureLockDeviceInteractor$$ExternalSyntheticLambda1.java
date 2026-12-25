package com.android.systemui.securelockdevice.domain.interactor;

import com.android.systemui.biometrics.domain.interactor.FacePropertyInteractor;
import com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.FingerprintSensorInfo;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricSettingsInteractor;
import dagger.Lazy;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SecureLockDeviceInteractor$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DeviceEntryBiometricSettingsInteractor f$0;
    public /* synthetic */ Lazy f$1;
    public /* synthetic */ FacePropertyInteractor f$2;
    public /* synthetic */ SecureLockDeviceInteractor f$3;
    public /* synthetic */ CoroutineScope f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor = this.f$0;
        Lazy lazy = this.f$1;
        FacePropertyInteractor facePropertyInteractor = this.f$2;
        SecureLockDeviceInteractor secureLockDeviceInteractor = this.f$3;
        return FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(deviceEntryBiometricSettingsInteractor.isFingerprintAuthEnrolledAndEnabled(), deviceEntryBiometricSettingsInteractor.isFaceAuthEnrolledAndEnabled(), ((FingerprintPropertyInteractor) lazy.get()).getSensorInfo(), facePropertyInteractor.getSensorInfo(), new SecureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1(5, secureLockDeviceInteractor, SecureLockDeviceInteractor.class, "getBiometricModalities", "getBiometricModalities(ZZLcom/android/systemui/biometrics/shared/model/FingerprintSensorInfo;Lcom/android/systemui/biometrics/shared/model/FaceSensorInfo;)Lcom/android/systemui/biometrics/shared/model/BiometricModalities;", 4))), this.f$4, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), SecureLockDeviceInteractor.getBiometricModalities(((Boolean) deviceEntryBiometricSettingsInteractor.isFingerprintAuthEnrolledAndEnabled().getValue()).booleanValue(), ((Boolean) deviceEntryBiometricSettingsInteractor.isFaceAuthEnrolledAndEnabled().getValue()).booleanValue(), (FingerprintSensorInfo) ((FingerprintPropertyInteractor) lazy.get()).getSensorInfo().getValue(), (FaceSensorInfo) facePropertyInteractor.getSensorInfo().getValue()));
    }
}
