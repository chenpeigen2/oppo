package com.android.keyguard;

import android.hardware.biometrics.BiometricSourceType;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import java.util.TimeZone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardUpdateMonitorCallback {
    public void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
    }

    public void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
    }

    public void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
    }

    public void onBiometricDetected(BiometricSourceType biometricSourceType) {
    }

    public void onBiometricEnrollmentStateChanged(BiometricSourceType biometricSourceType) {
    }

    public void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
    }

    public void onBiometricHelp(int i, String str, BiometricSourceType biometricSourceType) {
    }

    public void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
    }

    public void onCoverViewAttachedStateChange(int i) {
    }

    public void onDevicePolicyManagerStateChanged() {
    }

    public void onDeviceProvisioned() {
    }

    public void onDreamingStateChanged(boolean z) {
    }

    public void onEmergencyCallAction() {
    }

    public void onEnabledTrustAgentsChanged(int i) {
    }

    public void onFacesCleared() {
    }

    public void onFingerprintsCleared() {
    }

    public void onFinishedGoingToSleep(int i) {
    }

    public void onForceIsDismissibleChanged(boolean z) {
    }

    public void onKeyguardBouncerFullyShowingChanged(boolean z) {
    }

    public void onKeyguardBouncerStateChanged(boolean z) {
    }

    public void onKeyguardDismissAnimationFinished() {
    }

    public void onKeyguardGoingAway() {
    }

    public void onKeyguardOccludeChange(boolean z, boolean z2) {
    }

    public void onKeyguardVisibilityChanged(boolean z) {
    }

    public void onLockedOutStateChanged(BiometricSourceType biometricSourceType) {
    }

    public void onOSThemeChanged() {
    }

    public void onOplusDeviceCaseStateChanged(int i) {
    }

    public void onPhoneStateChanged(int i) {
    }

    public void onRefreshBatteryInfo(BatteryStatus batteryStatus) {
    }

    public void onRefreshCarrierInfo() {
    }

    public void onRequireUnlockForNfc() {
    }

    public void onResolutionChanged() {
    }

    public void onSecondaryLockscreenRequirementChanged(int i) {
    }

    public void onSecureLockDeviceEnabledUpdated(boolean z) {
    }

    public void onSellModeClearedPassword() {
    }

    public void onShadeExpandedChanged(boolean z) {
    }

    public void onSideFpTouch(boolean z) {
    }

    public void onSimStateChanged(int i, int i2, int i3) {
    }

    public void onStartedGoingToSleep(int i) {
    }

    public void onStartedWakingUp() {
    }

    public void onStrongAuthStateChanged(int i) {
    }

    public void onSuperPowerSaveChanged(boolean z) {
    }

    public void onSystemReady() {
    }

    public void onTelephonyCapable(boolean z) {
    }

    public void onTimeChanged() {
    }

    public void onTimeFormatChanged() {
    }

    public void onTimeZoneChanged(TimeZone timeZone) {
    }

    public void onTrustAgentErrorMessage(CharSequence charSequence) {
    }

    public void onTrustChanged(int i) {
    }

    public void onTrustGrantedForCurrentUser(boolean z, TrustGrantFlags trustGrantFlags, String str) {
    }

    public void onTrustManagedChanged() {
    }

    public void onUdfpsPointerDownOrUp(boolean z) {
    }

    public void onUserPresent() {
    }

    public void onUserSwitchComplete(int i) {
    }

    public void onUserSwitching(int i) {
    }

    public void onUserUnlocked() {
    }

    public void onWeatherDataChanged(WeatherData weatherData) {
    }
}
