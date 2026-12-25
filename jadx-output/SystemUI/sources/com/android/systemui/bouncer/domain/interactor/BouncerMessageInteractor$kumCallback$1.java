package com.android.systemui.bouncer.domain.interactor;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BouncerMessageInteractor$kumCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ DeviceEntryBiometricsAllowedInteractor $deviceEntryBiometricsAllowedInteractor;
    public /* synthetic */ BouncerMessageInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BiometricSourceType.values().length];
            try {
                iArr[BiometricSourceType.FINGERPRINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BiometricSourceType.FACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
        BouncerMessageInteractor bouncerMessageInteractor = this.this$0;
        if (bouncerMessageInteractor.repository.getMessageSource() == BiometricSourceType.FACE && i == 20) {
            bouncerMessageInteractor.setMessage(bouncerMessageInteractor.getDefaultMessage(), null);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
        DeviceEntryBiometricsAllowedInteractor deviceEntryBiometricsAllowedInteractor = this.$deviceEntryBiometricsAllowedInteractor;
        BouncerMessageInteractor bouncerMessageInteractor = this.this$0;
        if (biometricSourceType == BiometricSourceType.FACE && ((Boolean) deviceEntryBiometricsAllowedInteractor.isFaceLockedOut().getValue()).booleanValue()) {
            return;
        }
        if (biometricSourceType == BiometricSourceType.FINGERPRINT && ((Boolean) deviceEntryBiometricsAllowedInteractor.isFingerprintLockedOut().getValue()).booleanValue()) {
            return;
        }
        int i = biometricSourceType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[biometricSourceType.ordinal()];
        bouncerMessageInteractor.setMessage(i != 1 ? i != 2 ? BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.INSTANCE.defaultMessage(BouncerMessageInteractorKt.toAuthModel(bouncerMessageInteractor.getCurrentSecurityMode()), ((Boolean) bouncerMessageInteractor.isFingerprintAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), ((Boolean) bouncerMessageInteractor.isFaceAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), false)) : BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.INSTANCE.incorrectFaceInput(BouncerMessageInteractorKt.toAuthModel(bouncerMessageInteractor.getCurrentSecurityMode()), ((Boolean) bouncerMessageInteractor.isFingerprintAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue())) : BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.INSTANCE.incorrectFingerprintInput(BouncerMessageInteractorKt.toAuthModel(bouncerMessageInteractor.getCurrentSecurityMode()))), biometricSourceType);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        BouncerMessageInteractor bouncerMessageInteractor = this.this$0;
        if (!((Boolean) ((SecureLockDeviceInteractor) bouncerMessageInteractor.secureLockDeviceInteractor.get()).isSecureLockDeviceEnabled().getValue()).booleanValue()) {
            bouncerMessageInteractor.setMessage(bouncerMessageInteractor.getDefaultMessage(), biometricSourceType);
        } else {
            bouncerMessageInteractor.repository.setMessage(BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.INSTANCE.authRequiredForSecureLockDeviceStrongBiometricAuth(((Boolean) ((SecureLockDeviceInteractor) bouncerMessageInteractor.secureLockDeviceInteractor.get()).getHasFingerprint().getValue()).booleanValue(), ((Boolean) ((SecureLockDeviceInteractor) bouncerMessageInteractor.secureLockDeviceInteractor.get()).getHasFace().getValue()).booleanValue())), biometricSourceType);
        }
    }
}
