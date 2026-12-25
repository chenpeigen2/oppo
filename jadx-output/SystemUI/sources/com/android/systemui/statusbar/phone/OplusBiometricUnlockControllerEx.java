package com.android.systemui.statusbar.phone;

import android.hardware.biometrics.BiometricSourceType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusBiometricUnlockControllerEx {
    public void armFpTouchShowDelayIfNeeded() {
    }

    public boolean getWakeupBouncerImmersive() {
        return false;
    }

    public boolean handleOnBiometricAuthFailed(BiometricUnlockController biometricUnlockController) {
        return false;
    }

    public boolean handleOnBiometricError(BiometricSourceType biometricSourceType, BiometricUnlockController biometricUnlockController, int i) {
        return false;
    }

    public void needWakeUpForUnlock(int i) {
    }

    public void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType) {
    }

    public void onFaceDismissBouncer() {
    }

    public void onSideFpTouch(boolean z, BiometricUnlockController biometricUnlockController) {
    }

    public void resetMode() {
    }

    public void setWakeupBouncerImmersive(boolean z) {
    }

    public void vibrateError(boolean z, boolean z2) {
    }

    public void vibrateShort() {
    }

    public void vibrateSuccess() {
    }
}
