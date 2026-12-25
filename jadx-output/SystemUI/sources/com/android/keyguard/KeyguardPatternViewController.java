package com.android.keyguard;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.PluralsMessageFormatter;
import android.view.View;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockPatternView;
import com.android.internal.widget.LockscreenCredential;
import com.android.internal.widget.VerifyCredentialResponse;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardInputView;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.settingslib.animation.AppearAnimationUtils;
import com.android.settingslib.animation.DisappearAnimationUtils;
import com.android.systemui.R;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.bouncer.shared.model.LockoutMessageModel;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.List;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyguardPatternViewController extends KeyguardInputViewController {
    public AnonymousClass2 mCancelPatternRunnable;
    public CountDownTimer mCountdownTimer;
    public AnonymousClass1 mEmergencyButtonCallback;
    public EmergencyButtonController mEmergencyButtonController;
    public KeyguardPatternViewController$$ExternalSyntheticLambda1 mExternalHapticsPlayer;
    public FalsingCollector mFalsingCollector;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public LatencyTracker mLatencyTracker;
    public LockPatternUtils mLockPatternUtils;
    public LockPatternView mLockPatternView;
    public AsyncTask mPendingLockCheck;
    public KeyguardPatternViewController$$ExternalSyntheticLambda0 mPostureCallback;
    public DevicePostureController mPostureController;
    public Optional mUiLatencyStatsManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardPatternViewController$1, reason: invalid class name */
    public final class AnonymousClass1 implements EmergencyButtonController.EmergencyButtonCallback {
        public /* synthetic */ KeyguardPatternViewController this$0;

        @Override // com.android.keyguard.EmergencyButtonController.EmergencyButtonCallback
        public final void onEmergencyButtonClickedWhenInCall() {
            this.this$0.getKeyguardSecurityCallback().reset();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardPatternViewController$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ KeyguardPatternViewController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mLockPatternView.clearPattern();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UnlockPatternListener implements LockPatternView.OnPatternListener {
        public /* synthetic */ KeyguardPatternViewController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.keyguard.KeyguardPatternViewController$UnlockPatternListener$1, reason: invalid class name */
        public final class AnonymousClass1 implements LockPatternChecker.OnCheckCallback {
            public /* synthetic */ UnlockPatternListener this$1;
            public /* synthetic */ int val$userId;

            public final void onCancelled() {
                this.this$1.this$0.mLatencyTracker.onActionEnd(4);
            }

            public final void onChecked(VerifyCredentialResponse verifyCredentialResponse) {
                boolean zIsMatched = verifyCredentialResponse.isMatched();
                Duration timeout = verifyCredentialResponse.getTimeout();
                boolean zIsCredAlreadyTried = verifyCredentialResponse.isCredAlreadyTried();
                this.this$1.this$0.mLatencyTracker.onActionEnd(4);
                this.this$1.this$0.mLockPatternView.enableInput();
                UnlockPatternListener unlockPatternListener = this.this$1;
                unlockPatternListener.this$0.mPendingLockCheck = null;
                if (zIsMatched) {
                    return;
                }
                unlockPatternListener.onPatternChecked(this.val$userId, false, timeout, true, zIsCredAlreadyTried);
            }

            public final void onEarlyMatched() {
                this.this$1.this$0.mLatencyTracker.onActionEnd(3);
                this.this$1.onPatternChecked(this.val$userId, true, Duration.ZERO, true, false);
            }
        }

        public final void onPatternCellAdded(List list) {
            this.this$0.getKeyguardSecurityCallback().userActivity();
            this.this$0.getKeyguardSecurityCallback().onUserInput();
        }

        public final void onPatternChecked(int i, boolean z, Duration duration, boolean z2, boolean z3) {
            boolean z4 = this.this$0.mSelectedUserInteractor.getSelectedUserId() == i;
            BouncerHapticPlayer bouncerHapticPlayer = this.this$0.mBouncerHapticPlayer;
            if (!z) {
                bouncerHapticPlayer.playAuthenticationFeedback(false);
                this.this$0.mLockPatternView.setDisplayMode(LockPatternView.DisplayMode.Wrong);
                if (z2) {
                    this.this$0.getKeyguardSecurityCallback().reportUnlockAttempt(i, duration, false, z3);
                    if (duration.isPositive()) {
                        this.this$0.handleAttemptLockout$1(this.this$0.mLockPatternUtils.getLockoutEndTime(i));
                    }
                }
                if (duration.isZero()) {
                    this.this$0.mMessageAreaController.setMessage(z3 ? R.string.kg_primary_auth_duplicate_guess_pattern : R.string.kg_wrong_pattern);
                    KeyguardPatternViewController keyguardPatternViewController = this.this$0;
                    keyguardPatternViewController.mLockPatternView.postDelayed(keyguardPatternViewController.mCancelPatternRunnable, 2000L);
                    return;
                }
                return;
            }
            bouncerHapticPlayer.playAuthenticationFeedback(true);
            this.this$0.getKeyguardSecurityCallback().reportUnlockAttempt(i, Duration.ZERO, true, z3);
            if (z4) {
                this.this$0.mLockPatternView.setDisplayMode(LockPatternView.DisplayMode.Correct);
                this.this$0.mLatencyTracker.onActionStart(11);
                this.this$0.mUiLatencyStatsManager.ifPresent(new KeyguardPatternViewController$UnlockPatternListener$$ExternalSyntheticLambda0());
                Log.i("KeyguardPatternViewController", "StartUnlock. User: " + i + " TS: " + SystemClock.uptimeMillis());
                this.this$0.getKeyguardSecurityCallback().dismiss(i, KeyguardSecurityModel.SecurityMode.Pattern);
            }
        }

        public final void onPatternCleared() {
        }

        public final void onPatternDetected(List list) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.mKeyguardUpdateMonitor;
            keyguardUpdateMonitor.mCredentialAttempted = true;
            keyguardUpdateMonitor.updateFingerprintListeningState(2);
            this.this$0.mLockPatternView.disableInput();
            AsyncTask asyncTask = this.this$0.mPendingLockCheck;
            if (asyncTask != null) {
                asyncTask.cancel(false);
            }
            int selectedUserId = this.this$0.mSelectedUserInteractor.getSelectedUserId();
            if (list.size() < 4) {
                if (list.size() == 1) {
                    this.this$0.mFalsingCollector.updateFalseConfidence(new FalsingClassifier.Result(true, 0.7d, UnlockPatternListener.class.getSimpleName(), "empty pattern input"));
                }
                this.this$0.mLockPatternView.enableInput();
                onPatternChecked(selectedUserId, false, Duration.ZERO, false, false);
                return;
            }
            this.this$0.mLatencyTracker.onActionStart(3);
            this.this$0.mLatencyTracker.onActionStart(4);
            KeyguardPatternViewController keyguardPatternViewController = this.this$0;
            LockPatternUtils lockPatternUtils = keyguardPatternViewController.mLockPatternUtils;
            LockscreenCredential lockscreenCredentialCreatePattern = LockscreenCredential.createPattern(list);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            anonymousClass1.val$userId = selectedUserId;
            VarHandle.storeStoreFence();
            keyguardPatternViewController.mPendingLockCheck = LockPatternChecker.checkCredential(lockPatternUtils, lockscreenCredentialCreatePattern, selectedUserId, anonymousClass1);
            if (list.size() > 2) {
                this.this$0.getKeyguardSecurityCallback().userActivity();
                this.this$0.getKeyguardSecurityCallback().onUserInput();
            }
        }

        public final void onPatternStart() {
            KeyguardPatternViewController keyguardPatternViewController = this.this$0;
            keyguardPatternViewController.mLockPatternView.removeCallbacks(keyguardPatternViewController.mCancelPatternRunnable);
            this.this$0.mMessageAreaController.setMessage("");
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        return R.string.keyguard_enter_your_pattern;
    }

    public final void handleAttemptLockout$1(Duration duration) {
        this.mLockPatternView.clearPattern();
        this.mLockPatternView.setEnabled(false);
        long jCeil = (long) Math.ceil((duration.toMillis() - SystemClock.elapsedRealtime()) / 1000.0d);
        getKeyguardSecurityCallback().onAttemptLockoutStart(jCeil);
        this.mCountdownTimer = new CountDownTimer(jCeil * 1000) { // from class: com.android.keyguard.KeyguardPatternViewController.3
            @Override // android.os.CountDownTimer
            public final void onFinish() {
                KeyguardPatternViewController.this.mLockPatternView.setEnabled(true);
                KeyguardPatternViewController keyguardPatternViewController = KeyguardPatternViewController.this;
                keyguardPatternViewController.mMessageAreaController.setMessage(keyguardPatternViewController.getInitialMessageResId());
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                LockoutMessageModel lockoutMessageModelPrimaryAuthLockedOut = BouncerMessageStrings.INSTANCE.primaryAuthLockedOut(AuthenticationMethodModel.Pattern.INSTANCE, Math.round(j / 1000.0d));
                KeyguardPatternViewController keyguardPatternViewController = KeyguardPatternViewController.this;
                keyguardPatternViewController.mMessageAreaController.setMessage(PluralsMessageFormatter.format(((KeyguardPatternView) keyguardPatternViewController.mView).getResources(), lockoutMessageModelPrimaryAuthLockedOut.primaryFormatterArgs(), lockoutMessageModelPrimaryAuthLockedOut.getPrimaryMessage()), false);
            }
        }.start();
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public final boolean needsInput() {
        return false;
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void onPause() {
        this.mPaused = true;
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
        this.mMessageAreaController.setMessage(getInitialMessageResId());
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) {
        this.mPaused = false;
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        DevicePostureController devicePostureController = this.mPostureController;
        super.onViewAttached();
        LockPatternView lockPatternView = this.mLockPatternView;
        UnlockPatternListener unlockPatternListener = new UnlockPatternListener();
        unlockPatternListener.this$0 = this;
        VarHandle.storeStoreFence();
        lockPatternView.setOnPatternListener(unlockPatternListener);
        this.mLockPatternView.setSaveEnabled(false);
        LockPatternUtils lockPatternUtils = this.mLockPatternUtils;
        SelectedUserInteractor selectedUserInteractor = this.mSelectedUserInteractor;
        boolean zIsVisiblePatternEnabled = lockPatternUtils.isVisiblePatternEnabled(selectedUserInteractor.getSelectedUserId());
        this.mLockPatternView.setInStealthMode(!zIsVisiblePatternEnabled);
        this.mLockPatternView.setKeepDotActivated(zIsVisiblePatternEnabled);
        LockPatternView lockPatternView2 = this.mLockPatternView;
        KeyguardPatternViewController$$ExternalSyntheticLambda2 keyguardPatternViewController$$ExternalSyntheticLambda2 = new KeyguardPatternViewController$$ExternalSyntheticLambda2();
        keyguardPatternViewController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        lockPatternView2.setOnTouchListener(keyguardPatternViewController$$ExternalSyntheticLambda2);
        this.mEmergencyButtonController.setEmergencyButtonCallback(this.mEmergencyButtonCallback);
        View viewFindViewById = ((KeyguardPatternView) this.mView).findViewById(R.id.cancel_button);
        if (viewFindViewById != null) {
            KeyguardPatternViewController$$ExternalSyntheticLambda3 keyguardPatternViewController$$ExternalSyntheticLambda3 = new KeyguardPatternViewController$$ExternalSyntheticLambda3();
            keyguardPatternViewController$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById.setOnClickListener(keyguardPatternViewController$$ExternalSyntheticLambda3);
        }
        ((KeyguardPatternView) this.mView).onDevicePostureChanged(devicePostureController.getDevicePosture());
        ((DevicePostureControllerImpl) devicePostureController).addCallback(this.mPostureCallback);
        Duration lockoutEndTime = this.mLockPatternUtils.getLockoutEndTime(selectedUserInteractor.getSelectedUserId());
        if (!lockoutEndTime.isZero()) {
            handleAttemptLockout$1(lockoutEndTime);
        }
        this.mLockPatternView.setExternalHapticsPlayer(this.mExternalHapticsPlayer);
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mLockPatternView.setOnPatternListener((LockPatternView.OnPatternListener) null);
        this.mLockPatternView.setOnTouchListener((View.OnTouchListener) null);
        this.mEmergencyButtonController.setEmergencyButtonCallback(null);
        View viewFindViewById = ((KeyguardPatternView) this.mView).findViewById(R.id.cancel_button);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(null);
        }
        ((DevicePostureControllerImpl) this.mPostureController).removeCallback(this.mPostureCallback);
        this.mLockPatternView.setExternalHapticsPlayer((LockPatternView.ExternalHapticsPlayer) null);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void reset() {
        this.mLockPatternView.setInStealthMode(!this.mLockPatternUtils.isVisiblePatternEnabled(this.mSelectedUserInteractor.getSelectedUserId()));
        this.mLockPatternView.enableInput();
        this.mLockPatternView.setEnabled(true);
        this.mLockPatternView.clearPattern();
        this.mMessageAreaController.setMessage(getInitialMessageResId());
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
    public final void showPromptReason(int i) throws Resources.NotFoundException {
        int i2;
        if (i == 0) {
            i2 = 0;
        } else if (i != 1) {
            i2 = R.string.kg_prompt_reason_timeout_pattern;
            if (i != 2) {
                if (i == 3) {
                    i2 = R.string.kg_prompt_reason_device_admin;
                } else if (i == 4) {
                    i2 = R.string.kg_prompt_after_user_lockdown_pattern;
                } else if (i != 16) {
                    switch (i) {
                        case 6:
                            i2 = R.string.kg_prompt_added_security_pattern;
                            break;
                        case 9:
                            i2 = R.string.kg_prompt_after_adaptive_auth_lock;
                            break;
                    }
                } else {
                    i2 = R.string.kg_prompt_after_update_pattern;
                }
            }
        } else {
            i2 = R.string.kg_prompt_reason_restart_pattern;
        }
        if (i2 != 0) {
            this.mMessageAreaController.setMessage(getResources().getText(i2), false);
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final boolean startDisappearAnimation(Runnable runnable) {
        KeyguardPatternView keyguardPatternView = (KeyguardPatternView) this.mView;
        boolean z = this.mKeyguardUpdateMonitor.mNeedsSlowUnlockTransition;
        keyguardPatternView.getClass();
        float f = z ? 1.5f : 1.0f;
        keyguardPatternView.mLockPatternView.clearPattern();
        keyguardPatternView.enableClipping(false);
        keyguardPatternView.setTranslationY(0.0f);
        AppearAnimationUtils.startTranslationYAnimation(keyguardPatternView, 0L, (long) (300.0f * f), -keyguardPatternView.mDisappearAnimationUtils.getStartTranslation(), keyguardPatternView.mDisappearAnimationUtils.getInterpolator(), new KeyguardInputView.AnonymousClass1(21));
        DisappearAnimationUtils disappearAnimationUtils = z ? keyguardPatternView.mDisappearAnimationUtilsLocked : keyguardPatternView.mDisappearAnimationUtils;
        LockPatternView.CellState[][] cellStates = keyguardPatternView.mLockPatternView.getCellStates();
        KeyguardPatternView$$ExternalSyntheticLambda1 keyguardPatternView$$ExternalSyntheticLambda1 = new KeyguardPatternView$$ExternalSyntheticLambda1();
        keyguardPatternView$$ExternalSyntheticLambda1.f$0 = keyguardPatternView;
        keyguardPatternView$$ExternalSyntheticLambda1.f$1 = runnable;
        VarHandle.storeStoreFence();
        disappearAnimationUtils.startAnimation2d(cellStates, keyguardPatternView$$ExternalSyntheticLambda1, keyguardPatternView);
        if (TextUtils.isEmpty(keyguardPatternView.mSecurityMessageDisplay.getText())) {
            return true;
        }
        AppearAnimationUtils.createAnimation(keyguardPatternView.mSecurityMessageDisplay, 0L, (long) (f * 200.0f), (-keyguardPatternView.mDisappearAnimationUtils.getStartTranslation()) * 3.0f, false, keyguardPatternView.mDisappearAnimationUtils.getInterpolator(), null, null);
        return true;
    }
}
