package com.oplus.systemui.subdisplay.security;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.keyguard.OplusKeyguardVibratorHelper;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.security.view.OplusKeyguardInputViewController;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.subdisplay.SubDisplayUiController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.time.Duration;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusSubDisplayKeyguardInputViewController extends OplusKeyguardInputViewController implements OplusLockPatternChecker.OnCheckCallback {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusSubDisplayKeyguardInputViewController";
    private CountDownTimer countdownTimer;
    public boolean dismissing;
    private final EmergencyButtonController emergencyButtonController;
    private final FalsingCollector falsingCollector;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy keyguardVerifyManagerLazy;
    private final LockPatternUtils lockPatternUtils;
    public int lockStateForSubDisplay;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final Lazy oplusKeyguardVibratorHelperLazy;
    private final KeyguardSecurityCallback subDisplaySecurityCallback;
    private final SubDisplayUiController subDisplayUiController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusSubDisplayKeyguardInputViewController(OplusSubDisplayKeyguardInputView oplusSubDisplayKeyguardInputView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, SubDisplayUiController subDisplayUiController, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusSubDisplayKeyguardInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.falsingCollector = falsingCollector;
        this.emergencyButtonController = emergencyButtonController;
        this.keyguardVerifyManagerLazy = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.subDisplayUiController = subDisplayUiController;
        this.oplusKeyguardVibratorHelperLazy = lazy4;
        this.subDisplaySecurityCallback = keyguardSecurityCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLockRemainingForSubDisplay(int i) {
        int i2 = this.lockStateForSubDisplay;
        SubDisplayUiController subDisplayUiController = this.subDisplayUiController;
        subDisplayUiController.getClass();
        int i3 = i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? 12 : 16 : 15 : 14 : 13;
        Bundle bundle = new Bundle();
        bundle.putInt("count_down_state", i3);
        bundle.putInt("count_down_time", i);
        subDisplayUiController.sendMessage(4, bundle, false);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public Context getContext() {
        return super.getContext();
    }

    public final boolean getDismissing() {
        return this.dismissing;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        return 0;
    }

    public final LockPatternUtils getLockPatternUtils() {
        return this.lockPatternUtils;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void handleAttemptLockout(final int i, Duration duration, boolean z, boolean z2) {
        if (i == 1) {
            ((OplusSubDisplayKeyguardInputView) this.mView).setPasswordEntryEnabled(false, true);
        }
        CountDownTimer countDownTimer = this.countdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countdownTimer = null;
        this.countdownTimer = new CountDownTimer((duration.toMillis() - SystemClock.elapsedRealtime()) + 150) { // from class: com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputViewController.handleAttemptLockout.1
            @Override // android.os.CountDownTimer
            public final void onFinish() {
                OplusSubDisplayKeyguardInputViewController.this.countdownTimer = null;
                if (i == 1) {
                    OplusSubDisplayKeyguardInputViewController.this.resetState$1();
                }
                OplusSubDisplayKeyguardInputViewController oplusSubDisplayKeyguardInputViewController = OplusSubDisplayKeyguardInputViewController.this;
                oplusSubDisplayKeyguardInputViewController.lockStateForSubDisplay = 0;
                oplusSubDisplayKeyguardInputViewController.setLockRemainingForSubDisplay(0);
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                int iRoundToInt = MathKt.roundToInt(j / 1000.0d);
                if (iRoundToInt <= 0) {
                    return;
                }
                OplusSubDisplayKeyguardInputViewController oplusSubDisplayKeyguardInputViewController = OplusSubDisplayKeyguardInputViewController.this;
                oplusSubDisplayKeyguardInputViewController.lockStateForSubDisplay = 1;
                int i2 = i;
                if (i2 == 2) {
                    oplusSubDisplayKeyguardInputViewController.lockStateForSubDisplay = (oplusSubDisplayKeyguardInputViewController.keyguardUpdateMonitor.isFaceEnrolled() && FaceSwitchHelper.getInstance(OplusSubDisplayKeyguardInputViewController.this.getContext()).mFaceUnlockEnable) ? 4 : 2;
                } else if (i2 == 3) {
                    oplusSubDisplayKeyguardInputViewController.lockStateForSubDisplay = (oplusSubDisplayKeyguardInputViewController.keyguardUpdateMonitor.isUnlockWithFingerprintPossible(KeyguardUpdateMonitor.getCurrentUser()) && FingerSwitchHelper.Companion.getInstance(OplusSubDisplayKeyguardInputViewController.this.getContext()).isFingerprintUnlockEnable()) ? 4 : 3;
                }
                OplusSubDisplayKeyguardInputViewController.this.setLockRemainingForSubDisplay(iRoundToInt);
            }
        }.start();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public final boolean needPauseOnViewDetached() {
        return !OplusSubDisplayUtils.Companion.getInstance(getContext()).getSubDisplayShow();
    }

    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onPasswordChecked userId: ", i, ", matched: ", ", timeoutMs: ", z);
        sbM.append(i2);
        sbM.append(", isValidPassword: ");
        sbM.append(z2);
        KgdLogUtil.i(TAG, sbM.toString());
        KeyguardSecurityStatistic.INSTANCE.sendOnPasswordChecked(getContext(), z, getSecurityMode());
        if (!z) {
            ((OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get()).vibrateLongWhenVerifyFail();
            if (z2) {
                this.subDisplaySecurityCallback.reportUnlockAttempt(i, Duration.ofMillis(i2), false, false);
                if (i2 > 0) {
                    Duration lockoutEndTime = this.lockPatternUtils.getLockoutEndTime(i);
                    lockoutEndTime.getClass();
                    OplusKeyguardInputViewController.handleAttemptLockout$default(this, 1, lockoutEndTime, 12);
                    OplusFindPhoneBroadcastMediator.Companion.getInstance(getContext()).onPasswordLocked(this.lockPatternUtils.getCurrentFailedPasswordAttempts(i), i2);
                }
            }
            if (i2 == 0) {
                OplusSubDisplayKeyguardInputView oplusSubDisplayKeyguardInputView = (OplusSubDisplayKeyguardInputView) this.mView;
                int i3 = OplusSubDisplayKeyguardInputView.$r8$clinit;
                oplusSubDisplayKeyguardInputView.setPasswordEntryEnabled(true, false);
                return;
            }
            return;
        }
        ((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).setKeyguardDoneType(2, i);
        this.subDisplaySecurityCallback.reportUnlockAttempt(i, Duration.ZERO, true, false);
        boolean z4 = KeyguardUpdateMonitor.getCurrentUser() == 0 && i == OplusMultiUserManager.getInstance().getMultiSystemUserId();
        boolean z5 = KeyguardUpdateMonitor.getCurrentUser() == OplusMultiUserManager.getInstance().getMultiSystemUserId() && i == 0;
        boolean z6 = i == OsBinderCacheUtils.getStudySpaceUserId();
        if (KeyguardUpdateMonitor.getCurrentUser() == i || z4 || z5 || z6) {
            this.dismissing = true;
            this.subDisplaySecurityCallback.dismiss(i, getSecurityMode());
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().upgradeGraffitiThemeIfNeeded();
            getChecker().postRpmbCheckTask();
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onPause() {
        super.onPause();
        CountDownTimer countDownTimer = this.countdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countdownTimer = null;
        getChecker().clearCheckCredentialTask();
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void onResume(int i) {
        int i2;
        this.mPaused = false;
        this.dismissing = false;
        Duration lockoutEndTime = this.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser());
        if (lockoutEndTime.isPositive()) {
            i2 = 1;
        } else {
            lockoutEndTime = Duration.ofMillis(((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).getFpLockoutAttemptDeadline());
            i2 = 2;
        }
        if (!lockoutEndTime.isPositive()) {
            this.keyguardUpdateMonitor.getClass();
            lockoutEndTime = !this.keyguardUpdateMonitor.isFaceClass3() ? Duration.ZERO : Duration.ofMillis(((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).getFaceLockoutAttemptDeadline());
            lockoutEndTime.getClass();
            i2 = 3;
        }
        if (lockoutEndTime.isZero()) {
            resetState$1();
        } else {
            OplusKeyguardInputViewController.handleAttemptLockout$default(this, i2, lockoutEndTime, 8);
        }
    }

    public void resetState$1() {
        OplusSubDisplayKeyguardInputView oplusSubDisplayKeyguardInputView = (OplusSubDisplayKeyguardInputView) this.mView;
        int i = OplusSubDisplayKeyguardInputView.$r8$clinit;
        oplusSubDisplayKeyguardInputView.setPasswordEntryEnabled(true, false);
    }

    public final void setDismissing(boolean z) {
        this.dismissing = z;
    }
}
