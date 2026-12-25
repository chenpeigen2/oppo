package com.android.keyguard;

import android.annotation.NonNull;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.hardware.input.InputManager;
import android.telephony.TelephonyManager;
import android.uilatencystats.UiLatencyStatsManager;
import android.util.Log;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardPasswordViewController;
import com.android.keyguard.KeyguardPatternViewController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSimPinViewController;
import com.android.keyguard.KeyguardSimPukViewController;
import com.android.keyguard.domain.interactor.KeyguardKeyboardInteractor;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.wrapper.LockPatternCheckerWrapper;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class KeyguardInputViewController extends ViewController implements KeyguardSecurityView {
    public final BouncerHapticPlayer mBouncerHapticPlayer;
    public final EmergencyButtonController mEmergencyButtonController;
    public final KeyguardSecurityCallback mKeyguardSecurityCallback;
    public final KeyguardMessageAreaController mMessageAreaController;
    public final AnonymousClass1 mNullCallback;
    public boolean mPaused;
    public final KeyguardSecurityModel.SecurityMode mSecurityMode;
    public final SelectedUserInteractor mSelectedUserInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardInputViewController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements KeyguardSecurityCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Factory {
        public final BouncerHapticPlayer mBouncerHapticPlayer;
        public final DevicePostureController mDevicePostureController;
        public final EmergencyButtonController.Factory mEmergencyButtonControllerFactory;
        public final FalsingCollector mFalsingCollector;
        public final FeatureFlags mFeatureFlags;
        public final InputManager mInputManager;
        public final InputMethodManager mInputMethodManager;
        public final KeyguardKeyboardInteractor mKeyguardKeyboardInteractor;
        public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
        public final KeyguardViewController mKeyguardViewController;
        public final LatencyTracker mLatencyTracker;
        public final LockPatternCheckerWrapper mLockPatternCheckerWrapper;
        public final LockPatternUtils mLockPatternUtils;
        public final DelayableExecutor mMainExecutor;
        public final KeyguardMessageAreaController.Factory mMessageAreaControllerFactory;
        public final Resources mResources;
        public final SecureLockDeviceInteractor mSecureLockDeviceInteractor;
        public final SecureLockDeviceBiometricAuthContentViewModel.Factory mSecureLockDeviceViewModelFactory;
        public final SelectedUserInteractor mSelectedUserInteractor;
        public final TelephonyManager mTelephonyManager;
        public final UiEventLogger mUiEventLogger;
        public final Optional mUiLatencyStatsManager;
        public final UserActivityNotifier mUserActivityNotifier;

        public Factory(KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, LatencyTracker latencyTracker, KeyguardMessageAreaController.Factory factory, InputMethodManager inputMethodManager, DelayableExecutor delayableExecutor, Resources resources, TelephonyManager telephonyManager, FalsingCollector falsingCollector, EmergencyButtonController.Factory factory2, DevicePostureController devicePostureController, KeyguardViewController keyguardViewController, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, UiEventLogger uiEventLogger, KeyguardKeyboardInteractor keyguardKeyboardInteractor, BouncerHapticPlayer bouncerHapticPlayer, UserActivityNotifier userActivityNotifier, InputManager inputManager, LockPatternCheckerWrapper lockPatternCheckerWrapper, SecureLockDeviceInteractor secureLockDeviceInteractor, SecureLockDeviceBiometricAuthContentViewModel.Factory factory3, Optional<UiLatencyStatsManager> optional) {
            this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
            this.mLockPatternUtils = lockPatternUtils;
            this.mLatencyTracker = latencyTracker;
            this.mMessageAreaControllerFactory = factory;
            this.mInputMethodManager = inputMethodManager;
            this.mMainExecutor = delayableExecutor;
            this.mResources = resources;
            this.mTelephonyManager = telephonyManager;
            this.mEmergencyButtonControllerFactory = factory2;
            this.mFalsingCollector = falsingCollector;
            this.mDevicePostureController = devicePostureController;
            this.mKeyguardViewController = keyguardViewController;
            this.mFeatureFlags = featureFlags;
            this.mSelectedUserInteractor = selectedUserInteractor;
            this.mUiEventLogger = uiEventLogger;
            this.mKeyguardKeyboardInteractor = keyguardKeyboardInteractor;
            this.mBouncerHapticPlayer = bouncerHapticPlayer;
            this.mUserActivityNotifier = userActivityNotifier;
            this.mInputManager = inputManager;
            this.mLockPatternCheckerWrapper = lockPatternCheckerWrapper;
            this.mSecureLockDeviceInteractor = secureLockDeviceInteractor;
            this.mSecureLockDeviceViewModelFactory = factory3;
            this.mUiLatencyStatsManager = optional;
        }

        public final KeyguardInputViewController create(KeyguardInputView keyguardInputView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, OplusKeyguardSecurityViewFlipperControllerEx oplusKeyguardSecurityViewFlipperControllerEx) {
            KeyguardInputViewController keyguardInputViewControllerCreateKeyguardInputViewController = oplusKeyguardSecurityViewFlipperControllerEx.createKeyguardInputViewController(keyguardInputView, this.mKeyguardUpdateMonitor, securityMode, this.mLockPatternUtils, keyguardSecurityCallback, this.mInputMethodManager, this.mMainExecutor, this.mResources, this.mFalsingCollector, this.mKeyguardViewController, this.mEmergencyButtonControllerFactory, this.mMessageAreaControllerFactory, this, this.mFeatureFlags);
            if (keyguardInputViewControllerCreateKeyguardInputViewController != null) {
                return keyguardInputViewControllerCreateKeyguardInputViewController;
            }
            EmergencyButtonController emergencyButtonControllerCreate = this.mEmergencyButtonControllerFactory.create((EmergencyButton) keyguardInputView.findViewById(R.id.emergency_call_button));
            if (keyguardInputView instanceof KeyguardSecureLockDeviceBiometricAuthView) {
                return new KeyguardSecureLockDeviceBiometricAuthViewController((KeyguardSecureLockDeviceBiometricAuthView) keyguardInputView, this.mSecureLockDeviceViewModelFactory, this.mSecureLockDeviceInteractor, this.mSelectedUserInteractor, securityMode, keyguardSecurityCallback, emergencyButtonControllerCreate, this.mMessageAreaControllerFactory, this.mFeatureFlags, this.mBouncerHapticPlayer);
            }
            boolean z = keyguardInputView instanceof KeyguardPatternView;
            FeatureFlags featureFlags = this.mFeatureFlags;
            DevicePostureController devicePostureController = this.mDevicePostureController;
            if (z) {
                KeyguardPatternView keyguardPatternView = (KeyguardPatternView) keyguardInputView;
                LockPatternUtils lockPatternUtils = this.mLockPatternUtils;
                LatencyTracker latencyTracker = this.mLatencyTracker;
                Optional optional = this.mUiLatencyStatsManager;
                KeyguardPatternViewController keyguardPatternViewController = new KeyguardPatternViewController(keyguardPatternView, securityMode, keyguardSecurityCallback, emergencyButtonControllerCreate, this.mMessageAreaControllerFactory, this.mSelectedUserInteractor, this.mBouncerHapticPlayer);
                KeyguardPatternViewController$$ExternalSyntheticLambda0 keyguardPatternViewController$$ExternalSyntheticLambda0 = new KeyguardPatternViewController$$ExternalSyntheticLambda0();
                keyguardPatternViewController$$ExternalSyntheticLambda0.f$0 = keyguardPatternViewController;
                VarHandle.storeStoreFence();
                keyguardPatternViewController.mPostureCallback = keyguardPatternViewController$$ExternalSyntheticLambda0;
                KeyguardPatternViewController.AnonymousClass1 anonymousClass1 = new KeyguardPatternViewController.AnonymousClass1();
                anonymousClass1.this$0 = keyguardPatternViewController;
                VarHandle.storeStoreFence();
                keyguardPatternViewController.mEmergencyButtonCallback = anonymousClass1;
                BouncerHapticPlayer bouncerHapticPlayer = keyguardPatternViewController.mBouncerHapticPlayer;
                Objects.requireNonNull(bouncerHapticPlayer);
                KeyguardPatternViewController$$ExternalSyntheticLambda1 keyguardPatternViewController$$ExternalSyntheticLambda1 = new KeyguardPatternViewController$$ExternalSyntheticLambda1();
                keyguardPatternViewController$$ExternalSyntheticLambda1.f$0 = bouncerHapticPlayer;
                VarHandle.storeStoreFence();
                keyguardPatternViewController.mExternalHapticsPlayer = keyguardPatternViewController$$ExternalSyntheticLambda1;
                KeyguardPatternViewController.AnonymousClass2 anonymousClass2 = new KeyguardPatternViewController.AnonymousClass2();
                anonymousClass2.this$0 = keyguardPatternViewController;
                VarHandle.storeStoreFence();
                keyguardPatternViewController.mCancelPatternRunnable = anonymousClass2;
                keyguardPatternViewController.mKeyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
                keyguardPatternViewController.mLockPatternUtils = lockPatternUtils;
                keyguardPatternViewController.mLatencyTracker = latencyTracker;
                keyguardPatternViewController.mFalsingCollector = this.mFalsingCollector;
                keyguardPatternViewController.mEmergencyButtonController = emergencyButtonControllerCreate;
                keyguardPatternView.setIsLockScreenLandscapeEnabled(featureFlags.isEnabled(Flags.LOCKSCREEN_ENABLE_LANDSCAPE));
                keyguardPatternViewController.mLockPatternView = keyguardPatternView.findViewById(R.id.lockPatternView);
                keyguardPatternViewController.mPostureController = devicePostureController;
                keyguardPatternViewController.mUiLatencyStatsManager = optional;
                VarHandle.storeStoreFence();
                return keyguardPatternViewController;
            }
            if (keyguardInputView instanceof KeyguardPasswordView) {
                KeyguardPasswordView keyguardPasswordView = (KeyguardPasswordView) keyguardInputView;
                LockPatternUtils lockPatternUtils2 = this.mLockPatternUtils;
                LatencyTracker latencyTracker2 = this.mLatencyTracker;
                InputMethodManager inputMethodManager = this.mInputMethodManager;
                Resources resources = this.mResources;
                KeyguardPasswordViewController keyguardPasswordViewController = new KeyguardPasswordViewController(keyguardPasswordView, this.mKeyguardUpdateMonitor, securityMode, lockPatternUtils2, keyguardSecurityCallback, this.mMessageAreaControllerFactory, latencyTracker2, this.mFalsingCollector, emergencyButtonControllerCreate, this.mSelectedUserInteractor, this.mBouncerHapticPlayer, this.mUserActivityNotifier, this.mLockPatternCheckerWrapper, this.mUiLatencyStatsManager);
                KeyguardPasswordViewController$$ExternalSyntheticLambda4 keyguardPasswordViewController$$ExternalSyntheticLambda4 = new KeyguardPasswordViewController$$ExternalSyntheticLambda4();
                keyguardPasswordViewController$$ExternalSyntheticLambda4.f$0 = keyguardPasswordViewController;
                VarHandle.storeStoreFence();
                keyguardPasswordViewController.mPostureCallback = keyguardPasswordViewController$$ExternalSyntheticLambda4;
                KeyguardPasswordViewController$$ExternalSyntheticLambda5 keyguardPasswordViewController$$ExternalSyntheticLambda5 = new KeyguardPasswordViewController$$ExternalSyntheticLambda5();
                keyguardPasswordViewController$$ExternalSyntheticLambda5.f$0 = keyguardPasswordViewController;
                VarHandle.storeStoreFence();
                keyguardPasswordViewController.mOnEditorActionListener = keyguardPasswordViewController$$ExternalSyntheticLambda5;
                KeyguardPasswordViewController$$ExternalSyntheticLambda6 keyguardPasswordViewController$$ExternalSyntheticLambda6 = new KeyguardPasswordViewController$$ExternalSyntheticLambda6();
                keyguardPasswordViewController$$ExternalSyntheticLambda6.f$0 = keyguardPasswordViewController;
                VarHandle.storeStoreFence();
                keyguardPasswordViewController.mKeyListener = keyguardPasswordViewController$$ExternalSyntheticLambda6;
                KeyguardPasswordViewController.AnonymousClass1 anonymousClass12 = new KeyguardPasswordViewController.AnonymousClass1();
                anonymousClass12.this$0 = keyguardPasswordViewController;
                VarHandle.storeStoreFence();
                keyguardPasswordViewController.mTextWatcher = anonymousClass12;
                keyguardPasswordViewController.mKeyguardSecurityCallback = keyguardSecurityCallback;
                keyguardPasswordViewController.mInputMethodManager = inputMethodManager;
                keyguardPasswordViewController.mPostureController = devicePostureController;
                keyguardPasswordViewController.mKeyguardViewController = this.mKeyguardViewController;
                keyguardPasswordViewController.mKeyguardKeyboardInteractor = this.mKeyguardKeyboardInteractor;
                if (featureFlags.isEnabled(Flags.LOCKSCREEN_ENABLE_LANDSCAPE)) {
                    keyguardPasswordView.mIsLockScreenLandscapeEnabled = true;
                    keyguardPasswordView.mContainerMotionLayout = (MotionLayout) keyguardPasswordView.findViewById(R.id.password_container);
                }
                keyguardPasswordViewController.mShowImeAtScreenOn = resources.getBoolean(R.bool.kg_show_ime_at_screen_on);
                EditText editText = (EditText) keyguardPasswordView.findViewById(keyguardPasswordView.getPasswordTextViewId());
                keyguardPasswordViewController.mPasswordEntry = editText;
                keyguardPasswordViewController.mDefaultPasswordFieldBackground = editText.getBackground();
                keyguardPasswordViewController.mFocusedPasswordFieldBackground = keyguardPasswordViewController.getResources().getDrawable(R.drawable.bouncer_password_view_background);
                keyguardPasswordViewController.mSwitchImeButton = (ImageView) keyguardPasswordView.findViewById(R.id.switch_ime_button);
                VarHandle.storeStoreFence();
                return keyguardPasswordViewController;
            }
            if (keyguardInputView instanceof KeyguardPINView) {
                KeyguardPINView keyguardPINView = (KeyguardPINView) keyguardInputView;
                LockPatternUtils lockPatternUtils3 = this.mLockPatternUtils;
                LatencyTracker latencyTracker3 = this.mLatencyTracker;
                UiEventLogger uiEventLogger = this.mUiEventLogger;
                LockPatternCheckerWrapper lockPatternCheckerWrapper = this.mLockPatternCheckerWrapper;
                Optional optional2 = this.mUiLatencyStatsManager;
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
                KeyguardPinViewController keyguardPinViewController = new KeyguardPinViewController(keyguardPINView, keyguardUpdateMonitor, securityMode, lockPatternUtils3, keyguardSecurityCallback, this.mMessageAreaControllerFactory, latencyTracker3, emergencyButtonControllerCreate, this.mFalsingCollector, this.mSelectedUserInteractor, this.mKeyguardKeyboardInteractor, this.mBouncerHapticPlayer, this.mUserActivityNotifier, lockPatternCheckerWrapper, optional2);
                KeyguardPinViewController$$ExternalSyntheticLambda0 keyguardPinViewController$$ExternalSyntheticLambda0 = new KeyguardPinViewController$$ExternalSyntheticLambda0();
                keyguardPinViewController$$ExternalSyntheticLambda0.f$0 = keyguardPinViewController;
                VarHandle.storeStoreFence();
                keyguardPinViewController.mPostureCallback = keyguardPinViewController$$ExternalSyntheticLambda0;
                keyguardPinViewController.mOkButton = keyguardPINView.findViewById(R.id.key_enter);
                keyguardPinViewController.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
                keyguardPinViewController.mPostureController = devicePostureController;
                keyguardPinViewController.mLockPatternUtils = lockPatternUtils3;
                keyguardPINView.setIsLockScreenLandscapeEnabled(featureFlags.isEnabled(Flags.LOCKSCREEN_ENABLE_LANDSCAPE));
                keyguardPinViewController.mBackspaceKey = (NumPadButton) keyguardPINView.findViewById(R.id.delete_button);
                keyguardPinViewController.mPinLength = lockPatternUtils3.getPinLength(r11.getSelectedUserId());
                keyguardPinViewController.mUiEventLogger = uiEventLogger;
                VarHandle.storeStoreFence();
                return keyguardPinViewController;
            }
            if (keyguardInputView instanceof KeyguardSimPinView) {
                KeyguardSimPinView keyguardSimPinView = (KeyguardSimPinView) keyguardInputView;
                LockPatternUtils lockPatternUtils4 = this.mLockPatternUtils;
                LatencyTracker latencyTracker4 = this.mLatencyTracker;
                TelephonyManager telephonyManager = this.mTelephonyManager;
                LockPatternCheckerWrapper lockPatternCheckerWrapper2 = this.mLockPatternCheckerWrapper;
                Optional optional3 = this.mUiLatencyStatsManager;
                KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor;
                KeyguardSimPinViewController keyguardSimPinViewController = new KeyguardSimPinViewController(keyguardSimPinView, keyguardUpdateMonitor2, securityMode, lockPatternUtils4, keyguardSecurityCallback, this.mMessageAreaControllerFactory, latencyTracker4, emergencyButtonControllerCreate, this.mFalsingCollector, this.mSelectedUserInteractor, this.mKeyguardKeyboardInteractor, this.mBouncerHapticPlayer, this.mUserActivityNotifier, lockPatternCheckerWrapper2, optional3);
                keyguardSimPinViewController.mRemainingAttempts = -1;
                keyguardSimPinViewController.mSubId = -1;
                KeyguardSimPinViewController.AnonymousClass1 anonymousClass13 = new KeyguardSimPinViewController.AnonymousClass1();
                anonymousClass13.this$0 = keyguardSimPinViewController;
                VarHandle.storeStoreFence();
                keyguardSimPinViewController.mUpdateMonitorCallback = anonymousClass13;
                keyguardSimPinViewController.mKeyguardUpdateMonitor = keyguardUpdateMonitor2;
                keyguardSimPinViewController.mTelephonyManager = telephonyManager;
                keyguardSimPinViewController.mSimImageView = (ImageView) keyguardSimPinView.findViewById(R.id.keyguard_sim);
                VarHandle.storeStoreFence();
                return keyguardSimPinViewController;
            }
            if (!(keyguardInputView instanceof KeyguardSimPukView)) {
                Internal$$ExternalSyntheticBUOutline0.m(keyguardInputView, "Unable to find controller for ");
                return null;
            }
            KeyguardSimPukView keyguardSimPukView = (KeyguardSimPukView) keyguardInputView;
            LockPatternUtils lockPatternUtils5 = this.mLockPatternUtils;
            LatencyTracker latencyTracker5 = this.mLatencyTracker;
            TelephonyManager telephonyManager2 = this.mTelephonyManager;
            LockPatternCheckerWrapper lockPatternCheckerWrapper3 = this.mLockPatternCheckerWrapper;
            Optional optional4 = this.mUiLatencyStatsManager;
            KeyguardUpdateMonitor keyguardUpdateMonitor3 = this.mKeyguardUpdateMonitor;
            KeyguardSimPukViewController keyguardSimPukViewController = new KeyguardSimPukViewController(keyguardSimPukView, keyguardUpdateMonitor3, securityMode, lockPatternUtils5, keyguardSecurityCallback, this.mMessageAreaControllerFactory, latencyTracker5, emergencyButtonControllerCreate, this.mFalsingCollector, this.mSelectedUserInteractor, this.mKeyguardKeyboardInteractor, this.mBouncerHapticPlayer, this.mUserActivityNotifier, lockPatternCheckerWrapper3, optional4);
            KeyguardSimPukViewController.StateMachine stateMachine = new KeyguardSimPukViewController.StateMachine();
            stateMachine.this$0 = keyguardSimPukViewController;
            stateMachine.mState = 0;
            VarHandle.storeStoreFence();
            keyguardSimPukViewController.mStateMachine = stateMachine;
            keyguardSimPukViewController.mSubId = -1;
            KeyguardSimPukViewController.AnonymousClass1 anonymousClass14 = new KeyguardSimPukViewController.AnonymousClass1();
            anonymousClass14.this$0 = keyguardSimPukViewController;
            VarHandle.storeStoreFence();
            keyguardSimPukViewController.mUpdateMonitorCallback = anonymousClass14;
            keyguardSimPukViewController.mKeyguardUpdateMonitor = keyguardUpdateMonitor3;
            keyguardSimPukViewController.mTelephonyManager = telephonyManager2;
            keyguardSimPukViewController.mSimImageView = (ImageView) keyguardSimPukView.findViewById(R.id.keyguard_sim);
            VarHandle.storeStoreFence();
            return keyguardSimPukViewController;
        }
    }

    public KeyguardInputViewController(KeyguardInputView keyguardInputView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(keyguardInputView);
        this.mNullCallback = new AnonymousClass1();
        this.mSecurityMode = securityMode;
        this.mKeyguardSecurityCallback = keyguardSecurityCallback;
        this.mEmergencyButtonController = emergencyButtonController;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mBouncerHapticPlayer = bouncerHapticPlayer;
        if (factory == null || (this instanceof KeyguardSecureLockDeviceBiometricAuthViewController) || keyguardInputView == null) {
            return;
        }
        try {
            KeyguardMessageAreaController keyguardMessageAreaControllerCreate = factory.create((BouncerKeyguardMessageArea) keyguardInputView.requireViewById(R.id.bouncer_message_area));
            this.mMessageAreaController = keyguardMessageAreaControllerCreate;
            keyguardMessageAreaControllerCreate.init();
            keyguardMessageAreaControllerCreate.setIsVisible(true);
        } catch (IllegalArgumentException unused) {
            Log.e("KeyguardInputViewController", "Ensure that a BouncerKeyguardMessageArea is included in the layout");
        }
    }

    @Override // com.android.systemui.util.ViewController
    public Context getContext() {
        return super.getContext();
    }

    public abstract int getInitialMessageResId();

    @NonNull
    public KeyguardSecurityCallback getKeyguardSecurityCallback() {
        return this.mPaused ? this.mNullCallback : this.mKeyguardSecurityCallback;
    }

    public KeyguardSecurityModel.SecurityMode getSecurityMode() {
        return this.mSecurityMode;
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public CharSequence getTitle() {
        return ((KeyguardInputView) this.mView).getTitle();
    }

    @Override // com.android.systemui.util.ViewController
    public void onInit() {
        this.mEmergencyButtonController.init();
    }

    public void onPause() {
        this.mPaused = true;
    }

    public void onResume(int i) {
        this.mPaused = false;
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
        if (this.mMessageAreaController == null) {
            return;
        }
        updateMessageAreaVisibility();
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
    }

    public void reset() {
        KeyguardMessageAreaController keyguardMessageAreaController = this.mMessageAreaController;
        if (keyguardMessageAreaController == null) {
            return;
        }
        keyguardMessageAreaController.setMessage("", false);
    }

    public void showMessage(CharSequence charSequence, ColorStateList colorStateList, boolean z) {
    }

    public void showPromptReason(int i) {
    }

    public void startAppearAnimation() {
        ((KeyguardInputView) this.mView).startAppearAnimation();
    }

    public void startBouncerRetractAnimation(Runnable runnable) {
    }

    public boolean startDisappearAnimation(Runnable runnable) {
        return ((KeyguardInputView) this.mView).startDisappearAnimation(runnable);
    }

    public void updateMessageAreaVisibility() {
        KeyguardMessageAreaController keyguardMessageAreaController = this.mMessageAreaController;
        if (keyguardMessageAreaController == null) {
            return;
        }
        KeyguardMessageArea keyguardMessageArea = (KeyguardMessageArea) keyguardMessageAreaController.mView;
        keyguardMessageArea.mIsDisabled = true;
        keyguardMessageArea.update();
    }
}
