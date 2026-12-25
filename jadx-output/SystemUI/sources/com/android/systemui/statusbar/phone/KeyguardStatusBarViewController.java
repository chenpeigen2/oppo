package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.hardware.biometrics.BiometricSourceType;
import android.os.UserManager;
import android.util.MathUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.ValueAnimator;
import com.android.app.animation.InterpolatorsAndroidX;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.keyguard.AlphaOptimizedLinearLayout;
import com.android.keyguard.CarrierTextController;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.dreams.ui.viewmodel.DreamViewModel;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToLockscreenTransitionViewModel;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.ShadeViewStateProvider;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.disableflags.DisableStateTracker;
import com.android.systemui.statusbar.events.SystemStatusAnimationCallback;
import com.android.systemui.statusbar.events.SystemStatusAnimationScheduler;
import com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl;
import com.android.systemui.statusbar.notification.AnimatableProperty;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.phone.fragment.StatusBarIconBlocklistKt;
import com.android.systemui.statusbar.phone.fragment.StatusBarSystemEventDefaultAnimator;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SystemStatusIconsLayoutHelper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.UserInfoController;
import com.android.systemui.statusbar.policy.UserInfoControllerImpl;
import com.android.systemui.user.ui.binder.StatusBarUserChipViewBinder;
import com.android.systemui.user.ui.viewmodel.StatusBarUserChipViewModel;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.transition.ShellContinuousTransitionController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardStatusBarViewController extends ViewController {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final AnonymousClass2 mAnimationCallback;
    public SystemStatusAnimationScheduler mAnimationScheduler;
    public final KeyguardStatusBarViewController$$ExternalSyntheticLambda3 mAnimatorUpdateListener;
    public final Executor mBackgroundExecutor;
    public final BiometricUnlockController mBiometricUnlockController;
    public final List mBlockedIcons;
    public final CarrierTextController mCarrierTextController;
    public final CommandQueue mCommandQueue;
    public boolean mCommunalShowing;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass1 mConfigurationListener;
    public final Context mContext;
    public final CoroutineDispatcher mCoroutineDispatcher;
    public boolean mDelayShowingKeyguardStatusBar;
    public final DisableStateTracker mDisableStateTracker;
    public boolean mDozing;
    public final DreamViewModel mDreamViewModel;
    public float mExplicitAlpha;
    public float mExplicitAlphaByCommunal;
    public boolean mFirstBypassAttempt;
    public final KeyguardBypassController mKeyguardBypassController;
    public float mKeyguardHeadsUpShowingAmount;
    public final KeyguardInteractor mKeyguardInteractor;
    public final KeyguardStateController mKeyguardStateController;
    public final AnonymousClass5 mKeyguardStateControllerCallback;
    public float mKeyguardStatusBarAnimateAlpha;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public final Object mLock;
    public final KeyguardLogger mLogger;
    public final Executor mMainExecutor;
    public final int mNotificationsHeaderCollideDistance;
    public final OccludedToLockscreenTransitionViewModel mOccludedToLockscreenTransitionViewModel;
    public final KeyguardStatusBarViewController$$ExternalSyntheticLambda2 mOnUserInfoChangedListener;
    public final PerDisplayRepository mPerDisplaySubcomponentRepo;
    public final SecureSettings mSecureSettings;
    public final ShadeViewStateProvider mShadeViewStateProvider;
    public final StatusBarIconController mStatusBarIconController;
    public int mStatusBarState;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public final AnonymousClass4 mStatusBarStateListener;
    public final StatusBarUserChipViewModel mStatusBarUserChipViewModel;
    public final StatusOverlayHoverListenerFactory mStatusOverlayHoverListenerFactory;
    public StatusBarSystemEventDefaultAnimator mSystemEventAnimator;
    public float mSystemEventAnimatorAlpha;
    public ViewGroup mSystemIconsContainer;
    public TintedIconManager mTintedIconManager;
    public final TintedIconManager.Factory mTintedIconManagerFactory;
    public final UserInfoController mUserInfoController;
    public final UserManager mUserManager;
    public final AnonymousClass7 mVolumeSettingObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            int i = KeyguardStatusBarViewController.$r8$clinit;
            keyguardStatusBarViewController.updateUserSwitcher();
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusKeyguardStatusBarViewEx().onThemeChanged(keyguardStatusBarViewController.mTintedIconManager);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() throws Resources.NotFoundException {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            int i = KeyguardStatusBarViewController.$r8$clinit;
            ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).loadDimens();
            keyguardStatusBarViewController.mSystemEventAnimator = keyguardStatusBarViewController.getSystemEventAnimator(keyguardStatusBarViewController.mSystemEventAnimator.isAnimationRunning);
            TintedIconManager tintedIconManager = keyguardStatusBarViewController.mTintedIconManager;
            if (tintedIconManager != null) {
                StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) keyguardStatusBarViewController.mStatusBarIconController;
                statusBarIconControllerImpl.removeIconGroup(tintedIconManager);
                statusBarIconControllerImpl.addIconGroup(tintedIconManager);
            }
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onMovedToDisplay(int i, Configuration configuration) {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            AnonymousClass2 anonymousClass2 = keyguardStatusBarViewController.mAnimationCallback;
            SystemStatusAnimationScheduler systemStatusAnimationScheduler = keyguardStatusBarViewController.mAnimationScheduler;
            if (systemStatusAnimationScheduler != null) {
                ((SystemStatusAnimationSchedulerImpl) systemStatusAnimationScheduler).removeCallback((SystemStatusAnimationCallback) anonymousClass2);
            }
            SystemStatusAnimationScheduler systemStatusAnimationScheduler2 = ((SystemUIDisplaySubcomponent) ((PerDisplayInstanceRepositoryImpl) keyguardStatusBarViewController.mPerDisplaySubcomponentRepo).getOrDefault(i)).getSystemStatusAnimationScheduler();
            keyguardStatusBarViewController.mAnimationScheduler = systemStatusAnimationScheduler2;
            SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = (SystemStatusAnimationSchedulerImpl) systemStatusAnimationScheduler2;
            systemStatusAnimationSchedulerImpl.getClass();
            systemStatusAnimationSchedulerImpl.addCallback((SystemStatusAnimationCallback) anonymousClass2);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            int i = KeyguardStatusBarViewController.$r8$clinit;
            ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).onOverlayChanged();
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusKeyguardStatusBarViewEx().onThemeChanged(keyguardStatusBarViewController.mTintedIconManager);
            TintedIconManager tintedIconManager = keyguardStatusBarViewController.mTintedIconManager;
            if (tintedIconManager != null) {
                StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) keyguardStatusBarViewController.mStatusBarIconController;
                statusBarIconControllerImpl.removeIconGroup(tintedIconManager);
                statusBarIconControllerImpl.addIconGroup(tintedIconManager);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$2, reason: invalid class name */
    public final class AnonymousClass2 implements SystemStatusAnimationCallback {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
        public /* bridge */ /* synthetic */ Animator onHidePersistentDot() {
            return super.onHidePersistentDot();
        }

        @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
        public final Animator onSystemEventAnimationBegin() {
            return this.this$0.mSystemEventAnimator.onSystemEventAnimationBegin();
        }

        @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
        public final Animator onSystemEventAnimationFinish(boolean z) {
            return this.this$0.mSystemEventAnimator.onSystemEventAnimationFinish(z);
        }

        @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
        public /* bridge */ /* synthetic */ Animator onSystemStatusAnimationTransitionToPersistentDot(String str, List list) {
            return super.onSystemStatusAnimationTransitionToPersistentDot(str, list);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            if (keyguardStatusBarViewController.mFirstBypassAttempt && keyguardStatusBarViewController.mKeyguardUpdateMonitor.isUnlockingWithBiometricAllowed()) {
                keyguardStatusBarViewController.mDelayShowingKeyguardStatusBar = true;
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            int i = keyguardStatusBarViewController.mStatusBarState;
            boolean z2 = true;
            if (i != 1 && i != 2) {
                z2 = false;
            }
            if (z || !keyguardStatusBarViewController.mFirstBypassAttempt || !z2 || keyguardStatusBarViewController.mDozing || keyguardStatusBarViewController.mDelayShowingKeyguardStatusBar) {
                return;
            }
            BiometricUnlockController biometricUnlockController = keyguardStatusBarViewController.mBiometricUnlockController;
            if (biometricUnlockController.isWakeAndUnlock() || biometricUnlockController.mMode == 5) {
                return;
            }
            keyguardStatusBarViewController.mFirstBypassAttempt = false;
            keyguardStatusBarViewController.animateKeyguardStatusBarIn();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onFinishedGoingToSleep(int i) {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            keyguardStatusBarViewController.mFirstBypassAttempt = keyguardStatusBarViewController.mKeyguardBypassController.getBypassEnabled();
            keyguardStatusBarViewController.mDelayShowingKeyguardStatusBar = false;
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            if (z) {
                KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
                int i = KeyguardStatusBarViewController.$r8$clinit;
                keyguardStatusBarViewController.updateUserSwitcher();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$4, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass4 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            this.this$0.mStatusBarState = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$5, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass5 implements KeyguardStateController.Callback {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardFadingAwayChanged() {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            if (((KeyguardStateControllerImpl) keyguardStatusBarViewController.mKeyguardStateController).mKeyguardFadingAway) {
                return;
            }
            keyguardStatusBarViewController.mFirstBypassAttempt = false;
            keyguardStatusBarViewController.mDelayShowingKeyguardStatusBar = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$6, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass6 extends AnimatorListenerAdapter {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            int i = KeyguardStatusBarViewController.$r8$clinit;
            ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).setVisibility(4);
            ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).setAlpha(1.0f);
            keyguardStatusBarViewController.mKeyguardStatusBarAnimateAlpha = 1.0f;
        }
    }

    static {
        new AnimationProperties().setDuration(360L);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$7] */
    public KeyguardStatusBarViewController(CoroutineDispatcher coroutineDispatcher, Context context, KeyguardStatusBarView keyguardStatusBarView, CarrierTextController carrierTextController, Lazy lazy, UserInfoController userInfoController, StatusBarIconController statusBarIconController, TintedIconManager.Factory factory, BatteryViewModel.ShowPercentWhenChargingOrSetting.Factory factory2, ShadeViewStateProvider shadeViewStateProvider, KeyguardStateController keyguardStateController, KeyguardBypassController keyguardBypassController, KeyguardUpdateMonitor keyguardUpdateMonitor, BiometricUnlockController biometricUnlockController, SysuiStatusBarStateController sysuiStatusBarStateController, PerDisplayRepository perDisplayRepository, UserManager userManager, StatusBarUserChipViewModel statusBarUserChipViewModel, SecureSettings secureSettings, CommandQueue commandQueue, Executor executor, Executor executor2, KeyguardLogger keyguardLogger, StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory, CommunalSceneInteractor communalSceneInteractor, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel, GoneToGlanceableHubTransitionViewModel goneToGlanceableHubTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, DreamViewModel dreamViewModel, KeyguardInteractor keyguardInteractor) {
        super(keyguardStatusBarView);
        this.mKeyguardHeadsUpShowingAmount = 0.0f;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda0 keyguardStatusBarViewController$$ExternalSyntheticLambda0 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda0();
        keyguardStatusBarViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStatusBarViewController$$ExternalSyntheticLambda1 keyguardStatusBarViewController$$ExternalSyntheticLambda1 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda1();
        keyguardStatusBarViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        AnimatableProperty.from("KEYGUARD_HEADS_UP_SHOWING_AMOUNT", keyguardStatusBarViewController$$ExternalSyntheticLambda0, keyguardStatusBarViewController$$ExternalSyntheticLambda1, R.id.keyguard_hun_animator_tag, R.id.keyguard_hun_animator_end_tag, R.id.keyguard_hun_animator_start_tag);
        this.mLock = new Object();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimationCallback = anonymousClass2;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda2 keyguardStatusBarViewController$$ExternalSyntheticLambda2 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda2();
        keyguardStatusBarViewController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnUserInfoChangedListener = keyguardStatusBarViewController$$ExternalSyntheticLambda2;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda3 keyguardStatusBarViewController$$ExternalSyntheticLambda3 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda3();
        keyguardStatusBarViewController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimatorUpdateListener = keyguardStatusBarViewController$$ExternalSyntheticLambda3;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateListener = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBlockedIcons = new ArrayList();
        this.mKeyguardStatusBarAnimateAlpha = 1.0f;
        this.mSystemEventAnimatorAlpha = 1.0f;
        this.mExplicitAlpha = -1.0f;
        this.mExplicitAlphaByCommunal = -1.0f;
        this.mVolumeSettingObserver = new ContentObserver() { // from class: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController.7
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                KeyguardStatusBarViewController.this.updateBlockedIcons();
            }
        };
        this.mCoroutineDispatcher = coroutineDispatcher;
        this.mContext = context;
        this.mCarrierTextController = carrierTextController;
        this.mConfigurationController = (ConfigurationController) lazy.get();
        this.mUserInfoController = userInfoController;
        this.mStatusBarIconController = statusBarIconController;
        this.mTintedIconManagerFactory = factory;
        this.mShadeViewStateProvider = shadeViewStateProvider;
        this.mKeyguardStateController = keyguardStateController;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mBiometricUnlockController = biometricUnlockController;
        this.mStatusBarStateController = sysuiStatusBarStateController;
        this.mPerDisplaySubcomponentRepo = perDisplayRepository;
        this.mUserManager = userManager;
        this.mStatusBarUserChipViewModel = statusBarUserChipViewModel;
        this.mSecureSettings = secureSettings;
        this.mCommandQueue = commandQueue;
        this.mMainExecutor = executor;
        this.mBackgroundExecutor = executor2;
        this.mLogger = keyguardLogger;
        this.mOccludedToLockscreenTransitionViewModel = occludedToLockscreenTransitionViewModel;
        this.mDreamViewModel = dreamViewModel;
        this.mKeyguardInteractor = keyguardInteractor;
        this.mFirstBypassAttempt = keyguardBypassController.getBypassEnabled();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass5);
        Resources resources = getResources();
        updateBlockedIcons();
        this.mNotificationsHeaderCollideDistance = resources.getDimensionPixelSize(R.dimen.header_notifications_collide_distance);
        keyguardStatusBarView.setKeyguardUserAvatarEnabled(!statusBarUserChipViewModel.getChipEnabled());
        this.mSystemEventAnimator = getSystemEventAnimator(false);
        KeyguardStatusBarViewController$$ExternalSyntheticLambda4 keyguardStatusBarViewController$$ExternalSyntheticLambda4 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda4();
        keyguardStatusBarViewController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDisableStateTracker = new DisableStateTracker(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE, 2, keyguardStatusBarViewController$$ExternalSyntheticLambda4);
        this.mStatusOverlayHoverListenerFactory = statusOverlayHoverListenerFactory;
    }

    private float getKeyguardContentsAlpha() {
        float panelViewExpandedHeight;
        float height;
        boolean z = this.mStatusBarState == 1;
        ShadeViewStateProvider shadeViewStateProvider = this.mShadeViewStateProvider;
        if (z) {
            panelViewExpandedHeight = shadeViewStateProvider.getPanelViewExpandedHeight();
            height = ((KeyguardStatusBarView) this.mView).getHeight() + this.mNotificationsHeaderCollideDistance;
        } else {
            panelViewExpandedHeight = shadeViewStateProvider.getPanelViewExpandedHeight();
            height = ((KeyguardStatusBarView) this.mView).getHeight();
        }
        return (float) Math.pow(MathUtils.saturate(panelViewExpandedHeight / height), 0.75d);
    }

    private void setAlphaByCommunal(float f) {
        if (!this.mCommunalShowing) {
            f = -1.0f;
        }
        this.mExplicitAlphaByCommunal = f;
        updateViewState$1();
    }

    public final void animateKeyguardStatusBarIn() {
        this.mLogger.log("KeyguardStatusBarViewController", LogLevel.DEBUG, "animating status bar in");
        if (this.mDisableStateTracker.isDisabled) {
            return;
        }
        ((KeyguardStatusBarView) this.mView).setVisibility(0);
        ((KeyguardStatusBarView) this.mView).setAlpha(0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(this.mAnimatorUpdateListener);
        valueAnimatorOfFloat.setDuration(360L);
        valueAnimatorOfFloat.setInterpolator(InterpolatorsAndroidX.LINEAR_OUT_SLOW_IN);
        valueAnimatorOfFloat.start(false);
    }

    public List<String> getBlockedIcons() {
        ArrayList arrayList;
        synchronized (this.mLock) {
            arrayList = new ArrayList(this.mBlockedIcons);
        }
        return arrayList;
    }

    public final StatusBarSystemEventDefaultAnimator getSystemEventAnimator(boolean z) {
        Resources resources = getResources();
        KeyguardStatusBarViewController$$ExternalSyntheticLambda11 keyguardStatusBarViewController$$ExternalSyntheticLambda11 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda11(0);
        keyguardStatusBarViewController$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStatusBarViewController$$ExternalSyntheticLambda11 keyguardStatusBarViewController$$ExternalSyntheticLambda112 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda11(1);
        keyguardStatusBarViewController$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        return new StatusBarSystemEventDefaultAnimator(resources, keyguardStatusBarViewController$$ExternalSyntheticLambda11, keyguardStatusBarViewController$$ExternalSyntheticLambda112, z);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.mCarrierTextController.init();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        KeyguardStatusBarView keyguardStatusBarView = (KeyguardStatusBarView) this.mView;
        keyguardStatusBarView.getClass();
        StatusBarUserChipViewModel statusBarUserChipViewModel = this.mStatusBarUserChipViewModel;
        if (statusBarUserChipViewModel.getChipEnabled()) {
            StatusBarUserChipViewBinder.bind(keyguardStatusBarView.mUserSwitcherContainer, statusBarUserChipViewModel);
        }
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        if (this.mAnimationScheduler == null) {
            this.mAnimationScheduler = ((SystemUIDisplaySubcomponent) ((PerDisplayInstanceRepositoryImpl) this.mPerDisplaySubcomponentRepo).getOrDefault(this.mContext.getDisplayId())).getSystemStatusAnimationScheduler();
        }
        SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = (SystemStatusAnimationSchedulerImpl) this.mAnimationScheduler;
        systemStatusAnimationSchedulerImpl.getClass();
        systemStatusAnimationSchedulerImpl.addCallback((SystemStatusAnimationCallback) this.mAnimationCallback);
        ((UserInfoControllerImpl) this.mUserInfoController).addCallback(this.mOnUserInfoChangedListener);
        AnonymousClass4 anonymousClass4 = this.mStatusBarStateListener;
        SysuiStatusBarStateController sysuiStatusBarStateController = this.mStatusBarStateController;
        sysuiStatusBarStateController.addCallback(anonymousClass4);
        this.mStatusBarState = sysuiStatusBarStateController.getState();
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        this.mDisableStateTracker.startTracking(this.mCommandQueue, ((KeyguardStatusBarView) this.mView).getDisplay().getDisplayId());
        if (this.mTintedIconManager == null) {
            TintedIconManager tintedIconManagerCreate = this.mTintedIconManagerFactory.create((ViewGroup) ((KeyguardStatusBarView) this.mView).findViewById(R.id.statusIcons), StatusBarLocation.KEYGUARD);
            this.mTintedIconManager = tintedIconManagerCreate;
            tintedIconManagerCreate.setBlockList(getBlockedIcons());
            ((StatusBarIconControllerImpl) this.mStatusBarIconController).addIconGroup(this.mTintedIconManager);
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusKeyguardStatusBarViewEx().onViewAttached(this, this.mTintedIconManager);
        }
        ViewGroup viewGroup = (ViewGroup) ((KeyguardStatusBarView) this.mView).findViewById(R.id.system_icons);
        this.mSystemIconsContainer = viewGroup;
        this.mSystemIconsContainer.setOnHoverListener(this.mStatusOverlayHoverListenerFactory.createDarkAwareListener(viewGroup, FlowKt.asStateFlow(((KeyguardStatusBarView) this.mView).mDarkChange)));
        KeyguardStatusBarView keyguardStatusBarView2 = (KeyguardStatusBarView) this.mView;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda5 keyguardStatusBarViewController$$ExternalSyntheticLambda5 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda5();
        keyguardStatusBarViewController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        keyguardStatusBarView2.setOnApplyWindowInsetsListener(keyguardStatusBarViewController$$ExternalSyntheticLambda5);
        this.mSecureSettings.registerContentObserverForUserAsync("status_bar_show_vibrate_icon", false, (ContentObserver) this.mVolumeSettingObserver, -1);
        updateUserSwitcher();
        ((KeyguardStatusBarView) this.mView).getClass();
        View view = this.mView;
        Flow statusBarAlpha = this.mDreamViewModel.getStatusBarAlpha();
        KeyguardStatusBarViewController$$ExternalSyntheticLambda6 keyguardStatusBarViewController$$ExternalSyntheticLambda6 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda6(0);
        keyguardStatusBarViewController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        CoroutineDispatcher coroutineDispatcher = this.mCoroutineDispatcher;
        JavaAdapterKt.collectFlow(view, statusBarAlpha, keyguardStatusBarViewController$$ExternalSyntheticLambda6, coroutineDispatcher);
        View view2 = this.mView;
        Flow statusBarAlpha2 = this.mOccludedToLockscreenTransitionViewModel.getStatusBarAlpha();
        KeyguardStatusBarViewController$$ExternalSyntheticLambda6 keyguardStatusBarViewController$$ExternalSyntheticLambda62 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda6(1);
        keyguardStatusBarViewController$$ExternalSyntheticLambda62.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(view2, statusBarAlpha2, keyguardStatusBarViewController$$ExternalSyntheticLambda62, coroutineDispatcher);
        View view3 = this.mView;
        StateFlow stateFlow = this.mKeyguardInteractor.primaryBouncerShowing;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda6 keyguardStatusBarViewController$$ExternalSyntheticLambda63 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda6(2);
        keyguardStatusBarViewController$$ExternalSyntheticLambda63.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(view3, stateFlow, keyguardStatusBarViewController$$ExternalSyntheticLambda63);
        SystemStatusIconsLayoutHelper.configurePaddingForNewStatusBarIcons((AlphaOptimizedLinearLayout) this.mSystemIconsContainer.findViewById(R.id.statusIcons));
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mSystemIconsContainer.setOnHoverListener(null);
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        SystemStatusAnimationScheduler systemStatusAnimationScheduler = this.mAnimationScheduler;
        if (systemStatusAnimationScheduler != null) {
            ((SystemStatusAnimationSchedulerImpl) systemStatusAnimationScheduler).removeCallback((SystemStatusAnimationCallback) this.mAnimationCallback);
        }
        ((UserInfoControllerImpl) this.mUserInfoController).removeCallback(this.mOnUserInfoChangedListener);
        this.mStatusBarStateController.removeCallback(this.mStatusBarStateListener);
        this.mKeyguardUpdateMonitor.removeCallback(this.mKeyguardUpdateMonitorCallback);
        this.mDisableStateTracker.stopTracking(this.mCommandQueue);
        this.mSecureSettings.unregisterContentObserverAsync(this.mVolumeSettingObserver);
        TintedIconManager tintedIconManager = this.mTintedIconManager;
        if (tintedIconManager != null) {
            StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) this.mStatusBarIconController;
            statusBarIconControllerImpl.getClass();
            tintedIconManager.destroy();
            statusBarIconControllerImpl.mIconGroups.remove(tintedIconManager);
            this.mTintedIconManager = null;
        }
        OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusKeyguardStatusBarViewEx().onViewDetached();
    }

    public void setAlpha(float f) {
        this.mExplicitAlpha = f;
        updateViewState$1();
    }

    public void setDisplayCutout(DisplayCutout displayCutout) {
        ((KeyguardStatusBarView) this.mView).setDisplayCutout(displayCutout, ((SystemUIDisplaySubcomponent) ((PerDisplayInstanceRepositoryImpl) this.mPerDisplaySubcomponentRepo).getOrDefault(this.mContext.getDisplayId())).getStatusBarContentInsetsProvider());
    }

    public void setDozing(boolean z) {
        this.mDozing = z;
        updateViewState$1();
    }

    public void setKeyguardUserSwitcherEnabled(boolean z) {
        ((KeyguardStatusBarView) this.mView).setKeyguardUserSwitcherEnabled(z);
    }

    public void updateBlockedIcons() {
        List<String> statusBarIconBlocklist = StatusBarIconBlocklistKt.getStatusBarIconBlocklist(getResources(), this.mSecureSettings);
        synchronized (this.mLock) {
            this.mBlockedIcons.clear();
            this.mBlockedIcons.addAll(statusBarIconBlocklist);
        }
        Executor executor = this.mMainExecutor;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda9 keyguardStatusBarViewController$$ExternalSyntheticLambda9 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda9(0);
        keyguardStatusBarViewController$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(keyguardStatusBarViewController$$ExternalSyntheticLambda9);
    }

    public void updateCommunalAlphaTransition(float f) {
        setAlphaByCommunal(f);
    }

    public void updateCommunalShowing(boolean z) {
        this.mCommunalShowing = z;
        if (!z) {
            setAlphaByCommunal(-1.0f);
        }
        updateViewState$1();
    }

    public final void updateUserSwitcher() {
        Executor executor = this.mBackgroundExecutor;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda9 keyguardStatusBarViewController$$ExternalSyntheticLambda9 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda9(1);
        keyguardStatusBarViewController$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(keyguardStatusBarViewController$$ExternalSyntheticLambda9);
    }

    public final void updateViewState$1() {
        boolean z = true;
        if (this.mStatusBarState == 1 || ((OplusLockscreenShadeTransitionControllerEx) DependencyEx.sDependency.getDependency(OplusLockscreenShadeTransitionControllerEx.class)).isOnLockscreenNtfCenter()) {
            float fMin = 1.0f - Math.min(1.0f, this.mShadeViewStateProvider.getLockscreenShadeDragProgress() * 2.0f);
            float fMin2 = this.mExplicitAlphaByCommunal;
            if (fMin2 == -1.0f) {
                fMin2 = this.mExplicitAlpha;
                if (fMin2 == -1.0f) {
                    fMin2 = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusKeyguardStatusBarViewEx().getPanelKgdAnimAlpha() * (1.0f - this.mKeyguardHeadsUpShowingAmount) * Math.min(getKeyguardContentsAlpha(), fMin) * this.mKeyguardStatusBarAnimateAlpha;
                }
            }
            if (this.mSystemEventAnimator.isAnimationRunning) {
                fMin2 = Math.min(fMin2, this.mSystemEventAnimatorAlpha);
            } else {
                ((KeyguardStatusBarView) this.mView).setTranslationX(0.0f);
            }
            if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mPrimaryBouncerShowing) {
                fMin2 = 0.0f;
            }
            if ((!this.mFirstBypassAttempt || !this.mKeyguardUpdateMonitor.shouldListenForFace()) && !this.mDelayShowingKeyguardStatusBar) {
                z = false;
            }
            DisableStateTracker disableStateTracker = this.mDisableStateTracker;
            int i = disableStateTracker.isDisabled ? 4 : (fMin2 == 0.0f || !OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusKeyguardStatusBarViewEx().hookDozingState(this.mDozing) || z || disableStateTracker.isDisabled) ? 4 : 0;
            ((KeyguardStatusBarView) this.mView).setAlpha(fMin2);
            ((KeyguardStatusBarView) this.mView).setVisibility(i);
        }
    }
}
