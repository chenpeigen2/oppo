package com.android.keyguard;

import android.app.ActivityManager;
import android.app.admin.DevicePolicyManager;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.metrics.LogMaker;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.MathUtils;
import android.util.Slog;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.window.OnBackAnimationCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.AdminSecondaryLockScreenController;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.DejankUtils;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.biometrics.FaceAuthAccessibilityDelegate;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.bouncer.shared.logging.BouncerUiEvent;
import com.android.systemui.classifier.FalsingA11yDelegate;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.KeyguardViewMediator$$ExternalSyntheticLambda1;
import com.android.systemui.keyguard.KeyguardViewMediator.OnHideAnimationFinished;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissTransitionInteractor;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.window.data.repository.WindowRootViewBlurRepository;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.Util;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardSecurityContainerController extends ViewController implements KeyguardSecurityView {
    public final AdminSecondaryLockScreenController mAdminSecondaryLockScreenController;
    public final AudioManager mAudioManager;
    public final Lazy mAuthenticationInteractor;
    public final Executor mBgExecutor;
    public final Lazy mBouncerInteractor;
    public final BouncerMessageInteractor mBouncerMessageInteractor;
    public Runnable mCancelAction;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass5 mConfigurationListener;
    public KeyguardSecurityModel.SecurityMode mCurrentSecurityMode;
    public int mCurrentUser;
    public final DeviceEntryFaceAuthInteractor mDeviceEntryFaceAuthInteractor;
    public final DevicePolicyManager mDevicePolicyManager;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public ActivityStarter.OnDismissAction mDismissAction;
    public final OplusKeyguardSecurityContainerControllerEx mExt;
    public final FalsingA11yDelegate mFalsingA11yDelegate;
    public final FalsingCollector mFalsingCollector;
    public final FalsingManager mFalsingManager;
    public final FeatureFlags mFeatureFlags;
    public final GlobalSettings mGlobalSettings;

    @VisibleForTesting
    final Gefingerpoken mGlobalTouchListener;
    public final Provider mJavaAdapter;
    public final AnonymousClass3 mKeyguardSecurityCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public int mLastOrientation;
    public final LockPatternUtils mLockPatternUtils;
    public final MetricsLogger mMetricsLogger;
    public final KeyguardSecurityContainerController$$ExternalSyntheticLambda14 mOnKeyListener;
    public boolean mOnPause;
    public final OplusKeyguardViewMediatorEx mOplusKeyguardViewMediator;
    public final Lazy mPrimaryBouncerInteractor;
    public final Lazy mSecureLockDeviceInteractor;
    public boolean mSecurityModeChangedButOnPause;
    public final KeyguardSecurityModel mSecurityModel;
    public final KeyguardSecurityViewFlipperController mSecurityViewFlipperController;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final SessionTracker mSessionTracker;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public final AnonymousClass3 mSwipeListener;
    public final TelephonyManager mTelephonyManager;
    public final UiEventLogger mUiEventLogger;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public final AnonymousClass1 mUserSwitchCallback;
    public final UserSwitcherController mUserSwitcherController;
    public final ViewMediatorCallback mViewMediatorCallback;
    public boolean mWillRunDismissFromKeyguard;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSecurityContainerController$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements UserSwitcherController.UserSwitchCallback {
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // com.android.systemui.statusbar.policy.UserSwitcherController.UserSwitchCallback
        public final void onUserSwitched() {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            int i = keyguardSecurityContainerController.mCurrentUser;
            SelectedUserInteractor selectedUserInteractor = keyguardSecurityContainerController.mSelectedUserInteractor;
            if (i == selectedUserInteractor.getSelectedUserId()) {
                if (Util.isChildrenOrStudyCenterMode()) {
                    keyguardSecurityContainerController.showPrimarySecurityScreen(false);
                    return;
                }
                return;
            }
            keyguardSecurityContainerController.mCurrentUser = selectedUserInteractor.getSelectedUserId();
            keyguardSecurityContainerController.showPrimarySecurityScreen(false);
            KeyguardSecurityModel.SecurityMode securityMode = keyguardSecurityContainerController.mCurrentSecurityMode;
            if (securityMode == KeyguardSecurityModel.SecurityMode.SimPin || securityMode == KeyguardSecurityModel.SecurityMode.SimPuk || keyguardSecurityContainerController.mExt.isSystemFbeMode()) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d("Keyguard", "KeyguardSecurityView", "onUserSwitched");
            }
            KeyguardSecurityContainerController$$ExternalSyntheticLambda7 keyguardSecurityContainerController$$ExternalSyntheticLambda7 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda7(1);
            keyguardSecurityContainerController$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            keyguardSecurityContainerController.reinflateViewFlipper(keyguardSecurityContainerController$$ExternalSyntheticLambda7);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSecurityContainerController$2, reason: invalid class name */
    public final class AnonymousClass2 implements Gefingerpoken {
        public MotionEvent mTouchDown;
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            MotionEvent motionEventObtainLifecycleMotionEvent = keyguardSecurityContainerController.mExt.obtainLifecycleMotionEvent(motionEvent);
            KeyguardSecurityContainerController$2$$ExternalSyntheticLambda0 keyguardSecurityContainerController$2$$ExternalSyntheticLambda0 = new KeyguardSecurityContainerController$2$$ExternalSyntheticLambda0(1);
            keyguardSecurityContainerController$2$$ExternalSyntheticLambda0.f$0 = this;
            keyguardSecurityContainerController$2$$ExternalSyntheticLambda0.f$1 = motionEventObtainLifecycleMotionEvent;
            VarHandle.storeStoreFence();
            keyguardSecurityContainerController.getCurrentSecurityController(keyguardSecurityContainerController$2$$ExternalSyntheticLambda0);
            return false;
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            int i = 0;
            if (keyguardSecurityContainerController.mUpdateMonitor.useOplusBiometricUnlock()) {
                keyguardSecurityContainerController.mKeyguardSecurityCallback.userActivity();
                MotionEvent motionEventObtainLifecycleMotionEvent = keyguardSecurityContainerController.mExt.obtainLifecycleMotionEvent(motionEvent);
                KeyguardSecurityContainerController$2$$ExternalSyntheticLambda0 keyguardSecurityContainerController$2$$ExternalSyntheticLambda0 = new KeyguardSecurityContainerController$2$$ExternalSyntheticLambda0(i);
                keyguardSecurityContainerController$2$$ExternalSyntheticLambda0.f$0 = this;
                keyguardSecurityContainerController$2$$ExternalSyntheticLambda0.f$1 = motionEventObtainLifecycleMotionEvent;
                VarHandle.storeStoreFence();
                keyguardSecurityContainerController.getCurrentSecurityController(keyguardSecurityContainerController$2$$ExternalSyntheticLambda0);
            }
            if (motionEvent.getActionMasked() == 0) {
                KeyguardSecurityContainer.ViewMode viewMode = ((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).mViewMode;
                if (viewMode instanceof KeyguardSecurityContainer.SidedSecurityMode) {
                    KeyguardSecurityContainer.SidedSecurityMode sidedSecurityMode = (KeyguardSecurityContainer.SidedSecurityMode) viewMode;
                    if (sidedSecurityMode.isTouchOnTheOtherSideOfSecurity(motionEvent, sidedSecurityMode.isLeftAligned())) {
                        keyguardSecurityContainerController.mFalsingCollector.avoidGesture();
                    }
                }
                MotionEvent motionEvent2 = this.mTouchDown;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                    this.mTouchDown = null;
                }
                this.mTouchDown = MotionEvent.obtain(motionEvent);
            } else if (this.mTouchDown != null && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
                this.mTouchDown.recycle();
                this.mTouchDown = null;
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSecurityContainerController$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass5 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.configureMode();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            Log.i("KeyguardSecurityView", "onDensityOrFontScaleChanged");
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            KeyguardSecurityContainerController$$ExternalSyntheticLambda7 keyguardSecurityContainerController$$ExternalSyntheticLambda7 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda7(2);
            keyguardSecurityContainerController$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            keyguardSecurityContainerController.reinflateViewFlipper(keyguardSecurityContainerController$$ExternalSyntheticLambda7);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onMaxBoundsChanged() {
            Log.i("KeyguardSecurityView", "onMaxBoundsChanged");
            this.this$0.reinflateViewFlipper(new KeyguardSecurityContainerController$$ExternalSyntheticLambda4(3));
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onOrientationChanged(int i) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            if (keyguardSecurityContainerController.mFeatureFlags.isEnabled(Flags.LOCKSCREEN_ENABLE_LANDSCAPE) && keyguardSecurityContainerController.getResources().getBoolean(R.bool.update_bouncer_constraints)) {
                boolean z = i == 2;
                KeyguardInputView securityView = ((KeyguardSecurityViewFlipper) keyguardSecurityContainerController.mSecurityViewFlipperController.mView).getSecurityView();
                if (securityView != null) {
                    securityView.updateConstraints(z);
                }
            }
            if (i == 1 && ((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).mIsAppearAnimationDelayed) {
                keyguardSecurityContainerController.setAlpha(1.0f);
                keyguardSecurityContainerController.appear();
                ((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).setIsAppearAnimationDelayed(false);
            }
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            Log.i("KeyguardSecurityView", "onThemeChanged");
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            ((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).mViewMode.reloadColors();
            keyguardSecurityContainerController.reset();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onUiModeChanged() {
            Log.i("KeyguardSecurityView", "onUiModeChanged");
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            ((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).mViewMode.reloadColors();
            keyguardSecurityContainerController.reset();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSecurityContainerController$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass6 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onDevicePolicyManagerStateChanged() {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            Lazy lazy = keyguardSecurityContainerController.mSecureLockDeviceInteractor;
            if (((Boolean) ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled().getValue()).booleanValue() || ((Boolean) ((SecureLockDeviceInteractor) lazy.get()).isAuthenticatedButPendingDismissal().getValue()).booleanValue()) {
                Log.d("KeyguardSecurityView", "Secure lock device is enabled or keyguard dismissal from secure lock device is pending, do not reshow security screen.");
                return;
            }
            ChildHelper$$ExternalSyntheticOutline0.m("KeyguardSecurityView", new StringBuilder("onDevicePolicyManagerStateChanged, isKeyguardGoingAway="), keyguardSecurityContainerController.mUpdateMonitor.mKeyguardGoingAway);
            if (((KeyguardStateControllerImpl) keyguardSecurityContainerController.mKeyguardStateController).mKeyguardGoingAway) {
                return;
            }
            keyguardSecurityContainerController.showPrimarySecurityScreen(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustGrantedForCurrentUser(boolean z, TrustGrantFlags trustGrantFlags, String str) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            if (z) {
                if (!((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).isVisibleToUser()) {
                    Log.i("KeyguardSecurityView", "TrustAgent dismissed Keyguard.");
                }
                keyguardSecurityContainerController.mKeyguardSecurityCallback.dismiss(false, keyguardSecurityContainerController.mSelectedUserInteractor.getSelectedUserId(), false, KeyguardSecurityModel.SecurityMode.Invalid);
            } else {
                if ((trustGrantFlags.mFlags & 1) == 0 && !trustGrantFlags.dismissKeyguardRequested()) {
                    return;
                }
                KeyguardViewMediator keyguardViewMediator = ((KeyguardViewMediator.AnonymousClass5) keyguardSecurityContainerController.mViewMediatorCallback).this$0;
                keyguardViewMediator.playSound(keyguardViewMediator.mTrustedSoundId);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSecurityContainerController$7, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass7 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ((KeyguardSecurityContainer) this.this$0.mView).getViewTreeObserver().removeOnPreDrawListener(this);
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            Log.i("KeyguardSecurityView", "startAppearAnimation(), mCurrentSecurityMode: " + keyguardSecurityContainerController.mCurrentSecurityMode);
            if (keyguardSecurityContainerController.mCurrentSecurityMode == KeyguardSecurityModel.SecurityMode.None) {
                return true;
            }
            int i = 0;
            if (!keyguardSecurityContainerController.mUpdateMonitor.useOplusBiometricUnlock()) {
                KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) keyguardSecurityContainerController.mView;
                KeyguardSecurityModel.SecurityMode securityMode = keyguardSecurityContainerController.mCurrentSecurityMode;
                keyguardSecurityContainer.setTranslationY(0.0f);
                keyguardSecurityContainer.updateChildren(1.0f, 0);
                keyguardSecurityContainer.mViewMode.startAppearAnimation(securityMode);
            }
            KeyguardSecurityContainerController$$ExternalSyntheticLambda7 keyguardSecurityContainerController$$ExternalSyntheticLambda7 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda7(i);
            keyguardSecurityContainerController$$ExternalSyntheticLambda7.f$0 = keyguardSecurityContainerController;
            VarHandle.storeStoreFence();
            keyguardSecurityContainerController.getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda7);
            return true;
        }
    }

    public KeyguardSecurityContainerController(KeyguardSecurityContainer keyguardSecurityContainer, AdminSecondaryLockScreenController.Factory factory, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardSecurityModel keyguardSecurityModel, MetricsLogger metricsLogger, UiEventLogger uiEventLogger, KeyguardStateController keyguardStateController, KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController, ConfigurationController configurationController, FalsingCollector falsingCollector, FalsingManager falsingManager, UserSwitcherController userSwitcherController, FeatureFlags featureFlags, GlobalSettings globalSettings, SessionTracker sessionTracker, FalsingA11yDelegate falsingA11yDelegate, TelephonyManager telephonyManager, ViewMediatorCallback viewMediatorCallback, AudioManager audioManager, Lazy lazy, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, BouncerMessageInteractor bouncerMessageInteractor, Provider provider, SelectedUserInteractor selectedUserInteractor, DeviceProvisionedController deviceProvisionedController, FaceAuthAccessibilityDelegate faceAuthAccessibilityDelegate, DevicePolicyManager devicePolicyManager, KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor, Lazy lazy2, Executor executor, Provider provider2, Lazy lazy3, Lazy lazy4, Lazy lazy5, OplusKeyguardSecurityContainerControllerEx oplusKeyguardSecurityContainerControllerEx, OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx, SysuiStatusBarStateController sysuiStatusBarStateController) {
        super(keyguardSecurityContainer);
        KeyguardSecurityContainerController$$ExternalSyntheticLambda14 keyguardSecurityContainerController$$ExternalSyntheticLambda14 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda14();
        keyguardSecurityContainerController$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnKeyListener = keyguardSecurityContainerController$$ExternalSyntheticLambda14;
        this.mOnPause = false;
        this.mSecurityModeChangedButOnPause = false;
        this.mCurrentSecurityMode = KeyguardSecurityModel.SecurityMode.Invalid;
        this.mCurrentUser = -10000;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserSwitchCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mGlobalTouchListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardSecurityCallback = anonymousClass3;
        AnonymousClass3 anonymousClass32 = new AnonymousClass3();
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSwipeListener = anonymousClass32;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass6;
        keyguardSecurityContainer.setAccessibilityDelegate(faceAuthAccessibilityDelegate);
        this.mLockPatternUtils = lockPatternUtils;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        this.mSecurityModel = keyguardSecurityModel;
        this.mMetricsLogger = metricsLogger;
        this.mUiEventLogger = uiEventLogger;
        this.mKeyguardStateController = keyguardStateController;
        this.mSecurityViewFlipperController = keyguardSecurityViewFlipperController;
        this.mAdminSecondaryLockScreenController = new AdminSecondaryLockScreenController(factory.mContext, factory.mParent, factory.mUpdateMonitor, anonymousClass3, factory.mHandler, factory.mSelectedUserInteractor);
        this.mSecureLockDeviceInteractor = lazy5;
        this.mConfigurationController = configurationController;
        this.mLastOrientation = getResources().getConfiguration().orientation;
        this.mFalsingCollector = falsingCollector;
        this.mFalsingManager = falsingManager;
        this.mUserSwitcherController = userSwitcherController;
        this.mFeatureFlags = featureFlags;
        this.mGlobalSettings = globalSettings;
        this.mSessionTracker = sessionTracker;
        this.mFalsingA11yDelegate = falsingA11yDelegate;
        this.mTelephonyManager = telephonyManager;
        this.mViewMediatorCallback = viewMediatorCallback;
        this.mAudioManager = audioManager;
        this.mAuthenticationInteractor = lazy;
        this.mDeviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.mBouncerMessageInteractor = bouncerMessageInteractor;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mJavaAdapter = provider;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mPrimaryBouncerInteractor = lazy2;
        this.mDevicePolicyManager = devicePolicyManager;
        this.mBgExecutor = executor;
        this.mBouncerInteractor = lazy4;
        this.mExt = oplusKeyguardSecurityContainerControllerEx;
        this.mOplusKeyguardViewMediator = oplusKeyguardViewMediatorEx;
        this.mStatusBarStateController = sysuiStatusBarStateController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InstanceId getSessionId() {
        return this.mSessionTracker.getSessionId(1);
    }

    public final void appear() {
        ViewTreeObserver viewTreeObserver = ((KeyguardSecurityContainer) this.mView).getViewTreeObserver();
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(anonymousClass7);
        ((KeyguardSecurityContainer) this.mView).requestLayout();
    }

    public final void configureMode() {
        KeyguardSecurityModel.SecurityMode securityMode = this.mCurrentSecurityMode;
        int i = 0;
        boolean z = securityMode == KeyguardSecurityModel.SecurityMode.SimPin || securityMode == KeyguardSecurityModel.SecurityMode.SimPuk;
        if (!getContext().getResources().getBoolean(R.bool.config_enableBouncerUserSwitcher) || z) {
            int iOrdinal = this.mCurrentSecurityMode.ordinal();
            if ((iOrdinal == 2 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6) ? getResources().getBoolean(R.bool.can_use_one_handed_bouncer) : false) {
                i = 1;
            }
        } else {
            i = 2;
        }
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        KeyguardSecurityContainerController$$ExternalSyntheticLambda6 keyguardSecurityContainerController$$ExternalSyntheticLambda6 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda6();
        keyguardSecurityContainerController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        BouncerInteractor bouncerInteractor = (BouncerInteractor) this.mBouncerInteractor.get();
        if (keyguardSecurityContainer.mCurrentMode == i) {
            return;
        }
        Log.i("KeyguardSecurityView", "Switching mode from " + KeyguardSecurityContainer.modeToString(keyguardSecurityContainer.mCurrentMode) + " to " + KeyguardSecurityContainer.modeToString(i));
        keyguardSecurityContainer.mCurrentMode = i;
        keyguardSecurityContainer.mViewMode.onDestroy();
        if (i == 1) {
            keyguardSecurityContainer.mViewMode = new KeyguardSecurityContainer.OneHandedViewMode();
        } else if (i != 2) {
            keyguardSecurityContainer.mViewMode = new KeyguardSecurityContainer.DefaultViewMode();
        } else {
            Executor executor = keyguardSecurityContainer.mBgExecutor;
            KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = new KeyguardSecurityContainer.UserSwitcherViewMode();
            KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2();
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2.f$0 = userSwitcherViewMode;
            VarHandle.storeStoreFence();
            userSwitcherViewMode.mUserSwitchCallback = keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2;
            userSwitcherViewMode.mUserSwitcherCallback = keyguardSecurityContainerController$$ExternalSyntheticLambda6;
            userSwitcherViewMode.mBgExecutor = executor;
            keyguardSecurityContainer.mViewMode = userSwitcherViewMode;
        }
        GlobalSettings globalSettings = this.mGlobalSettings;
        keyguardSecurityContainer.mGlobalSettings = globalSettings;
        FalsingManager falsingManager = this.mFalsingManager;
        keyguardSecurityContainer.mFalsingManager = falsingManager;
        FalsingA11yDelegate falsingA11yDelegate = this.mFalsingA11yDelegate;
        keyguardSecurityContainer.mFalsingA11yDelegate = falsingA11yDelegate;
        UserSwitcherController userSwitcherController = this.mUserSwitcherController;
        keyguardSecurityContainer.mUserSwitcherController = userSwitcherController;
        keyguardSecurityContainer.mBouncerInteractor = bouncerInteractor;
        KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = keyguardSecurityContainer.mSecurityViewFlipper;
        if (keyguardSecurityViewFlipper == null || globalSettings == null || falsingManager == null || userSwitcherController == null) {
            return;
        }
        keyguardSecurityContainer.mViewMode.init(keyguardSecurityContainer, globalSettings, keyguardSecurityViewFlipper, falsingManager, userSwitcherController, falsingA11yDelegate, bouncerInteractor);
    }

    public OnBackAnimationCallback getBackCallback() {
        return ((KeyguardSecurityContainer) this.mView).getBackCallback();
    }

    public final void getCurrentSecurityController(KeyguardSecurityViewFlipperController.OnViewInflatedCallback onViewInflatedCallback) {
        this.mSecurityViewFlipperController.getSecurityView(this.mCurrentSecurityMode, this.mKeyguardSecurityCallback, onViewInflatedCallback);
    }

    public KeyguardSecurityModel.SecurityMode getCurrentSecurityMode() {
        return this.mCurrentSecurityMode;
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public CharSequence getTitle() {
        return ((KeyguardSecurityContainer) this.mView).getTitle();
    }

    public int getTop() {
        int top = ((KeyguardSecurityContainer) this.mView).getTop();
        return getCurrentSecurityMode() == KeyguardSecurityModel.SecurityMode.Password ? ((KeyguardSecurityContainer) this.mView).findViewById(R.id.keyguard_message_area).getTop() + top : top;
    }

    public final boolean interceptMediaKey(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            if (keyEvent.getAction() != 1) {
                return false;
            }
            if (keyCode != 79 && keyCode != 130 && keyCode != 222 && keyCode != 126 && keyCode != 127) {
                switch (keyCode) {
                    case 85:
                    case 86:
                    case 87:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                        break;
                    default:
                        return false;
                }
            }
            this.mAudioManager.dispatchMediaKeyEvent(keyEvent);
            return true;
        }
        if (keyCode != 79 && keyCode != 130 && keyCode != 222) {
            if (keyCode != 126 && keyCode != 127) {
                switch (keyCode) {
                    case 85:
                        break;
                    case 86:
                    case 87:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                        break;
                    default:
                        return false;
                }
            }
            TelephonyManager telephonyManager = this.mTelephonyManager;
            return (telephonyManager == null || telephonyManager.getCallState() == 0) ? false : true;
        }
        this.mAudioManager.dispatchMediaKeyEvent(keyEvent);
        return true;
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public final boolean needsInput() {
        throw null;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() throws Resources.NotFoundException {
        this.mSecurityViewFlipperController.init();
        ((KeyguardSecurityContainer) this.mView).setBackgroundExecutor(this.mBgExecutor);
        updateResources();
        configureMode();
        this.mExt.updateSecurityContainerViewAndClick((KeyguardSecurityContainer) this.mView);
    }

    public final void onPause() {
        Log.d("KeyguardSecurityView", "screen off, instance " + Integer.toHexString(hashCode()) + " at " + SystemClock.uptimeMillis());
        this.mOnPause = true;
        showPrimarySecurityScreen(true);
        this.mAdminSecondaryLockScreenController.hide();
        if (this.mCurrentSecurityMode != KeyguardSecurityModel.SecurityMode.None) {
            getCurrentSecurityController(new KeyguardSecurityContainerController$$ExternalSyntheticLambda4(2));
        }
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        AlertDialog alertDialog = keyguardSecurityContainer.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
            keyguardSecurityContainer.mAlertDialog = null;
        }
        keyguardSecurityContainer.mSecurityViewFlipper.setWindowInsetsAnimationCallback(null);
        keyguardSecurityContainer.mViewMode.reset();
        ((KeyguardSecurityContainer) this.mView).clearFocus();
    }

    public final void onResume(int i) {
        Log.d("KeyguardSecurityView", "screen on, instance " + Integer.toHexString(hashCode()));
        this.mExt.onResume();
        ((KeyguardSecurityContainer) this.mView).clearFocus();
        ((KeyguardSecurityContainer) this.mView).clearAccessibilityFocus();
        ((KeyguardSecurityContainer) this.mView).requestFocus();
        ((KeyguardSecurityContainer) this.mView).requestAccessibilityFocus();
        KeyguardSecurityModel.SecurityMode securityMode = this.mCurrentSecurityMode;
        char c = 1;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
        KeyguardSecurityModel.SecurityMode securityMode2 = KeyguardSecurityModel.SecurityMode.None;
        if (securityMode != securityMode2) {
            KeyguardSecurityContainer.ViewMode viewMode = ((KeyguardSecurityContainer) this.mView).mViewMode;
            SysUiStatsLog.write(63, viewMode instanceof KeyguardSecurityContainer.SidedSecurityMode ? ((viewMode instanceof KeyguardSecurityContainer.SidedSecurityMode) && ((KeyguardSecurityContainer.SidedSecurityMode) viewMode).isLeftAligned()) ? 3 : 4 : 2);
            if (keyguardUpdateMonitor.useOplusBiometricUnlock() && keyguardUpdateMonitor.getIsFaceAuthenticated()) {
                LogUtil.i("Keyguard", "KeyguardSecurityView", "onResume, face is authenticated");
                return;
            }
            KeyguardSecurityContainerController$$ExternalSyntheticLambda2 keyguardSecurityContainerController$$ExternalSyntheticLambda2 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda2(c == true ? 1 : 0);
            keyguardSecurityContainerController$$ExternalSyntheticLambda2.f$0 = i;
            VarHandle.storeStoreFence();
            getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda2);
        }
        if (keyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        KeyguardSecurityModel.SecurityMode securityMode3 = this.mSecurityModel.getSecurityMode(this.mSelectedUserInteractor.getSelectedUserId());
        boolean z = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mFaceEnrolledAndEnabled;
        keyguardSecurityContainer.mSecurityViewFlipper.setWindowInsetsAnimationCallback(keyguardSecurityContainer.mWindowInsetsAnimationCallback);
        keyguardSecurityContainer.mSwipeUpToRetry = (!z || securityMode3 == KeyguardSecurityModel.SecurityMode.SimPin || securityMode3 == KeyguardSecurityModel.SecurityMode.SimPuk || securityMode3 == securityMode2) ? false : true;
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public final void onStartingToHide() {
        if (this.mCurrentSecurityMode != KeyguardSecurityModel.SecurityMode.None) {
            getCurrentSecurityController(new KeyguardSecurityContainerController$$ExternalSyntheticLambda4(1));
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        ((KeyguardSecurityContainer) this.mView).setSwipeListener(this.mSwipeListener);
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        keyguardSecurityContainer.mMotionEventListeners.add(this.mGlobalTouchListener);
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        this.mUserSwitcherController.addUserSwitchCallback(this.mUserSwitchCallback);
        KeyguardSecurityContainer keyguardSecurityContainer2 = (KeyguardSecurityContainer) this.mView;
        ViewMediatorCallback viewMediatorCallback = this.mViewMediatorCallback;
        keyguardSecurityContainer2.setViewMediatorCallback(viewMediatorCallback);
        ((KeyguardViewMediator.AnonymousClass5) viewMediatorCallback).setNeedsInput(false);
        ((KeyguardSecurityContainer) this.mView).setOnKeyListener(this.mOnKeyListener);
        showPrimarySecurityScreen(false);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mUpdateMonitor.removeCallback(this.mKeyguardUpdateMonitorCallback);
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        keyguardSecurityContainer.mMotionEventListeners.remove(this.mGlobalTouchListener);
        this.mUserSwitcherController.removeUserSwitchCallback(this.mUserSwitchCallback);
    }

    public final void prepareToShow() {
        View viewFindViewById = ((KeyguardSecurityContainer) this.mView).findViewById(R.id.keyguard_bouncer_user_switcher);
        if (viewFindViewById != null) {
            viewFindViewById.setAlpha(0.0f);
        }
        if (ActivityManager.isRunningInUserTestHarness() || ActivityManager.isRunningInTestHarness()) {
            WindowRootViewBlurRepository.Companion.getClass();
            boolean z = SystemProperties.getBoolean("persist.sysui.disableBlur", false);
            View view = this.mView;
            if (z) {
                KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) view;
                keyguardSecurityContainer.mTransparentModeEnabled = false;
                keyguardSecurityContainer.reloadBackgroundColor();
            } else {
                KeyguardSecurityContainer keyguardSecurityContainer2 = (KeyguardSecurityContainer) view;
                keyguardSecurityContainer2.mTransparentModeEnabled = true;
                keyguardSecurityContainer2.reloadBackgroundColor();
            }
        }
    }

    public final void reinflateViewFlipper(KeyguardSecurityViewFlipperController.OnViewInflatedCallback onViewInflatedCallback) {
        KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController = this.mSecurityViewFlipperController;
        keyguardSecurityViewFlipperController.clearViews();
        KeyguardSecurityModel.SecurityMode securityMode = this.mSecurityModel.getSecurityMode(this.mSelectedUserInteractor.getSelectedUserId());
        boolean z = this.mCurrentSecurityMode != securityMode;
        this.mCurrentSecurityMode = securityMode;
        Log.i("KeyguardSecurityView", "reinflateViewFlipper mCurrentSecurityMode: " + this.mCurrentSecurityMode + ",securityModeChanged:" + z);
        KeyguardSecurityModel.SecurityMode securityMode2 = this.mCurrentSecurityMode;
        KeyguardSecurityContainerController$$ExternalSyntheticLambda16 keyguardSecurityContainerController$$ExternalSyntheticLambda16 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda16();
        keyguardSecurityContainerController$$ExternalSyntheticLambda16.f$0 = this;
        keyguardSecurityContainerController$$ExternalSyntheticLambda16.f$1 = z;
        keyguardSecurityContainerController$$ExternalSyntheticLambda16.f$2 = securityMode;
        keyguardSecurityContainerController$$ExternalSyntheticLambda16.f$3 = onViewInflatedCallback;
        VarHandle.storeStoreFence();
        keyguardSecurityViewFlipperController.getSecurityView(securityMode2, this.mKeyguardSecurityCallback, keyguardSecurityContainerController$$ExternalSyntheticLambda16);
    }

    public final void reset() {
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        keyguardSecurityContainer.mViewMode.reset();
        keyguardSecurityContainer.mDisappearAnimRunning = false;
        keyguardSecurityContainer.mIsAppearAnimationDelayed = false;
        Iterator it = this.mSecurityViewFlipperController.mChildren.iterator();
        while (it.hasNext()) {
            ((KeyguardInputViewController) it.next()).reset();
        }
    }

    public void setAlpha(float f) {
        ((KeyguardSecurityContainer) this.mView).setAlpha(f);
    }

    public void setExpansion(float f) {
        setAlpha(MathUtils.constrain(1.0f - (f >= 0.9f ? 1.0f : ((double) f) < 0.6d ? 0.0f : (f - 0.6f) / 0.3f), 0.0f, 1.0f));
        this.mSecurityViewFlipperController.setExpansion(f);
    }

    public final void setInitialMessage() {
        KeyguardViewMediator.AnonymousClass5 anonymousClass5 = (KeyguardViewMediator.AnonymousClass5) this.mViewMediatorCallback;
        KeyguardViewMediator keyguardViewMediator = anonymousClass5.this$0;
        CharSequence charSequence = keyguardViewMediator.mCustomMessage;
        keyguardViewMediator.mCustomMessage = null;
        int i = 0;
        if (!TextUtils.isEmpty(charSequence)) {
            showMessage(charSequence, null, false);
            return;
        }
        int bouncerPromptReason = anonymousClass5.getBouncerPromptReason();
        if (this.mCurrentSecurityMode != KeyguardSecurityModel.SecurityMode.None) {
            if (bouncerPromptReason != 0) {
                Log.i("KeyguardSecurityView", "Strong auth required, reason: " + bouncerPromptReason);
            }
            KeyguardSecurityContainerController$$ExternalSyntheticLambda2 keyguardSecurityContainerController$$ExternalSyntheticLambda2 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda2(i);
            keyguardSecurityContainerController$$ExternalSyntheticLambda2.f$0 = bouncerPromptReason;
            VarHandle.storeStoreFence();
            getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda2);
        }
    }

    public void setInteractable(boolean z) {
        ((KeyguardSecurityContainer) this.mView).setInteractable(z);
    }

    public final void showMessage(CharSequence charSequence, ColorStateList colorStateList, boolean z) {
        if (this.mCurrentSecurityMode != KeyguardSecurityModel.SecurityMode.None) {
            KeyguardSecurityContainerController$$ExternalSyntheticLambda3 keyguardSecurityContainerController$$ExternalSyntheticLambda3 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda3();
            keyguardSecurityContainerController$$ExternalSyntheticLambda3.f$0 = charSequence;
            keyguardSecurityContainerController$$ExternalSyntheticLambda3.f$1 = colorStateList;
            keyguardSecurityContainerController$$ExternalSyntheticLambda3.f$2 = z;
            VarHandle.storeStoreFence();
            getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda3);
        }
    }

    @VisibleForTesting
    public void showMessageForFailedUnlockAttempt(int i, int i2, Integer num, int i3, int i4) {
        int i5 = 1;
        if (i2 == i) {
            if (i2 != (num != null ? num.intValue() : 0)) {
                i5 = 3;
            }
        } else if (i2 != -10000) {
            i5 = 2;
        }
        if (i3 > 0) {
            ((KeyguardSecurityContainer) this.mView).showAlmostAtWipeDialog(i4, i3, i5);
            return;
        }
        Slog.i("KeyguardSecurityView", "Too many unlock attempts; user " + i2 + " will be wiped!");
        ((KeyguardSecurityContainer) this.mView).showWipeDialog(i4, i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean showNextSecurityScreenOrFinish(boolean z, int i, boolean z2, KeyguardSecurityModel.SecurityMode securityMode) {
        boolean z3;
        KeyguardSecurityContainer.BouncerUiEvent bouncerUiEvent;
        boolean z4;
        int i2;
        boolean z5;
        Intent intent;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("showNextSecurityScreenOrFinish(", i, "), targetUserId: ", ", bypassSecondaryLockScreen: ", z);
        sbM.append(z2);
        sbM.append(", expectedSecurityMode: ");
        sbM.append(securityMode);
        Log.d("KeyguardSecurityView", sbM.toString());
        KeyguardSecurityModel.SecurityMode securityMode2 = KeyguardSecurityModel.SecurityMode.Invalid;
        KeyguardSecurityModel.SecurityMode securityMode3 = KeyguardSecurityModel.SecurityMode.SimPuk;
        KeyguardSecurityModel.SecurityMode securityMode4 = KeyguardSecurityModel.SecurityMode.SimPin;
        if (securityMode != securityMode2 && securityMode != getCurrentSecurityMode()) {
            Log.w("KeyguardSecurityView", "Attempted to invoke showNextSecurityScreenOrFinish with securityMode " + securityMode + ", but current mode is " + getCurrentSecurityMode());
            if (!z || (securityMode != securityMode4 && securityMode != securityMode3)) {
                return false;
            }
            Log.i("KeyguardSecurityView", "SimPin/SimPuk dismiss with mode desync, expectedMode=" + securityMode + ", currentMode=" + getCurrentSecurityMode() + ", correcting mode");
            this.mCurrentSecurityMode = securityMode;
        }
        KeyguardSecurityContainer.BouncerUiEvent bouncerUiEvent2 = KeyguardSecurityContainer.BouncerUiEvent.UNKNOWN;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
        boolean zForceIsDismissibleIsKeepingDeviceUnlocked = keyguardUpdateMonitor.forceIsDismissibleIsKeepingDeviceUnlocked();
        KeyguardSecurityModel keyguardSecurityModel = this.mSecurityModel;
        if (zForceIsDismissibleIsKeepingDeviceUnlocked) {
            bouncerUiEvent = bouncerUiEvent2;
            z3 = false;
            z4 = true;
            i2 = 5;
        } else if (keyguardUpdateMonitor.getUserHasTrust(i) && !keyguardUpdateMonitor.getEx().isLockDeadState()) {
            bouncerUiEvent = KeyguardSecurityContainer.BouncerUiEvent.BOUNCER_DISMISS_EXTENDED_ACCESS;
            z3 = false;
            i2 = 3;
            z4 = true;
        } else if (!keyguardUpdateMonitor.getUserUnlockedWithBiometric(i) || keyguardUpdateMonitor.getEx().isLockDeadState()) {
            KeyguardSecurityModel.SecurityMode currentSecurityMode = getCurrentSecurityMode();
            KeyguardSecurityModel.SecurityMode securityMode5 = KeyguardSecurityModel.SecurityMode.None;
            if (securityMode5 == currentSecurityMode) {
                KeyguardSecurityModel.SecurityMode securityMode6 = keyguardSecurityModel.getSecurityMode(i);
                if (securityMode5 == securityMode6) {
                    bouncerUiEvent = KeyguardSecurityContainer.BouncerUiEvent.BOUNCER_DISMISS_NONE_SECURITY;
                    i2 = 0;
                    z5 = true;
                } else {
                    showSecurityScreen(securityMode6);
                    bouncerUiEvent = bouncerUiEvent2;
                    z5 = false;
                    i2 = -1;
                }
                z3 = false;
                z4 = z5;
            } else if (z) {
                switch (getCurrentSecurityMode().ordinal()) {
                    case 2:
                    case 3:
                    case 4:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        z3 = false;
                        bouncerUiEvent = KeyguardSecurityContainer.BouncerUiEvent.BOUNCER_DISMISS_PASSWORD;
                        z4 = true;
                        i2 = 1;
                        break;
                    case 5:
                    case 6:
                        KeyguardSecurityModel.SecurityMode securityMode7 = keyguardSecurityModel.getSecurityMode(i);
                        z3 = false;
                        Object[] objArr = this.mLockPatternUtils.isLockScreenDisabled(this.mSelectedUserInteractor.getSelectedUserId()) || !((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isUserSetup(i);
                        if (securityMode7 != securityMode5 || objArr != true) {
                            if (Arrays.asList(securityMode4, securityMode3).contains(securityMode7)) {
                                showSecurityScreen(securityMode7);
                            } else {
                                showSecurityScreen(securityMode7);
                            }
                            bouncerUiEvent = bouncerUiEvent2;
                            z4 = z3;
                            i2 = -1;
                            break;
                        } else {
                            bouncerUiEvent = KeyguardSecurityContainer.BouncerUiEvent.BOUNCER_DISMISS_SIM;
                            z4 = true;
                            i2 = 4;
                            break;
                        }
                        break;
                    default:
                        Objects.toString(getCurrentSecurityMode());
                        showPrimarySecurityScreen(false);
                        z3 = false;
                        bouncerUiEvent = bouncerUiEvent2;
                        z4 = z3;
                        i2 = -1;
                        break;
                }
            } else {
                z3 = false;
                if (keyguardUpdateMonitor.getEx().getPasswordMatchSucceed()) {
                    bouncerUiEvent = KeyguardSecurityContainer.BouncerUiEvent.BOUNCER_DISMISS_PASSWORD;
                    z4 = true;
                    i2 = 1;
                }
                bouncerUiEvent = bouncerUiEvent2;
                z4 = z3;
                i2 = -1;
            }
        } else {
            bouncerUiEvent = KeyguardSecurityContainer.BouncerUiEvent.BOUNCER_DISMISS_BIOMETRIC;
            z3 = false;
            z4 = true;
            i2 = 2;
        }
        if (!z || z4) {
            KeyguardSecurityModel.SecurityMode securityMode8 = keyguardSecurityModel.getSecurityMode(i);
            if (Arrays.asList(securityMode4, securityMode3).contains(securityMode8)) {
                showSecurityScreen(securityMode8);
                z4 = z3;
                i2 = -1;
            }
        }
        if (z4) {
            Lazy lazy = this.mSecureLockDeviceInteractor;
            if (((Boolean) ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled().getValue()).booleanValue() && !((Boolean) ((SecureLockDeviceInteractor) lazy.get()).isAuthenticatedButPendingDismissal().getValue()).booleanValue()) {
                Log.d("KeyguardSecurityView", "Secure lock device biometric auth required after primary auth");
                return z3;
            }
        }
        StringBuilder sbM2 = RowView$$ExternalSyntheticOutline0.m("showNextSecurityScreenOrFinish finish: ", ",securityMode=", z4);
        sbM2.append(getCurrentSecurityMode());
        Log.i("KeyguardSecurityView", sbM2.toString());
        if (!z4 || z2 || (intent = (Intent) keyguardUpdateMonitor.mSecondaryLockscreenRequirement.get(Integer.valueOf(i))) == null) {
            if (i2 != -1) {
                this.mMetricsLogger.write(new LogMaker(197).setType(5).setSubtype(i2));
            }
            if (bouncerUiEvent != bouncerUiEvent2) {
                this.mUiEventLogger.log(bouncerUiEvent, getSessionId());
            }
            if (z4) {
                this.mKeyguardSecurityCallback.finish(i);
            }
            return z4;
        }
        AdminSecondaryLockScreenController adminSecondaryLockScreenController = this.mAdminSecondaryLockScreenController;
        ConstraintLayout constraintLayout = adminSecondaryLockScreenController.mParent;
        AdminSecondaryLockScreenController.AdminSecurityView adminSecurityView = adminSecondaryLockScreenController.mView;
        if (adminSecondaryLockScreenController.mClient == null) {
            adminSecondaryLockScreenController.mContext.bindService(intent, adminSecondaryLockScreenController.mConnection, 1);
        }
        if (adminSecurityView.isAttachedToWindow()) {
            return z3;
        }
        constraintLayout.addView(adminSecurityView);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        boolean z6 = z3;
        constraintSet.connect(adminSecurityView.getId(), 3, z6 ? 1 : 0, 3);
        constraintSet.connect(adminSecurityView.getId(), 6, z6 ? 1 : 0, 6);
        constraintSet.connect(adminSecurityView.getId(), 7, z6 ? 1 : 0, 7);
        constraintSet.connect(adminSecurityView.getId(), 4, z6 ? 1 : 0, 4);
        constraintSet.constrainHeight(adminSecurityView.getId(), z6 ? 1 : 0);
        constraintSet.constrainWidth(adminSecurityView.getId(), z6 ? 1 : 0);
        constraintSet.applyTo(constraintLayout);
        return z6;
    }

    public final void showPrimarySecurityScreen(boolean z) {
        Log.d("KeyguardSecurityView", "show()");
        KeyguardSecurityContainerController$$ExternalSyntheticLambda8 keyguardSecurityContainerController$$ExternalSyntheticLambda8 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda8();
        keyguardSecurityContainerController$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardSecurityModel.SecurityMode securityMode = (KeyguardSecurityModel.SecurityMode) DejankUtils.whitelistIpcs(keyguardSecurityContainerController$$ExternalSyntheticLambda8);
        Log.i("KeyguardSecurityView", "showPrimarySecurityScreen(turningOff=" + z + "), securityMode: " + securityMode);
        ((PrimaryBouncerInteractor) this.mPrimaryBouncerInteractor.get()).setLastShownPrimarySecurityScreen(securityMode);
        showSecurityScreen(securityMode);
    }

    @VisibleForTesting
    public void showSecurityScreen(KeyguardSecurityModel.SecurityMode securityMode) {
        Log.d("KeyguardSecurityView", "showSecurityScreen(" + securityMode + ") mCurrentSecurityMode(" + this.mCurrentSecurityMode + ")");
        int i = 0;
        if (securityMode == KeyguardSecurityModel.SecurityMode.Invalid || securityMode == this.mCurrentSecurityMode) {
            this.mOnPause = false;
            return;
        }
        getCurrentSecurityController(new KeyguardSecurityContainerController$$ExternalSyntheticLambda4(i));
        boolean z = this.mCurrentSecurityMode != securityMode;
        this.mCurrentSecurityMode = securityMode;
        if (this.mOnPause) {
            Log.d("KeyguardSecurityView", "don't show newView because mOnPause is true");
            this.mOnPause = false;
            if (z) {
                this.mSecurityModeChangedButOnPause = true;
                return;
            }
            return;
        }
        KeyguardSecurityContainerController$$ExternalSyntheticLambda1 keyguardSecurityContainerController$$ExternalSyntheticLambda1 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda1(2);
        keyguardSecurityContainerController$$ExternalSyntheticLambda1.f$0 = this;
        keyguardSecurityContainerController$$ExternalSyntheticLambda1.f$1 = securityMode;
        VarHandle.storeStoreFence();
        getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda1);
    }

    public final boolean startDisappearAnimation(Runnable runnable) {
        Log.i("KeyguardSecurityView", "startDisappearAnimation(), mCurrentSecurityMode:" + this.mCurrentSecurityMode);
        if (this.mCurrentSecurityMode != KeyguardSecurityModel.SecurityMode.None) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
            if (!keyguardUpdateMonitor.useOplusBiometricUnlock()) {
                KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
                KeyguardSecurityModel.SecurityMode securityMode = this.mCurrentSecurityMode;
                keyguardSecurityContainer.mDisappearAnimRunning = true;
                if (securityMode == KeyguardSecurityModel.SecurityMode.Password && (keyguardSecurityContainer.mSecurityViewFlipper.getSecurityView() instanceof KeyguardPasswordView)) {
                    KeyguardPasswordView keyguardPasswordView = (KeyguardPasswordView) keyguardSecurityContainer.mSecurityViewFlipper.getSecurityView();
                    KeyguardSecurityContainer$$ExternalSyntheticLambda5 keyguardSecurityContainer$$ExternalSyntheticLambda5 = new KeyguardSecurityContainer$$ExternalSyntheticLambda5();
                    keyguardSecurityContainer$$ExternalSyntheticLambda5.f$0 = keyguardSecurityContainer;
                    VarHandle.storeStoreFence();
                    keyguardPasswordView.setDisappearAnimationListener(keyguardSecurityContainer$$ExternalSyntheticLambda5);
                } else {
                    keyguardSecurityContainer.mViewMode.startDisappearAnimation(securityMode);
                }
            }
            if (keyguardUpdateMonitor.getIsFaceAuthenticated()) {
                LogUtil.i("Keyguard", "KeyguardSecurityView", "startDisappearAnimation, face is authenticated, onFinishRunnable:" + runnable);
                if (runnable != null) {
                    runnable.run();
                    return true;
                }
            } else {
                KeyguardSecurityContainerController$$ExternalSyntheticLambda13 keyguardSecurityContainerController$$ExternalSyntheticLambda13 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda13(0);
                keyguardSecurityContainerController$$ExternalSyntheticLambda13.f$0 = runnable;
                VarHandle.storeStoreFence();
                getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda13);
            }
        }
        return true;
    }

    public final void updateResources() throws Resources.NotFoundException {
        Resources resources = ((KeyguardSecurityContainer) this.mView).getResources();
        int integer = resources.getBoolean(R.bool.can_use_one_handed_bouncer) ? resources.getInteger(R.integer.keyguard_host_view_one_handed_gravity) : resources.getInteger(R.integer.keyguard_host_view_gravity);
        resources.getDimensionPixelSize(R.dimen.keyguard_host_view_translation_y);
        if (((KeyguardSecurityContainer) this.mView).getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((KeyguardSecurityContainer) this.mView).getLayoutParams();
            if (layoutParams.gravity != integer) {
                layoutParams.gravity = integer;
                ((KeyguardSecurityContainer) this.mView).setLayoutParams(layoutParams);
            }
        }
        int i = getResources().getConfiguration().orientation;
        if (i != this.mLastOrientation) {
            this.mLastOrientation = i;
            configureMode();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSecurityContainerController$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 implements KeyguardSecurityCallback, KeyguardSecurityContainer.SwipeListener {
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void dismiss(int i, KeyguardSecurityModel.SecurityMode securityMode) {
            dismiss(true, i, false, securityMode);
        }

        public void finish(int i) {
            boolean zOnDismiss;
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            SysuiStatusBarStateController sysuiStatusBarStateController = keyguardSecurityContainerController.mStatusBarStateController;
            ViewMediatorCallback viewMediatorCallback = keyguardSecurityContainerController.mViewMediatorCallback;
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardSecurityContainerController.mUpdateMonitor;
            OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = keyguardSecurityContainerController.mOplusKeyguardViewMediator;
            keyguardSecurityContainerController.mWillRunDismissFromKeyguard = false;
            if (keyguardSecurityContainerController.mDismissAction == null || (((StatusBarStateControllerImpl) sysuiStatusBarStateController).mSkipActionDueToUserSwitch && oplusKeyguardViewMediatorEx.isMultiUserBeginSwitch())) {
                zOnDismiss = false;
            } else {
                zOnDismiss = keyguardSecurityContainerController.mDismissAction.onDismiss();
                keyguardSecurityContainerController.mWillRunDismissFromKeyguard = keyguardSecurityContainerController.mDismissAction.willRunAnimationOnKeyguard();
                keyguardSecurityContainerController.mDismissAction = null;
                keyguardSecurityContainerController.mCancelAction = null;
            }
            if (viewMediatorCallback != null) {
                if (((StatusBarStateControllerImpl) sysuiStatusBarStateController).mKeepStayOnKeyguard && !oplusKeyguardViewMediatorEx.isMultiUserBeginSwitch()) {
                    if (oplusKeyguardViewMediatorEx.isKeyguardDoneDelayForMultiUserSwitch) {
                        oplusKeyguardViewMediatorEx.resetKeyguardDoneDelayForMultiUserSwitchIfNeeded();
                    }
                    keyguardUpdateMonitor.getEx().setPasswordMatchSucceed(true);
                    StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) ((KeyguardViewController) ((KeyguardViewMediator.AnonymousClass5) viewMediatorCallback).this$0.mKeyguardViewControllerLazy.get());
                    statusBarKeyguardViewManager.hideBouncer(false);
                    statusBarKeyguardViewManager.updateStates();
                    return;
                }
                if (oplusKeyguardViewMediatorEx.isMultiUserBeginSwitch() && oplusKeyguardViewMediatorEx.getUserSwitchShouldKeyguardDoneDelay()) {
                    Log.d("KeyguardSecurityView", "KeyguardDone delay until to onBeforeUserSwitching()");
                    keyguardUpdateMonitor.getEx().setPasswordMatchSucceed(false);
                    oplusKeyguardViewMediatorEx.sendKeyguardDoneDelayForMultiUserSwitch();
                    return;
                }
                if (oplusKeyguardViewMediatorEx.isKeyguardDoneDelayForMultiUserSwitch) {
                    Log.d("KeyguardSecurityView", "KeyguardDone already delayed for multi-user switch, wait onBeforeUserSwitching()");
                    keyguardUpdateMonitor.getEx().setPasswordMatchSucceed(false);
                    return;
                }
                keyguardUpdateMonitor.getEx().setPasswordMatchSucceed(false);
                if (!zOnDismiss) {
                    ((KeyguardViewMediator.AnonymousClass5) viewMediatorCallback).keyguardDone(i);
                    return;
                }
                KeyguardViewMediator.AnonymousClass5 anonymousClass5 = (KeyguardViewMediator.AnonymousClass5) viewMediatorCallback;
                anonymousClass5.getClass();
                Log.d("KeyguardViewMediator", "keyguardDonePending: " + i);
                KeyguardViewMediator keyguardViewMediator = anonymousClass5.this$0;
                if (i != keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId() && !keyguardViewMediator.mOplusKeyguardViewMediator.isMultiUserBeginSwitch() && i != OsBinderCacheUtils.getStudySpaceUserId()) {
                    Log.d("KeyguardViewMediator", "keyguardDonePending is return");
                    return;
                }
                Trace.beginSection("KeyguardViewMediator.mViewMediatorCallback#keyguardDonePending");
                Optional optional = keyguardViewMediator.mUiLatencyStatsManager;
                KeyguardViewMediator$$ExternalSyntheticLambda1 keyguardViewMediator$$ExternalSyntheticLambda1 = new KeyguardViewMediator$$ExternalSyntheticLambda1(6);
                keyguardViewMediator$$ExternalSyntheticLambda1.f$0 = anonymousClass5;
                VarHandle.storeStoreFence();
                optional.ifPresent(keyguardViewMediator$$ExternalSyntheticLambda1);
                keyguardViewMediator.mKeyguardDonePendingForUser = i;
                keyguardViewMediator.mHideAnimationRun = true;
                keyguardViewMediator.mHideAnimationRunning = true;
                ((StatusBarKeyguardViewManager) ((KeyguardViewController) keyguardViewMediator.mKeyguardViewControllerLazy.get())).startPreHideAnimation(keyguardViewMediator.new OnHideAnimationFinished(i));
                keyguardViewMediator.mHandler.sendEmptyMessageDelayed(13, 3000L);
                Trace.endSection();
            }
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void onAttemptLockoutStart(long j) throws Throwable {
            this.this$0.mBouncerMessageInteractor.onPrimaryAuthLockedOut(j);
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void onCancelClicked() {
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) ((KeyguardViewController) ((KeyguardViewMediator.AnonymousClass5) this.this$0.mViewMediatorCallback).this$0.mKeyguardViewControllerLazy.get());
            statusBarKeyguardViewManager.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            KeyguardUpdateMonitor keyguardUpdateMonitor = statusBarKeyguardViewManager.mKeyguardUpdateManager;
            long jLongValue = jCurrentTimeMillis - keyguardUpdateMonitor.getOplusPasswordVerifyingStartTime().longValue();
            if (keyguardUpdateMonitor.useOplusBiometricUnlock()) {
                if (!keyguardUpdateMonitor.getOplusPasswordVerifying() || jLongValue > 200) {
                    statusBarKeyguardViewManager.onBackPressed();
                }
            }
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void onUserInput() {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            JavaAdapter javaAdapter = (JavaAdapter) keyguardSecurityContainerController.mJavaAdapter.get();
            AuthenticationInteractor authenticationInteractor = (AuthenticationInteractor) keyguardSecurityContainerController.mAuthenticationInteractor.get();
            Objects.requireNonNull(authenticationInteractor);
            KeyguardSecurityContainerController$3$$ExternalSyntheticLambda0 keyguardSecurityContainerController$3$$ExternalSyntheticLambda0 = new KeyguardSecurityContainerController$3$$ExternalSyntheticLambda0();
            keyguardSecurityContainerController$3$$ExternalSyntheticLambda0.f$0 = authenticationInteractor;
            VarHandle.storeStoreFence();
            final int i = 0;
            final int i2 = 1;
            final int i3 = 2;
            javaAdapter.runSuspend(keyguardSecurityContainerController$3$$ExternalSyntheticLambda0, new Function1() { // from class: com.android.keyguard.KeyguardSecurityContainerController$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i) {
                        case 0:
                            break;
                        case 1:
                            break;
                        default:
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }, new Function1() { // from class: com.android.keyguard.KeyguardSecurityContainerController$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i2) {
                        case 0:
                            break;
                        case 1:
                            break;
                        default:
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }, new Function1() { // from class: com.android.keyguard.KeyguardSecurityContainerController$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i3) {
                        case 0:
                            break;
                        case 1:
                            break;
                        default:
                            break;
                    }
                    return Unit.INSTANCE;
                }
            });
            keyguardSecurityContainerController.mBouncerMessageInteractor.onPrimaryBouncerUserInput();
            keyguardSecurityContainerController.mDeviceEntryFaceAuthInteractor.onPrimaryBouncerUserInput();
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void reportUnlockAttempt(int i, Duration duration, boolean z, boolean z2) {
            int i2;
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            if (duration.isZero() && !z) {
                keyguardSecurityContainerController.mBouncerMessageInteractor.onPrimaryAuthIncorrectAttempt(z2);
            }
            KeyguardSecurityContainer.ViewMode viewMode = ((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).mViewMode;
            int i3 = viewMode instanceof KeyguardSecurityContainer.SidedSecurityMode ? ((viewMode instanceof KeyguardSecurityContainer.SidedSecurityMode) && ((KeyguardSecurityContainer.SidedSecurityMode) viewMode).isLeftAligned()) ? 1 : 2 : 0;
            if (z) {
                SysUiStatsLog.write(64, 2, i3);
                keyguardSecurityContainerController.mLockPatternUtils.reportSuccessfulPasswordAttempt(i);
                ThreadUtils.postOnBackgroundThread(new KeyguardSecurityContainerController$3$$ExternalSyntheticLambda4());
            } else {
                SysUiStatsLog.write(64, 1, i3);
                int currentFailedPasswordAttempts = keyguardSecurityContainerController.mLockPatternUtils.getCurrentFailedPasswordAttempts(i) + 1;
                ExifInterface$$ExternalSyntheticOutline1.m(currentFailedPasswordAttempts, "reportFailedPatternAttempt: #", "KeyguardSecurityView");
                int maximumFailedPasswordsForWipe = keyguardSecurityContainerController.mDevicePolicyManager.getMaximumFailedPasswordsForWipe(null, i);
                int i4 = maximumFailedPasswordsForWipe > 0 ? maximumFailedPasswordsForWipe - currentFailedPasswordAttempts : Integer.MAX_VALUE;
                if (i4 < 5) {
                    i2 = i;
                    keyguardSecurityContainerController.showMessageForFailedUnlockAttempt(i2, keyguardSecurityContainerController.mDevicePolicyManager.getProfileWithMinimumFailedPasswordsForWipe(i), keyguardSecurityContainerController.mSelectedUserInteractor.getMainUserId(), i4, currentFailedPasswordAttempts);
                } else {
                    i2 = i;
                }
                keyguardSecurityContainerController.mLockPatternUtils.reportFailedPasswordAttempt(i2);
                if (duration.isPositive()) {
                    keyguardSecurityContainerController.mLockPatternUtils.reportPasswordLockout(duration, i2);
                }
            }
            keyguardSecurityContainerController.mMetricsLogger.write(new LogMaker(197).setType(z ? 10 : 11));
            keyguardSecurityContainerController.mUiEventLogger.log(z ? KeyguardSecurityContainer.BouncerUiEvent.BOUNCER_PASSWORD_SUCCESS : KeyguardSecurityContainer.BouncerUiEvent.BOUNCER_PASSWORD_FAILURE, keyguardSecurityContainerController.getSessionId());
            KeyguardSecurityModel.SecurityMode securityMode = keyguardSecurityContainerController.mCurrentSecurityMode;
            if (securityMode == KeyguardSecurityModel.SecurityMode.Password) {
                keyguardSecurityContainerController.mUiEventLogger.log(z ? BouncerUiEvent.BOUNCER_SUCCESS_PASSWORD : BouncerUiEvent.BOUNCER_FAILURE_PASSWORD, keyguardSecurityContainerController.getSessionId());
            } else if (securityMode == KeyguardSecurityModel.SecurityMode.PIN) {
                keyguardSecurityContainerController.mUiEventLogger.log(z ? BouncerUiEvent.BOUNCER_SUCCESS_PIN : BouncerUiEvent.BOUNCER_FAILURE_PIN, keyguardSecurityContainerController.getSessionId());
            } else if (securityMode == KeyguardSecurityModel.SecurityMode.Pattern) {
                keyguardSecurityContainerController.mUiEventLogger.log(z ? BouncerUiEvent.BOUNCER_SUCCESS_PATTERN : BouncerUiEvent.BOUNCER_FAILURE_PATTERN, keyguardSecurityContainerController.getSessionId());
            }
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void reset() {
            ((KeyguardViewMediator.AnonymousClass5) this.this$0.mViewMediatorCallback).this$0.resetStateLocked();
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void showCurrentSecurityScreen() {
            this.this$0.showPrimarySecurityScreen(false);
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void updateBouncerState(boolean z) {
            this.this$0.mExt.updateBouncerState(1, z);
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void userActivity() {
            ((KeyguardViewMediator.AnonymousClass5) this.this$0.mViewMediatorCallback).this$0.userActivity();
        }

        public void dismiss(boolean z, int i, boolean z2, KeyguardSecurityModel.SecurityMode securityMode) {
            this.this$0.showNextSecurityScreenOrFinish(z, i, z2, securityMode);
        }
    }
}
