package com.oplus.systemui.keyguard.presentation.controller;

import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.ViewMediatorCallback;
import com.android.systemui.R;
import com.android.systemui.util.ViewController;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.anim.OplusKsSwitcher;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.security.view.OplusBouncerKeyguardMessageArea;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.keyguard.OplusExtPromptController;
import com.oplus.systemui.keyguard.presentation.view.PresentationDefaultInputView;
import com.oplus.systemui.keyguard.presentation.view.PresentationFixedPinFourView;
import com.oplus.systemui.keyguard.presentation.view.PresentationFixedPinSixView;
import com.oplus.systemui.keyguard.presentation.view.PresentationInputView;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.presentation.view.PresentationNoneInputView;
import com.oplus.systemui.keyguard.presentation.view.PresentationPasswordView;
import com.oplus.systemui.keyguard.presentation.view.PresentationPatternView;
import com.oplus.systemui.keyguard.presentation.view.PresentationPinView;
import com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class PresentationInputViewController extends ViewController implements OplusLockPatternChecker.OnCheckCallback {
    public static final Companion Companion = new Companion();
    public static final String TAG = "PresentationInputViewController";
    private final OplusBouncerKeyguardMessageArea bouncerKeyguardMessageArea;
    private final OplusLockPatternChecker checker;
    private CountDownTimer countdownTimer;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy keyguardVerifyManagerLazy;
    private final PresentationLockIconView lockIconView;
    private final LockPatternUtils lockPatternUtils;
    private KeyguardMessageAreaController messageAreaController;
    private final KeyguardMessageAreaController.Factory messageAreaControllerFactory;
    private final KeyguardUpdateMonitorCallback monitorCallback;
    private final OplusExtPromptController oplusExtPromptController;
    private final KeyguardSecurityModelWrapper.PresentationSecurityMode securityMode;
    private final Lazy switchUserUtilLazy;
    private final kotlin.Lazy switcher$delegate;
    private final ViewMediatorCallback viewMediatorCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Factory {
        private final KeyguardUpdateMonitor keyguardUpdateMonitor;
        private final Lazy keyguardVerifyManagerLazy;
        private final LockPatternUtils lockPatternUtils;
        private final KeyguardMessageAreaController.Factory messageAreaControllerFactory;
        private final OplusExtPromptController oplusExtPromptController;
        private final Lazy switchUserUtilLazy;
        private final ViewMediatorCallback viewMediatorCallback;

        public Factory(KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, Lazy lazy, Lazy lazy2, ViewMediatorCallback viewMediatorCallback, KeyguardMessageAreaController.Factory factory, OplusExtPromptController oplusExtPromptController) {
            this.keyguardUpdateMonitor = keyguardUpdateMonitor;
            this.lockPatternUtils = lockPatternUtils;
            this.keyguardVerifyManagerLazy = lazy;
            this.switchUserUtilLazy = lazy2;
            this.viewMediatorCallback = viewMediatorCallback;
            this.messageAreaControllerFactory = factory;
            this.oplusExtPromptController = oplusExtPromptController;
        }

        public final PresentationInputViewController create(PresentationInputView presentationInputView, KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode, PresentationLockIconView presentationLockIconView) {
            if (presentationInputView instanceof PresentationFixedPinSixView) {
                return new PresentationFixedPinSixViewController((PresentationFixedPinSixView) presentationInputView, presentationSecurityMode, this.keyguardVerifyManagerLazy, this.switchUserUtilLazy, this.keyguardUpdateMonitor, this.lockPatternUtils, this.viewMediatorCallback, this.messageAreaControllerFactory, this.oplusExtPromptController, presentationLockIconView);
            }
            if (presentationInputView instanceof PresentationFixedPinFourView) {
                return new PresentationFixedPinFourViewController((PresentationFixedPinFourView) presentationInputView, presentationSecurityMode, this.keyguardVerifyManagerLazy, this.switchUserUtilLazy, this.keyguardUpdateMonitor, this.lockPatternUtils, this.viewMediatorCallback, this.messageAreaControllerFactory, this.oplusExtPromptController, presentationLockIconView);
            }
            if (presentationInputView instanceof PresentationDefaultInputView) {
                return new PresentationDefaultInputViewController((PresentationDefaultInputView) presentationInputView, presentationSecurityMode, this.keyguardVerifyManagerLazy, this.switchUserUtilLazy, this.keyguardUpdateMonitor, this.lockPatternUtils, this.viewMediatorCallback, this.messageAreaControllerFactory, this.oplusExtPromptController, presentationLockIconView);
            }
            if (presentationInputView instanceof PresentationNoneInputView) {
                return new PresentationNoneInputViewController((PresentationNoneInputView) presentationInputView, presentationSecurityMode, this.keyguardVerifyManagerLazy, this.switchUserUtilLazy, this.keyguardUpdateMonitor, this.lockPatternUtils, this.viewMediatorCallback, this.messageAreaControllerFactory, this.oplusExtPromptController, presentationLockIconView);
            }
            if (presentationInputView instanceof PresentationPatternView) {
                return new PresentationPatternViewController((PresentationPatternView) presentationInputView, presentationSecurityMode, this.keyguardVerifyManagerLazy, this.switchUserUtilLazy, this.keyguardUpdateMonitor, this.lockPatternUtils, this.viewMediatorCallback, this.messageAreaControllerFactory, this.oplusExtPromptController, presentationLockIconView);
            }
            if (presentationInputView instanceof PresentationPinView) {
                return new PresentationPinViewController((PresentationPinView) presentationInputView, presentationSecurityMode, this.keyguardVerifyManagerLazy, this.switchUserUtilLazy, this.keyguardUpdateMonitor, this.lockPatternUtils, this.viewMediatorCallback, this.messageAreaControllerFactory, this.oplusExtPromptController, presentationLockIconView);
            }
            if (presentationInputView instanceof PresentationPasswordView) {
                return new PresentationPasswordViewController((PresentationPasswordView) presentationInputView, presentationSecurityMode, this.keyguardVerifyManagerLazy, this.switchUserUtilLazy, this.keyguardUpdateMonitor, this.lockPatternUtils, this.viewMediatorCallback, this.messageAreaControllerFactory, this.oplusExtPromptController, presentationLockIconView);
            }
            throw new UnsupportedOperationException("Unable to find controller for " + presentationInputView);
        }
    }

    public PresentationInputViewController(PresentationInputView presentationInputView, KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode, Lazy lazy, Lazy lazy2, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, ViewMediatorCallback viewMediatorCallback, KeyguardMessageAreaController.Factory factory, OplusExtPromptController oplusExtPromptController, PresentationLockIconView presentationLockIconView) {
        super(presentationInputView);
        this.securityMode = presentationSecurityMode;
        this.keyguardVerifyManagerLazy = lazy;
        this.switchUserUtilLazy = lazy2;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.lockPatternUtils = lockPatternUtils;
        this.viewMediatorCallback = viewMediatorCallback;
        this.messageAreaControllerFactory = factory;
        this.oplusExtPromptController = oplusExtPromptController;
        this.lockIconView = presentationLockIconView;
        this.bouncerKeyguardMessageArea = (OplusBouncerKeyguardMessageArea) presentationInputView.findViewById(R.id.keyguardMessageWidget);
        this.checker = new OplusLockPatternChecker(presentationSecurityMode.getValue(), lazy, lazy2, keyguardUpdateMonitor);
        PresentationInputViewController$monitorCallback$1 presentationInputViewController$monitorCallback$1 = new PresentationInputViewController$monitorCallback$1();
        presentationInputViewController$monitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.monitorCallback = presentationInputViewController$monitorCallback$1;
        PresentationInputViewController$$ExternalSyntheticLambda0 presentationInputViewController$$ExternalSyntheticLambda0 = new PresentationInputViewController$$ExternalSyntheticLambda0();
        presentationInputViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.switcher$delegate = LazyKt__LazyJVMKt.lazy(presentationInputViewController$$ExternalSyntheticLambda0);
    }

    private final int getStrongAuthTimeOutMessageResId() {
        return ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).hasMultiSystemUser() ? OplusMultiUserManager.getInstance().isMultiSystemUserId(KeyguardUpdateMonitor.getCurrentUser()) ? R.string.keyguard_sub_strong_auth_timeout_title : R.string.keyguard_main_strong_auth_timeout_title : R.string.keyguard_security_strong_auth_timeout_title;
    }

    public final void displayDefaultSecurityMessage(boolean z) {
        String string;
        KeyguardMessageAreaController keyguardMessageAreaController = this.messageAreaController;
        if (keyguardMessageAreaController != null) {
            int initialMessageResId = getInitialMessageResId();
            if (initialMessageResId == 0) {
                string = null;
            } else {
                String promptMsg = this.oplusExtPromptController.getPromptMsg(initialMessageResId);
                string = TextUtils.isEmpty(promptMsg) ? this.mView.getResources().getString(initialMessageResId) : promptMsg;
            }
            keyguardMessageAreaController.setOplusBouncerMessage(2, string, z);
        }
    }

    public final OplusBouncerKeyguardMessageArea getBouncerKeyguardMessageArea() {
        return this.bouncerKeyguardMessageArea;
    }

    public final OplusLockPatternChecker getChecker() {
        return this.checker;
    }

    public final CountDownTimer getCountdownTimer() {
        return this.countdownTimer;
    }

    public abstract LockscreenCredential getEnteredCredential();

    public String getFailMessage(int i) {
        return this.mView.getResources().getString(i);
    }

    public int getInitialMessageResId() {
        if (((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).needVerifyPwdWhenSysRebooted()) {
            return R.string.keyguard_verify_password_when_reboot;
        }
        if (((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).isStrongAuthTimeOut(KeyguardUpdateMonitor.getCurrentUser())) {
            return getStrongAuthTimeOutMessageResId();
        }
        if ((this.keyguardUpdateMonitor.getStrongAuthTracker().getStrongAuthForUser(KeyguardUpdateMonitor.getCurrentUser()) & 2) != 0) {
            return R.string.keyguard_lock_by_third_onekeylockscreen_title;
        }
        if (((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).isUnlockingWithBiometricAllowed()) {
            return 0;
        }
        return R.string.keyguard_sub_reconfirm_state_title;
    }

    public final KeyguardUpdateMonitor getKeyguardUpdateMonitor() {
        return this.keyguardUpdateMonitor;
    }

    public final Lazy getKeyguardVerifyManagerLazy() {
        return this.keyguardVerifyManagerLazy;
    }

    public final PresentationLockIconView getLockIconView() {
        return this.lockIconView;
    }

    public final LockPatternUtils getLockPatternUtils() {
        return this.lockPatternUtils;
    }

    public final KeyguardMessageAreaController getMessageAreaController() {
        return this.messageAreaController;
    }

    public final KeyguardMessageAreaController.Factory getMessageAreaControllerFactory() {
        return this.messageAreaControllerFactory;
    }

    public final KeyguardUpdateMonitorCallback getMonitorCallback() {
        return this.monitorCallback;
    }

    public final OplusExtPromptController getOplusExtPromptController() {
        return this.oplusExtPromptController;
    }

    public final KeyguardSecurityModelWrapper.PresentationSecurityMode getSecurityMode() {
        return this.securityMode;
    }

    public final Lazy getSwitchUserUtilLazy() {
        return this.switchUserUtilLazy;
    }

    public OplusKsSwitchable getSwitchable() {
        return null;
    }

    public final OplusKsSwitcher getSwitcher() {
        return (OplusKsSwitcher) this.switcher$delegate.getValue();
    }

    public final ViewMediatorCallback getViewMediatorCallback() {
        return this.viewMediatorCallback;
    }

    public void handleAttemptLockout(Duration duration, boolean z) {
        KgdLogUtil.i(TAG, "handleAttemptLockout: elapsedRealtimeDeadline=" + duration + ", animate=" + z);
        ((PresentationInputView) this.mView).setPasswordEntryEnabled(false, true);
        OplusKsSwitcher switcher = getSwitcher();
        if (switcher != null) {
            switcher.enterState(OplusKsState.STATE_LOCKOUT, z);
        }
        CountDownTimer countDownTimer = this.countdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countdownTimer = null;
        this.countdownTimer = new CountDownTimer((((long) Math.ceil((duration.toMillis() - SystemClock.elapsedRealtime()) / 1000.0d)) * 1000) + 150) { // from class: com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController.handleAttemptLockout.1
            @Override // android.os.CountDownTimer
            public final void onFinish() {
                PresentationInputViewController.this.setCountdownTimer(null);
                PresentationInputViewController.this.resetState$1();
                OplusKsSwitcher switcher2 = PresentationInputViewController.this.getSwitcher();
                if (switcher2 != null) {
                    switcher2.enterState(OplusKsState.STATE_NORMAL, true);
                }
                PresentationInputViewController.this.displayDefaultSecurityMessage(true);
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                KeyguardMessageAreaController messageAreaController;
                int iRoundToInt = MathKt.roundToInt(j / 1000.0d);
                if (iRoundToInt > 0 && (messageAreaController = PresentationInputViewController.this.getMessageAreaController()) != null) {
                    messageAreaController.setOplusBouncerMessage(0, PresentationInputViewController.this.mView.getResources().getQuantityString(R.plurals.keyguard_password_failed_attempts_countdown, iRoundToInt, Integer.valueOf(iRoundToInt)), false);
                }
            }
        }.start();
    }

    @Override // com.android.systemui.util.ViewController
    public void onInit() {
        KgdLogUtil.i(TAG, "onInit");
        OplusBouncerKeyguardMessageArea oplusBouncerKeyguardMessageArea = this.bouncerKeyguardMessageArea;
        oplusBouncerKeyguardMessageArea.setMovementMethod(ScrollingMovementMethod.getInstance());
        oplusBouncerKeyguardMessageArea.setFocusable(0);
        KeyguardMessageAreaController keyguardMessageAreaControllerCreate = this.messageAreaControllerFactory.create(oplusBouncerKeyguardMessageArea);
        this.messageAreaController = keyguardMessageAreaControllerCreate;
        keyguardMessageAreaControllerCreate.init();
        KeyguardMessageAreaController keyguardMessageAreaController = this.messageAreaController;
        if (keyguardMessageAreaController != null) {
            keyguardMessageAreaController.setIsVisible(true);
        }
        ((PresentationInputView) this.mView).resetPasswordText(false);
        Duration lockoutEndTime = this.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser());
        if (lockoutEndTime.toMillis() != 0) {
            handleAttemptLockout(lockoutEndTime, false);
        } else {
            displayDefaultSecurityMessage(false);
            resetState$1();
        }
    }

    public final void onLockout() {
        Duration lockoutEndTime = this.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser());
        if (lockoutEndTime.toMillis() != 0) {
            handleAttemptLockout(lockoutEndTime, false);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
        KgdLogUtil.i(TAG, "onViewAttached");
        this.keyguardUpdateMonitor.registerCallback(this.monitorCallback);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
        KgdLogUtil.i(TAG, "onViewDetached");
        this.keyguardUpdateMonitor.removeCallback(this.monitorCallback);
    }

    public abstract void resetState$1();

    public final void setCountdownTimer(CountDownTimer countDownTimer) {
        this.countdownTimer = countDownTimer;
    }

    public final void setMessageAreaController(KeyguardMessageAreaController keyguardMessageAreaController) {
        this.messageAreaController = keyguardMessageAreaController;
    }

    public final void startUnlockAnimation() {
        PresentationLockIconView presentationLockIconView = this.lockIconView;
        if (presentationLockIconView != null) {
            presentationLockIconView.startUnlockAnimation();
        }
    }

    public void verifyPasswordAndUnlock() {
        PresentationInputView presentationInputView = (PresentationInputView) this.mView;
        int i = PresentationInputView.$r8$clinit;
        presentationInputView.setPasswordEntryEnabled(false, false);
        KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode = this.securityMode;
        KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode2 = KeyguardSecurityModelWrapper.PresentationSecurityMode.Pattern;
        OplusLockPatternChecker oplusLockPatternChecker = this.checker;
        LockPatternUtils lockPatternUtils = this.lockPatternUtils;
        if (presentationSecurityMode == presentationSecurityMode2) {
            oplusLockPatternChecker.checkPattern(lockPatternUtils, getEnteredCredential(), getContext(), this);
        } else {
            oplusLockPatternChecker.checkPassword(lockPatternUtils, getEnteredCredential(), getContext(), this);
        }
    }
}
