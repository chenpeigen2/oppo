package com.android.keyguard;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.biometrics.BiometricSourceType;
import android.os.VibrationAttributes;
import android.util.DisplayMetrics;
import android.util.MathUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.AuthRippleController;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.doze.util.BurnInHelperKt;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.oplus.keyguard.OplusLockIconViewControllerExImpl;
import com.oplusos.keyguard.OplusLockIconViewController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusLegacyLockIconViewController implements Dumpable, OplusLockIconViewController {
    public static final int sLockIconRadiusPx = (int) ((DisplayMetrics.DENSITY_DEVICE_STABLE / 160.0f) * 36.0f);
    public final OplusLegacyLockIconViewController$$ExternalSyntheticLambda4 mA11yClickListener;
    public final AnonymousClass1 mAccessibilityDelegate;
    public final AccessibilityManager mAccessibilityManager;
    public final OplusLegacyLockIconViewController$$ExternalSyntheticLambda5 mAccessibilityStateChangeListener;
    public final AuthController mAuthController;
    public final AnonymousClass7 mAuthControllerCallback;
    public int mBottomPaddingPx;
    public boolean mCanDismissLockScreen;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass6 mConfigurationListener;
    public final Context mContext;
    public int mDefaultPaddingPx;
    public boolean mDownDetected;
    final Consumer<Float> mDozeTransitionCallback;
    public final DelayableExecutor mExecutor;
    public final FalsingManager mFalsingManager;
    public final FeatureFlags mFeatureFlags;
    public float mHeightPixels;
    public float mInterpolatedDarkAmount;
    public boolean mIsActiveDreamLockscreenHosted;
    final Consumer<Boolean> mIsActiveDreamLockscreenHostedCallback;
    public boolean mIsBouncerShowing;
    public boolean mIsDozing;
    final Consumer<Boolean> mIsDozingCallback;
    public boolean mIsKeyguardShowing;
    public final AnonymousClass5 mKeyguardStateCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public final KeyguardViewController mKeyguardViewController;
    public CharSequence mLockedLabel;
    public ExecutorImpl.ExecutionToken mLongPressCancelRunnable;
    public final long mLongPressTimeout;
    public final int mMaxBurnInOffsetX;
    public final int mMaxBurnInOffsetY;
    public final OplusLockIconViewControllerEx mOplusLockIconViewController;
    public final PrimaryBouncerInteractor mPrimaryBouncerInteractor;
    public final Resources mResources;
    public boolean mRunningFPS;
    public boolean mShowAodLockIcon;
    public boolean mShowAodUnlockedIcon;
    public boolean mShowLockIcon;
    public boolean mShowUnlockIcon;
    public int mStatusBarState;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass3 mStatusBarStateListener;
    public boolean mUdfpsEnrolled;
    public boolean mUdfpsSupported;
    public CharSequence mUnlockedLabel;
    public VelocityTracker mVelocityTracker;
    public final VibratorHelper mVibrator;
    public OplusLockIconView mView;
    public float mWidthPixels;
    public int mActivePointerId = -1;
    public final Rect mSensorTouchLocation = new Rect();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.OplusLegacyLockIconViewController$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public /* synthetic */ OplusLegacyLockIconViewController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            int i = OplusLegacyLockIconViewController.sLockIconRadiusPx;
            oplusLegacyLockIconViewController.registerCallbacks$2();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            oplusLegacyLockIconViewController.mAuthController.removeCallback(oplusLegacyLockIconViewController.mAuthControllerCallback);
            oplusLegacyLockIconViewController.mConfigurationController.removeCallback(oplusLegacyLockIconViewController.mConfigurationListener);
            oplusLegacyLockIconViewController.mKeyguardUpdateMonitor.removeCallback(oplusLegacyLockIconViewController.mKeyguardUpdateMonitorCallback);
            oplusLegacyLockIconViewController.mStatusBarStateController.removeCallback(oplusLegacyLockIconViewController.mStatusBarStateListener);
            ((KeyguardStateControllerImpl) oplusLegacyLockIconViewController.mKeyguardStateController).removeCallback(oplusLegacyLockIconViewController.mKeyguardStateCallback);
            oplusLegacyLockIconViewController.mAccessibilityManager.removeAccessibilityStateChangeListener(oplusLegacyLockIconViewController.mAccessibilityStateChangeListener);
            oplusLegacyLockIconViewController.mOplusLockIconViewController.onViewDetached();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.OplusLegacyLockIconViewController$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 implements StatusBarStateController.StateListener {
        public /* synthetic */ OplusLegacyLockIconViewController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            oplusLegacyLockIconViewController.mInterpolatedDarkAmount = f2;
            oplusLegacyLockIconViewController.mView.setDozeAmount(f2);
            oplusLegacyLockIconViewController.updateBurnInOffsets$1();
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            oplusLegacyLockIconViewController.mIsDozing = z;
            oplusLegacyLockIconViewController.updateBurnInOffsets$1();
            oplusLegacyLockIconViewController.updateVisibility$2();
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            oplusLegacyLockIconViewController.mStatusBarState = i;
            oplusLegacyLockIconViewController.mView.getExt().onStatusBarStateChanged(i);
            oplusLegacyLockIconViewController.updateVisibility$2();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.OplusLegacyLockIconViewController$4, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass4 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ OplusLegacyLockIconViewController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            if (oplusLegacyLockIconViewController.mKeyguardUpdateMonitor.useOplusBiometricUnlock() && biometricSourceType == BiometricSourceType.FACE) {
                oplusLegacyLockIconViewController.mOplusLockIconViewController.updateFaceAuthFailed(false);
                oplusLegacyLockIconViewController.updateVisibility$2();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            if (oplusLegacyLockIconViewController.mKeyguardUpdateMonitor.useOplusBiometricUnlock() && biometricSourceType == BiometricSourceType.FACE) {
                oplusLegacyLockIconViewController.mOplusLockIconViewController.updateFaceAuthFailed(true);
                oplusLegacyLockIconViewController.updateVisibility$2();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            boolean z2 = oplusLegacyLockIconViewController.mRunningFPS;
            if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
                oplusLegacyLockIconViewController.mRunningFPS = z;
            }
            if (z2 != oplusLegacyLockIconViewController.mRunningFPS) {
                oplusLegacyLockIconViewController.updateVisibility$2();
            }
            if (oplusLegacyLockIconViewController.mKeyguardUpdateMonitor.useOplusBiometricUnlock() && biometricSourceType == BiometricSourceType.FACE && z) {
                oplusLegacyLockIconViewController.mOplusLockIconViewController.updateFaceAuthFailed(true);
                oplusLegacyLockIconViewController.updateVisibility$2();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardBouncerStateChanged(boolean z) {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            oplusLegacyLockIconViewController.mIsBouncerShowing = z;
            oplusLegacyLockIconViewController.updateVisibility$2();
            oplusLegacyLockIconViewController.mView.getExt().onKeyguardBouncerStateChanged(z);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onResolutionChanged() {
            this.this$0.mOplusLockIconViewController.onResolutionChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.OplusLegacyLockIconViewController$5, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass5 implements KeyguardStateController.Callback {
        public /* synthetic */ OplusLegacyLockIconViewController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardFadingAwayChanged() {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            int i = OplusLegacyLockIconViewController.sLockIconRadiusPx;
            oplusLegacyLockIconViewController.updateKeyguardShowing();
            oplusLegacyLockIconViewController.updateVisibility$2();
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardGoingAwayChanged() {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            if (((KeyguardStateControllerImpl) oplusLegacyLockIconViewController.mKeyguardStateController).mKeyguardGoingAway) {
                oplusLegacyLockIconViewController.mOplusLockIconViewController.updateFaceAuthFailed(true);
            }
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            oplusLegacyLockIconViewController.mCanDismissLockScreen = ((KeyguardStateControllerImpl) oplusLegacyLockIconViewController.mKeyguardStateController).mCanDismissLockScreen;
            oplusLegacyLockIconViewController.mIsBouncerShowing = ((StatusBarKeyguardViewManager) oplusLegacyLockIconViewController.mKeyguardViewController).isBouncerShowing();
            oplusLegacyLockIconViewController.updateKeyguardShowing();
            oplusLegacyLockIconViewController.updateVisibility$2();
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onUnlockedChanged() {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            oplusLegacyLockIconViewController.mCanDismissLockScreen = ((KeyguardStateControllerImpl) oplusLegacyLockIconViewController.mKeyguardStateController).mCanDismissLockScreen;
            oplusLegacyLockIconViewController.updateKeyguardShowing();
            oplusLegacyLockIconViewController.updateVisibility$2();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.OplusLegacyLockIconViewController$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass6 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ OplusLegacyLockIconViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            int i = OplusLegacyLockIconViewController.sLockIconRadiusPx;
            oplusLegacyLockIconViewController.updateConfiguration$4();
            oplusLegacyLockIconViewController.mView.updateColorAndBackgroundVisibility();
            oplusLegacyLockIconViewController.mOplusLockIconViewController.hideHintImmediate();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            OplusLockIconView oplusLockIconView = oplusLegacyLockIconViewController.mView;
            if (oplusLockIconView != null) {
                Context context = oplusLegacyLockIconViewController.mContext;
                if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).useOplusBiometricUnlock()) {
                    oplusLockIconView.getExt().onDensityOrFontScaleChanged(context);
                    oplusLockIconView.setImageDrawable(null);
                }
                oplusLegacyLockIconViewController.updateVisibility$2();
            }
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onLayoutDirectionChanged(boolean z) {
            this.this$0.mView.getExt().onLayoutDirectionChanged(z);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onSmallestScreenWidthChanged() {
            this.this$0.mOplusLockIconViewController.onSmallestScreenWidthChanged();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            int i = OplusLegacyLockIconViewController.sLockIconRadiusPx;
            oplusLegacyLockIconViewController.mView.updateColorAndBackgroundVisibility();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onUiModeChanged() {
            OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.this$0;
            int i = OplusLegacyLockIconViewController.sLockIconRadiusPx;
            oplusLegacyLockIconViewController.mView.updateColorAndBackgroundVisibility();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.OplusLegacyLockIconViewController$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass7 implements AuthController.Callback {
        public /* synthetic */ OplusLegacyLockIconViewController this$0;

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onAllAuthenticatorsRegistered(int i) {
            if (i == 2) {
                OplusLegacyLockIconViewController.m5136$$Nest$mupdateUdfpsConfig(this.this$0);
            }
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onEnrollmentsChanged(int i) {
            if (i == 2) {
                OplusLegacyLockIconViewController.m5136$$Nest$mupdateUdfpsConfig(this.this$0);
            }
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onUdfpsLocationChanged(UdfpsOverlayParams udfpsOverlayParams) {
            OplusLegacyLockIconViewController.m5136$$Nest$mupdateUdfpsConfig(this.this$0);
        }
    }

    /* renamed from: -$$Nest$mupdateUdfpsConfig, reason: not valid java name */
    public static void m5136$$Nest$mupdateUdfpsConfig(OplusLegacyLockIconViewController oplusLegacyLockIconViewController) {
        DelayableExecutor delayableExecutor = oplusLegacyLockIconViewController.mExecutor;
        OplusLegacyLockIconViewController$$ExternalSyntheticLambda7 oplusLegacyLockIconViewController$$ExternalSyntheticLambda7 = new OplusLegacyLockIconViewController$$ExternalSyntheticLambda7(1);
        oplusLegacyLockIconViewController$$ExternalSyntheticLambda7.f$0 = oplusLegacyLockIconViewController;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(oplusLegacyLockIconViewController$$ExternalSyntheticLambda7);
    }

    static {
        VibrationAttributes.createForUsage(18);
    }

    /* JADX WARN: Type inference failed for: r3v16, types: [com.android.keyguard.OplusLegacyLockIconViewController$1] */
    public OplusLegacyLockIconViewController(StatusBarStateController statusBarStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardViewController keyguardViewController, KeyguardStateController keyguardStateController, FalsingManager falsingManager, AuthController authController, DumpManager dumpManager, AccessibilityManager accessibilityManager, ConfigurationController configurationController, DelayableExecutor delayableExecutor, VibratorHelper vibratorHelper, AuthRippleController authRippleController, Resources resources, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, FeatureFlags featureFlags, PrimaryBouncerInteractor primaryBouncerInteractor, Context context, Lazy lazy) {
        OplusLegacyLockIconViewController$$ExternalSyntheticLambda1 oplusLegacyLockIconViewController$$ExternalSyntheticLambda1 = new OplusLegacyLockIconViewController$$ExternalSyntheticLambda1(0);
        oplusLegacyLockIconViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDozeTransitionCallback = oplusLegacyLockIconViewController$$ExternalSyntheticLambda1;
        OplusLegacyLockIconViewController$$ExternalSyntheticLambda1 oplusLegacyLockIconViewController$$ExternalSyntheticLambda12 = new OplusLegacyLockIconViewController$$ExternalSyntheticLambda1(1);
        oplusLegacyLockIconViewController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsDozingCallback = oplusLegacyLockIconViewController$$ExternalSyntheticLambda12;
        OplusLegacyLockIconViewController$$ExternalSyntheticLambda1 oplusLegacyLockIconViewController$$ExternalSyntheticLambda13 = new OplusLegacyLockIconViewController$$ExternalSyntheticLambda1(2);
        oplusLegacyLockIconViewController$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsActiveDreamLockscreenHostedCallback = oplusLegacyLockIconViewController$$ExternalSyntheticLambda13;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateListener = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateCallback = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAuthControllerCallback = anonymousClass7;
        OplusLegacyLockIconViewController$$ExternalSyntheticLambda4 oplusLegacyLockIconViewController$$ExternalSyntheticLambda4 = new OplusLegacyLockIconViewController$$ExternalSyntheticLambda4();
        oplusLegacyLockIconViewController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mA11yClickListener = oplusLegacyLockIconViewController$$ExternalSyntheticLambda4;
        OplusLegacyLockIconViewController$$ExternalSyntheticLambda5 oplusLegacyLockIconViewController$$ExternalSyntheticLambda5 = new OplusLegacyLockIconViewController$$ExternalSyntheticLambda5();
        oplusLegacyLockIconViewController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAccessibilityStateChangeListener = oplusLegacyLockIconViewController$$ExternalSyntheticLambda5;
        this.mStatusBarStateController = statusBarStateController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mAuthController = authController;
        this.mKeyguardViewController = keyguardViewController;
        this.mKeyguardStateController = keyguardStateController;
        this.mFalsingManager = falsingManager;
        this.mAccessibilityManager = accessibilityManager;
        this.mConfigurationController = configurationController;
        this.mExecutor = delayableExecutor;
        this.mVibrator = vibratorHelper;
        this.mFeatureFlags = featureFlags;
        this.mPrimaryBouncerInteractor = primaryBouncerInteractor;
        this.mMaxBurnInOffsetX = resources.getDimensionPixelSize(R.dimen.udfps_burn_in_offset_x);
        this.mMaxBurnInOffsetY = resources.getDimensionPixelSize(R.dimen.udfps_burn_in_offset_y);
        this.mUnlockedLabel = resources.getString(R.string.accessibility_unlock_button);
        this.mLockedLabel = resources.getString(R.string.accessibility_lock_icon);
        this.mLongPressTimeout = resources.getInteger(R.integer.config_lockIconLongPress);
        dumpManager.registerDumpable("LockIconViewController", this);
        this.mResources = resources;
        this.mContext = context;
        this.mAccessibilityDelegate = new View.AccessibilityDelegate() { // from class: com.android.keyguard.OplusLegacyLockIconViewController.1
            public final AccessibilityNodeInfo.AccessibilityAction mAccessibilityAuthenticateHint;
            public final AccessibilityNodeInfo.AccessibilityAction mAccessibilityEnterHint;

            {
                this.mAccessibilityAuthenticateHint = new AccessibilityNodeInfo.AccessibilityAction(16, OplusLegacyLockIconViewController.this.mResources.getString(R.string.accessibility_authenticate_hint));
                this.mAccessibilityEnterHint = new AccessibilityNodeInfo.AccessibilityAction(16, OplusLegacyLockIconViewController.this.mResources.getString(R.string.accessibility_enter_hint));
            }

            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                OplusLegacyLockIconViewController oplusLegacyLockIconViewController = OplusLegacyLockIconViewController.this;
                int i = OplusLegacyLockIconViewController.sLockIconRadiusPx;
                if (oplusLegacyLockIconViewController.mIsBouncerShowing) {
                    return;
                }
                if (oplusLegacyLockIconViewController.mUdfpsSupported || oplusLegacyLockIconViewController.mShowUnlockIcon) {
                    if (oplusLegacyLockIconViewController.mShowLockIcon) {
                        accessibilityNodeInfo.addAction(this.mAccessibilityAuthenticateHint);
                    } else if (oplusLegacyLockIconViewController.mShowUnlockIcon) {
                        accessibilityNodeInfo.addAction(this.mAccessibilityEnterHint);
                    }
                }
            }
        };
        this.mOplusLockIconViewController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockIconViewController();
    }

    public final void cancelTouches() {
        this.mDownDetected = false;
        ExecutorImpl.ExecutionToken executionToken = this.mLongPressCancelRunnable;
        if (executionToken != null) {
            executionToken.run();
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    @Override // com.oplusos.keyguard.OplusLockIconViewController
    public final boolean dragDownToLock(MotionEvent motionEvent, boolean z, float f) {
        return this.mOplusLockIconViewController.dragDownToLock(motionEvent, z, f);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mUdfpsSupported: "), this.mUdfpsSupported, printWriter, "mUdfpsEnrolled: "), this.mUdfpsEnrolled, printWriter, "mIsKeyguardShowing: ");
        sbM.append(this.mIsKeyguardShowing);
        printWriter.println(sbM.toString());
        printWriter.println();
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder(" mShowUnlockIcon: "), this.mShowUnlockIcon, printWriter, " mShowLockIcon: "), this.mShowLockIcon, printWriter, " mShowAodUnlockedIcon: ");
        sbM2.append(this.mShowAodUnlockedIcon);
        printWriter.println(sbM2.toString());
        printWriter.println();
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder(" mIsDozing: "), this.mIsDozing, printWriter, " mIsBouncerShowing: "), this.mIsBouncerShowing, printWriter, " mRunningFPS: "), this.mRunningFPS, printWriter, " mCanDismissLockScreen: "), this.mCanDismissLockScreen, printWriter);
        printWriter.println(" mStatusBarState: ".concat(StatusBarState.toString(this.mStatusBarState)));
        StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder(" mInterpolatedDarkAmount: "), this.mInterpolatedDarkAmount, printWriter, " mSensorTouchLocation: ");
        sbM3.append(this.mSensorTouchLocation);
        printWriter.println(sbM3.toString());
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder(" mDefaultPaddingPx: "), this.mDefaultPaddingPx, printWriter, " mIsActiveDreamLockscreenHosted: "), this.mIsActiveDreamLockscreenHosted, printWriter);
        OplusLockIconView oplusLockIconView = this.mView;
        if (oplusLockIconView != null) {
            oplusLockIconView.dump(printWriter, strArr);
        }
    }

    @Override // com.oplusos.keyguard.OplusLockIconViewController
    public float getBottom() {
        return this.mView.getLocationBottom();
    }

    public OplusLockIconViewControllerEx getEx() {
        return this.mOplusLockIconViewController;
    }

    @Override // com.oplusos.keyguard.OplusLockIconViewController
    public int getLockHeight() {
        return this.mOplusLockIconViewController.getLockHeight();
    }

    @Override // com.oplusos.keyguard.OplusLockIconViewController
    public float getTop() {
        return this.mView.getLocationTop();
    }

    @Override // com.oplusos.keyguard.OplusLockIconViewController
    public View getView() {
        return this.mView;
    }

    public void onLongPress() {
        cancelTouches();
        if (this.mFalsingManager.isFalseLongTap(1)) {
            return;
        }
        this.mIsBouncerShowing = true;
        updateVisibility$2();
        vibrateOnLongPress();
        ((StatusBarKeyguardViewManager) this.mKeyguardViewController).showPrimaryBouncer("OplusLegacyLockIconViewController#onLongPress", true);
    }

    public final void registerCallbacks$2() {
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        this.mAuthController.addCallback(this.mAuthControllerCallback);
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        this.mStatusBarStateController.addCallback(this.mStatusBarStateListener);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) this.mKeyguardStateCallback);
        this.mAccessibilityManager.addAccessibilityStateChangeListener(this.mAccessibilityStateChangeListener);
        this.mOplusLockIconViewController.onViewAttached();
    }

    @Override // com.oplusos.keyguard.OplusLockIconViewController
    public void setAlpha(float f) {
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        this.mView.setAlpha(f);
    }

    @Override // com.oplusos.keyguard.OplusLockIconViewController
    public void setBouncerHideAmount(float f) {
        this.mOplusLockIconViewController.setBouncerHideAmount(f);
    }

    @Override // com.oplusos.keyguard.OplusLockIconViewController
    @SuppressLint({"ClickableViewAccessibility"})
    public void setLockIconView(OplusLockIconView oplusLockIconView) {
        this.mView = oplusLockIconView;
        oplusLockIconView.setAccessibilityDelegate(this.mAccessibilityDelegate);
        updateIsUdfpsEnrolled();
        updateConfiguration$4();
        updateKeyguardShowing();
        this.mIsBouncerShowing = ((StatusBarKeyguardViewManager) this.mKeyguardViewController).isBouncerShowing();
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        this.mIsDozing = statusBarStateController.isDozing();
        this.mInterpolatedDarkAmount = statusBarStateController.getDozeAmount();
        this.mRunningFPS = this.mKeyguardUpdateMonitor.isFingerprintDetectionRunning();
        this.mCanDismissLockScreen = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mCanDismissLockScreen;
        this.mStatusBarState = statusBarStateController.getState();
        this.mView.updateColorAndBackgroundVisibility();
        this.mDownDetected = false;
        updateBurnInOffsets$1();
        updateVisibility$2();
        updateAccessibility();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        oplusLockIconView.addOnAttachStateChangeListener(anonymousClass2);
        if (oplusLockIconView.isAttachedToWindow()) {
            registerCallbacks$2();
        }
        OplusLegacyLockIconViewController$$ExternalSyntheticLambda6 oplusLegacyLockIconViewController$$ExternalSyntheticLambda6 = new OplusLegacyLockIconViewController$$ExternalSyntheticLambda6();
        oplusLegacyLockIconViewController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        oplusLockIconView.setOnTouchListener(oplusLegacyLockIconViewController$$ExternalSyntheticLambda6);
        OplusLockIconViewControllerEx oplusLockIconViewControllerEx = this.mOplusLockIconViewController;
        oplusLockIconViewControllerEx.init(oplusLockIconView, this);
        if (oplusLockIconView.isAttachedToWindow()) {
            oplusLockIconViewControllerEx.onViewAttached();
        }
    }

    public void setViewMediatorCallback(ViewMediatorCallback viewMediatorCallback) {
        this.mOplusLockIconViewController.setViewMediatorCallback(viewMediatorCallback);
    }

    public final void updateAccessibility() {
        OplusLockIconViewControllerEx oplusLockIconViewControllerEx = this.mOplusLockIconViewController;
        oplusLockIconViewControllerEx.getClass();
        if (oplusLockIconViewControllerEx instanceof OplusLockIconViewControllerExImpl) {
            return;
        }
        boolean zIsEnabled = this.mAccessibilityManager.isEnabled();
        OplusLockIconView oplusLockIconView = this.mView;
        if (zIsEnabled) {
            oplusLockIconView.setOnClickListener(this.mA11yClickListener);
        } else {
            oplusLockIconView.setOnClickListener(null);
        }
    }

    public final void updateBurnInOffsets$1() {
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        int i = this.mMaxBurnInOffsetX;
        float fLerp = MathUtils.lerp(0.0f, BurnInHelperKt.getBurnInOffset(i * 2, true) - i, this.mInterpolatedDarkAmount);
        int i2 = this.mMaxBurnInOffsetY;
        float fLerp2 = MathUtils.lerp(0.0f, BurnInHelperKt.getBurnInOffset(i2 * 2, false) - i2, this.mInterpolatedDarkAmount);
        this.mView.setTranslationX(fLerp);
        this.mView.setTranslationY(fLerp2);
    }

    public final void updateConfiguration$4() {
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService(WindowManager.class);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        this.mWidthPixels = bounds.right;
        if (this.mFeatureFlags.isEnabled(Flags.LOCKSCREEN_ENABLE_LANDSCAPE)) {
            WindowInsets windowInsets = windowManager.getCurrentWindowMetrics().getWindowInsets();
            this.mWidthPixels -= windowInsets.getSystemWindowInsetRight() + windowInsets.getSystemWindowInsetLeft();
        }
        this.mHeightPixels = bounds.bottom;
        this.mBottomPaddingPx = this.mResources.getDimensionPixelSize(R.dimen.lock_icon_margin_bottom);
        this.mDefaultPaddingPx = this.mResources.getDimensionPixelSize(R.dimen.lock_icon_padding);
        this.mUnlockedLabel = this.mResources.getString(R.string.accessibility_unlock_button);
        this.mLockedLabel = this.mResources.getString(R.string.accessibility_lock_icon);
        AuthController authController = this.mAuthController;
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        float scaleFactor = authController.getScaleFactor();
        int i = (int) (this.mDefaultPaddingPx * scaleFactor);
        Point udfpsLocation = this.mUdfpsSupported ? authController.getUdfpsLocation() : null;
        OplusLockIconView oplusLockIconView = this.mView;
        if (udfpsLocation != null) {
            oplusLockIconView.setCenterLocation(udfpsLocation, authController.getUdfpsRadius(), i);
            return;
        }
        int i2 = ((int) this.mWidthPixels) / 2;
        float f = this.mHeightPixels;
        int i3 = this.mBottomPaddingPx;
        oplusLockIconView.setCenterLocation(new Point(i2, (int) (f - ((i3 + r6) * scaleFactor))), sLockIconRadiusPx * scaleFactor, i);
    }

    public final void updateIsUdfpsEnrolled() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        boolean z = this.mUdfpsSupported;
        boolean z2 = this.mUdfpsEnrolled;
        boolean zIsUdfpsSupported = keyguardUpdateMonitor.mAuthController.isUdfpsSupported();
        this.mUdfpsSupported = zIsUdfpsSupported;
        this.mView.setUseBackground(zIsUdfpsSupported);
        boolean zIsUdfpsEnrolled = keyguardUpdateMonitor.isUdfpsEnrolled();
        this.mUdfpsEnrolled = zIsUdfpsEnrolled;
        if (z == this.mUdfpsSupported && z2 == zIsUdfpsEnrolled) {
            return;
        }
        updateVisibility$2();
    }

    public final void updateKeyguardShowing() {
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        this.mIsKeyguardShowing = keyguardStateControllerImpl.mShowing && !keyguardStateControllerImpl.mKeyguardGoingAway;
    }

    public final void updateVisibility$2() {
        boolean z = false;
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            this.mOplusLockIconViewController.checkUpdateStateAndVisibility(false);
            return;
        }
        boolean z2 = this.mIsKeyguardShowing;
        if (!z2 && !this.mIsDozing) {
            this.mView.setVisibility(4);
            return;
        }
        if (z2 && this.mIsActiveDreamLockscreenHosted) {
            this.mView.setVisibility(4);
            return;
        }
        boolean z3 = this.mUdfpsEnrolled;
        boolean z4 = (!z3 || this.mShowUnlockIcon || this.mShowLockIcon || this.mShowAodUnlockedIcon || this.mShowAodLockIcon) ? false : true;
        boolean z5 = this.mCanDismissLockScreen;
        this.mShowLockIcon = (z5 || this.mIsDozing || this.mIsBouncerShowing || this.mStatusBarState != 1 || (z3 && this.mRunningFPS)) ? false : true;
        this.mShowUnlockIcon = z5 && !this.mIsDozing && !this.mIsBouncerShowing && this.mStatusBarState == 1;
        boolean z6 = this.mIsDozing;
        this.mShowAodUnlockedIcon = z6 && z3 && !this.mRunningFPS && z5;
        this.mShowAodLockIcon = z6 && z3 && !this.mRunningFPS && !z5;
        CharSequence contentDescription = this.mView.getContentDescription();
        if (this.mShowLockIcon) {
            if (z4) {
                this.mView.updateIcon(1, false);
            }
            this.mView.updateIcon(0, false);
            this.mView.setContentDescription(this.mLockedLabel);
            this.mView.setVisibility(0);
        } else if (this.mShowUnlockIcon) {
            if (z4) {
                this.mView.updateIcon(1, false);
            }
            this.mView.updateIcon(2, false);
            this.mView.setContentDescription(this.mUnlockedLabel);
            this.mView.setVisibility(0);
        } else if (this.mShowAodUnlockedIcon) {
            this.mView.updateIcon(2, true);
            this.mView.setContentDescription(this.mUnlockedLabel);
            this.mView.setVisibility(0);
        } else {
            boolean z7 = this.mShowAodLockIcon;
            OplusLockIconView oplusLockIconView = this.mView;
            if (z7) {
                oplusLockIconView.updateIcon(0, true);
                this.mView.setContentDescription(this.mLockedLabel);
                this.mView.setVisibility(0);
            } else {
                oplusLockIconView.updateIcon(-1, false);
                this.mView.setVisibility(4);
                this.mView.setContentDescription(null);
            }
        }
        if (!this.mPrimaryBouncerInteractor.isAnimatingAway() && this.mView.isVisibleToUser()) {
            z = true;
        }
        this.mView.setImportantForAccessibility(z ? 1 : 2);
        if (Objects.equals(contentDescription, this.mView.getContentDescription()) || this.mView.getContentDescription() == null || !z) {
            return;
        }
        OplusLockIconView oplusLockIconView2 = this.mView;
        oplusLockIconView2.announceForAccessibility(oplusLockIconView2.getContentDescription());
    }

    public void vibrateOnLongPress() {
        OplusLockIconView oplusLockIconView = this.mView;
        this.mVibrator.getClass();
        oplusLockIconView.performHapticFeedback(0);
    }

    public void vibrateOnTouchExploration() {
        OplusLockIconView oplusLockIconView = this.mView;
        this.mVibrator.getClass();
        oplusLockIconView.performHapticFeedback(6);
    }

    @Override // com.oplusos.keyguard.OplusLockIconViewController
    public final boolean willHandleTouchWhileDozing(MotionEvent motionEvent) {
        this.mView.getHitRect(this.mSensorTouchLocation);
        if (this.mSensorTouchLocation.contains((int) motionEvent.getX(), (int) motionEvent.getY()) && this.mView.getVisibility() == 0) {
            OplusLockIconViewControllerEx oplusLockIconViewControllerEx = this.mOplusLockIconViewController;
            oplusLockIconViewControllerEx.getClass();
            if (((oplusLockIconViewControllerEx instanceof OplusLockIconViewControllerExImpl) || this.mIsBouncerShowing || (!this.mUdfpsSupported && !this.mShowUnlockIcon)) ? false : motionEvent.getActionMasked() == 0 ? true : this.mDownDetected) {
                return true;
            }
        }
        return false;
    }
}
