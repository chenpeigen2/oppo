package com.oplus.keyguard.security.view;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.widget.TextView;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardVibratorHelper;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitcher;
import com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView;
import com.oplus.keyguard.security.widget.EditInputWidget;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.keyguard.presentation.wrapper.PresentationLockoutManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusKeyguardAbsKeyInputViewController extends OplusKeyguardInputViewController implements OplusLockPatternChecker.OnCheckCallback {
    public static final Companion Companion = new Companion();
    public static final String KEYGUARD_QUICK_UNLOCK = "keyguard_quick_unlock";
    public static final String TAG = "OplusKeyguardAbsKeyInputViewController";
    private CountDownTimer countdownTimer;
    public boolean dismissing;
    private EditInputWidget editInputWidget;
    private final EmergencyButtonController.EmergencyButtonCallback emergencyButtonCallback;
    private final EmergencyButtonController emergencyButtonController;
    private final FalsingCollector falsingCollector;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy keyguardVerifyManagerLazy;
    private final LockPatternUtils lockPatternUtils;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final Lazy oplusKeyguardVibratorHelperLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKeyguardAbsKeyInputViewController(OplusKeyguardAbsKeyInputView oplusKeyguardAbsKeyInputView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardAbsKeyInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.falsingCollector = falsingCollector;
        this.emergencyButtonController = emergencyButtonController;
        this.keyguardVerifyManagerLazy = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.oplusKeyguardVibratorHelperLazy = lazy4;
        OplusKeyguardAbsKeyInputViewController$emergencyButtonCallback$1 oplusKeyguardAbsKeyInputViewController$emergencyButtonCallback$1 = new OplusKeyguardAbsKeyInputViewController$emergencyButtonCallback$1();
        oplusKeyguardAbsKeyInputViewController$emergencyButtonCallback$1.$keyguardSecurityCallback = keyguardSecurityCallback;
        VarHandle.storeStoreFence();
        this.emergencyButtonCallback = oplusKeyguardAbsKeyInputViewController$emergencyButtonCallback$1;
        this.editInputWidget = (EditInputWidget) oplusKeyguardAbsKeyInputView.findViewById(R.id.securityEditInputWidget);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public final int getChildSpecialMessageResId(int i) {
        if (i == R.string.keyguard_unlock_face_forbidden_password) {
            return R.string.keyguard_unlock_face_forbidden_password;
        }
        if (i == R.string.keyguard_unlock_face_forbidden_password_slide_up_fingerprint) {
            return R.string.keyguard_unlock_face_forbidden_password_slide_up_fingerprint;
        }
        if (i == R.string.keyguard_unlock_face_forbidden_password_fingerprint) {
            return R.string.keyguard_unlock_face_forbidden_password_fingerprint;
        }
        if (i == R.string.keyguard_unlock_use_finger_password) {
            return R.string.keyguard_unlock_use_finger_password;
        }
        if (i == R.string.keyguard_unlock_with_password_user_security) {
            return R.string.keyguard_unlock_with_password_user_security;
        }
        if (i == R.string.keyguard_unlock_with_password) {
            return R.string.keyguard_unlock_with_password;
        }
        if (i == R.string.keyguard_unlock_face_palm_forbidden_password_slide_up_fingerprint) {
            return R.string.keyguard_unlock_face_palm_forbidden_password_slide_up_fingerprint;
        }
        if (i == R.string.keyguard_unlock_palm_forbidden_password_slide_up_fingerprint) {
            return R.string.keyguard_unlock_palm_forbidden_password_slide_up_fingerprint;
        }
        if (i == R.string.keyguard_unlock_palm_forbidden_password) {
            return R.string.keyguard_unlock_palm_forbidden_password;
        }
        if (i == R.string.keyguard_unlock_face_palm_forbidden_password) {
            return R.string.keyguard_unlock_face_palm_forbidden_password;
        }
        return 0;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public Context getContext() {
        return super.getContext();
    }

    public final EditInputWidget getEditInputWidget() {
        return this.editInputWidget;
    }

    public abstract LockscreenCredential getEnteredCredential();

    public int getEntryLength() {
        CharSequence entry;
        EditInputWidget editInputWidget = this.editInputWidget;
        if (editInputWidget == null || (entry = editInputWidget.getEntry()) == null) {
            return 0;
        }
        return entry.length();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        int initialMessageResId = super.getInitialMessageResId();
        return initialMessageResId == 0 ? R.string.keyguard_unlock_with_password : initialMessageResId;
    }

    public final LockPatternUtils getLockPatternUtils() {
        return this.lockPatternUtils;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void handleAttemptLockout(final int i, Duration duration, boolean z, boolean z2) {
        if (i == 1 || ((i == 3 || i == 2) && OlockStateUtil.INSTANCE.getSafeModeEnable())) {
            ((OplusKeyguardAbsKeyInputView) this.mView).setPasswordEntryEnabled(false, true);
            if (z2 && OlockStateUtil.INSTANCE.getSafeModeEnable()) {
                OplusKsSwitcher switcher = getSwitcher();
                if (switcher != null) {
                    switcher.enterState(OplusKsState.STATE_OLOCK, z);
                }
            } else {
                OplusKsSwitcher switcher2 = getSwitcher();
                if (switcher2 != null) {
                    switcher2.enterState(OplusKsState.STATE_LOCKOUT, z);
                }
            }
        }
        PresentationLockoutManager.INSTANCE.getClass();
        PresentationLockoutManager.handleAttemptLockout();
        CountDownTimer countDownTimer = this.countdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countdownTimer = null;
        final TextView textView = (TextView) this.mView.findViewById(R.id.secure_lock_device_tips);
        if (i == 1 && textView != null) {
            textView.setVisibility(8);
        }
        this.countdownTimer = new CountDownTimer((((long) Math.ceil((duration.toMillis() - SystemClock.elapsedRealtime()) / 1000.0d)) * 1000) + 150) { // from class: com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController.handleAttemptLockout.1
            @Override // android.os.CountDownTimer
            public final void onFinish() throws Resources.NotFoundException {
                OplusKsSwitcher switcher3;
                KgdLogUtil.i(OplusKeyguardAbsKeyInputViewController.TAG, "End of punishment");
                this.countdownTimer = null;
                OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
                olockStateUtil.setLockoutMode(0);
                if (olockStateUtil.getSafeModeEnable()) {
                    this.resetState$1();
                    OplusKsSwitcher switcher4 = this.getSwitcher();
                    if (switcher4 != null && switcher4.isStateLockout() && (switcher3 = this.getSwitcher()) != null) {
                        switcher3.enterState(OplusKsState.STATE_NORMAL, true);
                    }
                    this.getLockPatternUtils().requireStrongAuth(1, this.mSelectedUserInteractor.getSelectedUserId());
                } else if (i == 1) {
                    this.resetState$1();
                    OplusKsSwitcher switcher5 = this.getSwitcher();
                    if (switcher5 != null) {
                        switcher5.enterState(OplusKsState.STATE_NORMAL, true);
                    }
                }
                TextView textView2 = textView;
                if (textView2 != null) {
                    textView2.setVisibility((!this.keyguardUpdateMonitor.getIsSecureLockDeviceEnabled() || olockStateUtil.getSafeModeEnable()) ? 8 : 0);
                }
                this.displayDefaultSecurityMessage(true);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
            @Override // android.os.CountDownTimer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onTick(long r5) {
                /*
                    r4 = this;
                    double r5 = (double) r5
                    r0 = 4652007308841189376(0x408f400000000000, double:1000.0)
                    double r5 = r5 / r0
                    int r5 = kotlin.math.MathKt.roundToInt(r5)
                    if (r5 > 0) goto Lf
                    goto Lb3
                Lf:
                    com.android.systemui.statusbar.OlockStateUtil r6 = com.android.systemui.statusbar.OlockStateUtil.INSTANCE
                    int r0 = r1
                    r6.setLockoutMode(r0)
                    boolean r6 = r6.getSafeModeEnable()
                    r0 = 1
                    if (r6 == 0) goto L21
                    r6 = 2131820558(0x7f11000e, float:1.9273834E38)
                    goto L73
                L21:
                    int r6 = r1
                    if (r6 == r0) goto L70
                    com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController r1 = r2
                    r2 = 2131820554(0x7f11000a, float:1.9273826E38)
                    r3 = 2
                    if (r6 == r3) goto L53
                    com.android.keyguard.KeyguardUpdateMonitor r6 = com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController.access$getKeyguardUpdateMonitor$p(r1)
                    int r1 = com.android.keyguard.KeyguardUpdateMonitor.getCurrentUser()
                    boolean r6 = r6.isUnlockWithFingerprintPossible(r1)
                    if (r6 == 0) goto L4f
                    com.oplus.systemui.biometrics.finger.FingerSwitchHelper$Companion r6 = com.oplus.systemui.biometrics.finger.FingerSwitchHelper.Companion
                    com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController r1 = r2
                    android.content.Context r1 = r1.getContext()
                    com.oplus.systemui.biometrics.finger.FingerSwitchHelper r6 = r6.getInstance(r1)
                    boolean r6 = r6.isFingerprintUnlockEnable()
                    if (r6 == 0) goto L4f
                L4d:
                    r6 = r2
                    goto L73
                L4f:
                    r6 = 2131820553(0x7f110009, float:1.9273824E38)
                    goto L73
                L53:
                    boolean r6 = r1.isFaceUnlockPossible()
                    boolean r1 = com.oplus.keyguard.security.view.OplusKeyguardInputViewController.isPalmUnlockPossible()
                    if (r6 == 0) goto L63
                    if (r1 == 0) goto L63
                    r6 = 2131820555(0x7f11000b, float:1.9273828E38)
                    goto L73
                L63:
                    if (r1 == 0) goto L69
                    r6 = 2131820557(0x7f11000d, float:1.9273832E38)
                    goto L73
                L69:
                    if (r6 == 0) goto L6c
                    goto L4d
                L6c:
                    r6 = 2131820556(0x7f11000c, float:1.927383E38)
                    goto L73
                L70:
                    r6 = 2131820559(0x7f11000f, float:1.9273836E38)
                L73:
                    com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController r1 = r2
                    com.android.keyguard.KeyguardMessageAreaController r1 = r1.getMessageAreaController()
                    if (r1 == 0) goto Lb3
                    com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController r2 = r2
                    com.android.keyguard.KeyguardUpdateMonitor r2 = com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController.access$getKeyguardUpdateMonitor$p(r2)
                    boolean r2 = r2.getIsSecureLockDeviceEnabled()
                    if (r2 == 0) goto L9b
                    int r2 = r1
                    if (r2 == r0) goto L9b
                    com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController r4 = r2
                    android.view.View r4 = r4.mView
                    android.content.res.Resources r4 = r4.getResources()
                    r5 = 2131955276(0x7f130e4c, float:1.9547075E38)
                    java.lang.String r4 = r4.getString(r5)
                    goto Laf
                L9b:
                    com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController r4 = r2
                    android.view.View r4 = r4.mView
                    android.content.res.Resources r4 = r4.getResources()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                    java.lang.Object[] r0 = new java.lang.Object[]{r0}
                    java.lang.String r4 = r4.getQuantityString(r6, r5, r0)
                Laf:
                    r5 = 0
                    r1.setOplusBouncerMessage(r5, r4, r5)
                Lb3:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController.AnonymousClass1.onTick(long):void");
            }
        }.start();
    }

    public boolean isAutoConfirmation() {
        int systemIntValue = MultiUserContentHelper.Companion.getSystemIntValue(getContext(), "keyguard_quick_unlock", 0);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(systemIntValue, "onEntryChanged, autoConfirm=", "OplusKeyguardAbsKeyInputViewController-->", "SystemUi--Keyguard");
        }
        return systemIntValue != 0;
    }

    public void onNumberClick(int i) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        onUserInput();
    }

    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onPasswordChecked userId: ", i, ", matched: ", ", timeoutMs: ", z);
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i2, ", isValidPassword: ", " isDuplicate：", sbM, z2);
        OplusChargeAnimController$$ExternalSyntheticOutline0.m(TAG, sbM, z3);
        KeyguardSecurityStatistic.INSTANCE.sendOnPasswordChecked(getContext(), z, getSecurityMode());
        if (!z) {
            ((OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get()).vibrateLongWhenVerifyFail();
            if (z2) {
                getKeyguardSecurityCallback().reportUnlockAttempt(i, Duration.ZERO, false, z3);
                if (i2 > 0) {
                    Duration lockoutEndTime = this.lockPatternUtils.getLockoutEndTime(i);
                    lockoutEndTime.getClass();
                    OplusKeyguardInputViewController.handleAttemptLockout$default(this, 1, lockoutEndTime, 12);
                    OplusFindPhoneBroadcastMediator.Companion.getInstance(getContext()).onPasswordLocked(this.lockPatternUtils.getCurrentFailedPasswordAttempts(i), i2);
                } else {
                    KeyguardMessageAreaController messageAreaController = getMessageAreaController();
                    if (messageAreaController != null) {
                        messageAreaController.setOplusBouncerMessage(2, getFailMessage(z3 ? R.string.keyguard_security_duplicate_tips_password : R.string.keyguard_security_wrong_tips), false);
                    }
                }
            }
            if (i2 == 0 && OlockStateUtil.INSTANCE.getLockoutMode() != 1) {
                OplusKeyguardAbsKeyInputView oplusKeyguardAbsKeyInputView = (OplusKeyguardAbsKeyInputView) this.mView;
                OplusKeyguardAbsKeyInputView.Companion companion = OplusKeyguardAbsKeyInputView.Companion;
                oplusKeyguardAbsKeyInputView.setPasswordEntryEnabled(true, false);
            }
            ((OplusKeyguardAbsKeyInputView) this.mView).resetPasswordText(true, false, WrongAnimationType.PASSWORD);
            return;
        }
        ((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).setKeyguardDoneType(2, i);
        OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
        if (olockStateUtil.getSafeModeEnable()) {
            olockStateUtil.setNeedShowFingerprint(true);
            if (i2 == 0) {
                OplusKeyguardAbsKeyInputView oplusKeyguardAbsKeyInputView2 = (OplusKeyguardAbsKeyInputView) this.mView;
                OplusKeyguardAbsKeyInputView.Companion companion2 = OplusKeyguardAbsKeyInputView.Companion;
                oplusKeyguardAbsKeyInputView2.setPasswordEntryEnabled(true, false);
            }
            ((OplusKeyguardAbsKeyInputView) this.mView).resetPasswordText(false, false, WrongAnimationType.PASSWORD);
            this.lockPatternUtils.requireStrongAuth(0, i);
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVerifyManager().setNeedVerifyPwdWhenSysRebooted(false);
            return;
        }
        getKeyguardSecurityCallback().reportUnlockAttempt(i, Duration.ZERO, true, false);
        boolean z4 = KeyguardUpdateMonitor.getCurrentUser() == 0 && i == OplusMultiUserManager.getInstance().getMultiSystemUserId();
        boolean z5 = KeyguardUpdateMonitor.getCurrentUser() == OplusMultiUserManager.getInstance().getMultiSystemUserId() && i == 0;
        boolean z6 = i == OsBinderCacheUtils.getStudySpaceUserId();
        if (KeyguardUpdateMonitor.getCurrentUser() == i || z4 || z5 || z6) {
            this.dismissing = true;
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().upgradeGraffitiThemeIfNeeded();
            getKeyguardSecurityCallback().dismiss(i, getSecurityMode());
            getChecker().postRpmbCheckTask();
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public void onPause() {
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
        OplusKsSwitcher switcher;
        this.mPaused = false;
        this.dismissing = false;
        ((OplusKeyguardAbsKeyInputView) this.mView).resetPasswordText(false, false, WrongAnimationType.PASSWORD);
        Duration lockoutEndTime = this.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser());
        if (lockoutEndTime.isPositive() || !this.keyguardUpdateMonitor.isFingerprintSupported()) {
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
        KgdLogUtil.i(TAG, "onResume deadline: " + lockoutEndTime);
        if (shouldLockout(lockoutEndTime.toMillis())) {
            handleAttemptLockout(i2, lockoutEndTime, false, true);
            return;
        }
        OlockStateUtil.INSTANCE.setLockoutMode(0);
        displayDefaultSecurityMessage(false);
        resetState$1();
        OplusKsSwitcher switcher2 = getSwitcher();
        if (switcher2 == null || !switcher2.isStateLockout() || (switcher = getSwitcher()) == null) {
            return;
        }
        switcher.enterState(OplusKsState.STATE_NORMAL, false);
    }

    public final void onUserInput() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        CharSequence entry;
        this.falsingCollector.updateFalseConfidence(FalsingClassifier.Result.passed(0.6d));
        getKeyguardSecurityCallback().userActivity();
        getKeyguardSecurityCallback().onUserInput();
        if (isAutoConfirmation()) {
            int numericPwdLength = KeyguardPasswordUtils.getNumericPwdLength(getContext(), KeyguardUpdateMonitor.getCurrentUser());
            OplusLockIconView$$ExternalSyntheticOutline0.m(numericPwdLength, "startCheckPassword, passwordLength=", TAG);
            EditInputWidget editInputWidget = this.editInputWidget;
            if (((editInputWidget == null || (entry = editInputWidget.getEntry()) == null) ? 0 : entry.length()) == numericPwdLength) {
                sendInputTotalTimeWhenCheckCredential(System.currentTimeMillis());
                verifyPasswordAndUnlock();
            }
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewAttached() {
        super.onViewAttached();
        this.emergencyButtonController.setEmergencyButtonCallback(this.emergencyButtonCallback);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void resetPasswordForBiometricFail(BiometricSourceType biometricSourceType) {
        if (biometricSourceType == BiometricSourceType.FACE) {
            ((OplusKeyguardAbsKeyInputView) this.mView).resetPasswordText(true, false, WrongAnimationType.FACE);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public final void resetPasswordInputState() {
        ((OplusKeyguardAbsKeyInputView) this.mView).resetPasswordText(false, false, WrongAnimationType.PASSWORD);
        resetState$1();
    }

    public abstract void resetState$1();

    public final void setEditInputWidget(EditInputWidget editInputWidget) {
        this.editInputWidget = editInputWidget;
    }

    public boolean shouldLockout(long j) {
        return j != 0;
    }

    public final void verifyPasswordAndUnlock() {
        if (this.dismissing) {
            return;
        }
        OplusKeyguardAbsKeyInputView oplusKeyguardAbsKeyInputView = (OplusKeyguardAbsKeyInputView) this.mView;
        OplusKeyguardAbsKeyInputView.Companion companion = OplusKeyguardAbsKeyInputView.Companion;
        oplusKeyguardAbsKeyInputView.setPasswordEntryEnabled(false, false);
        getChecker().checkPassword(this.lockPatternUtils, getEnteredCredential(), getContext(), this);
    }
}
