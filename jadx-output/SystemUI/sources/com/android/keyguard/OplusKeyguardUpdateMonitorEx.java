package com.android.keyguard;

import android.content.Context;
import android.hardware.face.FaceManager;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.OplusFingerprint;
import android.os.Handler;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKeyguardUpdateMonitorEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardUpdateMonitorEx";
    public int faceCameraOccupiedRetryCount;
    public boolean isFinishedSimStateChanged = true;
    public boolean isLockedOutStateChanging;
    public boolean isResetButtonNotCheckFailAttemp;
    private final Lazy keyguardStateController;
    public boolean passwordMatchSucceed;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public OplusKeyguardUpdateMonitorEx(Lazy lazy) {
        this.keyguardStateController = lazy;
    }

    public boolean canSkipBouncer() {
        return false;
    }

    public void clearBiometricsWatchDog() {
    }

    public final int getFaceCameraOccupiedRetryCount() {
        return this.faceCameraOccupiedRetryCount;
    }

    public final KeyguardStateController getKeyguardStateController() {
        return (KeyguardStateController) this.keyguardStateController.get();
    }

    public int getMainOrSubUserFingerprints(int i, List<OplusFingerprint> list) {
        return 0;
    }

    public boolean getMultiUserBeginSwitch() {
        return false;
    }

    public final boolean getPasswordMatchSucceed() {
        return this.passwordMatchSucceed;
    }

    public boolean getPasswordVerifying() {
        return false;
    }

    public long getPasswordVerifyingStartTime() {
        return 0L;
    }

    public int getSimStateForSlotId(int i) {
        return 0;
    }

    public boolean getUserUnlockedWithBiometricAndIsBypassing(boolean z, boolean z2) {
        return false;
    }

    public String getWakeupReason() {
        return "";
    }

    public void handleDreamingStateChanged(int i) {
    }

    public boolean handleFaceError(int i) {
        return false;
    }

    public void handleScreenTurnedOff() {
    }

    public void handleServiceStateChanged(int i, ServiceState serviceState) {
    }

    public void handleSimStateChanged(int i, int i2, int i3) {
    }

    public void handleTimeUpdate() {
    }

    public void handleTimeZoneUpdate() {
    }

    public void initialize(KeyguardUpdateMonitor keyguardUpdateMonitor, Handler handler) {
    }

    public boolean isFaceGoingToSleep() {
        return false;
    }

    public boolean isFingerprintUnlockPossible(int i) {
        return false;
    }

    public boolean isKeyguardLowFpHidden() {
        return false;
    }

    public boolean isKeyguardToNotificationCenterScene() {
        return false;
    }

    public boolean isLockDeadState() {
        return false;
    }

    public boolean isRequiredSimPinAlreadyUnlocked(int i, int i2) {
        return false;
    }

    public boolean isSimPinSecure() {
        return false;
    }

    public boolean onFaceAuthenticationCheck(FaceManager.AuthenticationResult authenticationResult) {
        return false;
    }

    public boolean onFaceAuthenticationSucceeded(FaceManager.AuthenticationResult authenticationResult, boolean z) {
        return false;
    }

    public void onFingerprintAuthenticationAcquired() {
    }

    public void onFingerprintAuthenticationError() {
    }

    public void onFingerprintFingerAuthenticationFailed() {
    }

    public boolean onFpAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult, boolean z, FingerprintManager.AuthenticationCallback authenticationCallback) {
        return false;
    }

    public void onKeyguardOccludedChanged(boolean z) {
    }

    public void onKeyguardShowingChanged(boolean z) {
    }

    public void onRefreshSimState(int i, int i2, int i3, boolean z) {
    }

    public void onScreenTurningOn() {
    }

    public void onSystemRebooted() {
    }

    public boolean onUdfpsPointerDownOrUp(boolean z, ArrayList<WeakReference<KeyguardUpdateMonitorCallback>> arrayList) {
        return false;
    }

    public boolean onUserSwitchingByFp() {
        return false;
    }

    public void resetPassUsingOldSuccessWhenFbe() {
    }

    public final void setFaceCameraOccupiedRetryCount(int i) {
        this.faceCameraOccupiedRetryCount = i;
    }

    public final void setFinishedSimStateChanged(boolean z) {
        this.isFinishedSimStateChanged = z;
    }

    public final void setLockedOutStateChanging(boolean z) {
        this.isLockedOutStateChanging = z;
    }

    public void setMultiUserBeginSwitch(boolean z) {
    }

    public final void setPasswordMatchSucceed(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("set passwordMatchSucceed = ", "OplusKeyguardUpdateMonitorEx-->", "SystemUi--Keyguard", z);
        }
        this.passwordMatchSucceed = z;
    }

    public final void setResetButtonNotCheckFailAttemp(boolean z) {
        this.isResetButtonNotCheckFailAttemp = z;
    }

    public void setWakeupReason(String str) {
    }

    public boolean shouldStopKeyguardDone(Context context) {
        return false;
    }

    public boolean startBiometricWatchdog() {
        return false;
    }

    public String subscriptionInfoToString(SubscriptionInfo subscriptionInfo) {
        return "";
    }

    public void updateFaceAuthStateWithRunning(FaceAuthUiEvent faceAuthUiEvent) {
    }

    public void updateGlobalThemeFeature() {
    }

    public void updateUserUnLockState(boolean z) {
    }
}
