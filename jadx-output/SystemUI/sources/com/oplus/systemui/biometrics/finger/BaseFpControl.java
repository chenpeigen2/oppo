package com.oplus.systemui.biometrics.finger;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.OplusFingerprintManager;
import android.os.Handler;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.common.dialog.OplusQsDialogSupplyExportApi;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.volume.manager.VolumeSupplyExportApi;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.Util;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class BaseFpControl {
    public static final Companion Companion = new Companion();
    private static final String START_LOCK_NAME = "com.celltick.lockscreen.SplashDismissKeyguardActivity";
    public static final String TAG = "BaseFpControl";
    private Runnable cancelFpAuthRunnable;
    private final Context context;
    private FingerprintStateHelper fingerprintStateHelper;
    public boolean fpTouch;
    private final KeyguardFpUnlockHelper fpUnlockHelper;
    private final FingerprintManager fpm;
    public boolean isDreamingStart;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final OplusBiometricAuthController oplusBiometricAuthController;
    private OplusFingerprintManager oplusFingerprintManager;
    public int phoneState;
    public boolean screenTurnedOff;
    private String stopReason = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.BaseFpControl$notifyCancelFpAuth$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $reason;
        public /* synthetic */ BaseFpControl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.notifyUpdateFingerprintListeningState();
            if (TextUtils.equals("proximityNear", this.$reason)) {
                AODDisplayUtil.getInstance(this.this$0.context).releaseWakeLock(2);
            } else if (TextUtils.equals("motionMoveStop", this.$reason)) {
                AODDisplayUtil.getInstance(this.this$0.context).releaseWakeLock(3);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.BaseFpControl$notifyStartFpAuth$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20191 implements Runnable {
        public /* synthetic */ BaseFpControl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.fpUnlockHelper.notifyShowFp();
        }
    }

    public BaseFpControl(Context context, FingerprintManager fingerprintManager, KeyguardFpUnlockHelper keyguardFpUnlockHelper, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, OplusBiometricAuthController oplusBiometricAuthController) {
        this.context = context;
        this.fpm = fingerprintManager;
        this.fpUnlockHelper = keyguardFpUnlockHelper;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardStateController = keyguardStateController;
        this.oplusBiometricAuthController = oplusBiometricAuthController;
        this.fingerprintStateHelper = FingerprintStateHelper.Companion.getInstance(context);
        this.oplusFingerprintManager = new OplusFingerprintManager(context);
        this.screenTurnedOff = !((PowerManager) context.getSystemService("power")).isInteractive();
    }

    public int fpModeForBiometricAuthenticationSucceeded() {
        return 1;
    }

    public int fpModeForCustom() {
        return -1;
    }

    public int fpModeForDetect() {
        return -1;
    }

    public int fpModeForKeyguardNotShowing() {
        return 1;
    }

    public final FingerprintStateHelper getFingerprintStateHelper() {
        return this.fingerprintStateHelper;
    }

    public final int getFpFailedAttempts() {
        return this.oplusFingerprintManager.getFailedAttempts();
    }

    public final long getFpLockoutAttemptDeadline() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportFpUnlock()) {
            return this.oplusFingerprintManager.getLockoutAttemptDeadline(KeyguardUpdateMonitor.getCurrentUser());
        }
        KgdLogUtil.i(TAG, "don't support fingerprint,return deadline as zero");
        return 0L;
    }

    public final int getFpMode() {
        int iFpModeForKeyguardNotShowing;
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusCoverWindowManager().getState() == 1) {
            setStopReason("is in deviceCover mode");
            return 1;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        if (!keyguardUpdateMonitor.mSystemReady || keyguardUpdateMonitor.mIsSystemRebooting) {
            return 0;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportFpUnlock()) {
            setStopReason("feature isSupportFpUnlock = false");
            return 0;
        }
        LockDeadUtil.INSTANCE.getClass();
        if (LockDeadUtil.isLockDeadState) {
            setStopReason("isLockDead State");
            return 1;
        }
        if (!FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnable() && !this.keyguardUpdateMonitor.getSecureLockDeviceListeningForBiometrics()) {
            setStopReason("isFingerprintUnlockEnable = false");
            return 1;
        }
        if (!((KeyguardStateControllerImpl) this.keyguardStateController).mShowing && (iFpModeForKeyguardNotShowing = fpModeForKeyguardNotShowing()) != -1) {
            setStopReason("keyguard is not showing");
            return iFpModeForKeyguardNotShowing;
        }
        if (this.oplusBiometricAuthController.isWindowFocusListenerRegistered()) {
            setStopReason("keyguard is waiting for window focus");
            return 0;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.keyguardUpdateMonitor;
        if (keyguardUpdateMonitor2.mKeyguardGoingAway && keyguardUpdateMonitor2.mDeviceInteractive) {
            setStopReason("keyguard is goingAway & deviceInteractive");
            return 1;
        }
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPreventMode().isPreventModeViewShown()) {
            setStopReason("prevent mode window show");
            return 1;
        }
        if (isInMistouch()) {
            setStopReason("Device in mistouch");
            return 1;
        }
        int iFpModeForDetect = fpModeForDetect();
        if (iFpModeForDetect != -1) {
            return iFpModeForDetect;
        }
        if (Util.isChildrenOrStudyCenterMode() && !KeyguardUtils.Companion.isSystemFbeMode(this.context)) {
            setStopReason("in children/StudyCenter mode");
            return 1;
        }
        boolean userHasTrust = this.keyguardUpdateMonitor.getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser());
        KeyguardUpdateMonitor keyguardUpdateMonitor3 = this.keyguardUpdateMonitor;
        if (userHasTrust) {
            if (keyguardUpdateMonitor3.isKeyguardVisible$1()) {
                KgdLogUtil.i(TAG, "checkFpMode, user has trust and in KGD");
                return 2;
            }
            if (this.fingerprintStateHelper.isLockLater) {
                KgdLogUtil.i(TAG, "checkFpMode, user has trust and will lock later");
                return 2;
            }
            setStopReason("user has trust");
            return 1;
        }
        if (keyguardUpdateMonitor3.getUserUnlockedWithBiometric(KeyguardUpdateMonitor.getCurrentUser())) {
            return fpModeForBiometricAuthenticationSucceeded();
        }
        int iFpModeForCustom = fpModeForCustom();
        if (iFpModeForCustom != -1) {
            return iFpModeForCustom;
        }
        if (((KeyguardStateControllerImpl) this.keyguardStateController).mOccluded) {
            FingerprintStateHelper fingerprintStateHelper = this.fingerprintStateHelper;
            fingerprintStateHelper.getClass();
            if ((KeyguardFeatureOption.isSupportCameraFpShutter() || KeyguardFeatureOption.isSupportSidefps()) && fingerprintStateHelper.shouldRealseFingerprint) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "FingerprintStateHelper-->shouleRealseFingerprintForOtherApp.");
                }
                if (!((KeyguardStateControllerImpl) this.keyguardStateController).mPrimaryBouncerShowing) {
                    setStopReason("fingerprint authenticaiton should be release. ");
                    return 1;
                }
            }
        }
        if (this.keyguardUpdateMonitor.shouldListenForFingerprintAssistant() && !this.oplusBiometricAuthController.isShowFpWhenBouncer()) {
            KgdLogUtil.i(TAG, "checkFpMode, shouldListenForFingerprintAssistant");
        } else if (!this.oplusBiometricAuthController.isStopListenFingerprint(KeyguardUpdateMonitor.getCurrentUser())) {
            KeyguardUpdateMonitor keyguardUpdateMonitor4 = this.keyguardUpdateMonitor;
            if (keyguardUpdateMonitor4.mSwitchingUser || keyguardUpdateMonitor4.mOplusKeyguardUpdateMonitor.getMultiUserBeginSwitch()) {
                KgdLogUtil.i(TAG, "checkFpMode, mSwitchingUser");
            } else if (!this.keyguardUpdateMonitor.mIsSystemUser) {
                KgdLogUtil.i(TAG, "checkFpMode, not PrimaryUser ");
            } else {
                if (!this.fpUnlockHelper.isHasResetPwd) {
                    if (VolumeSupplyExportApi.INSTANCE.getVolumeDialogIsExpand()) {
                        setStopReason("Volume Dialog Expanded");
                        return 1;
                    }
                    int i = ChargingAnimationImpl.getInstance(this.context).mChargeAnimState;
                    if ((i == 1 || i == 2) && ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing && KeyguardFeatureOption.isSupportUdfps()) {
                        setStopReason("charge anim is running");
                        return 1;
                    }
                    OplusQsDialogSupplyExportApi oplusQsDialogSupplyExportApi = OplusQsDialogSupplyExportApi.INSTANCE;
                    oplusQsDialogSupplyExportApi.getClass();
                    if (!OplusQsDialogSupplyExportApi.isDialogShowing()) {
                        return 3;
                    }
                    setStopReason("OplusQs Dialog Showing - " + oplusQsDialogSupplyExportApi.getDialogMark());
                    return 1;
                }
                KgdLogUtil.i(TAG, "checkFpMode, mHasResetPwd = true");
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "BaseFpControl-->checkFpMode, isFingerprintStopListen");
        }
        setStopReason("should StopFingerInNormal");
        return 1;
    }

    public final boolean getFpTouch() {
        return this.fpTouch;
    }

    public final OplusFingerprintManager getOplusFingerprintManager() {
        return this.oplusFingerprintManager;
    }

    public final int getPhoneState() {
        return this.phoneState;
    }

    public final boolean getScreenTurnedOff() {
        return this.screenTurnedOff;
    }

    public final String getStopReason() {
        return this.stopReason;
    }

    public final boolean isDeviceOff() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        return !keyguardUpdateMonitor.mDeviceInteractive || keyguardUpdateMonitor.mGoingToSleep;
    }

    public final boolean isFingerprintAuthDetecting() {
        return this.keyguardUpdateMonitor.isFingerprintDetectionRunning();
    }

    public final boolean isFpClientStop() {
        int authRegisteredResult;
        try {
            authRegisteredResult = this.oplusFingerprintManager.getAuthRegisteredResult();
        } catch (NullPointerException unused) {
            KgdLogUtil.w(TAG, "getAuthRegisteredResult is null");
            authRegisteredResult = -1;
        }
        return authRegisteredResult == -1;
    }

    public final boolean isFpIconVisible() {
        return this.oplusBiometricAuthController.isFpIconVisible();
    }

    public abstract boolean isInMistouch();

    public final boolean isShowStartLock() {
        return TextUtils.equals(START_LOCK_NAME, this.fingerprintStateHelper.getTopActivityNameWhenOccluded());
    }

    public final void notifyCancelFpAuth(boolean z, String str) {
        this.fpUnlockHelper.notifyHideFp();
        if (z) {
            removeCancelFpAuthCallback();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$reason = str;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
            Handler workHandler = keyguardFingerprintUtils.getWorkHandler();
            if (workHandler != null) {
                workHandler.postDelayed(anonymousClass1, this.oplusBiometricAuthController.isFpIconVisible() ? keyguardFingerprintUtils.getFadeOutAnimTime() : 0L);
            }
            this.cancelFpAuthRunnable = anonymousClass1;
        }
    }

    public void notifyFpAuthStarted() {
    }

    public void notifyFpAuthStopped() {
    }

    public void notifyFpTouchMode(boolean z) {
    }

    public void notifyOnDreamingStarted() {
        this.isDreamingStart = true;
    }

    public void notifyOnDreamingStopped() {
        this.isDreamingStart = false;
    }

    public void notifyOnScreenTurnedOff() {
        this.screenTurnedOff = true;
    }

    public void notifyOnScreenTurnedOn() {
        this.screenTurnedOff = false;
    }

    public void notifyOnScreenTurningOn() {
    }

    public final void notifyStartFpAuth(boolean z) {
        removeCancelFpAuthCallback();
        this.fpUnlockHelper.updateFingerprintListeningState();
        if (z) {
            RunnableC20191 runnableC20191 = new RunnableC20191();
            runnableC20191.this$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(runnableC20191);
        }
    }

    public final void notifyUpdateFingerprintListeningState() {
        this.fpUnlockHelper.updateFingerprintListeningState();
    }

    public void onFpLockoutReset() {
    }

    public void onFpTouch(boolean z) {
    }

    public void registerSensorForAod(boolean z) {
    }

    public final void removeCancelFpAuthCallback() {
        Handler workHandler;
        Runnable runnable = this.cancelFpAuthRunnable;
        if (runnable == null || (workHandler = KeyguardFingerprintUtils.INSTANCE.getWorkHandler()) == null) {
            return;
        }
        workHandler.removeCallbacks(runnable);
    }

    public final void setDreamingStart(boolean z) {
        this.isDreamingStart = z;
    }

    public final void setFingerprintStateHelper(FingerprintStateHelper fingerprintStateHelper) {
        this.fingerprintStateHelper = fingerprintStateHelper;
    }

    public final void setFpTouch(boolean z) {
        this.fpTouch = z;
    }

    public final void setOplusFingerprintManager(OplusFingerprintManager oplusFingerprintManager) {
        this.oplusFingerprintManager = oplusFingerprintManager;
    }

    public final void setPhoneState(int i) {
        this.phoneState = i;
    }

    public final void setScreenTurnedOff(boolean z) {
        this.screenTurnedOff = z;
    }

    public final void setStopReason(String str) {
        this.stopReason = str;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("checkFpMode, ", str, "BaseFpControl-->", "SystemUi--Keyguard");
        }
    }
}
