package com.android.keyguard;

import android.content.res.ColorStateList;
import android.os.AsyncTask;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.util.Log;
import android.util.PluralsMessageFormatter;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.internal.widget.VerifyCredentialResponse;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.bouncer.shared.model.LockoutMessageModel;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.wrapper.LockPatternCheckerWrapper;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class KeyguardAbsKeyInputViewController extends KeyguardInputViewController {
    public CountDownTimer mCountdownTimer;
    public boolean mDismissing;
    public final AnonymousClass1 mEmergencyButtonCallback;
    public final EmergencyButtonController mEmergencyButtonController;
    public final FalsingCollector mFalsingCollector;
    public final KeyguardAbsKeyInputViewController$$ExternalSyntheticLambda1 mKeyDownListener;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final LatencyTracker mLatencyTracker;
    public final LockPatternCheckerWrapper mLockPatternChecker;
    public final LockPatternUtils mLockPatternUtils;
    public boolean mLockedOut;
    public AsyncTask mPendingLockCheck;
    public boolean mResumed;
    public final Optional mUiLatencyStatsManager;
    public final UserActivityNotifier mUserActivityNotifier;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardAbsKeyInputViewController$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements EmergencyButtonController.EmergencyButtonCallback {
        public /* synthetic */ KeyguardAbsKeyInputViewController this$0;

        @Override // com.android.keyguard.EmergencyButtonController.EmergencyButtonCallback
        public final void onEmergencyButtonClickedWhenInCall() {
            this.this$0.getKeyguardSecurityCallback().reset();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardAbsKeyInputViewController$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass3 implements LockPatternChecker.OnCheckCallback {
        public /* synthetic */ KeyguardAbsKeyInputViewController this$0;
        public /* synthetic */ LockscreenCredential val$password;
        public /* synthetic */ int val$userId;

        public final void onCancelled() {
            this.this$0.mLatencyTracker.onActionEnd(4);
            this.val$password.zeroize();
        }

        public final void onChecked(VerifyCredentialResponse verifyCredentialResponse) {
            boolean zIsMatched = verifyCredentialResponse.isMatched();
            Duration timeout = verifyCredentialResponse.getTimeout();
            boolean zIsCredAlreadyTried = verifyCredentialResponse.isCredAlreadyTried();
            this.this$0.mLatencyTracker.onActionEnd(4);
            ((KeyguardAbsKeyInputView) this.this$0.mView).setPasswordEntryInputEnabled(true);
            KeyguardAbsKeyInputViewController keyguardAbsKeyInputViewController = this.this$0;
            keyguardAbsKeyInputViewController.mPendingLockCheck = null;
            if (!zIsMatched) {
                keyguardAbsKeyInputViewController.onPasswordChecked(this.val$userId, false, timeout, true, zIsCredAlreadyTried);
            }
            this.val$password.zeroize();
        }

        public final void onEarlyMatched() {
            this.this$0.mLatencyTracker.onActionEnd(3);
            this.this$0.onPasswordChecked(this.val$userId, true, Duration.ZERO, true, false);
            this.val$password.zeroize();
        }
    }

    public KeyguardAbsKeyInputViewController(KeyguardAbsKeyInputView keyguardAbsKeyInputView, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardSecurityModel.SecurityMode securityMode, LockPatternUtils lockPatternUtils, KeyguardSecurityCallback keyguardSecurityCallback, KeyguardMessageAreaController.Factory factory, LatencyTracker latencyTracker, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer, UserActivityNotifier userActivityNotifier, LockPatternCheckerWrapper lockPatternCheckerWrapper, Optional optional) {
        super(keyguardAbsKeyInputView, securityMode, keyguardSecurityCallback, emergencyButtonController, factory, selectedUserInteractor, bouncerHapticPlayer);
        KeyguardAbsKeyInputViewController$$ExternalSyntheticLambda1 keyguardAbsKeyInputViewController$$ExternalSyntheticLambda1 = new KeyguardAbsKeyInputViewController$$ExternalSyntheticLambda1();
        keyguardAbsKeyInputViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyDownListener = keyguardAbsKeyInputViewController$$ExternalSyntheticLambda1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mEmergencyButtonCallback = anonymousClass1;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mLockPatternUtils = lockPatternUtils;
        this.mLatencyTracker = latencyTracker;
        this.mFalsingCollector = falsingCollector;
        this.mEmergencyButtonController = emergencyButtonController;
        this.mUserActivityNotifier = userActivityNotifier;
        this.mLockPatternChecker = lockPatternCheckerWrapper;
        this.mUiLatencyStatsManager = optional;
    }

    public void handleAttemptLockout(Duration duration) {
        ((KeyguardAbsKeyInputView) this.mView).setPasswordEntryEnabled(false);
        ((KeyguardAbsKeyInputView) this.mView).setPasswordEntryInputEnabled(false);
        this.mLockedOut = true;
        long jCeil = (long) Math.ceil((duration.toMillis() - SystemClock.elapsedRealtime()) / 1000.0d);
        getKeyguardSecurityCallback().onAttemptLockoutStart(jCeil);
        this.mCountdownTimer = new CountDownTimer(jCeil * 1000) { // from class: com.android.keyguard.KeyguardAbsKeyInputViewController.2
            @Override // android.os.CountDownTimer
            public final void onFinish() {
                KeyguardAbsKeyInputViewController.this.mMessageAreaController.setMessage("");
                KeyguardAbsKeyInputViewController keyguardAbsKeyInputViewController = KeyguardAbsKeyInputViewController.this;
                keyguardAbsKeyInputViewController.mLockedOut = false;
                keyguardAbsKeyInputViewController.resetState$1();
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                LockoutMessageModel lockoutMessageModelPrimaryAuthLockedOut = BouncerMessageStrings.INSTANCE.primaryAuthLockedOut(AuthenticationMethodModel.Password.INSTANCE, Math.round(j / 1000.0d));
                KeyguardAbsKeyInputViewController keyguardAbsKeyInputViewController = KeyguardAbsKeyInputViewController.this;
                keyguardAbsKeyInputViewController.mMessageAreaController.setMessage(PluralsMessageFormatter.format(((KeyguardAbsKeyInputView) keyguardAbsKeyInputViewController.mView).getResources(), lockoutMessageModelPrimaryAuthLockedOut.primaryFormatterArgs(), lockoutMessageModelPrimaryAuthLockedOut.getPrimaryMessage()), false);
            }
        }.start();
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public boolean needsInput() {
        return this instanceof KeyguardPasswordViewController;
    }

    public final void onPasswordChecked(int i, boolean z, Duration duration, boolean z2, boolean z3) {
        boolean z4 = this.mSelectedUserInteractor.getSelectedUserId() == i;
        BouncerHapticPlayer bouncerHapticPlayer = this.mBouncerHapticPlayer;
        if (!z) {
            bouncerHapticPlayer.playAuthenticationFeedback(false);
            ((KeyguardAbsKeyInputView) this.mView).resetPasswordText(true, false);
            if (z2) {
                getKeyguardSecurityCallback().reportUnlockAttempt(i, duration, false, z3);
                if (duration.isPositive()) {
                    handleAttemptLockout(this.mLockPatternUtils.getLockoutEndTime(i));
                }
            }
            if (duration.isZero()) {
                this.mMessageAreaController.setMessage(((KeyguardAbsKeyInputView) this.mView).getWrongPasswordStringId(z3));
            }
            startErrorAnimation();
            return;
        }
        bouncerHapticPlayer.playAuthenticationFeedback(true);
        getKeyguardSecurityCallback().reportUnlockAttempt(i, Duration.ZERO, true, z3);
        if (z4) {
            this.mDismissing = true;
            this.mLatencyTracker.onActionStart(11);
            this.mUiLatencyStatsManager.ifPresent(new KeyguardAbsKeyInputViewController$$ExternalSyntheticLambda0());
            Log.i("KeyguardAbsKeyInputViewController", "StartUnlock. User: " + i + " TS: " + SystemClock.uptimeMillis());
            getKeyguardSecurityCallback().dismiss(i, getSecurityMode());
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void onPause() {
        this.mResumed = false;
        CountDownTimer countDownTimer = this.mCountdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.mCountdownTimer = null;
        }
        AsyncTask asyncTask = this.mPendingLockCheck;
        if (asyncTask != null) {
            asyncTask.cancel(false);
            this.mPendingLockCheck = null;
        }
        reset();
    }

    public void onUserInput() {
        this.mFalsingCollector.updateFalseConfidence(FalsingClassifier.Result.passed(0.6d));
        getKeyguardSecurityCallback().userActivity();
        getKeyguardSecurityCallback().onUserInput();
        this.mMessageAreaController.setMessage("");
        UserActivityNotifier userActivityNotifier = this.mUserActivityNotifier;
        userActivityNotifier.getClass();
        UserActivityNotifier.notifyUserActivity$default(userActivityNotifier, 0L, 7);
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewAttached() {
        super.onViewAttached();
        ((KeyguardAbsKeyInputView) this.mView).setKeyDownListener(this.mKeyDownListener);
        this.mEmergencyButtonController.setEmergencyButtonCallback(this.mEmergencyButtonCallback);
        Duration lockoutEndTime = this.mLockPatternUtils.getLockoutEndTime(this.mSelectedUserInteractor.getSelectedUserId());
        if (shouldLockout(lockoutEndTime)) {
            handleAttemptLockout(lockoutEndTime);
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void reset() {
        super.reset();
        this.mDismissing = false;
        ((KeyguardAbsKeyInputView) this.mView).resetPasswordText(false, false);
        resetState$1();
    }

    public abstract void resetState$1();

    public boolean shouldLockout(Duration duration) {
        return !duration.isZero();
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void showMessage(CharSequence charSequence, ColorStateList colorStateList, boolean z) {
        KeyguardMessageAreaController keyguardMessageAreaController = this.mMessageAreaController;
        if (keyguardMessageAreaController == null) {
            return;
        }
        if (colorStateList != null) {
            keyguardMessageAreaController.setNextMessageColor(colorStateList);
        }
        keyguardMessageAreaController.setMessage(charSequence, z);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void showPromptReason(int i) {
        int promptReasonStringRes;
        if (i == 0 || (promptReasonStringRes = ((KeyguardAbsKeyInputView) this.mView).getPromptReasonStringRes(i)) == 0) {
            return;
        }
        this.mMessageAreaController.setMessage(((KeyguardAbsKeyInputView) this.mView).getResources().getString(promptReasonStringRes), false);
    }

    public void startErrorAnimation() {
    }

    public void verifyPasswordAndUnlock() {
        if (this.mDismissing || this.mLockedOut) {
            return;
        }
        LockscreenCredential enteredCredential = ((KeyguardAbsKeyInputView) this.mView).getEnteredCredential();
        ((KeyguardAbsKeyInputView) this.mView).setPasswordEntryInputEnabled(false);
        AsyncTask asyncTask = this.mPendingLockCheck;
        if (asyncTask != null) {
            asyncTask.cancel(false);
        }
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        if (enteredCredential.size() <= 3) {
            ((KeyguardAbsKeyInputView) this.mView).setPasswordEntryInputEnabled(true);
            onPasswordChecked(selectedUserId, false, Duration.ZERO, false, false);
            enteredCredential.zeroize();
            return;
        }
        this.mLatencyTracker.onActionStart(3);
        this.mLatencyTracker.onActionStart(4);
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        keyguardUpdateMonitor.mCredentialAttempted = true;
        keyguardUpdateMonitor.updateFingerprintListeningState(2);
        LockPatternUtils lockPatternUtils = this.mLockPatternUtils;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.val$userId = selectedUserId;
        anonymousClass3.val$password = enteredCredential;
        VarHandle.storeStoreFence();
        this.mPendingLockCheck = this.mLockPatternChecker.checkCredential(lockPatternUtils, enteredCredential, selectedUserId, anonymousClass3);
    }
}
