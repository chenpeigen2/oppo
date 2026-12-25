package com.android.keyguard;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardBiometricLockoutLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardBiometricLockoutLogger$mKeyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ KeyguardBiometricLockoutLogger this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onLockedOutStateChanged(BiometricSourceType biometricSourceType) {
        KeyguardBiometricLockoutLogger keyguardBiometricLockoutLogger = this.this$0;
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            boolean zIsFingerprintLockedOut = keyguardBiometricLockoutLogger.keyguardUpdateMonitor.isFingerprintLockedOut();
            if (zIsFingerprintLockedOut && !keyguardBiometricLockoutLogger.fingerprintLockedOut) {
                keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_FINGERPRINT_LOCKED_OUT, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
            } else if (!zIsFingerprintLockedOut && keyguardBiometricLockoutLogger.fingerprintLockedOut) {
                keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_FINGERPRINT_LOCKED_OUT_RESET, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
            }
            keyguardBiometricLockoutLogger.fingerprintLockedOut = zIsFingerprintLockedOut;
            return;
        }
        if (biometricSourceType == BiometricSourceType.FACE) {
            boolean zIsFaceLockedOut = keyguardBiometricLockoutLogger.keyguardUpdateMonitor.isFaceLockedOut();
            if (zIsFaceLockedOut && !keyguardBiometricLockoutLogger.faceLockedOut) {
                keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_FACE_LOCKED_OUT, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
            } else if (!zIsFaceLockedOut && keyguardBiometricLockoutLogger.faceLockedOut) {
                keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_FACE_LOCKED_OUT_RESET, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
            }
            keyguardBiometricLockoutLogger.faceLockedOut = zIsFaceLockedOut;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) {
        KeyguardBiometricLockoutLogger keyguardBiometricLockoutLogger = this.this$0;
        if (i != keyguardBiometricLockoutLogger.selectedUserInteractor.getSelectedUserId()) {
            return;
        }
        int strongAuthForUser = keyguardBiometricLockoutLogger.keyguardUpdateMonitor.getStrongAuthTracker().getStrongAuthForUser(i);
        boolean zIsEncryptedOrLockdown = keyguardBiometricLockoutLogger.keyguardUpdateMonitor.isEncryptedOrLockdown(i);
        KeyguardBiometricLockoutLogger.Companion.getClass();
        boolean z = (strongAuthForUser & 2048) != 0;
        if ((zIsEncryptedOrLockdown || z) && !keyguardBiometricLockoutLogger.encryptedOrLockdown) {
            keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_ENCRYPTED_OR_LOCKDOWN, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
        }
        keyguardBiometricLockoutLogger.encryptedOrLockdown = zIsEncryptedOrLockdown;
        boolean z2 = (strongAuthForUser & 64) != 0;
        if (z2 && !keyguardBiometricLockoutLogger.unattendedUpdate) {
            keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_UNATTENDED_UPDATE, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
        }
        keyguardBiometricLockoutLogger.unattendedUpdate = z2;
        boolean z3 = ((strongAuthForUser & 16) == 0 && (strongAuthForUser & 128) == 0) ? false : true;
        if (z3 && !keyguardBiometricLockoutLogger.timeout) {
            keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_TIMEOUT, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
        }
        keyguardBiometricLockoutLogger.timeout = z3;
    }
}
