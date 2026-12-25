package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import android.hardware.biometrics.BiometricSourceType;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.OplusKeyguardVibratorHelper;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.FingerprintStateHelper;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplus.systemui.subdisplay.FakeSubDisplayUiController;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBiometricUnlockControllerExImpl extends OplusBiometricUnlockControllerEx {
    public static final Companion Companion = new Companion();
    public static final int FINGERPRINT_FAILS_TO_SHOW_BOUNCER_ATTEMPTS;
    public static final String TAG = "OplusBiometricUnlockController";
    private final Lazy clockControllerLazy;
    private final Context context;
    private final Lazy flavorManagerLazy;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy keyguardVerifyManagerLazy;
    private final Lazy keyguardViewControllerLazy;
    public int lastFpFailAttempts;
    public boolean mWakeupBouncerImmersive;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final Lazy oplusKeyguardUpdateMonitorLazy;
    private final Lazy oplusKeyguardVibratorHelperLazy;
    private final Lazy oplusPowerBlockControllerLazy;
    private final Lazy oplusSubDisplayUiControllerLazy;
    private final PowerManager powerManager;
    private final Lazy primaryBouncerInteractorLazy;
    private final ScreenLifecycle screenLifecycle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final int getFINGERPRINT_FAILS_TO_SHOW_BOUNCER_ATTEMPTS() {
            return OplusBiometricUnlockControllerExImpl.FINGERPRINT_FAILS_TO_SHOW_BOUNCER_ATTEMPTS;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.OplusBiometricUnlockControllerExImpl$onBiometricAuthenticated$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ BiometricSourceType $biometricSourceType;
        public /* synthetic */ OplusBiometricUnlockControllerExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardSecurityStatistic.INSTANCE.sendSubUnlockEvent(this.this$0.context, this.$biometricSourceType == BiometricSourceType.FINGERPRINT ? KeyguardSecurityStatistic.FINGER_TYPE : KeyguardSecurityStatistic.FACE_TYPE);
        }
    }

    static {
        FlavorTwoFeatureOption.INSTANCE.getClass();
        FINGERPRINT_FAILS_TO_SHOW_BOUNCER_ATTEMPTS = FlavorTwoFeatureOption.isFlavorTwoDeviceExp() ? 3 : 4;
    }

    public OplusBiometricUnlockControllerExImpl(Context context, ScreenLifecycle screenLifecycle, PowerManager powerManager, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10) {
        this.context = context;
        this.screenLifecycle = screenLifecycle;
        this.powerManager = powerManager;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardStateController = keyguardStateController;
        this.oplusBiometricAuthControllerLazy = lazy;
        this.oplusSubDisplayUiControllerLazy = lazy2;
        this.keyguardVerifyManagerLazy = lazy3;
        this.oplusKeyguardVibratorHelperLazy = lazy4;
        this.oplusKeyguardUpdateMonitorLazy = lazy5;
        this.keyguardViewControllerLazy = lazy6;
        this.flavorManagerLazy = lazy7;
        this.primaryBouncerInteractorLazy = lazy8;
        this.oplusPowerBlockControllerLazy = lazy9;
        this.clockControllerLazy = lazy10;
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public final void armFpTouchShowDelayIfNeeded() {
        if (this.powerManager.isInteractive()) {
            KgdLogUtil.i(TAG, "armFpTouchShowDelayIfNeeded skip, screen is interactive");
        } else {
            KgdLogUtil.i(TAG, "armFpTouchShowDelayIfNeeded armed");
            ((PrimaryBouncerInteractor) this.primaryBouncerInteractorLazy.get()).armAutomaticShowDelay(1000L, "FpTouch", "BiometricUnlockController#MODE_SHOW_BOUNCER");
        }
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public boolean getWakeupBouncerImmersive() {
        return this.mWakeupBouncerImmersive;
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public boolean handleOnBiometricAuthFailed(BiometricUnlockController biometricUnlockController) {
        showBouncerByFingerprint(false, biometricUnlockController);
        return true;
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public boolean handleOnBiometricError(BiometricSourceType biometricSourceType, BiometricUnlockController biometricUnlockController, int i) {
        if (biometricSourceType == BiometricSourceType.FINGERPRINT && i == 2000) {
            showBouncerByFingerprint(true, biometricUnlockController);
        } else if (biometricSourceType == BiometricSourceType.FACE) {
            OplusBiometricAuthController oplusBiometricAuthController = (OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get();
            int faceFailedAttempts = oplusBiometricAuthController.getFaceFailedAttempts();
            boolean z = !(oplusBiometricAuthController.getFaceLockoutAttemptDeadline() == 0 && this.keyguardUpdateMonitor.isFaceClass3()) && faceFailedAttempts % 5 == 0;
            boolean zPrimaryBouncerIsOrWillBeShowing = ((StatusBarKeyguardViewManager) ((KeyguardViewController) this.keyguardViewControllerLazy.get())).primaryBouncerIsOrWillBeShowing();
            long faceLockoutAttemptDeadline = oplusBiometricAuthController.getFaceLockoutAttemptDeadline();
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("showBouncerByFace currentFaceFailAttempts =", faceFailedAttempts, ", isFaceLockoutTimed =", ", primaryBouncerIsOrWillBeShowing =", z);
            sbM.append(zPrimaryBouncerIsOrWillBeShowing);
            sbM.append(", faceLockoutAttemptDeadline = ");
            sbM.append(faceLockoutAttemptDeadline);
            KgdLogUtil.i(TAG, sbM.toString());
            if (z && !zPrimaryBouncerIsOrWillBeShowing) {
                biometricUnlockController.startWakeAndUnlock(3, BiometricUnlockSource.FACE_SENSOR);
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public final void needWakeUpForUnlock(int i) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportFaceNoPowerBlock()) {
            if (i == 0) {
                return;
            }
        } else if (i == 0 || i == 1 || i == 5 || i == 6) {
            return;
        }
        if (KeyguardFeatureOption.isSupportUdfps() && this.keyguardUpdateMonitor.mIsDreaming) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusBiometricUnlockController-->wake up from dreaming");
            }
            this.powerManager.wakeUp(SystemClock.uptimeMillis(), 4, "android.policy:BIOMETRIC");
            return;
        }
        if (KeyguardFeatureOption.isSupportUdfps()) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusBiometricUnlockController-->wake up from screen is not on");
        }
        this.powerManager.wakeUp(SystemClock.uptimeMillis(), 4, "android.policy:BIOMETRIC");
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType) {
        ((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).setKeyguardDoneType(1, i);
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$biometricSourceType = biometricSourceType;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public final void onFaceDismissBouncer() {
        PrimaryBouncerInteractor primaryBouncerInteractor = (PrimaryBouncerInteractor) this.primaryBouncerInteractorLazy.get();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
        if (keyguardStateControllerImpl.mShowing && !keyguardStateControllerImpl.mOccluded && this.keyguardUpdateMonitor.mDeviceInteractive && primaryBouncerInteractor.isBouncerShowing() && !primaryBouncerInteractor.isScrimmed() && primaryBouncerInteractor.isInTransit() && primaryBouncerInteractor.panelMovingToShow && !primaryBouncerInteractor.isAnimatingAway()) {
            ((KeyguardStyleClockControllerImpl) this.clockControllerLazy.get()).beginFaceBouncerClockFade();
        }
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public void onSideFpTouch(boolean z, BiometricUnlockController biometricUnlockController) {
        if (z) {
            if (this.keyguardUpdateMonitor.isKeyguardVisible$1() || OplusSceneModeObserver.Companion.getInstance(this.context).isInBrickMode || this.keyguardUpdateMonitor.getIsSecureLockDeviceEnabled()) {
                boolean z2 = ((KeyguardStateControllerImpl) this.keyguardStateController).mCanDismissLockScreen;
                ScreenLifecycle screenLifecycle = this.screenLifecycle;
                if (z2) {
                    if (screenLifecycle.getScreenState() == 2 || FingerSwitchHelper.Companion.getInstance(this.context).mSideFpUnlockMode != 0) {
                        return;
                    }
                    this.powerManager.wakeUp(SystemClock.uptimeMillis(), 4, "android.policy:FpTouch");
                    return;
                }
                if (screenLifecycle.getScreenState() == 2) {
                    if (((KeyguardStateControllerImpl) this.keyguardStateController).mPrimaryBouncerShowing) {
                        return;
                    }
                    biometricUnlockController.startWakeAndUnlock(3, BiometricUnlockSource.FINGERPRINT_SENSOR);
                    ((FakeSubDisplayUiController) this.oplusSubDisplayUiControllerLazy.get()).requestKeyguardOnHomeCard();
                    return;
                }
                if (FingerSwitchHelper.Companion.getInstance(this.context).mSideFpUnlockMode == 0) {
                    armFpTouchShowDelayIfNeeded();
                    biometricUnlockController.startWakeAndUnlock(3, BiometricUnlockSource.FINGERPRINT_SENSOR);
                    ((FakeSubDisplayUiController) this.oplusSubDisplayUiControllerLazy.get()).requestKeyguardOnHomeCard();
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public final void resetMode() {
        ((OplusFlavorManager) this.flavorManagerLazy.get()).getPalmUnlockController().resetMode();
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public void setWakeupBouncerImmersive(boolean z) {
        this.mWakeupBouncerImmersive = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showBouncerByFingerprint(boolean r21, com.android.systemui.statusbar.phone.BiometricUnlockController r22) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.OplusBiometricUnlockControllerExImpl.showBouncerByFingerprint(boolean, com.android.systemui.statusbar.phone.BiometricUnlockController):void");
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public final void vibrateError(boolean z, boolean z2) {
        if (z && ((OplusFlavorManager) this.flavorManagerLazy.get()).getPalmUnlockController().shouldFilterOutAuthVibrate()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusBiometricUnlockController-->vibrateError() called with: shouldFilterOutAuthVibrate ...");
                return;
            }
            return;
        }
        if (!z2) {
            if (((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) {
                ((OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get()).vibrateLongWhenVerifyFail();
                return;
            }
            return;
        }
        FingerprintStateHelper companion = FingerprintStateHelper.Companion.getInstance(this.context);
        KeyguardFeatureOption.INSTANCE.getClass();
        if (((KeyguardFeatureOption.isSupportUdfps() || !(companion.isLockLater || companion.isPendingLock)) && !((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) || this.keyguardUpdateMonitor.getIsFaceAuthenticated() || this.keyguardUpdateMonitor.isFingerprintAuthenticated()) {
            return;
        }
        ((OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get()).vibrateLongWhenVerifyFail();
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public final void vibrateShort() {
        ((OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get()).vibrateShortWhenVerify();
    }

    @Override // com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx
    public final void vibrateSuccess() {
        ((OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get()).vibrateShortWhenVerify();
    }
}
