package com.android.systemui.statusbar.phone;

import android.app.Fragment;
import android.app.IWallpaperManager;
import android.app.TaskInfo;
import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.OplusPackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.devicestate.DeviceStateManager;
import android.metrics.LogMaker;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.Trace;
import android.os.UserHandle;
import android.service.dreams.IDreamManager;
import android.text.format.DateFormat;
import android.util.ArraySet;
import android.util.DisplayMetrics;
import android.util.EventLog;
import android.util.Log;
import android.view.Display;
import android.view.GestureDetector;
import android.view.IRemoteAnimationRunner;
import android.view.OplusBaseLayoutParamsAddon;
import android.view.SurfaceControl;
import android.view.ThreadedRenderer;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.widget.DateTimeView;
import android.widget.OplusNotificationDateTimeView;
import android.window.IRemoteTransition;
import android.window.WindowContext;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.internal.statusbar.IStatusBarService;
import com.android.keyguard.AuthKeyguardMessageArea;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.ViewMediatorCallback;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.AutoReinflateContainer;
import com.android.systemui.CoreStartable;
import com.android.systemui.DejankUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.Prefs;
import com.android.systemui.R;
import com.android.systemui.accessibility.floatingmenu.AccessibilityFloatingMenuController;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.brightness.data.repository.BrightnessMirrorShowingRepository;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.camera.CameraIntents;
import com.android.systemui.charging.WiredChargingRippleController;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.common.manager.OplusSystemUiManagerEx;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dock.DockManager;
import com.android.systemui.doze.DozeHost;
import com.android.systemui.doze.DozeScreenState$$ExternalSyntheticLambda1;
import com.android.systemui.emergency.EmergencyGestureModule;
import com.android.systemui.fragments.ExtensionFragmentListener;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.keyguard.KeyguardUiEvent;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.OplusNavigationBarManagerEx;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.panelanimation.platformblur.PlatformBlurManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.OverlayPlugin;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.brightness.BrightnessMirrorController;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.scrim.ScrimDrawable;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.security.SecurityViewInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.CameraLauncher;
import com.android.systemui.shade.GlanceableHubContainerController;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.shade.NotificationShadeWindowViewController$$ExternalSyntheticLambda0;
import com.android.systemui.shade.OplusNotificationShadeWindowControllerEx;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.shade.ShadeLogger;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationPresenter;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.OplusStatusBarDependencyEx;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.PulseExpansionHandler;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationLaunchAnimatorControllerProvider;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.collection.NotificationCenterManagerEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.init.NotificationsController;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.row.NotificationMenuRowExt;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerExt;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.SectionHeaderView;
import com.android.systemui.statusbar.notification.stack.SectionHeaderViewEx;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import com.android.systemui.statusbar.policy.BrightnessMirrorControllerEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.ExtensionController;
import com.android.systemui.statusbar.policy.ExtensionControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import com.android.systemui.statusbar.policy.UserInfoControllerImpl;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.util.Assert;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.RingerModeTracker;
import com.android.systemui.util.WallpaperController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.MessageRouter;
import com.android.systemui.util.concurrency.MessageRouterImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.volume.VolumeComponent;
import com.android.systemui.volume.VolumeDialogComponent;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.startingsurface.StartingSurface;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.notification.row.NotificationMenuRowExtImpl;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplus.systemui.statusbar.seeding.SeedingSecureInitByWizardExImpl;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.AppSwitchManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.util.OpUtils;
import com.oplusos.systemui.util.OpUtils$$ExternalSyntheticLambda0;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.stream.Stream;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class CentralSurfacesImpl implements CoreStartable, CentralSurfaces {
    public static final UiEventLogger sUiEventLogger = new UiEventLoggerImpl();
    public final AccessibilityFloatingMenuController mAccessibilityFloatingMenuController;
    public final ActivityIntentHelper mActivityIntentHelper;
    public final ActivityStarter mActivityStarter;
    public final ActivityTransitionAnimator mActivityTransitionAnimator;
    public final AnonymousClass6 mActivityTransitionAnimatorCallback;
    public final AnonymousClass21 mActivityTransitionAnimatorListener;
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public View mAmbientIndicationContainer;
    public final Lazy mAssistManagerLazy;
    public final AutoHideController mAutoHideController;
    public IStatusBarService mBarService;
    public final BatteryController mBatteryController;
    public final AnonymousClass19 mBatteryStateChangeCallback;
    public BiometricUnlockController mBiometricUnlockController;
    public final Lazy mBiometricUnlockControllerLazy;
    public boolean mBouncerShowing;
    public BrightnessMirrorController mBrightnessMirrorController;
    public final BrightnessMirrorShowingRepository mBrightnessMirrorShowingRepository;
    public boolean mBrightnessMirrorVisible;
    public final BrightnessSliderController.Factory mBrightnessSliderFactory;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final AnonymousClass9 mBroadcastReceiver;
    public final Optional mBubblesOptional;
    public final Lazy mCameraLauncherLazy;
    public final OplusCentralSurfacesEx mCentralSurfacesEx;
    public final CentralSurfacesImpl$$ExternalSyntheticLambda5 mCheckBarModes;
    public boolean mCloseQsBeforeScreenOff;
    public final SysuiColorExtractor mColorExtractor;
    public final CommandQueue mCommandQueue;
    public CentralSurfacesCommandQueueCallbacks mCommandQueueCallbacks;
    public final Lazy mCommandQueueCallbacksLazy;
    public final CommunalInteractor mCommunalInteractor;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass17 mConfigurationListener;
    public final Context mContext;
    public final Point mCurrentDisplaySize;
    public final AnonymousClass22 mDemoModeCallback;
    public final DemoModeController mDemoModeController;
    public boolean mDeviceInteractive;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final DeviceStateManager mDeviceStateManager;
    public boolean mDismissingShadeForActivityLaunch;
    public Display mDisplay;
    public int mDisplayId;
    public final DisplayMetrics mDisplayMetrics;
    public final DozeParameters mDozeParameters;
    public final DozeScrimController mDozeScrimController;

    @VisibleForTesting
    DozeServiceHost mDozeServiceHost;
    public boolean mDozing;
    public final IDreamManager mDreamManager;
    public final EmergencyGestureModule.EmergencyGestureIntentFactory mEmergencyGestureIntentFactory;
    public final ExtensionController mExtensionController;
    public final AnonymousClass14 mFalsingBeliefListener;
    public final FalsingCollector mFalsingCollector;
    public final FalsingManager mFalsingManager;
    public final AnonymousClass2 mFragmentListener;
    public final FragmentService mFragmentService;
    public PowerManager.WakeLock mGestureWakeLock;
    public final GlanceableHubContainerController mGlanceableHubContainerController;
    public final NotificationGutsManager mGutsManager;
    public final HeadsUpManager mHeadsUpManager;
    public final PhoneStatusBarPolicy mIconPolicy;
    public final CentralSurfacesImpl$$ExternalSyntheticLambda1 mIdleOnCommunalConsumer;
    public int mInteractingWindows;
    public boolean mIsIdleOnCommunal;
    public boolean mIsLaunchingActivityOverLockscreen;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardBypassController mKeyguardBypassController;
    public final KeyguardIndicationController mKeyguardIndicationController;
    public final KeyguardStateController mKeyguardStateController;
    public final AnonymousClass1 mKeyguardStateControllerCallback;
    public final KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public final KeyguardUnlockAnimationController mKeyguardUnlockAnimationController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardViewMediator mKeyguardViewMediator;
    public final ViewMediatorCallback mKeyguardViewMediatorCallback;
    public int mLastCameraLaunchSource;
    public int mLastLoggedStateFingerprint;
    public boolean mLaunchCameraOnFinishedGoingToSleep;
    public boolean mLaunchCameraWhenFinishedWaking;
    public boolean mLaunchEmergencyActionOnFinishedGoingToSleep;
    public boolean mLaunchEmergencyActionWhenFinishedWaking;
    public StatusBarKeyguardViewManager.AnonymousClass7 mLaunchTransitionCancelRunnable;
    public StatusBarKeyguardViewManager.AnonymousClass7 mLaunchTransitionEndRunnable;
    public boolean mLaunchWalletOnFinishedGoingToSleep;
    public final LifecycleRegistry mLifecycle;
    public final LightBarController mLightBarController;
    public final LightRevealScrim mLightRevealScrim;
    public final LockscreenShadeTransitionController mLockscreenShadeTransitionController;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final DelayableExecutor mMainExecutor;
    public final NotificationMediaManager mMediaManager;
    public final MessageRouter mMessageRouter;
    public final MetricsLogger mMetricsLogger;
    public final NavigationBarController mNavigationBarController;
    public OplusNavigationBarManagerEx mNavigationBarManagerEx;
    public final Lazy mNoteTaskControllerLazy;
    public final NotificationListContainer mNotifListContainer;
    public final Lazy mNotificationActivityStarterLazy;
    public final NotificationLaunchAnimatorControllerProvider mNotificationAnimationProvider;
    public NotificationMenuRowExt mNotificationMenuRowExt;
    public final Lazy mNotificationShadeDepthControllerLazy;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final Lazy mNotificationShadeWindowViewControllerLazy;
    public final NotificationsController mNotificationsController;
    public final CentralSurfacesImpl$$ExternalSyntheticLambda4 mOnColorsChangedListener;
    public boolean mPendingSlideUpUnlock;
    public final Lazy mPlatformBlurManagerLazy;
    public final PluginManager mPluginManager;
    public final PowerInteractor mPowerInteractor;
    public final PowerManager mPowerManager;
    public final Lazy mPresenterLazy;
    public final PulseExpansionHandler mPulseExpansionHandler;
    public ExtensionControllerImpl.ExtensionImpl mQSExtension;
    public final QuickSettingsController mQsController;
    public final Object mQueueLock;
    public final NotificationRemoteInputManager mRemoteInputManager;
    public View mReportRejectedTouch;
    public final ScreenLifecycle mScreenLifecycle;
    public final AnonymousClass11 mScreenObserver;
    public boolean mScreenOff;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public final AnonymousClass3 mScreenTurnedOnRunnable;
    public final ScrimController mScrimController;
    public final SecurityViewInteractor mSecurityViewInteractor;
    public final Lazy mSeparateNotificationAndQS;
    public final SessionTracker mSessionTracker;
    public final ShadeController mShadeController;
    public final ShadeExpansionStateManager mShadeExpansionStateManager;
    public final ShadeLogger mShadeLogger;
    public final ShadeSurface mShadeSurface;
    public final ShadeTouchableRegionManager mShadeTouchableRegionManager;
    public boolean mShouldDelayLockscreenTransitionFromAod;
    public final NotificationStackScrollLayout mStackScroller;
    public final NotificationStackScrollLayoutController mStackScrollerController;
    public final Optional mStartingSurfaceOptional;
    public int mState;
    public final AnonymousClass18 mStateListener;
    public final StatusBarHideIconsForBouncerManager mStatusBarHideIconsForBouncerManager;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public LogMaker mStatusBarStateLog;
    public final TopUiController mTopUiController;
    public final Executor mUiBgExecutor;
    public UiModeManager mUiModeManager;
    public final AnonymousClass6 mUnlockScrimCallback;
    public final KeyguardUpdateMonitorCallback mUpdateCallback;
    public final UserInfoControllerImpl mUserInfoControllerImpl;

    @VisibleForTesting
    protected boolean mUserSetup;
    public final AnonymousClass16 mUserSetupObserver;
    public final UserTracker mUserTracker;
    public final VolumeComponent mVolumeComponent;
    public final NotificationWakeUpCoordinator mWakeUpCoordinator;
    public final WakefulnessLifecycle mWakefulnessLifecycle;

    @VisibleForTesting
    final WakefulnessLifecycle.Observer mWakefulnessObserver;
    public final WallpaperController mWallpaperController;
    public final WallpaperManager mWallpaperManager;
    public boolean mWallpaperSupported;
    public final WindowManager mWindowManager;
    public final WindowManagerProvider mWindowManagerProvider;
    public final WindowRootViewVisibilityInteractor mWindowRootViewVisibilityInteractor;
    public float mTransitionToFullShadeProgress = 0.0f;
    public boolean mLastSeparateMode = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            boolean z = ((KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController).mOccluded;
            centralSurfacesImpl.mStatusBarHideIconsForBouncerManager.setIsOccludedAndTriggerUpdate(z);
            centralSurfacesImpl.mScrimController.setKeyguardOccluded(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$10, reason: invalid class name */
    public final class AnonymousClass10 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            DelayableExecutor delayableExecutor = centralSurfacesImpl.mMainExecutor;
            int i = 0;
            ((CameraLauncher) centralSurfacesImpl.mCameraLauncherLazy.get()).setLaunchingAffordance(false);
            centralSurfacesImpl.releaseGestureWakeLock();
            centralSurfacesImpl.mLaunchCameraWhenFinishedWaking = false;
            centralSurfacesImpl.mDeviceInteractive = false;
            centralSurfacesImpl.updateNotificationPanelTouchState();
            centralSurfacesImpl.getNotificationShadeWindowViewController().cancelCurrentTouch();
            if (centralSurfacesImpl.mLaunchCameraOnFinishedGoingToSleep) {
                centralSurfacesImpl.mLaunchCameraOnFinishedGoingToSleep = false;
                CentralSurfacesImpl$10$$ExternalSyntheticLambda0 centralSurfacesImpl$10$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$10$$ExternalSyntheticLambda0(i);
                centralSurfacesImpl$10$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$10$$ExternalSyntheticLambda0);
            }
            if (centralSurfacesImpl.mLaunchWalletOnFinishedGoingToSleep) {
                centralSurfacesImpl.mLaunchWalletOnFinishedGoingToSleep = false;
                CentralSurfacesImpl$10$$ExternalSyntheticLambda0 centralSurfacesImpl$10$$ExternalSyntheticLambda02 = new CentralSurfacesImpl$10$$ExternalSyntheticLambda0(1);
                centralSurfacesImpl$10$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$10$$ExternalSyntheticLambda02);
            }
            if (centralSurfacesImpl.mLaunchEmergencyActionOnFinishedGoingToSleep) {
                centralSurfacesImpl.mLaunchEmergencyActionOnFinishedGoingToSleep = false;
                CentralSurfacesImpl$10$$ExternalSyntheticLambda0 centralSurfacesImpl$10$$ExternalSyntheticLambda03 = new CentralSurfacesImpl$10$$ExternalSyntheticLambda0(2);
                centralSurfacesImpl$10$$ExternalSyntheticLambda03.f$0 = this;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$10$$ExternalSyntheticLambda03);
            }
            centralSurfacesImpl.updateIsKeyguard(false);
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedWakingUp() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            SystemUIThreadUtil.runOnUiThreadDelay(centralSurfacesImpl.mScreenTurnedOnRunnable, 50L);
            centralSurfacesImpl.updateNotificationPanelTouchState();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            BrightnessMirrorController brightnessMirrorController;
            DejankUtils.startDetectingBlockingIpcs("CentralSurfaces#onStartedGoingToSleep");
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            AnonymousClass3 anonymousClass3 = centralSurfacesImpl.mScreenTurnedOnRunnable;
            StatusBarKeyguardViewManager.AnonymousClass7 anonymousClass7 = centralSurfacesImpl.mLaunchTransitionCancelRunnable;
            if (anonymousClass7 != null) {
                anonymousClass7.run();
            }
            centralSurfacesImpl.mLaunchTransitionEndRunnable = null;
            centralSurfacesImpl.mLaunchTransitionCancelRunnable = null;
            centralSurfacesImpl.updateNotificationPanelTouchState();
            CentralSurfacesImpl.m6770$$Nest$mmaybeEscalateHeadsUp(centralSurfacesImpl);
            VolumeComponent volumeComponent = centralSurfacesImpl.mVolumeComponent;
            if (volumeComponent != null) {
                ((VolumeDialogComponent) volumeComponent).mController.mCallbacks.onDismissRequested(4);
            }
            centralSurfacesImpl.mWakeUpCoordinator.setFullyAwake(false);
            centralSurfacesImpl.mKeyguardBypassController.onStartedGoingToSleep();
            centralSurfacesImpl.mShadeTouchableRegionManager.updateTouchableRegion();
            if (centralSurfacesImpl.mDozeParameters.mScreenOffAnimationController.shouldShowLightRevealScrim()) {
                centralSurfacesImpl.mShadeController.makeExpandedVisible(true);
            }
            DejankUtils.stopDetectingBlockingIpcs("CentralSurfaces#onStartedGoingToSleep");
            centralSurfacesImpl.mCentralSurfacesEx.dismissSettingsPanel("going to sleep");
            if (centralSurfacesImpl.mBrightnessMirrorVisible && (brightnessMirrorController = centralSurfacesImpl.mBrightnessMirrorController) != null) {
                brightnessMirrorController.hideMirrorDirect();
            }
            if (SystemUIThreadUtil.sMainHandler.hasCallbacks(anonymousClass3)) {
                Log.d("CentralSurfaces", "onStartedGoingToSleep remove mScreenTurnedOnRunnable");
                SystemUIThreadUtil.removeCallbacksInUiThread(anonymousClass3);
            }
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            DejankUtils.startDetectingBlockingIpcs("CentralSurfaces#onStartedWakingUp");
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.mDeviceInteractive = true;
            centralSurfacesImpl.updateIsKeyguard(false);
            DejankUtils.stopDetectingBlockingIpcs("CentralSurfaces#onStartedWakingUp");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$11, reason: invalid class name */
    public final class AnonymousClass11 implements ScreenLifecycle.Observer {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOff() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            QuickSettingsController quickSettingsController = centralSurfacesImpl.mQsController;
            centralSurfacesImpl.mScreenOff = true;
            Trace.beginSection("CentralSurfaces#onScreenTurnedOff");
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isFoldDevice()) {
                centralSurfacesImpl.mCentralSurfacesEx.onScreenTurnedOff(quickSettingsController.getExpanded());
            }
            centralSurfacesImpl.mFalsingCollector.onScreenOff();
            ScrimController scrimController = centralSurfacesImpl.mScrimController;
            scrimController.mScreenOn = false;
            scrimController.mExt.setStartUnlockHintAnimationRunning(false);
            if (centralSurfacesImpl.mCloseQsBeforeScreenOff) {
                quickSettingsController.closeQs();
                centralSurfacesImpl.mCloseQsBeforeScreenOff = false;
            }
            centralSurfacesImpl.updateIsKeyguard(false);
            ((OplusSeparateNotificationAndQSEx) centralSurfacesImpl.mSeparateNotificationAndQS.get()).onScreenTurnedOff();
            Trace.endSection();
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOn() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.mScreenOff = false;
            ScrimController scrimController = centralSurfacesImpl.mScrimController;
            scrimController.mScreenOn = true;
            if (scrimController.mHandler.hasCallbacks(scrimController.mBlankingTransitionRunnable)) {
                ScrimController.debugLog$1("Shorter blanking because screen turned on. All good.");
                scrimController.mHandler.removeCallbacks(scrimController.mBlankingTransitionRunnable);
                scrimController.mBlankingTransitionRunnable.run();
            }
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurningOn() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.mFalsingCollector.onScreenTurningOn();
            centralSurfacesImpl.mKeyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.onScreenTurningOn();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$12, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass12 implements ScrimController.Callback {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public final void onFinished() {
            DozeServiceHost dozeServiceHost = this.this$0.mDozeServiceHost;
            DozeScreenState$$ExternalSyntheticLambda1 dozeScreenState$$ExternalSyntheticLambda1 = dozeServiceHost.mPendingScreenOffCallback;
            if (dozeScreenState$$ExternalSyntheticLambda1 == null) {
                return;
            }
            dozeScreenState$$ExternalSyntheticLambda1.run();
            dozeServiceHost.mPendingScreenOffCallback = null;
            dozeServiceHost.mHasPendingScreenOffCallbackChangeListener.getClass();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$13, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass13 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onDreamingStateChanged(boolean z) {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.updateScrimController();
            if (z) {
                CentralSurfacesImpl.m6770$$Nest$mmaybeEscalateHeadsUp(centralSurfacesImpl);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPreventMode().handlePreventMode(i);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitching(int i) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPreventMode().stop();
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPreventMode().unRegisterPreventModeSwitchObserver();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$14, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass14 implements FalsingManager.FalsingBeliefListener {
        @Override // com.android.systemui.plugins.FalsingManager.FalsingBeliefListener
        public final void onFalse() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$16, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass16 implements DeviceProvisionedController.DeviceProvisionedListener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
        public final void onUserSetupChanged() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            DeviceProvisionedController deviceProvisionedController = centralSurfacesImpl.mDeviceProvisionedController;
            boolean zIsCurrentUserSetup = ((DeviceProvisionedControllerImpl) deviceProvisionedController).isCurrentUserSetup();
            Log.d("CentralSurfaces", "mUserSetupObserver - DeviceProvisionedListener called for current user");
            if (zIsCurrentUserSetup != centralSurfacesImpl.mUserSetup) {
                centralSurfacesImpl.mUserSetup = zIsCurrentUserSetup;
                if (!zIsCurrentUserSetup && centralSurfacesImpl.mState == 0) {
                    centralSurfacesImpl.mShadeController.animateCollapseShade(0);
                }
            }
            if (((DeviceProvisionedControllerImpl) deviceProvisionedController).isDeviceProvisioned()) {
                ((SeedingSecureInitByWizardExImpl) DependencyEx.sDependency.getDependency(SeedingSecureInitByWizardExImpl.class)).checkIsInitSeedingSecureByWizard();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$17, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass17 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.updateResources();
            centralSurfacesImpl.mDisplay.getMetrics(centralSurfacesImpl.mDisplayMetrics);
            centralSurfacesImpl.mDisplay.getSize(centralSurfacesImpl.mCurrentDisplaySize);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() throws Resources.NotFoundException {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.mUserInfoControllerImpl.reloadUserInfo();
            BrightnessMirrorController brightnessMirrorController = centralSurfacesImpl.mBrightnessMirrorController;
            if (brightnessMirrorController != null) {
                brightnessMirrorController.reinflate();
            }
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() throws Resources.NotFoundException {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            BrightnessMirrorController brightnessMirrorController = centralSurfacesImpl.mBrightnessMirrorController;
            if (brightnessMirrorController != null) {
                brightnessMirrorController.reinflate();
            }
            centralSurfacesImpl.mShadeSurface.onThemeChanged();
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = centralSurfacesImpl.mStatusBarKeyguardViewManager;
            if (statusBarKeyguardViewManager != null) {
                statusBarKeyguardViewManager.mPrimaryBouncerInteractor.updateResources();
            }
            View view = centralSurfacesImpl.mAmbientIndicationContainer;
            if (view instanceof AutoReinflateContainer) {
                ((AutoReinflateContainer) view).inflateLayout();
            }
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onUiModeChanged() throws Resources.NotFoundException {
            BrightnessMirrorController brightnessMirrorController = this.this$0.mBrightnessMirrorController;
            if (brightnessMirrorController != null) {
                brightnessMirrorController.reinflate();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$18, reason: invalid class name */
    public final class AnonymousClass18 implements StatusBarStateController.StateListener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            Trace.beginSection("CentralSurfaces#updateDozing");
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.mDozing = z;
            boolean z2 = false;
            boolean z3 = centralSurfacesImpl.mDozeServiceHost.getDozingRequested() && centralSurfacesImpl.mDozeParameters.mControlScreenOffAnimation;
            ShadeSurface shadeSurface = centralSurfacesImpl.mShadeSurface;
            if (z3 && z) {
                z2 = true;
            }
            shadeSurface.resetViews(z2);
            centralSurfacesImpl.mKeyguardViewMediator.setDozing(centralSurfacesImpl.mDozing);
            centralSurfacesImpl.updateDozingState();
            centralSurfacesImpl.mDozeServiceHost.updateDozing();
            centralSurfacesImpl.updateScrimController();
            centralSurfacesImpl.updateReportRejectedTouchVisibility();
            if (!centralSurfacesImpl.mScreenOff && !centralSurfacesImpl.mDozing) {
                CentralSurfacesImpl.m6771$$Nest$monScreenTurnedOn(centralSurfacesImpl);
            }
            Trace.endSection();
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.mState = i;
            centralSurfacesImpl.updateReportRejectedTouchVisibility();
            centralSurfacesImpl.mDozeServiceHost.updateDozing();
            centralSurfacesImpl.updateTheme();
            ((NavigationBarControllerImpl) centralSurfacesImpl.mNavigationBarController).touchAutoDim(centralSurfacesImpl.mDisplayId);
            Trace.beginSection("CentralSurfaces#updateKeyguardState");
            if (centralSurfacesImpl.mState == 1) {
                centralSurfacesImpl.mShadeSurface.cancelPendingCollapse();
            }
            centralSurfacesImpl.updateDozingState();
            centralSurfacesImpl.checkBarModes$1();
            centralSurfacesImpl.updateScrimController();
            Trace.endSection();
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onStatePreChange(int r2, int r3) {
            /*
                r1 = this;
                com.android.systemui.statusbar.phone.CentralSurfacesImpl r1 = r1.this$0
                com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor r2 = r1.mWindowRootViewVisibilityInteractor
                kotlinx.coroutines.flow.StateFlow r2 = r2.isLockscreenOrShadeVisible()
                java.lang.Object r2 = r2.getValue()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L2a
                r2 = 2
                if (r3 == r2) goto L25
                com.android.systemui.statusbar.SysuiStatusBarStateController r2 = r1.mStatusBarStateController
                com.android.systemui.statusbar.StatusBarStateControllerImpl r2 = (com.android.systemui.statusbar.StatusBarStateControllerImpl) r2
                int r0 = r2.getState()
                if (r0 != 0) goto L2a
                boolean r2 = r2.mLeaveOpenOnKeyguardHide
                if (r2 == 0) goto L2a
            L25:
                com.android.internal.statusbar.IStatusBarService r2 = r1.mBarService     // Catch: android.os.RemoteException -> L2a
                r2.clearNotificationEffects()     // Catch: android.os.RemoteException -> L2a
            L2a:
                r2 = 1
                if (r3 != r2) goto L3b
                com.android.systemui.statusbar.NotificationRemoteInputManager r2 = r1.mRemoteInputManager
                com.android.systemui.statusbar.NotificationRemoteInputManager$RemoteInputListener r2 = r2.mRemoteInputListener
                if (r2 == 0) goto L38
                com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator r2 = (com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator) r2
                r2.onPanelCollapsed()
            L38:
                com.android.systemui.statusbar.phone.CentralSurfacesImpl.m6770$$Nest$mmaybeEscalateHeadsUp(r1)
            L3b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.CentralSurfacesImpl.AnonymousClass18.onStatePreChange(int, int):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$19, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass19 implements BatteryController.BatteryStateChangeCallback {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onPowerSaveChanged(boolean z) {
            Job job;
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            ((ExecutorImpl) centralSurfacesImpl.mMainExecutor).execute(centralSurfacesImpl.mCheckBarModes);
            DozeServiceHost dozeServiceHost = centralSurfacesImpl.mDozeServiceHost;
            if (dozeServiceHost != null) {
                Assert.isMainThread();
                Iterator it = dozeServiceHost.mCallbacks.iterator();
                while (it.hasNext()) {
                    ((DozeHost.Callback) it.next()).onPowerSaveChanged();
                }
                if (z) {
                    dozeServiceHost.startCollectingScreenOffFingerprintPulseEvents();
                } else {
                    if (dozeServiceHost.listenForScreenOffFingerprintPulseEvents() || (job = dozeServiceHost.mUdfpsScreenOffFingerprintPulseEventCollectingJob) == null) {
                        return;
                    }
                    job.cancel(new CancellationException("Stop monitoring"));
                    dozeServiceHost.mUdfpsScreenOffFingerprintPulseEventCollectingJob = null;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements FragmentHostManager.FragmentListener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.fragments.FragmentHostManager.FragmentListener
        public final void onFragmentViewCreated(Fragment fragment) throws Resources.NotFoundException {
            StringBuilder sb = new StringBuilder("onFragmentViewCreated, mBrightnessMirrorController:");
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            sb.append(centralSurfacesImpl.mBrightnessMirrorController);
            sb.append(" enableSeparateNotificationAndQS: ");
            Lazy lazy = centralSurfacesImpl.mSeparateNotificationAndQS;
            sb.append(((OplusSeparateNotificationAndQSEx) lazy.get()).enableSeparateNotificationAndQS());
            LogUtil.i(LogUtil.TAG_NOTIFICATION, "CentralSurfaces", sb.toString());
            if (((OplusSeparateNotificationAndQSEx) lazy.get()).enableSeparateNotificationAndQS()) {
                LogUtil.i(LogUtil.TAG_NOTIFICATION, "CentralSurfaces", "onFragmentViewCreated, enableSeparateNotificationAndQS: " + ((OplusSeparateNotificationAndQSEx) lazy.get()).enableSeparateNotificationAndQS());
            } else {
                centralSurfacesImpl.getExt().setBrightnessMirrorController(fragment, centralSurfacesImpl.mBrightnessMirrorController);
            }
            centralSurfacesImpl.updateResources();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$21, reason: invalid class name */
    public final class AnonymousClass21 implements ActivityTransitionAnimator.Listener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationCancelled() {
            boolean zIsShowActivityOverLockscreen = ((OplusStatusBarDependencyEx) DependencyEx.sDependency.getDependency(OplusStatusBarDependencyEx.class)).getOplusSeedingCardControllerEx().isShowActivityOverLockscreen();
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            ShadeSurface shadeSurface = centralSurfacesImpl.mShadeSurface;
            int i = centralSurfacesImpl.mState;
            boolean z = false;
            boolean z2 = i == 1 || i == 2;
            if (shadeSurface.getNpv() != null && shadeSurface.getNpv().getVisibility() != 0) {
                z = true;
            }
            if (z2 && zIsShowActivityOverLockscreen && !((KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController).mOccluded && z) {
                LogUtil.i(LogUtil.TAG_NOTIFICATION, "CentralSurfaces", "onTransitionAnimationCancelled reset Panel to visible! because occlude = false");
                centralSurfacesImpl.mStatusBarKeyguardViewManager.reset(true);
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationEnd(SurfaceControl.Transaction transaction) {
            ((NotificationShadeDepthController) this.this$0.mNotificationShadeDepthControllerLazy.get()).onTransitionAnimationEnd(transaction);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationProgress(float f) {
            ((NotificationShadeDepthController) this.this$0.mNotificationShadeDepthControllerLazy.get()).onTransitionAnimationProgress(f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationStart() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$22, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass22 implements DemoMode {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.demomode.DemoModeCommandReceiver
        public final void dispatchDemoCommand(String str, Bundle bundle) {
        }

        @Override // com.android.systemui.demomode.DemoModeCommandReceiver
        public final void onDemoModeFinished() {
            this.this$0.checkBarModes$1();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            if (centralSurfacesImpl.mScreenOff || centralSurfacesImpl.mDozing) {
                return;
            }
            CentralSurfacesImpl.m6771$$Nest$monScreenTurnedOn(centralSurfacesImpl);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements KeyguardStateController.Callback {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onUnlockedChanged() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
            centralSurfacesImpl.logStateToEventlog();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 implements PluginListener {
        public ArraySet mOverlays;
        public /* synthetic */ CentralSurfacesImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$5$Callback */
        /* loaded from: classes7.dex */
        public final class Callback implements OverlayPlugin.Callback {
            public OverlayPlugin mPlugin;
            public /* synthetic */ AnonymousClass5 this$1;

            @Override // com.android.systemui.plugins.OverlayPlugin.Callback
            public final void onHoldStatusBarOpenChange() {
                OverlayPlugin overlayPlugin = this.mPlugin;
                boolean zHoldStatusBarOpen = overlayPlugin.holdStatusBarOpen();
                AnonymousClass5 anonymousClass5 = this.this$1;
                ArraySet arraySet = anonymousClass5.mOverlays;
                if (zHoldStatusBarOpen) {
                    arraySet.add(overlayPlugin);
                } else {
                    arraySet.remove(overlayPlugin);
                }
                DelayableExecutor delayableExecutor = anonymousClass5.this$0.mMainExecutor;
                CentralSurfacesImpl$$ExternalSyntheticLambda25 centralSurfacesImpl$$ExternalSyntheticLambda25 = new CentralSurfacesImpl$$ExternalSyntheticLambda25(1);
                centralSurfacesImpl$$ExternalSyntheticLambda25.f$0 = this;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$$ExternalSyntheticLambda25);
            }
        }

        @Override // com.android.systemui.plugins.PluginListener
        public final void onPluginConnected(Plugin plugin, Context context) {
            DelayableExecutor delayableExecutor = this.this$0.mMainExecutor;
            CentralSurfacesImpl$5$$ExternalSyntheticLambda0 centralSurfacesImpl$5$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$5$$ExternalSyntheticLambda0(0);
            centralSurfacesImpl$5$$ExternalSyntheticLambda0.f$0 = this;
            centralSurfacesImpl$5$$ExternalSyntheticLambda0.f$1 = (OverlayPlugin) plugin;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$5$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.plugins.PluginListener
        public final void onPluginDisconnected(Plugin plugin) {
            DelayableExecutor delayableExecutor = this.this$0.mMainExecutor;
            CentralSurfacesImpl$5$$ExternalSyntheticLambda0 centralSurfacesImpl$5$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$5$$ExternalSyntheticLambda0(1);
            centralSurfacesImpl$5$$ExternalSyntheticLambda0.f$0 = this;
            centralSurfacesImpl$5$$ExternalSyntheticLambda0.f$1 = (OverlayPlugin) plugin;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$5$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$7, reason: invalid class name */
    public final class AnonymousClass7 {
        public /* synthetic */ CentralSurfacesImpl this$0;

        private void setWakeAndUnlocking(boolean z) {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            if (centralSurfacesImpl.getNavigationBarView() != null) {
                centralSurfacesImpl.getNavigationBarView().setWakeAndUnlocking(z);
            }
        }

        public final void onModeChanged(int i) {
            if (i == 1 || i == 2 || i == 6) {
                setWakeAndUnlocking(true);
            }
            this.this$0.notifyBiometricAuthModeChanged();
        }

        public final void onResetMode() {
            setWakeAndUnlocking(false);
            this.this$0.notifyBiometricAuthModeChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$9, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass9 extends BroadcastReceiver {
        public AnonymousClass9() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int i;
            Trace.beginSection("CentralSurfaces#onReceive");
            String action = intent.getAction();
            String stringExtra = intent.getStringExtra("reason");
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
                CentralSurfacesImpl.this.mCentralSurfacesEx.dismissSettingsPanel("close system dialogs");
                CentralSurfacesImpl.this.mRemoteInputManager.closeRemoteInputs();
                boolean zIsCurrentProfile = ((NotificationLockscreenUserManagerImpl) CentralSurfacesImpl.this.mLockscreenUserManager).isCurrentProfile(getSendingUserId());
                ShadeLogger shadeLogger = CentralSurfacesImpl.this.mShadeLogger;
                if (zIsCurrentProfile) {
                    shadeLogger.d("ACTION_CLOSE_SYSTEM_DIALOGS intent: closing shade");
                    boolean z = true;
                    if (stringExtra != null) {
                        i = stringExtra.equals(SystemDialogReceiver.REASON_RECENT_APPS) ? 2 : 0;
                        if (stringExtra.equals("dream") && CentralSurfacesImpl.this.mScreenOffAnimationController.shouldExpandNotifications()) {
                            i |= 4;
                        }
                        if (((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl().isVirtualKeyMode() && stringExtra.equals(SystemDialogReceiver.REASON_RECENT_APPS)) {
                            LogUtil.i(LogUtil.TAG_NOTIFICATION, "CentralSurfaces", "ACTION_CLOSE_SYSTEM_DIALOGS intent: forceStopMotionBlur reason ".concat(stringExtra));
                            ((PlatformBlurManager) CentralSurfacesImpl.this.mPlatformBlurManagerLazy.get()).forceStopMotionBlurRefresh(true);
                        }
                    } else {
                        i = 0;
                    }
                    if (CentralSurfacesImpl.this.mQsController.isCustomizing()) {
                        CentralSurfacesImpl.this.mQsController.closeQsCustomizer();
                    }
                    if (((OplusSeparateNotificationAndQSEx) CentralSurfacesImpl.this.mSeparateNotificationAndQS.get()).enableSeparateNotificationAndQS()) {
                        OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx = (OplusSeparateNotificationAndQSEx) CentralSurfacesImpl.this.mSeparateNotificationAndQS.get();
                        if (CentralSurfacesImpl.this.isKeyguardShowing() && "dream".equals(stringExtra)) {
                            z = false;
                        }
                        oplusSeparateNotificationAndQSEx.collapseQSPanel(z, false, false);
                    }
                    CentralSurfacesImpl.this.mShadeController.animateCollapseShade(i);
                } else {
                    shadeLogger.d("ACTION_CLOSE_SYSTEM_DIALOGS intent: non-matching user ID");
                }
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                NotificationShadeWindowController notificationShadeWindowController = CentralSurfacesImpl.this.mNotificationShadeWindowController;
                if (notificationShadeWindowController != null) {
                    notificationShadeWindowController.setNotTouchable(false);
                }
                CentralSurfacesImpl centralSurfacesImpl = CentralSurfacesImpl.this;
                ((NavigationBarControllerImpl) centralSurfacesImpl.mNavigationBarController).finishBarAnimations(centralSurfacesImpl.mDisplayId);
                CentralSurfacesImpl.this.mNotificationsController.resetUserExpandedStates();
            } else if ("android.app.action.SHOW_DEVICE_MONITORING_DIALOG".equals(action)) {
                boolean zEnableSeparateNotificationAndQS = ((OplusSeparateNotificationAndQSEx) CentralSurfacesImpl.this.mSeparateNotificationAndQS.get()).enableSeparateNotificationAndQS();
                CentralSurfacesImpl centralSurfacesImpl2 = CentralSurfacesImpl.this;
                if (zEnableSeparateNotificationAndQS) {
                    centralSurfacesImpl2.mSecurityViewInteractor.showSecurityDialog();
                } else {
                    ((NotificationPanelViewController) centralSurfacesImpl2.mShadeSurface).getExt().showDeviceMonitoringDialog();
                }
            } else if ("android.intent.action.ACTION_TOGGLE_CONTROL_CENTER".equals(action)) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, "CentralSurfaces", "onReceive ACTION_TOGGLE_CONTROL_CENTER");
                }
                boolean zEnableSeparateNotificationAndQS2 = ((OplusSeparateNotificationAndQSEx) CentralSurfacesImpl.this.mSeparateNotificationAndQS.get()).enableSeparateNotificationAndQS();
                CentralSurfacesCommandQueueCallbacks centralSurfacesCommandQueueCallbacks = CentralSurfacesImpl.this.mCommandQueueCallbacks;
                if (zEnableSeparateNotificationAndQS2) {
                    boolean zBooleanValue = ((Boolean) ((ShadeInteractor) centralSurfacesCommandQueueCallbacks.mShadeInteractorLazy.get()).isAnyExpanded().getValue()).booleanValue();
                    ShadeController shadeController = centralSurfacesCommandQueueCallbacks.mShadeController;
                    if (zBooleanValue) {
                        shadeController.animateCollapseShade(0);
                    } else {
                        ((BaseShadeControllerImpl) shadeController).animateExpandQs();
                    }
                } else {
                    centralSurfacesCommandQueueCallbacks.toggleNotificationsPanel();
                }
            }
            Trace.endSection();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class AnimateExpandSettingsPanelMessage {
    }

    /* renamed from: -$$Nest$mmaybeEscalateHeadsUp, reason: not valid java name */
    public static void m6770$$Nest$mmaybeEscalateHeadsUp(CentralSurfacesImpl centralSurfacesImpl) {
        HeadsUpManager headsUpManager = centralSurfacesImpl.mHeadsUpManager;
        Stream<NotificationEntry> allEntries = headsUpManager.getAllEntries();
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda1 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(3);
        centralSurfacesImpl$$ExternalSyntheticLambda1.f$0 = centralSurfacesImpl;
        VarHandle.storeStoreFence();
        allEntries.forEach(centralSurfacesImpl$$ExternalSyntheticLambda1);
        headsUpManager.releaseAllImmediately("CentralSurfacesImpl");
    }

    /* renamed from: -$$Nest$monScreenTurnedOn, reason: not valid java name */
    public static void m6771$$Nest$monScreenTurnedOn(CentralSurfacesImpl centralSurfacesImpl) {
        NotificationWakeUpCoordinator notificationWakeUpCoordinator = centralSurfacesImpl.mWakeUpCoordinator;
        NotificationShadeWindowController notificationShadeWindowController = centralSurfacesImpl.mNotificationShadeWindowController;
        CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda5 = new CentralSurfacesImpl$$ExternalSyntheticLambda5(1);
        centralSurfacesImpl$$ExternalSyntheticLambda5.f$0 = centralSurfacesImpl;
        VarHandle.storeStoreFence();
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
        notificationShadeWindowControllerImpl.batchApplyWindowLayoutParams(centralSurfacesImpl$$ExternalSyntheticLambda5);
        if (centralSurfacesImpl.mShouldDelayLockscreenTransitionFromAod) {
            CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda52 = new CentralSurfacesImpl$$ExternalSyntheticLambda5(2);
            centralSurfacesImpl$$ExternalSyntheticLambda52.f$0 = centralSurfacesImpl;
            VarHandle.storeStoreFence();
            notificationShadeWindowControllerImpl.batchApplyWindowLayoutParams(centralSurfacesImpl$$ExternalSyntheticLambda52);
        }
        notificationWakeUpCoordinator.setFullyAwake(true);
        notificationWakeUpCoordinator.setWakingUp(false);
        if (((KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController).mOccluded && !centralSurfacesImpl.mDozeParameters.canControlUnlockedScreenOff()) {
            ((NotificationLockscreenUserManagerImpl) centralSurfacesImpl.mLockscreenUserManager).updatePublicMode();
            centralSurfacesImpl.mStackScrollerController.updateSensitivenessWithAnimation(false);
        }
        if (centralSurfacesImpl.mLaunchCameraWhenFinishedWaking) {
            ((MessageRouterImpl) centralSurfacesImpl.mMessageRouter).sendMessageDelayed(1003, 5000L);
            CameraLauncher cameraLauncher = (CameraLauncher) centralSurfacesImpl.mCameraLauncherLazy.get();
            int i = centralSurfacesImpl.mLastCameraLaunchSource;
            if (!centralSurfacesImpl.mShadeSurface.isFullyCollapsed()) {
                cameraLauncher.setLaunchingAffordance(true);
            }
            cameraLauncher.mCameraGestureHelper.launchCamera(i);
            centralSurfacesImpl.mLaunchCameraWhenFinishedWaking = false;
        }
        if (centralSurfacesImpl.mLaunchEmergencyActionWhenFinishedWaking) {
            centralSurfacesImpl.mLaunchEmergencyActionWhenFinishedWaking = false;
            Intent intentInvoke = ((EmergencyGestureModule.AnonymousClass1) centralSurfacesImpl.mEmergencyGestureIntentFactory).invoke("com.android.systemui.action.LAUNCH_EMERGENCY");
            if (intentInvoke != null) {
                centralSurfacesImpl.mContext.startActivityAsUser(intentInvoke, (intentInvoke.getComponent() == null || !centralSurfacesImpl.mContext.getPackageName().equals(intentInvoke.getComponent().getPackageName())) ? centralSurfacesImpl.mUserTracker.getUserHandle() : new UserHandle(UserHandle.myUserId()));
            }
        }
        centralSurfacesImpl.updateScrimController();
    }

    public CentralSurfacesImpl(Context context, NotificationsController notificationsController, FragmentService fragmentService, LightBarController lightBarController, AutoHideController autoHideController, KeyguardUpdateMonitor keyguardUpdateMonitor, PulseExpansionHandler pulseExpansionHandler, NotificationWakeUpCoordinator notificationWakeUpCoordinator, KeyguardBypassController keyguardBypassController, KeyguardStateController keyguardStateController, HeadsUpManager headsUpManager, FalsingManager falsingManager, FalsingCollector falsingCollector, BroadcastDispatcher broadcastDispatcher, NotificationGutsManager notificationGutsManager, ShadeExpansionStateManager shadeExpansionStateManager, KeyguardViewMediator keyguardViewMediator, DisplayMetrics displayMetrics, MetricsLogger metricsLogger, ShadeLogger shadeLogger, JavaAdapter javaAdapter, Executor executor, ShadeSurface shadeSurface, NotificationMediaManager notificationMediaManager, NotificationLockscreenUserManager notificationLockscreenUserManager, NotificationRemoteInputManager notificationRemoteInputManager, QuickSettingsController quickSettingsController, BatteryController batteryController, SysuiColorExtractor sysuiColorExtractor, ScreenLifecycle screenLifecycle, WakefulnessLifecycle wakefulnessLifecycle, PowerInteractor powerInteractor, CommunalInteractor communalInteractor, SysuiStatusBarStateController sysuiStatusBarStateController, Optional<Bubbles> optional, Lazy lazy, DeviceProvisionedController deviceProvisionedController, NavigationBarController navigationBarController, AccessibilityFloatingMenuController accessibilityFloatingMenuController, Lazy lazy2, ConfigurationController configurationController, NotificationShadeWindowController notificationShadeWindowController, Lazy lazy3, TopUiController topUiController, NotificationStackScrollLayoutController notificationStackScrollLayoutController, Lazy lazy4, Lazy lazy5, NotificationLaunchAnimatorControllerProvider notificationLaunchAnimatorControllerProvider, DozeParameters dozeParameters, Lazy lazy6, Lazy lazy7, DozeServiceHost dozeServiceHost, PowerManager powerManager, DozeScrimController dozeScrimController, VolumeComponent volumeComponent, CommandQueue commandQueue, Lazy lazy8, PluginManager pluginManager, ShadeController shadeController, WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor, StatusBarKeyguardViewManager statusBarKeyguardViewManager, ViewMediatorCallback viewMediatorCallback, Handler handler, ExtensionController extensionController, UserInfoControllerImpl userInfoControllerImpl, PhoneStatusBarPolicy phoneStatusBarPolicy, KeyguardIndicationController keyguardIndicationController, DemoModeController demoModeController, Lazy lazy9, ShadeTouchableRegionManager shadeTouchableRegionManager, ScreenOffAnimationController screenOffAnimationController, WallpaperController wallpaperController, StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager, LockscreenShadeTransitionController lockscreenShadeTransitionController, KeyguardUnlockAnimationController keyguardUnlockAnimationController, DelayableExecutor delayableExecutor, MessageRouter messageRouter, WallpaperManager wallpaperManager, Optional<StartingSurface> optional2, ActivityTransitionAnimator activityTransitionAnimator, DeviceStateManager deviceStateManager, WiredChargingRippleController wiredChargingRippleController, IDreamManager iDreamManager, Lazy lazy10, LightRevealScrim lightRevealScrim, AlternateBouncerInteractor alternateBouncerInteractor, UserTracker userTracker, ActivityStarter activityStarter, BrightnessMirrorShowingRepository brightnessMirrorShowingRepository, GlanceableHubContainerController glanceableHubContainerController, EmergencyGestureModule.EmergencyGestureIntentFactory emergencyGestureIntentFactory, QuickAccessWalletController quickAccessWalletController, WindowManager windowManager, OplusCentralSurfacesEx oplusCentralSurfacesEx, Lazy lazy11, Lazy lazy12, BrightnessSliderController.Factory factory, KeyguardTransitionInteractor keyguardTransitionInteractor, SecurityViewInteractor securityViewInteractor, WindowManagerProvider windowManagerProvider, SessionTracker sessionTracker) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateControllerCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFragmentListener = anonymousClass2;
        this.mCurrentDisplaySize = new Point();
        this.mShouldDelayLockscreenTransitionFromAod = false;
        this.mQueueLock = new Object();
        this.mUserSetup = false;
        this.mLifecycle = new LifecycleRegistry(this);
        this.mIsIdleOnCommunal = false;
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda1 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(7);
        centralSurfacesImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIdleOnCommunalConsumer = centralSurfacesImpl$$ExternalSyntheticLambda1;
        CentralSurfacesImpl$$ExternalSyntheticLambda4 centralSurfacesImpl$$ExternalSyntheticLambda4 = new CentralSurfacesImpl$$ExternalSyntheticLambda4();
        centralSurfacesImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnColorsChangedListener = centralSurfacesImpl$$ExternalSyntheticLambda4;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenTurnedOnRunnable = anonymousClass3;
        CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda5 = new CentralSurfacesImpl$$ExternalSyntheticLambda5(0);
        centralSurfacesImpl$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCheckBarModes = centralSurfacesImpl$$ExternalSyntheticLambda5;
        this.mBroadcastReceiver = new AnonymousClass9();
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass10;
        this.mScreenOff = false;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenObserver = anonymousClass11;
        AnonymousClass13 anonymousClass13 = new AnonymousClass13();
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateCallback = anonymousClass13;
        this.mFalsingBeliefListener = new AnonymousClass14();
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUnlockScrimCallback = anonymousClass6;
        AnonymousClass16 anonymousClass16 = new AnonymousClass16();
        anonymousClass16.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserSetupObserver = anonymousClass16;
        AnonymousClass17 anonymousClass17 = new AnonymousClass17();
        anonymousClass17.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass17;
        AnonymousClass18 anonymousClass18 = new AnonymousClass18();
        anonymousClass18.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateListener = anonymousClass18;
        AnonymousClass19 anonymousClass19 = new AnonymousClass19();
        anonymousClass19.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryStateChangeCallback = anonymousClass19;
        AnonymousClass6 anonymousClass62 = new AnonymousClass6();
        anonymousClass62.this$0 = this;
        VarHandle.storeStoreFence();
        this.mActivityTransitionAnimatorCallback = anonymousClass62;
        AnonymousClass21 anonymousClass21 = new AnonymousClass21();
        anonymousClass21.this$0 = this;
        VarHandle.storeStoreFence();
        this.mActivityTransitionAnimatorListener = anonymousClass21;
        AnonymousClass22 anonymousClass22 = new AnonymousClass22();
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDemoModeCallback = anonymousClass22;
        this.mContext = context;
        this.mNotificationsController = notificationsController;
        this.mFragmentService = fragmentService;
        this.mLightBarController = lightBarController;
        this.mAutoHideController = autoHideController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mPulseExpansionHandler = pulseExpansionHandler;
        this.mWakeUpCoordinator = notificationWakeUpCoordinator;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mKeyguardStateController = keyguardStateController;
        this.mHeadsUpManager = headsUpManager;
        this.mKeyguardIndicationController = keyguardIndicationController;
        this.mShadeTouchableRegionManager = shadeTouchableRegionManager;
        this.mFalsingCollector = falsingCollector;
        this.mFalsingManager = falsingManager;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mGutsManager = notificationGutsManager;
        this.mShadeExpansionStateManager = shadeExpansionStateManager;
        this.mKeyguardViewMediator = keyguardViewMediator;
        this.mDisplayMetrics = displayMetrics;
        this.mMetricsLogger = metricsLogger;
        this.mShadeLogger = shadeLogger;
        this.mJavaAdapter = javaAdapter;
        this.mUiBgExecutor = executor;
        this.mShadeSurface = shadeSurface;
        this.mMediaManager = notificationMediaManager;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mRemoteInputManager = notificationRemoteInputManager;
        this.mQsController = quickSettingsController;
        this.mBatteryController = batteryController;
        this.mColorExtractor = sysuiColorExtractor;
        this.mScreenLifecycle = screenLifecycle;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mPowerInteractor = powerInteractor;
        this.mCommunalInteractor = communalInteractor;
        this.mStatusBarStateController = sysuiStatusBarStateController;
        this.mBubblesOptional = optional;
        this.mNoteTaskControllerLazy = lazy;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mNavigationBarController = navigationBarController;
        this.mAccessibilityFloatingMenuController = accessibilityFloatingMenuController;
        this.mAssistManagerLazy = lazy2;
        this.mConfigurationController = configurationController;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mTopUiController = topUiController;
        this.mNotificationShadeWindowViewControllerLazy = lazy3;
        this.mStackScrollerController = notificationStackScrollLayoutController;
        this.mStackScroller = notificationStackScrollLayoutController.getView();
        this.mNotifListContainer = notificationStackScrollLayoutController.getNotificationListContainer();
        this.mPresenterLazy = lazy4;
        this.mNotificationActivityStarterLazy = lazy5;
        this.mNotificationAnimationProvider = notificationLaunchAnimatorControllerProvider;
        this.mDozeServiceHost = dozeServiceHost;
        this.mPowerManager = powerManager;
        this.mDozeParameters = dozeParameters;
        this.mScrimController = (ScrimController) lazy6.get();
        this.mDozeScrimController = dozeScrimController;
        this.mBiometricUnlockControllerLazy = lazy7;
        this.mNotificationShadeDepthControllerLazy = lazy9;
        this.mVolumeComponent = volumeComponent;
        this.mCommandQueue = commandQueue;
        this.mCommandQueueCallbacksLazy = lazy8;
        this.mPluginManager = pluginManager;
        this.mShadeController = shadeController;
        this.mWindowRootViewVisibilityInteractor = windowRootViewVisibilityInteractor;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.mKeyguardViewMediatorCallback = viewMediatorCallback;
        this.mExtensionController = extensionController;
        this.mUserInfoControllerImpl = userInfoControllerImpl;
        this.mIconPolicy = phoneStatusBarPolicy;
        this.mDemoModeController = demoModeController;
        this.mWallpaperController = wallpaperController;
        this.mStatusBarHideIconsForBouncerManager = statusBarHideIconsForBouncerManager;
        this.mKeyguardUnlockAnimationController = keyguardUnlockAnimationController;
        this.mMainExecutor = delayableExecutor;
        this.mMessageRouter = messageRouter;
        this.mWallpaperManager = wallpaperManager;
        this.mCameraLauncherLazy = lazy10;
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        this.mUserTracker = userTracker;
        this.mActivityStarter = activityStarter;
        this.mBrightnessMirrorShowingRepository = brightnessMirrorShowingRepository;
        this.mGlanceableHubContainerController = glanceableHubContainerController;
        this.mEmergencyGestureIntentFactory = emergencyGestureIntentFactory;
        this.mLockscreenShadeTransitionController = lockscreenShadeTransitionController;
        this.mStartingSurfaceOptional = optional2;
        this.mDreamManager = iDreamManager;
        lockscreenShadeTransitionController.setCentralSurfaces(this);
        this.mScreenOffAnimationController = screenOffAnimationController;
        CentralSurfacesImpl$$ExternalSyntheticLambda6 centralSurfacesImpl$$ExternalSyntheticLambda6 = new CentralSurfacesImpl$$ExternalSyntheticLambda6();
        centralSurfacesImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        centralSurfacesImpl$$ExternalSyntheticLambda6.onPanelExpansionChanged(shadeExpansionStateManager.addExpansionListener(centralSurfacesImpl$$ExternalSyntheticLambda6));
        this.mActivityIntentHelper = new ActivityIntentHelper(context);
        this.mActivityTransitionAnimator = activityTransitionAnimator;
        DateTimeView.setReceiverHandler(handler);
        OplusNotificationDateTimeView.setReceiverHandler(handler);
        CentralSurfacesImpl$$ExternalSyntheticLambda7 centralSurfacesImpl$$ExternalSyntheticLambda7 = new CentralSurfacesImpl$$ExternalSyntheticLambda7();
        centralSurfacesImpl$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        MessageRouterImpl messageRouterImpl = (MessageRouterImpl) messageRouter;
        synchronized (messageRouterImpl.mDataMessageListenerMap) {
            ((HashMap) messageRouterImpl.mDataMessageListenerMap).putIfAbsent(AnimateExpandSettingsPanelMessage.class, new ArrayList());
            ((List) messageRouterImpl.mDataMessageListenerMap.get(AnimateExpandSettingsPanelMessage.class)).add(centralSurfacesImpl$$ExternalSyntheticLambda7);
        }
        CentralSurfacesImpl$$ExternalSyntheticLambda8 centralSurfacesImpl$$ExternalSyntheticLambda8 = new CentralSurfacesImpl$$ExternalSyntheticLambda8();
        centralSurfacesImpl$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        synchronized (messageRouterImpl.mSimpleMessageListenerMap) {
            ((HashMap) messageRouterImpl.mSimpleMessageListenerMap).putIfAbsent(1003, new ArrayList());
            ((List) messageRouterImpl.mSimpleMessageListenerMap.get(1003)).add(centralSurfacesImpl$$ExternalSyntheticLambda8);
        }
        this.mDeviceStateManager = deviceStateManager;
        wiredChargingRippleController.registerCallbacks();
        this.mLightRevealScrim = lightRevealScrim;
        this.mWindowManager = windowManager;
        this.mWindowManagerProvider = windowManagerProvider;
        this.mCentralSurfacesEx = oplusCentralSurfacesEx;
        this.mSeparateNotificationAndQS = lazy11;
        this.mPlatformBlurManagerLazy = lazy12;
        this.mBrightnessSliderFactory = factory;
        this.mKeyguardTransitionInteractor = keyguardTransitionInteractor;
        this.mSecurityViewInteractor = securityViewInteractor;
        this.mSessionTracker = sessionTracker;
    }

    private OplusNavigationBarManagerEx getNavigationBarManager() {
        if (this.mNavigationBarManagerEx == null) {
            this.mNavigationBarManagerEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNavigationBarManager();
        }
        return this.mNavigationBarManagerEx;
    }

    private void setBouncerShowingForStatusBarComponents(boolean z) {
        int i = z ? 4 : 2;
        ShadeSurface shadeSurface = this.mShadeSurface;
        shadeSurface.setImportantForAccessibility(i);
        shadeSurface.setBouncerShowing(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightnessMirrorShowing(boolean z) {
        this.mBrightnessMirrorVisible = z;
        this.mShadeController.setBrightnessMirrorVisible(z);
        ((OplusSeparateNotificationAndQSEx) this.mSeparateNotificationAndQS.get()).setBrightnessMirrorVisible(this.mBrightnessMirrorVisible);
        updateScrimController();
        this.mScrimController.getExt().setBrightnessMirrorVisible(this.mBrightnessMirrorVisible);
    }

    public final void awakenDreams() {
        Executor executor = this.mUiBgExecutor;
        CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda5 = new CentralSurfacesImpl$$ExternalSyntheticLambda5(5);
        centralSurfacesImpl$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(centralSurfacesImpl$$ExternalSyntheticLambda5);
    }

    public final void checkBarModes$1() {
        if (this.mDemoModeController.isInDemoMode) {
            return;
        }
        ((NavigationBarControllerImpl) this.mNavigationBarController).checkNavBarModes(this.mDisplayId);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        synchronized (this.mQueueLock) {
            printWriterAsIndenting.println("Current Status Bar state:");
            printWriterAsIndenting.println("  mExpandedVisible=" + this.mShadeController.isExpandedVisible());
            printWriterAsIndenting.println("  mDisplayMetrics=" + this.mDisplayMetrics);
            printWriterAsIndenting.print("  mStackScroller: ".concat(CentralSurfaces.viewInfo(this.mStackScroller)));
            printWriterAsIndenting.print(" scroll " + this.mStackScroller.getScrollX() + "," + this.mStackScroller.getScrollY());
            StringBuilder sb = new StringBuilder(" translationX ");
            sb.append(this.mStackScroller.getTranslationX());
            printWriterAsIndenting.println(sb.toString());
        }
        printWriterAsIndenting.print("  mInteractingWindows=");
        printWriterAsIndenting.println(this.mInteractingWindows);
        printWriterAsIndenting.print("  mDozing=");
        printWriterAsIndenting.println(this.mDozing);
        printWriterAsIndenting.print("  mWallpaperSupported= ");
        printWriterAsIndenting.println(this.mWallpaperSupported);
        printWriterAsIndenting.println("  mMediaManager: ");
        NotificationMediaManager notificationMediaManager = this.mMediaManager;
        if (notificationMediaManager != null) {
            notificationMediaManager.dump(printWriterAsIndenting, strArr);
        }
        printWriterAsIndenting.println("  Panels: ");
        printWriterAsIndenting.println("  mStackScroller: " + this.mStackScroller + " (dump moved)");
        printWriterAsIndenting.println("  Theme:");
        printWriterAsIndenting.println("    dark theme: " + (this.mUiModeManager == null ? "null" : this.mUiModeManager.getNightMode() + "") + " (auto: 0, yes: 2, no: 1)");
        ExpandHelper$$ExternalSyntheticOutline0.m("    light wallpaper theme: ", this.mContext.getThemeResId() == 2132019269, printWriterAsIndenting);
        KeyguardIndicationController keyguardIndicationController = this.mKeyguardIndicationController;
        if (keyguardIndicationController != null) {
            printWriterAsIndenting.println("KeyguardIndicationController:");
            printWriterAsIndenting.println("  mInitialTextColorState: " + keyguardIndicationController.getInitialTextColorState());
            printWriterAsIndenting.println("  mPowerPluggedInWired: " + keyguardIndicationController.mPowerPluggedInWired);
            printWriterAsIndenting.println("  mPowerPluggedIn: " + keyguardIndicationController.mPowerPluggedIn);
            printWriterAsIndenting.println("  mPowerCharged: " + keyguardIndicationController.mPowerCharged);
            printWriterAsIndenting.println("  mChargingSpeed: " + keyguardIndicationController.mChargingSpeed);
            printWriterAsIndenting.println("  mChargingWattage: " + keyguardIndicationController.mChargingWattage);
            printWriterAsIndenting.println("  mChargingStatus: " + keyguardIndicationController.mChargingStatus);
            printWriterAsIndenting.println("  mMessageToShowOnScreenOn: " + keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn);
            printWriterAsIndenting.println("  mDozing: " + keyguardIndicationController.mDozing);
            printWriterAsIndenting.println("  mTransientIndication: " + ((Object) keyguardIndicationController.mTransientIndication));
            printWriterAsIndenting.println("  mBiometricMessage: " + ((Object) keyguardIndicationController.mBiometricMessage));
            printWriterAsIndenting.println("  mBiometricMessageFollowUp: " + ((Object) keyguardIndicationController.mBiometricMessageFollowUp));
            printWriterAsIndenting.println("  mBatteryLevel: " + keyguardIndicationController.mBatteryLevel);
            printWriterAsIndenting.println("  mBatteryPresent: " + keyguardIndicationController.mBatteryPresent);
            StringBuilder sb2 = new StringBuilder("  AOD text: ");
            KeyguardIndicationTextView keyguardIndicationTextView = keyguardIndicationController.mTopIndicationView;
            sb2.append((Object) (keyguardIndicationTextView == null ? null : keyguardIndicationTextView.getText()));
            printWriterAsIndenting.println(sb2.toString());
            printWriterAsIndenting.println("  computePowerIndication(): " + keyguardIndicationController.computePowerIndication());
            printWriterAsIndenting.println("  trustGrantedIndication: " + keyguardIndicationController.getTrustGrantedIndication());
            printWriterAsIndenting.println("    mCoExFaceHelpMsgIdsToShow=" + keyguardIndicationController.mCoExFaceAcquisitionMsgIdsToShow);
            keyguardIndicationController.mRotateTextViewController.dump(printWriterAsIndenting, strArr);
        }
        ScrimController scrimController = this.mScrimController;
        if (scrimController != null) {
            scrimController.dump(printWriterAsIndenting, strArr);
        }
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
        if (statusBarKeyguardViewManager != null) {
            printWriterAsIndenting.println("StatusBarKeyguardViewManager:");
            printWriterAsIndenting.println("  mRemoteInputActive: " + statusBarKeyguardViewManager.mRemoteInputActive);
            printWriterAsIndenting.println("  mDozing: " + statusBarKeyguardViewManager.mDozing);
            printWriterAsIndenting.println("  mAfterKeyguardGoneAction: " + statusBarKeyguardViewManager.mAfterKeyguardGoneAction);
            printWriterAsIndenting.println("  mAfterKeyguardGoneRunnables: " + statusBarKeyguardViewManager.mAfterKeyguardGoneRunnables);
            printWriterAsIndenting.println("  mPendingWakeupAction: " + statusBarKeyguardViewManager.mPendingWakeupAction);
            printWriterAsIndenting.println("  isBouncerShowing(): " + statusBarKeyguardViewManager.isBouncerShowing());
            printWriterAsIndenting.println("  bouncerIsOrWillBeShowing(): " + statusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing());
            printWriterAsIndenting.println("  Registered KeyguardViewManagerCallbacks:");
            printWriterAsIndenting.println(" SceneContainerFlag enabled:false");
            Iterator it = ((HashSet) statusBarKeyguardViewManager.mCallbacks).iterator();
            while (it.hasNext()) {
                printWriterAsIndenting.println("      " + ((StatusBarKeyguardViewManager.KeyguardViewManagerCallback) it.next()));
            }
        }
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        if (headsUpManager != null) {
            headsUpManager.dump(printWriterAsIndenting, strArr);
        } else {
            printWriterAsIndenting.println("  mHeadsUpManager: null");
        }
        ShadeTouchableRegionManager shadeTouchableRegionManager = this.mShadeTouchableRegionManager;
        if (shadeTouchableRegionManager != null) {
            shadeTouchableRegionManager.dump(printWriterAsIndenting, strArr);
        } else {
            printWriterAsIndenting.println("  mShadeTouchableRegionManager: null");
        }
        LightBarController lightBarController = this.mLightBarController;
        if (lightBarController != null) {
            ((LightBarControllerImpl) lightBarController).dump(printWriterAsIndenting, strArr);
        }
        printWriterAsIndenting.println("SharedPreferences:");
        for (Map.Entry<String, ?> entry : Prefs.get(this.mContext).getAll().entrySet()) {
            printWriterAsIndenting.print("  ");
            printWriterAsIndenting.print(entry.getKey());
            printWriterAsIndenting.print("=");
            printWriterAsIndenting.println(entry.getValue());
        }
        printWriterAsIndenting.println("Camera gesture intents:");
        printWriterAsIndenting.println("   Insecure camera: " + CameraIntents.getInsecureCameraIntent(this.mContext, this.mUserTracker.getUserId()));
        printWriterAsIndenting.println("   Secure camera: " + CameraIntents.getSecureCameraIntent(this.mContext, this.mUserTracker.getUserId()));
        printWriterAsIndenting.println("   Override package: " + CameraIntents.getOverrideCameraPackage(this.mContext, this.mUserTracker.getUserId()));
    }

    public final void finishKeyguardFadingAway() {
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).notifyKeyguardDoneFading();
        this.mScrimController.setExpansionAffectsAlpha(true);
        this.mKeyguardViewMediator.maybeHandlePendingLock();
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public boolean getCommandQueuePanelsEnabled() {
        return this.mCommandQueue.panelsEnabled();
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    @Deprecated
    public float getDisplayDensity() {
        return this.mDisplayMetrics.density;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    @Deprecated
    public float getDisplayHeight() {
        return this.mDisplayMetrics.heightPixels;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    @Deprecated
    public float getDisplayWidth() {
        return this.mDisplayMetrics.widthPixels;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public OplusCentralSurfacesEx getExt() {
        return this.mCentralSurfacesEx;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public AuthKeyguardMessageArea getKeyguardMessageArea() {
        return getNotificationShadeWindowViewController().getKeyguardMessageArea();
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces, androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.mLifecycle;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public NavigationBarView getNavigationBarView() {
        return ((NavigationBarControllerImpl) this.mNavigationBarController).getNavigationBarView(this.mDisplayId);
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public NotificationShadeWindowView getNotificationShadeWindowView() {
        return getNotificationShadeWindowViewController().getView();
    }

    public NotificationShadeWindowViewController getNotificationShadeWindowViewController() {
        return (NotificationShadeWindowViewController) this.mNotificationShadeWindowViewControllerLazy.get();
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public int getRotation() {
        return this.mDisplay.getRotation();
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public OplusSeparateNotificationAndQSEx getSeparateNotificationAndQS() {
        Lazy lazy = this.mSeparateNotificationAndQS;
        if (lazy == null) {
            return null;
        }
        return (OplusSeparateNotificationAndQSEx) lazy.get();
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public ShadeViewController getShadeViewController() {
        return this.mShadeSurface;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public StatusBarHideIconsForBouncerManager getStatusBarHideIconsForBouncerManager() {
        return this.mStatusBarHideIconsForBouncerManager;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public int getStatusBarWindowState() {
        return 0;
    }

    public View.OnTouchListener getStatusBarWindowTouchListener() {
        CentralSurfacesImpl$$ExternalSyntheticLambda2 centralSurfacesImpl$$ExternalSyntheticLambda2 = new CentralSurfacesImpl$$ExternalSyntheticLambda2();
        centralSurfacesImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        return centralSurfacesImpl$$ExternalSyntheticLambda2;
    }

    public final void initBrightnessMirrorController() {
        LogUtil.i(LogUtil.TAG_QS, "CentralSurfaces", "initBrightnessMirrorController");
        BrightnessMirrorControllerEx brightnessMirrorControllerEx = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getBrightnessMirrorControllerEx();
        BrightnessMirrorController brightnessMirrorController = this.mBrightnessMirrorController;
        if (brightnessMirrorController != null) {
            brightnessMirrorController.destroy();
        }
        NotificationShadeWindowView notificationShadeWindowView = getNotificationShadeWindowView();
        NotificationShadeDepthController notificationShadeDepthController = (NotificationShadeDepthController) this.mNotificationShadeDepthControllerLazy.get();
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda1 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(4);
        centralSurfacesImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBrightnessMirrorController = brightnessMirrorControllerEx.createBrightnessMirrorController(notificationShadeWindowView, this.mShadeSurface, notificationShadeDepthController, this.mBrightnessSliderFactory, centralSurfacesImpl$$ExternalSyntheticLambda1);
        Lazy lazy = this.mSeparateNotificationAndQS;
        boolean zEnableSeparateNotificationAndQS = ((OplusSeparateNotificationAndQSEx) lazy.get()).enableSeparateNotificationAndQS();
        ShadeController shadeController = this.mShadeController;
        if (zEnableSeparateNotificationAndQS) {
            ((OplusSeparateNotificationAndQSEx) lazy.get()).setBrightnessMirrorController(this.mBrightnessMirrorController);
            shadeController.setBrightnessMirrorController(null);
        } else {
            shadeController.setBrightnessMirrorController(this.mBrightnessMirrorController);
            ((OplusSeparateNotificationAndQSEx) lazy.get()).setBrightnessMirrorController(null);
        }
    }

    @VisibleForTesting
    @Deprecated
    public void initShadeVisibilityListener() {
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShadeController.setVisibilityListener(anonymousClass6);
    }

    public final boolean isGoingToSleep() {
        return this.mWakefulnessLifecycle.getWakefulness() == 3;
    }

    public final boolean isKeyguardShowing() {
        return ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing;
    }

    public final void logStateToEventlog() {
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        boolean z = keyguardStateControllerImpl.mShowing;
        boolean z2 = keyguardStateControllerImpl.mOccluded;
        boolean zIsBouncerShowing = this.mStatusBarKeyguardViewManager.isBouncerShowing();
        boolean z3 = keyguardStateControllerImpl.mSecure;
        boolean z4 = keyguardStateControllerImpl.mCanDismissLockScreen;
        int i = (this.mState & 255) | ((z ? 1 : 0) << 8) | ((z2 ? 1 : 0) << 9) | ((zIsBouncerShowing ? 1 : 0) << 10) | ((z3 ? 1 : 0) << 11) | ((z4 ? 1 : 0) << 12);
        if (i != this.mLastLoggedStateFingerprint) {
            if (this.mStatusBarStateLog == null) {
                this.mStatusBarStateLog = new LogMaker(0);
            }
            this.mMetricsLogger.write(this.mStatusBarStateLog.setCategory(zIsBouncerShowing ? 197 : 196).setType(z ? 1 : 2).setSubtype(z3 ? 1 : 0));
            EventLog.writeEvent(36004, Integer.valueOf(this.mState), Integer.valueOf(z ? 1 : 0), Integer.valueOf(z2 ? 1 : 0), Integer.valueOf(zIsBouncerShowing ? 1 : 0), Integer.valueOf(z3 ? 1 : 0), Integer.valueOf(z4 ? 1 : 0));
            this.mLastLoggedStateFingerprint = i;
            StringBuilder sb = new StringBuilder();
            sb.append(zIsBouncerShowing ? "BOUNCER" : "LOCKSCREEN");
            sb.append(z ? "_OPEN" : "_CLOSE");
            sb.append(z3 ? "_SECURE" : "_INSECURE");
            sUiEventLogger.logWithInstanceId(KeyguardUiEvent.valueOf(sb.toString()), 0, (String) null, this.mSessionTracker.getSessionId(1));
        }
    }

    public final void notifyBiometricAuthModeChanged() {
        if (this.mBiometricUnlockController.isWakeAndUnlock()) {
            updateIsKeyguard(false);
        }
        this.mDozeServiceHost.updateDozing();
        if (this.mBiometricUnlockController.getMode() == 7) {
            return;
        }
        updateScrimController();
    }

    public final void onExpandedInvisible() {
        setInteracting(1, false);
        boolean z = !((OplusSeparateNotificationAndQSEx) this.mSeparateNotificationAndQS.get()).enableSeparateNotificationAndQS() || ((OplusSeparateNotificationAndQSEx) this.mSeparateNotificationAndQS.get()).isFullyCollapsed();
        boolean zIsShowActivityOverLockscreen = ((OplusStatusBarDependencyEx) DependencyEx.sDependency.getDependency(OplusStatusBarDependencyEx.class)).getOplusSeedingCardControllerEx().isShowActivityOverLockscreen();
        if (((StatusBarNotificationActivityStarter) ((NotificationActivityStarter) this.mNotificationActivityStarterLazy.get())).mIsCollapsingToShowActivityOverLockscreen || !z || zIsShowActivityOverLockscreen || this.mKeyguardViewMediator.mHiding || this.mKeyguardUpdateMonitor.mKeyguardGoingAway) {
            return;
        }
        int i = this.mState;
        if (i == 2) {
            this.mStatusBarKeyguardViewManager.reset(true);
            return;
        }
        if (i != 1 || this.mStatusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing()) {
            return;
        }
        boolean zNeedsFullscreenBouncer = this.mStatusBarKeyguardViewManager.needsFullscreenBouncer();
        boolean zIsAodOn = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().isAodOn();
        boolean zIsAodTypePanoramic = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().isAodTypePanoramic();
        boolean z2 = this.mKeyguardUpdateMonitor.mGoingToSleep || !this.mKeyguardUpdateMonitor.mDeviceInteractive;
        if (z2 && zIsAodOn && zIsAodTypePanoramic) {
            Log.d("CentralSurfaces", "showBouncerOrLockScreenIfKeyguard, goingToSleep, need instantExpandShade");
            this.mShadeController.instantExpandShade();
            return;
        }
        if (z2) {
            this.mPendingSlideUpUnlock = false;
            Log.d("CentralSurfaces", "showBouncerOrLockScreenIfKeyguard, return because of is going to sleep");
            return;
        }
        Log.d("CentralSurfaces", "showBouncerOrLockScreenIfKeyguard, showingBouncer");
        if (!zNeedsFullscreenBouncer && this.mPendingSlideUpUnlock) {
            Log.i("CentralSurfaces", "showBouncerOrLockScreenIfKeyguard, skip restore for pending slide-up unlock");
            this.mPendingSlideUpUnlock = false;
            KeyguardViewMediator keyguardViewMediator = this.mKeyguardViewMediator;
            if (keyguardViewMediator.mHiding) {
                return;
            }
            keyguardViewMediator.keyguardDone();
            return;
        }
        Log.d("CentralSurfaces", "showBouncerOrLockScreenIfKeyguard, showingBouncer");
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
        AlternateBouncerInteractor alternateBouncerInteractor = statusBarKeyguardViewManager.mAlternateBouncerInteractor;
        if (!((Boolean) alternateBouncerInteractor.getCanShowAlternateBouncer().getValue()).booleanValue()) {
            statusBarKeyguardViewManager.showPrimaryBouncer("CentralSurfacesImpl#showBouncerOrLockScreenIfKeyguard", true);
            return;
        }
        Log.d("StatusBarKeyguardViewManager", "showBouncer:alternateBouncer.forceShow()");
        alternateBouncerInteractor.forceShow();
        statusBarKeyguardViewManager.updateAlternateBouncerShowing(alternateBouncerInteractor.isVisibleState());
    }

    public final void onLaunchTransitionFadingEnded() {
        this.mShadeSurface.resetAlpha();
        ((CameraLauncher) this.mCameraLauncherLazy.get()).setLaunchingAffordance(false);
        releaseGestureWakeLock();
        this.mLaunchTransitionCancelRunnable = null;
        StatusBarKeyguardViewManager.AnonymousClass7 anonymousClass7 = this.mLaunchTransitionEndRunnable;
        if (anonymousClass7 != null) {
            this.mLaunchTransitionEndRunnable = null;
            anonymousClass7.run();
        }
        this.mKeyguardStateController.setLaunchTransitionFadingAway(false);
    }

    public final void refreshByAssist() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "CentralSurfaces", "Refresh by Assist,exe launch Timeout");
        }
        ((MessageRouterImpl) this.mMessageRouter).cancelMessages(1003);
        CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda5 = new CentralSurfacesImpl$$ExternalSyntheticLambda5(9);
        centralSurfacesImpl$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(centralSurfacesImpl$$ExternalSyntheticLambda5);
    }

    @VisibleForTesting
    public void registerBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        IntentFilter intentFilter2 = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter2.setPriority(1000);
        UserHandle userHandle = UserHandle.ALL;
        BroadcastDispatcher broadcastDispatcher = this.mBroadcastDispatcher;
        AnonymousClass9 anonymousClass9 = this.mBroadcastReceiver;
        broadcastDispatcher.registerReceiver(anonymousClass9, intentFilter2, null, userHandle);
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.app.action.SHOW_DEVICE_MONITORING_DIALOG");
        intentFilter.addAction("android.intent.action.ACTION_TOGGLE_CONTROL_CENTER");
        broadcastDispatcher.registerReceiver(anonymousClass9, intentFilter, null, userHandle);
    }

    @VisibleForTesting
    public void registerCallbacks() {
        DeviceStateManager deviceStateManager = this.mDeviceStateManager;
        Context context = this.mContext;
        CentralSurfacesImpl$$ExternalSyntheticLambda0 centralSurfacesImpl$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$$ExternalSyntheticLambda0();
        centralSurfacesImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        deviceStateManager.registerCallback(this.mMainExecutor, new FoldStateListener(context, centralSurfacesImpl$$ExternalSyntheticLambda0));
        StateFlow stateFlowIsIdleOnCommunal = this.mCommunalInteractor.isIdleOnCommunal();
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda1 = this.mIdleOnCommunalConsumer;
        JavaAdapter javaAdapter = this.mJavaAdapter;
        javaAdapter.alwaysCollectFlow(stateFlowIsIdleOnCommunal, centralSurfacesImpl$$ExternalSyntheticLambda1);
        StateFlow stateFlowIsShowing = this.mBrightnessMirrorShowingRepository.isShowing();
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda12 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(0);
        centralSurfacesImpl$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(stateFlowIsShowing, centralSurfacesImpl$$ExternalSyntheticLambda12);
        AppSwitchManager.INSTANCE.registerLauncherSwitchObserver(this.mContext);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().initOplusAffordanceStatusSync();
    }

    public final void releaseGestureWakeLock() {
        if (this.mGestureWakeLock.isHeld()) {
            this.mGestureWakeLock.release();
        }
    }

    public final void reloadQSFragment(boolean z) {
        NotificationChildrenContainer childrenContainer;
        NotificationChildrenContainerExt ext;
        ArrayList arrayList;
        boolean zEnableSeparateNotificationAndQS = ((OplusSeparateNotificationAndQSEx) this.mSeparateNotificationAndQS.get()).enableSeparateNotificationAndQS();
        LogUtil.d(LogUtil.TAG_NOTIFICATION, "CentralSurfaces", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("reloadQSFragment, forceReload:", ", isSeparateMode:", z, zEnableSeparateNotificationAndQS));
        if (zEnableSeparateNotificationAndQS != this.mLastSeparateMode || z) {
            this.mLastSeparateMode = zEnableSeparateNotificationAndQS;
            View viewFindViewById = getNotificationShadeWindowView().findViewById(R.id.qs_frame);
            if (viewFindViewById != null) {
                if (!zEnableSeparateNotificationAndQS) {
                    initBrightnessMirrorController();
                }
                FragmentService fragmentService = this.mFragmentService;
                FragmentHostManager fragmentHostManager = fragmentService.getFragmentHostManager(viewFindViewById);
                ExtensionControllerImpl.ExtensionImpl extensionImpl = this.mQSExtension;
                if (extensionImpl != null) {
                    int i = 0;
                    while (true) {
                        int size = extensionImpl.mProducers.size();
                        arrayList = extensionImpl.mProducers;
                        if (i >= size) {
                            break;
                        }
                        ((ExtensionControllerImpl.Item) arrayList.get(i)).destroy();
                        i++;
                    }
                    arrayList.clear();
                    extensionImpl.mCallbacks.clear();
                    extensionImpl.mItem = null;
                }
                ExtensionControllerImpl.ExtensionBuilder extensionBuilderNewExtension = ((ExtensionControllerImpl) this.mExtensionController).newExtension();
                extensionBuilderNewExtension.withPlugin(QS.class);
                CentralSurfacesImpl$$ExternalSyntheticLambda18 centralSurfacesImpl$$ExternalSyntheticLambda18 = new CentralSurfacesImpl$$ExternalSyntheticLambda18();
                centralSurfacesImpl$$ExternalSyntheticLambda18.f$0 = this;
                VarHandle.storeStoreFence();
                extensionBuilderNewExtension.withDefault(centralSurfacesImpl$$ExternalSyntheticLambda18);
                ExtensionControllerImpl.ExtensionImpl extensionImplBuild = extensionBuilderNewExtension.build();
                this.mQSExtension = extensionImplBuild;
                ExtensionFragmentListener extensionFragmentListener = new ExtensionFragmentListener();
                FragmentHostManager fragmentHostManager2 = fragmentService.getFragmentHostManager(viewFindViewById);
                extensionFragmentListener.mFragmentHostManager = fragmentHostManager2;
                extensionFragmentListener.mExtension = extensionImplBuild;
                fragmentHostManager2.getFragmentManager().beginTransaction().replace(R.id.qs_frame, (Fragment) extensionImplBuild.get(), "QS").commit();
                extensionImplBuild.mItem = null;
                VarHandle.storeStoreFence();
                extensionImplBuild.mCallbacks.add(extensionFragmentListener);
                AnonymousClass2 anonymousClass2 = this.mFragmentListener;
                fragmentHostManager.removeTagListener(anonymousClass2);
                fragmentHostManager.addTagListener(anonymousClass2);
            }
            ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).updateConfigs();
            NotificationStackScrollLayout notificationStackScrollLayout = this.mStackScroller;
            notificationStackScrollLayout.resetEmptyShadeViewTextColor();
            NotificationStackScrollLayout view = ((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayout.mExt).getView();
            if (view != null) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "NotificationStackScrollLayoutExtImpl-->resetNotificationHeaderTextColors");
                }
                int childCount = view.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = view.getChildAt(i2);
                    if (childAt instanceof SectionHeaderView) {
                        SectionHeaderViewEx sectionHeaderViewEx = ((SectionHeaderView) childAt).mExt;
                        if (sectionHeaderViewEx != null) {
                            sectionHeaderViewEx.updateSectionHeaderColor();
                        }
                    } else if ((childAt instanceof ExpandableNotificationRow) && (childrenContainer = ((ExpandableNotificationRow) childAt).getChildrenContainer()) != null && (ext = childrenContainer.getExt()) != null) {
                        ext.updateGroupHeaderColor();
                    }
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    @VisibleForTesting
    public void setBarStateForTest(int i) {
        this.mState = i;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setBouncerShowing(boolean z) {
        this.mBouncerShowing = z;
        this.mKeyguardBypassController.setBouncerShowing(z);
        this.mPulseExpansionHandler.setBouncerShowing(z);
        setBouncerShowingForStatusBarComponents(z);
        this.mStatusBarHideIconsForBouncerManager.setBouncerShowingAndTriggerUpdate(z);
        boolean z2 = false;
        if (!ScrimUtil.isMiddleOrHighAnimLevel(this.mContext, false)) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLightOs()) {
                z2 = true;
            }
        }
        if (!z2) {
            updateScrimController();
        }
        this.mCommandQueue.recomputeDisableFlags(this.mDisplayId, true);
        if (z2) {
            updateScrimController();
        }
        if (this.mBouncerShowing) {
            return;
        }
        updatePanelExpansionForKeyguard();
    }

    public final void setInteracting(int i, boolean z) {
        int i2 = this.mInteractingWindows;
        int i3 = z ? i | i2 : (~i) & i2;
        this.mInteractingWindows = i3;
        AutoHideController autoHideController = this.mAutoHideController;
        if (i3 != 0) {
            ((AutoHideControllerImpl) autoHideController).suspendAutoHide();
        } else {
            ((AutoHideControllerImpl) autoHideController).resumeSuspendedAutoHide();
        }
        checkBarModes$1();
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setLastCameraLaunchSource(int i) {
        this.mLastCameraLaunchSource = i;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setLaunchCameraOnFinishedGoingToSleep(boolean z) {
        this.mLaunchCameraOnFinishedGoingToSleep = z;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setLaunchCameraOnFinishedWaking(boolean z) {
        this.mLaunchCameraWhenFinishedWaking = z;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setLaunchEmergencyActionOnFinishedGoingToSleep(boolean z) {
        this.mLaunchEmergencyActionOnFinishedGoingToSleep = z;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setLaunchEmergencyActionOnFinishedWaking(boolean z) {
        this.mLaunchEmergencyActionWhenFinishedWaking = z;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setLaunchWalletOnFinishedGoingToSleep(boolean z) {
        this.mLaunchWalletOnFinishedGoingToSleep = z;
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setLaunchWalletOnFinishedWaking(boolean z) {
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setPrimaryBouncerHiddenFraction(float f) {
        this.mScrimController.setBouncerHiddenFraction(f);
        if (this.mStatusBarKeyguardViewManager.mPrimaryBouncerInteractor.isScrimmed()) {
            return;
        }
        getNotificationShadeWindowViewController().getOplusLockIconViewController().setBouncerHideAmount(f);
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setTransitionToFullShadeProgress(float f) {
        this.mTransitionToFullShadeProgress = f;
    }

    public final boolean shouldIgnoreTouch() {
        return (this.mStatusBarStateController.isDozing() && this.mDozeServiceHost.getIgnoreTouchWhilePulsing()) || this.mScreenOffAnimationController.shouldIgnoreKeyguardTouches();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() throws Resources.NotFoundException {
        ((OplusSystemUiManagerEx) DependencyEx.sDependency.getDependency(OplusSystemUiManagerEx.class)).initComponentBeforeStartingServices();
        OpUtils.sContext = this.mContext;
        OpUtils.sOpm = new OplusPackageManager(OpUtils.sContext);
        OpUtils.updateResolution();
        if (OpUtils.sPkgReceiver == null) {
            OpUtils.sPkgReceiver = new OpUtils.AnonymousClass1();
        }
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        if (!OpUtils.sPkgReceiverRegistered) {
            OpUtils$$ExternalSyntheticLambda0 opUtils$$ExternalSyntheticLambda0 = new OpUtils$$ExternalSyntheticLambda0();
            opUtils$$ExternalSyntheticLambda0.f$0 = intentFilter;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnWorkThread(opUtils$$ExternalSyntheticLambda0);
        }
        OpUtils.updateCfwDirect();
        OpUtils.initOpFaceUnlock(OpUtils.sContext);
        ObserverDispatcher.getInstance().init(this.mContext);
        ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNavBarController();
        ((NotificationCenterManagerEx) DependencyEx.sDependency.getDependency(NotificationCenterManagerEx.class)).init(this.mContext);
        this.mNotificationMenuRowExt = (NotificationMenuRowExt) DependencyEx.sDependency.getDependency(NotificationMenuRowExt.class);
        this.mScreenLifecycle.addObserver(this.mScreenObserver);
        this.mWakefulnessLifecycle.addObserver(this.mWakefulnessObserver);
        this.mUiModeManager = (UiModeManager) this.mContext.getSystemService(UiModeManager.class);
        Optional optional = this.mBubblesOptional;
        int i = 1;
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda1 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(i);
        centralSurfacesImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(centralSurfacesImpl$$ExternalSyntheticLambda1);
        this.mKeyguardBypassController.listenForQsExpandedChange();
        this.mKeyguardIndicationController.init();
        this.mColorExtractor.addOnColorsChangedListener(this.mOnColorsChangedListener);
        Display display = this.mContext.getDisplay();
        this.mDisplay = display;
        this.mDisplayId = display.getDisplayId();
        this.mDisplay.getMetrics(this.mDisplayMetrics);
        this.mDisplay.getSize(this.mCurrentDisplaySize);
        this.mStatusBarHideIconsForBouncerManager.setDisplayId(this.mDisplayId);
        initShadeVisibilityListener();
        WindowManagerGlobal.getWindowManagerService();
        this.mKeyguardUpdateMonitor.setKeyguardBypassController(this.mKeyguardBypassController);
        this.mBarService = IStatusBarService.Stub.asInterface(ServiceManager.getService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR));
        this.mWallpaperSupported = this.mWallpaperManager.isWallpaperSupported();
        AnonymousClass16 anonymousClass16 = this.mUserSetupObserver;
        LightRevealScrim lightRevealScrim = this.mLightRevealScrim;
        ScrimController scrimController = this.mScrimController;
        NotificationWakeUpCoordinator notificationWakeUpCoordinator = this.mWakeUpCoordinator;
        ShadeSurface shadeSurface = this.mShadeSurface;
        this.mDisplay.getMetrics(this.mDisplayMetrics);
        this.mDisplay.getSize(this.mCurrentDisplaySize);
        updateResources();
        updateTheme();
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController;
        WindowRootView windowRootView = notificationShadeWindowControllerImpl.mWindowRootViewComponentFactory.create().getWindowRootView();
        notificationShadeWindowControllerImpl.mWindowRootView = windowRootView;
        Lazy lazy = notificationShadeWindowControllerImpl.mShadeInteractorLazy;
        StateFlow stateFlowIsAnyExpanded = ((ShadeInteractor) lazy.get()).isAnyExpanded();
        NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(0);
        notificationShadeWindowControllerImpl$$ExternalSyntheticLambda3.f$0 = notificationShadeWindowControllerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(windowRootView, stateFlowIsAnyExpanded, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda3, Dispatchers.getMain().getImmediate());
        WindowRootView windowRootView2 = notificationShadeWindowControllerImpl.mWindowRootView;
        StateFlow stateFlowIsQsExpanded = ((ShadeInteractor) lazy.get()).isQsExpanded();
        NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda32 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(i);
        notificationShadeWindowControllerImpl$$ExternalSyntheticLambda32.f$0 = notificationShadeWindowControllerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(windowRootView2, stateFlowIsQsExpanded, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda32, Dispatchers.getMain().getImmediate());
        WindowRootView windowRootView3 = notificationShadeWindowControllerImpl.mWindowRootView;
        Lazy lazy2 = notificationShadeWindowControllerImpl.mCommunalSceneInteractor;
        StateFlow stateFlowIsCommunalVisible = ((CommunalSceneInteractor) lazy2.get()).isCommunalVisible();
        NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda33 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(2);
        notificationShadeWindowControllerImpl$$ExternalSyntheticLambda33.f$0 = notificationShadeWindowControllerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(windowRootView3, stateFlowIsCommunalVisible, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda33);
        WindowRootView windowRootView4 = notificationShadeWindowControllerImpl.mWindowRootView;
        StateFlow stateFlowIsLaunchingWidget = ((CommunalSceneInteractor) lazy2.get()).isLaunchingWidget();
        NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda34 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(3);
        notificationShadeWindowControllerImpl$$ExternalSyntheticLambda34.f$0 = notificationShadeWindowControllerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(windowRootView4, stateFlowIsLaunchingWidget, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda34);
        WindowRootView windowRootView5 = notificationShadeWindowControllerImpl.mWindowRootView;
        NotificationShadeWindowModel notificationShadeWindowModel = notificationShadeWindowControllerImpl.mNotificationShadeWindowModel;
        Flow flowIsAnimatingGoneToAod = notificationShadeWindowModel.isAnimatingGoneToAod();
        NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda35 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(4);
        notificationShadeWindowControllerImpl$$ExternalSyntheticLambda35.f$0 = notificationShadeWindowControllerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(windowRootView5, flowIsAnimatingGoneToAod, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda35);
        int i2 = 5;
        if (notificationShadeWindowControllerImpl.mContext.getResources().getBoolean(android.R.bool.config_alwaysScaleWallpaper)) {
            WindowRootView windowRootView6 = notificationShadeWindowControllerImpl.mWindowRootView;
            Flow flowIsOnOrGoingToDream = notificationShadeWindowModel.isOnOrGoingToDream();
            NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda36 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(i2);
            notificationShadeWindowControllerImpl$$ExternalSyntheticLambda36.f$0 = notificationShadeWindowControllerImpl;
            VarHandle.storeStoreFence();
            JavaAdapterKt.collectFlow(windowRootView6, flowIsOnOrGoingToDream, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda36);
        }
        WindowRootView windowRootView7 = notificationShadeWindowControllerImpl.mWindowRootView;
        Flow flowIsKeyguardOccluded = notificationShadeWindowModel.isKeyguardOccluded();
        NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda37 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(6);
        notificationShadeWindowControllerImpl$$ExternalSyntheticLambda37.f$0 = notificationShadeWindowControllerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(windowRootView7, flowIsKeyguardOccluded, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda37);
        NotificationShadeWindowViewController notificationShadeWindowViewController = getNotificationShadeWindowViewController();
        NotificationShadeWindowView notificationShadeWindowView = notificationShadeWindowViewController.mView;
        notificationShadeWindowViewController.mStackScrollLayout = (NotificationStackScrollLayout) notificationShadeWindowView.findViewById(R.id.notification_stack_scroller);
        notificationShadeWindowViewController.mPulsingWakeupGestureHandler = new GestureDetector(notificationShadeWindowView.getContext(), notificationShadeWindowViewController.mPulsingGestureListener);
        notificationShadeWindowView.setLayoutInsetsController(notificationShadeWindowViewController.mNotificationInsetsController);
        notificationShadeWindowView.setWindowRootViewKeyEventHandler(notificationShadeWindowViewController.mWindowRootViewKeyEventHandler);
        NotificationShadeWindowViewController.AnonymousClass1 anonymousClass1 = new NotificationShadeWindowViewController.AnonymousClass1();
        anonymousClass1.this$0 = notificationShadeWindowViewController;
        anonymousClass1.mLastInterceptWasDragDownHelper = false;
        VarHandle.storeStoreFence();
        notificationShadeWindowView.setInteractionEventHandler(anonymousClass1);
        NotificationShadeWindowViewController.AnonymousClass2 anonymousClass2 = new NotificationShadeWindowViewController.AnonymousClass2();
        anonymousClass2.this$0 = notificationShadeWindowViewController;
        VarHandle.storeStoreFence();
        notificationShadeWindowView.setOnHierarchyChangeListener(anonymousClass2);
        notificationShadeWindowViewController.setDragDownHelper(notificationShadeWindowViewController.mLockscreenShadeTransitionController.getTouchHelper());
        NotificationShadeDepthController notificationShadeDepthController = notificationShadeWindowViewController.mDepthController;
        notificationShadeDepthController.setRoot(notificationShadeWindowView);
        notificationShadeDepthController.onPanelExpansionChanged(notificationShadeWindowViewController.mShadeExpansionStateManager.addExpansionListener(notificationShadeDepthController));
        NotificationShadeWindowViewController notificationShadeWindowViewController2 = getNotificationShadeWindowViewController();
        NotificationShadeWindowView notificationShadeWindowView2 = notificationShadeWindowViewController2.mView;
        Flow flowCommunalAvailable = notificationShadeWindowViewController2.mGlanceableHubContainerController.communalAvailable();
        NotificationShadeWindowViewController$$ExternalSyntheticLambda0 notificationShadeWindowViewController$$ExternalSyntheticLambda0 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda0(i2);
        notificationShadeWindowViewController$$ExternalSyntheticLambda0.f$0 = notificationShadeWindowViewController2;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationShadeWindowView2, flowCommunalAvailable, notificationShadeWindowViewController$$ExternalSyntheticLambda0);
        getNotificationShadeWindowView().setOnTouchListener(getStatusBarWindowTouchListener());
        this.mWallpaperController.setRootView(getNotificationShadeWindowView());
        this.mDemoModeController.addCallback((DemoMode) this.mDemoModeCallback);
        CentralSurfacesCommandQueueCallbacks centralSurfacesCommandQueueCallbacks = (CentralSurfacesCommandQueueCallbacks) this.mCommandQueueCallbacksLazy.get();
        this.mCommandQueueCallbacks = centralSurfacesCommandQueueCallbacks;
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) centralSurfacesCommandQueueCallbacks);
        notificationWakeUpCoordinator.onPanelExpansionChanged(this.mShadeExpansionStateManager.addExpansionListener(notificationWakeUpCoordinator));
        this.mShadeTouchableRegionManager.setup(getNotificationShadeWindowView());
        this.mAmbientIndicationContainer = getNotificationShadeWindowView().findViewById(R.id.ambient_indication_container);
        ScrimView scrimView = (ScrimView) getNotificationShadeWindowView().findViewById(R.id.scrim_behind);
        ScrimView scrimView2 = (ScrimView) getNotificationShadeWindowView().findViewById(R.id.scrim_notifications);
        ScrimView scrimView3 = (ScrimView) getNotificationShadeWindowView().findViewById(R.id.scrim_in_front);
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda12 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(i2);
        centralSurfacesImpl$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        scrimController.setScrimVisibleListener(centralSurfacesImpl$$ExternalSyntheticLambda12);
        scrimController.mNotificationsScrim = scrimView2;
        scrimController.mScrimBehind = scrimView;
        scrimController.mScrimInFront = scrimView3;
        scrimController.updateThemeColors();
        ScrimView scrimView4 = scrimController.mNotificationsScrim;
        scrimView4.setScrimName(scrimController.getScrimName(scrimView4));
        ScrimView scrimView5 = scrimController.mScrimBehind;
        scrimView5.setScrimName(scrimController.getScrimName(scrimView5));
        ScrimView scrimView6 = scrimController.mScrimInFront;
        scrimView6.setScrimName(scrimController.getScrimName(scrimView6));
        Drawable drawable = scrimView.mDrawable;
        if (drawable instanceof ScrimDrawable) {
            ((ScrimDrawable) drawable).setBottomEdgeConcave(false);
        }
        scrimController.mExt.scrimViewsInitted();
        ScrimState[] scrimStateArrValues = ScrimState.values();
        int length = scrimStateArrValues.length;
        int i3 = 0;
        while (i3 < length) {
            ScrimState scrimState = scrimStateArrValues[i3];
            ScrimView scrimView7 = scrimController.mScrimInFront;
            ScrimView scrimView8 = scrimController.mScrimBehind;
            DozeParameters dozeParameters = scrimController.mDozeParameters;
            DockManager dockManager = scrimController.mDockManager;
            scrimState.getClass();
            scrimState.mBackgroundColor = scrimView8.getContext().getColor(R.color.shade_scrim_background_dark);
            scrimState.mScrimInFront = scrimView7;
            scrimState.mScrimBehind = scrimView8;
            scrimState.mDozeParameters = dozeParameters;
            scrimState.mDockManager = dockManager;
            scrimState.mDisplayRequiresBlanking = dozeParameters.getDisplayNeedsBlanking();
            scrimState.mExt = (ScrimStateEx) DependencyEx.sDependency.createNewInstance(ScrimStateEx.class);
            scrimState.mControllerEx = (ScrimControllerEx) DependencyEx.sDependency.getDependency(ScrimControllerEx.class);
            scrimState.setScrimBehindAlphaKeyguard(scrimController.mScrimBehindAlphaKeyguard);
            scrimState.setDefaultScrimAlpha(scrimController.getDefaultScrimAlpha());
            i3++;
            scrimView2 = scrimView2;
            scrimStateArrValues = scrimStateArrValues;
        }
        scrimController.mTransparentScrimBackground = scrimView2.getResources().getBoolean(R.bool.notification_scrim_transparent);
        scrimController.updateScrims();
        scrimController.mKeyguardUpdateMonitor.registerCallback(scrimController.mKeyguardVisibilityCallback);
        for (ScrimState scrimState2 : ScrimState.values()) {
            scrimState2.prepare(scrimState2);
        }
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda3 = new ScrimController$$ExternalSyntheticLambda3(5);
        scrimController$$ExternalSyntheticLambda3.f$0 = scrimController;
        VarHandle.storeStoreFence();
        scrimController.mBouncerToGoneTransition = scrimController$$ExternalSyntheticLambda3;
        KeyguardTransitionInteractor keyguardTransitionInteractor = scrimController.mKeyguardTransitionInteractor;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.PRIMARY_BOUNCER;
        JavaAdapterKt.collectFlow(scrimView, keyguardTransitionInteractor.transition(companion.create(keyguardState, Scenes.Dream), companion.create(keyguardState, KeyguardState.DREAMING)), scrimController.mBouncerToDreamTransition, scrimController.mMainDispatcher);
        JavaAdapterKt.collectFlow(scrimView, scrimController.mPrimaryBouncerToDreamingTransitionViewModel.getScrimAlpha(), scrimController.mDreamBehindScrimAlphaConsumer, scrimController.mMainDispatcher);
        KeyguardTransitionInteractor keyguardTransitionInteractor2 = scrimController.mKeyguardTransitionInteractor;
        KeyguardState keyguardState2 = KeyguardState.ALTERNATE_BOUNCER;
        JavaAdapterKt.collectFlow(scrimView, keyguardTransitionInteractor2.transition(companion.create(keyguardState2, Scenes.Gone), companion.create(keyguardState2, KeyguardState.GONE)), scrimController.mBouncerToGoneTransition, scrimController.mMainDispatcher);
        JavaAdapterKt.collectFlow(scrimView, scrimController.mAlternateBouncerToGoneTransitionViewModel.getScrimAlpha(), scrimController.mBouncerToGoneScrimAlphaConsumer, scrimController.mMainDispatcher);
        JavaAdapterKt.collectFlow(scrimView, scrimController.mLockscreenToDreamingTransitionViewModel.getScrimAlpha(), scrimController.mDreamBehindScrimAlphaConsumer, scrimController.mMainDispatcher);
        KeyguardTransitionInteractor keyguardTransitionInteractor3 = scrimController.mKeyguardTransitionInteractor;
        KeyguardState keyguardState3 = KeyguardState.LOCKSCREEN;
        SceneKey sceneKey = Scenes.Communal;
        Edge.StateToContent stateToContentCreate = companion.create(keyguardState3, sceneKey);
        KeyguardState keyguardState4 = KeyguardState.GLANCEABLE_HUB;
        JavaAdapterKt.collectFlow(scrimView, keyguardTransitionInteractor3.transition(stateToContentCreate, companion.create(keyguardState3, keyguardState4)), scrimController.mGlanceableHubConsumer, scrimController.mMainDispatcher);
        JavaAdapterKt.collectFlow(scrimView, scrimController.mKeyguardTransitionInteractor.transition(companion.create(sceneKey, keyguardState3), companion.create(keyguardState4, keyguardState3)), scrimController.mGlanceableHubConsumer, scrimController.mMainDispatcher);
        StateFlow stateFlowIsBlurCurrentlySupported = ((WindowRootViewBlurInteractor) scrimController.mWindowRootViewBlurInteractor.get()).isBlurCurrentlySupported();
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda32 = new ScrimController$$ExternalSyntheticLambda3(1);
        scrimController$$ExternalSyntheticLambda32.f$0 = scrimController;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(scrimView, stateFlowIsBlurCurrentlySupported, scrimController$$ExternalSyntheticLambda32);
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda13 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(6);
        centralSurfacesImpl$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        lightRevealScrim.setScrimOpaqueChangedListener(centralSurfacesImpl$$ExternalSyntheticLambda13);
        this.mScreenOffAnimationController.initialize(this, shadeSurface, lightRevealScrim);
        ShadeController shadeController = this.mShadeController;
        Objects.requireNonNull(shadeController);
        CentralSurfacesImpl$$ExternalSyntheticLambda25 centralSurfacesImpl$$ExternalSyntheticLambda25 = new CentralSurfacesImpl$$ExternalSyntheticLambda25(0);
        centralSurfacesImpl$$ExternalSyntheticLambda25.f$0 = shadeController;
        VarHandle.storeStoreFence();
        shadeSurface.initDependencies(this, null, centralSurfacesImpl$$ExternalSyntheticLambda25, this.mHeadsUpManager);
        try {
            NotificationPanelViewController notificationPanelViewController = (NotificationPanelViewController) shadeSurface;
            if (notificationPanelViewController.getExt() != null) {
                NotificationPanelViewControllerEx ext = notificationPanelViewController.getExt();
                CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda5 = new CentralSurfacesImpl$$ExternalSyntheticLambda5(6);
                centralSurfacesImpl$$ExternalSyntheticLambda5.f$0 = this;
                VarHandle.storeStoreFence();
                ext.setTryToFastUnlockForSlideUpRunnable(centralSurfacesImpl$$ExternalSyntheticLambda5);
            }
        } catch (ClassCastException e) {
            Log.e("CentralSurfaces", e.getMessage());
        }
        reloadQSFragment(true);
        View viewFindViewById = getNotificationShadeWindowView().findViewById(R.id.report_rejected_touch);
        this.mReportRejectedTouch = viewFindViewById;
        if (viewFindViewById != null) {
            updateReportRejectedTouchVisibility();
            View view = this.mReportRejectedTouch;
            CentralSurfacesImpl$$ExternalSyntheticLambda27 centralSurfacesImpl$$ExternalSyntheticLambda27 = new CentralSurfacesImpl$$ExternalSyntheticLambda27();
            centralSurfacesImpl$$ExternalSyntheticLambda27.f$0 = this;
            VarHandle.storeStoreFence();
            view.setOnClickListener(centralSurfacesImpl$$ExternalSyntheticLambda27);
        }
        if (!this.mPowerManager.isInteractive()) {
            this.mBroadcastReceiver.onReceive(this.mContext, new Intent("android.intent.action.SCREEN_OFF"));
        }
        this.mGestureWakeLock = this.mPowerManager.newWakeLock(10, "sysui:GestureWakeLock");
        registerBroadcastReceiver();
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) this.mDeviceProvisionedController;
        deviceProvisionedControllerImpl.getClass();
        deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) anonymousClass16);
        anonymousClass16.onUserSetupChanged();
        ThreadedRenderer.overrideProperty("disableProfileBars", "true");
        ThreadedRenderer.overrideProperty("ambientRatio", String.valueOf(1.5f));
        notificationShadeWindowControllerImpl.mLp = notificationShadeWindowControllerImpl.mShadeWindowLayoutParams;
        Lazy lazy3 = notificationShadeWindowControllerImpl.mExt;
        ((OplusNotificationShadeWindowControllerEx) lazy3.get()).setSoftInputMode(notificationShadeWindowControllerImpl.mLp);
        ((OplusNotificationShadeWindowControllerEx) lazy3.get()).updatePrivateFlags(notificationShadeWindowControllerImpl.mLp);
        OplusBaseLayoutParamsAddon.setDropSysAnimation(notificationShadeWindowControllerImpl.mLp, true);
        WindowContext context = notificationShadeWindowControllerImpl.mWindowRootView.getContext();
        WindowContext windowContext = context instanceof WindowContext ? context : null;
        if (windowContext != null) {
            windowContext.attachWindow(notificationShadeWindowControllerImpl.mWindowRootView);
        }
        notificationShadeWindowControllerImpl.mWindowManager.addView(notificationShadeWindowControllerImpl.mWindowRootView, notificationShadeWindowControllerImpl.mLp);
        if (windowContext != null) {
            windowContext.setFallbackWindowType(1003);
        }
        if (notificationShadeWindowControllerImpl.mWindowRootView.getWindowInsetsController() != null) {
            notificationShadeWindowControllerImpl.mWindowRootView.getWindowInsetsController().setSystemBarsBehavior(2);
        }
        notificationShadeWindowControllerImpl.mLpChanged.copyFrom(notificationShadeWindowControllerImpl.mLp);
        notificationShadeWindowControllerImpl.onThemeChanged();
        if (notificationShadeWindowControllerImpl.mKeyguardViewMediator.isShowingAndNotOccluded()) {
            notificationShadeWindowControllerImpl.setKeyguardShowing(true);
        }
        ((OplusNotificationShadeWindowControllerEx) lazy3.get()).attach(notificationShadeWindowControllerImpl);
        ActivityTransitionAnimator activityTransitionAnimator = this.mActivityTransitionAnimator;
        activityTransitionAnimator.setCallback(this.mActivityTransitionAnimatorCallback);
        activityTransitionAnimator.addListener(this.mActivityTransitionAnimatorListener);
        NotificationRemoteInputManager notificationRemoteInputManager = this.mRemoteInputManager;
        NotificationShadeWindowController notificationShadeWindowController = this.mNotificationShadeWindowController;
        RemoteInputController remoteInputController = notificationRemoteInputManager.mRemoteInputController;
        if (remoteInputController != null) {
            Objects.requireNonNull(notificationShadeWindowController);
            remoteInputController.mCallbacks.add(notificationShadeWindowController);
        } else {
            notificationRemoteInputManager.mControllerCallbacks.add(notificationShadeWindowController);
        }
        NotificationGutsManager notificationGutsManager = this.mGutsManager;
        Lazy lazy4 = this.mNotificationActivityStarterLazy;
        notificationGutsManager.setNotificationActivityStarter((NotificationActivityStarter) lazy4.get());
        ShadeController shadeController2 = this.mShadeController;
        Lazy lazy5 = this.mPresenterLazy;
        shadeController2.setNotificationPresenter((NotificationPresenter) lazy5.get());
        NotificationsController notificationsController = this.mNotificationsController;
        notificationsController.initialize((NotificationPresenter) lazy5.get(), this.mNotifListContainer, (NotificationActivityStarter) lazy4.get());
        this.mWindowRootViewVisibilityInteractor.setUp((NotificationPresenter) lazy5.get(), notificationsController);
        if (this.mWallpaperSupported) {
            try {
                IWallpaperManager.Stub.asInterface(ServiceManager.getService(LauncherMessenger.KEY_WALLPAPER)).setInAmbientMode(false, 0L);
            } catch (RemoteException unused) {
            }
        }
        PhoneStatusBarPolicy phoneStatusBarPolicy = this.mIconPolicy;
        JavaAdapter javaAdapter = phoneStatusBarPolicy.mJavaAdapter;
        DeviceProvisionedController deviceProvisionedController = phoneStatusBarPolicy.mProvisionedController;
        String str = phoneStatusBarPolicy.mSlotDataSaver;
        String str2 = phoneStatusBarPolicy.mSlotConnectedDisplay;
        String str3 = phoneStatusBarPolicy.mSlotMute;
        String str4 = phoneStatusBarPolicy.mSlotVibrate;
        String str5 = phoneStatusBarPolicy.mSlotZen;
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.SIM_STATE_CHANGED");
        intentFilter2.addAction("android.telecom.action.CURRENT_TTY_MODE_CHANGED");
        intentFilter2.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
        intentFilter2.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
        intentFilter2.addAction("android.intent.action.PROFILE_REMOVED");
        intentFilter2.addAction("android.intent.action.PROFILE_ACCESSIBLE");
        intentFilter2.addAction("android.intent.action.PROFILE_INACCESSIBLE");
        OplusStatusBarDependencyInstance oplusStatusBarDependencyInstance = OplusStatusBarDependencyInstance.INSTANCE;
        oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusPhoneStatusBarPolicyEx().addActionAndRegister(intentFilter2, phoneStatusBarPolicy.mIntentReceiver);
        phoneStatusBarPolicy.mBroadcastDispatcher.registerReceiverWithHandler(phoneStatusBarPolicy.mIntentReceiver, intentFilter2, phoneStatusBarPolicy.mHandler, UserHandle.ALL);
        PhoneStatusBarPolicy$$ExternalSyntheticLambda3 phoneStatusBarPolicy$$ExternalSyntheticLambda3 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda3();
        phoneStatusBarPolicy$$ExternalSyntheticLambda3.f$0 = phoneStatusBarPolicy;
        VarHandle.storeStoreFence();
        RingerModeTracker ringerModeTracker = phoneStatusBarPolicy.mRingerModeTracker;
        ringerModeTracker.getRingerMode().observeForever(phoneStatusBarPolicy$$ExternalSyntheticLambda3);
        ringerModeTracker.getRingerModeInternal().observeForever(phoneStatusBarPolicy$$ExternalSyntheticLambda3);
        phoneStatusBarPolicy.mUserTracker.addCallback(phoneStatusBarPolicy.mUserSwitchListener, phoneStatusBarPolicy.mMainExecutor);
        oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusPhoneStatusBarPolicyEx().updateBluetooth$1();
        StatusBarIconController statusBarIconController = phoneStatusBarPolicy.mIconController;
        String str6 = phoneStatusBarPolicy.mSlotAlarmClock;
        StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
        statusBarIconControllerImpl.setIcon(str6, R.drawable.stat_sys_alarm, phoneStatusBarPolicy.mNextAlarm == null ? phoneStatusBarPolicy.mResources.getString(R.string.status_bar_alarm) : phoneStatusBarPolicy.mResources.getString(R.string.accessibility_quick_settings_alarm, DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), phoneStatusBarPolicy.mDateFormatUtil.is24HourFormat() ? "EHm" : "Ehma"), phoneStatusBarPolicy.mNextAlarm.getTriggerTime()).toString()));
        statusBarIconControllerImpl.setIconVisibility(str6, false);
        statusBarIconControllerImpl.setIcon(str5, R.drawable.stat_sys_dnd, phoneStatusBarPolicy.mResources.getString(R.string.quick_settings_dnd_label));
        statusBarIconControllerImpl.setIconVisibility(str5, false);
        statusBarIconControllerImpl.setIcon(str4, R.drawable.stat_sys_ringer_vibrate, phoneStatusBarPolicy.mResources.getString(R.string.accessibility_ringer_vibrate));
        statusBarIconControllerImpl.setIconVisibility(str4, false);
        statusBarIconControllerImpl.setIcon(str3, R.drawable.stat_sys_ringer_silent, phoneStatusBarPolicy.mResources.getString(R.string.accessibility_ringer_silent));
        statusBarIconControllerImpl.setIconVisibility(str3, false);
        phoneStatusBarPolicy.updateVolumeZen();
        statusBarIconControllerImpl.setIcon(str2, R.drawable.stat_sys_connected_display, phoneStatusBarPolicy.mResources.getString(R.string.connected_display_icon_desc));
        statusBarIconControllerImpl.setIconVisibility(str2, false);
        phoneStatusBarPolicy.updateProfileIcon();
        statusBarIconControllerImpl.setIcon(str, R.drawable.stat_sys_data_saver, phoneStatusBarPolicy.mResources.getString(R.string.accessibility_data_saver_on));
        statusBarIconControllerImpl.setIconVisibility(str, false);
        ((BluetoothControllerImpl) phoneStatusBarPolicy.mBluetooth).addCallback(phoneStatusBarPolicy);
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl2 = (DeviceProvisionedControllerImpl) deviceProvisionedController;
        deviceProvisionedControllerImpl2.getClass();
        deviceProvisionedControllerImpl2.addCallback((DeviceProvisionedController.DeviceProvisionedListener) phoneStatusBarPolicy);
        phoneStatusBarPolicy.mCurrentUserSetup = deviceProvisionedControllerImpl2.isCurrentUserSetup();
        Flow mainActiveMode = phoneStatusBarPolicy.mZenModeInteractor.getMainActiveMode();
        PhoneStatusBarPolicy$$ExternalSyntheticLambda4 phoneStatusBarPolicy$$ExternalSyntheticLambda4 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda4(0);
        phoneStatusBarPolicy$$ExternalSyntheticLambda4.f$0 = phoneStatusBarPolicy;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(mainActiveMode, phoneStatusBarPolicy$$ExternalSyntheticLambda4);
        ((ZenModeControllerImpl) phoneStatusBarPolicy.mZenController).addCallback(phoneStatusBarPolicy.mZenControllerCallback);
        ((NextAlarmControllerImpl) phoneStatusBarPolicy.mNextAlarmController).addCallback(phoneStatusBarPolicy.mNextAlarmCallback);
        ((DataSaverControllerImpl) phoneStatusBarPolicy.mDataSaver).addCallback(phoneStatusBarPolicy);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) phoneStatusBarPolicy.mKeyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) phoneStatusBarPolicy);
        phoneStatusBarPolicy.mPrivacyItemController.addCallback(phoneStatusBarPolicy);
        ((LocationControllerImpl) phoneStatusBarPolicy.mLocationController).addCallback(phoneStatusBarPolicy);
        StateFlow connectedDisplayState = phoneStatusBarPolicy.mConnectedDisplayInteractor.getConnectedDisplayState();
        PhoneStatusBarPolicy$$ExternalSyntheticLambda4 phoneStatusBarPolicy$$ExternalSyntheticLambda42 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda4(1);
        phoneStatusBarPolicy$$ExternalSyntheticLambda42.f$0 = phoneStatusBarPolicy;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(connectedDisplayState, phoneStatusBarPolicy$$ExternalSyntheticLambda42);
        oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusPhoneStatusBarPolicyEx().init();
        oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusNetworkSpeedControllerEx().init();
        phoneStatusBarPolicy.mCommandQueue.addCallback((CommandQueue.Callbacks) phoneStatusBarPolicy);
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStateControllerImpl keyguardStateControllerImpl2 = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl2.getClass();
        keyguardStateControllerImpl2.addCallback((KeyguardStateController.Callback) anonymousClass4);
        KeyguardStateController keyguardStateController2 = this.mKeyguardStateController;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
        Trace.beginSection("CentralSurfaces#startKeyguard");
        ((StatusBarStateControllerImpl) this.mStatusBarStateController).addCallback(this.mStateListener, 0);
        BiometricUnlockController biometricUnlockController = (BiometricUnlockController) this.mBiometricUnlockControllerLazy.get();
        this.mBiometricUnlockController = biometricUnlockController;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        biometricUnlockController.mBiometricUnlockEventsListeners.add(anonymousClass7);
        KeyguardViewMediator keyguardViewMediator = this.mKeyguardViewMediator;
        ShadeSurface shadeSurface2 = this.mShadeSurface;
        ShadeExpansionStateManager shadeExpansionStateManager = this.mShadeExpansionStateManager;
        BiometricUnlockController biometricUnlockController2 = this.mBiometricUnlockController;
        NotificationStackScrollLayout notificationStackScrollLayout = this.mStackScroller;
        keyguardViewMediator.mCentralSurfaces = this;
        Lazy lazy6 = keyguardViewMediator.mKeyguardViewControllerLazy;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager2 = (StatusBarKeyguardViewManager) ((KeyguardViewController) lazy6.get());
        statusBarKeyguardViewManager2.mCentralSurfaces = this;
        statusBarKeyguardViewManager2.mBiometricUnlockController = biometricUnlockController2;
        statusBarKeyguardViewManager2.mPrimaryBouncerCallbackInteractor.addBouncerExpansionCallback(statusBarKeyguardViewManager2.mExpansionCallback);
        statusBarKeyguardViewManager2.mShadeLockscreenInteractor = shadeSurface2;
        if (shadeExpansionStateManager != null) {
            ShadeExpansionChangeEvent shadeExpansionChangeEventAddExpansionListener = shadeExpansionStateManager.addExpansionListener(statusBarKeyguardViewManager2);
            StatusBarKeyguardViewManager.AnonymousClass5 anonymousClass5 = new StatusBarKeyguardViewManager.AnonymousClass5();
            anonymousClass5.this$0 = statusBarKeyguardViewManager2;
            VarHandle.storeStoreFence();
            shadeExpansionStateManager.addStateListener(anonymousClass5);
            statusBarKeyguardViewManager2.onPanelExpansionChanged(shadeExpansionChangeEventAddExpansionListener);
        }
        statusBarKeyguardViewManager2.mNotificationContainer = notificationStackScrollLayout;
        statusBarKeyguardViewManager2.mCentralSurfacesRegistered = true;
        Lazy lazy7 = statusBarKeyguardViewManager2.mSecureLockDeviceInteractor;
        JavaAdapter javaAdapter2 = statusBarKeyguardViewManager2.mJavaAdapter;
        statusBarKeyguardViewManager2.mKeyguardUpdateManager.registerCallback(statusBarKeyguardViewManager2.mUpdateMonitorCallback);
        statusBarKeyguardViewManager2.mStatusBarStateController.addCallback(statusBarKeyguardViewManager2);
        statusBarKeyguardViewManager2.mConfigurationController.addCallback(statusBarKeyguardViewManager2);
        statusBarKeyguardViewManager2.mGesturalNav = false;
        FoldAodAnimationController foldAodAnimationController = statusBarKeyguardViewManager2.mFoldAodAnimationController;
        if (foldAodAnimationController != null) {
            foldAodAnimationController.addCallback((FoldAodAnimationController.FoldAodAnimationStatus) statusBarKeyguardViewManager2);
        }
        Job job = statusBarKeyguardViewManager2.mListenForCanShowAlternateBouncer;
        if (job != null) {
            job.cancel(null);
        }
        statusBarKeyguardViewManager2.mListenForCanShowAlternateBouncer = null;
        StateFlow canShowAlternateBouncer = statusBarKeyguardViewManager2.mAlternateBouncerInteractor.getCanShowAlternateBouncer();
        StatusBarKeyguardViewManager$$ExternalSyntheticLambda6 statusBarKeyguardViewManager$$ExternalSyntheticLambda6 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda6(0);
        statusBarKeyguardViewManager$$ExternalSyntheticLambda6.f$0 = statusBarKeyguardViewManager2;
        VarHandle.storeStoreFence();
        statusBarKeyguardViewManager2.mListenForCanShowAlternateBouncer = javaAdapter2.alwaysCollectFlow(canShowAlternateBouncer, statusBarKeyguardViewManager$$ExternalSyntheticLambda6);
        StateFlow stateFlowIsSecureLockDeviceEnabled = ((SecureLockDeviceInteractor) lazy7.get()).isSecureLockDeviceEnabled();
        StatusBarKeyguardViewManager$$ExternalSyntheticLambda6 statusBarKeyguardViewManager$$ExternalSyntheticLambda62 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda6(1);
        statusBarKeyguardViewManager$$ExternalSyntheticLambda62.f$0 = statusBarKeyguardViewManager2;
        VarHandle.storeStoreFence();
        javaAdapter2.alwaysCollectFlow(stateFlowIsSecureLockDeviceEnabled, statusBarKeyguardViewManager$$ExternalSyntheticLambda62);
        StateFlow stateFlowIsFullyUnlockedAndReadyToDismiss = ((SecureLockDeviceInteractor) lazy7.get()).isFullyUnlockedAndReadyToDismiss();
        StatusBarKeyguardViewManager$$ExternalSyntheticLambda6 statusBarKeyguardViewManager$$ExternalSyntheticLambda63 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda6(2);
        statusBarKeyguardViewManager$$ExternalSyntheticLambda63.f$0 = statusBarKeyguardViewManager2;
        VarHandle.storeStoreFence();
        javaAdapter2.alwaysCollectFlow(stateFlowIsFullyUnlockedAndReadyToDismiss, statusBarKeyguardViewManager$$ExternalSyntheticLambda63);
        StateFlow stateFlowIsBiometricAuthVisible = ((SecureLockDeviceInteractor) lazy7.get()).isBiometricAuthVisible();
        StatusBarKeyguardViewManager$$ExternalSyntheticLambda6 statusBarKeyguardViewManager$$ExternalSyntheticLambda64 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda6(3);
        statusBarKeyguardViewManager$$ExternalSyntheticLambda64.f$0 = statusBarKeyguardViewManager2;
        VarHandle.storeStoreFence();
        javaAdapter2.alwaysCollectFlow(stateFlowIsBiometricAuthVisible, statusBarKeyguardViewManager$$ExternalSyntheticLambda64);
        AnonymousClass1 anonymousClass12 = this.mKeyguardStateControllerCallback;
        KeyguardStateControllerImpl keyguardStateControllerImpl3 = (KeyguardStateControllerImpl) keyguardStateController2;
        keyguardStateControllerImpl3.getClass();
        keyguardStateControllerImpl3.addCallback((KeyguardStateController.Callback) anonymousClass12);
        this.mKeyguardIndicationController.setStatusBarKeyguardViewManager(statusBarKeyguardViewManager);
        this.mBiometricUnlockController.setKeyguardViewController(statusBarKeyguardViewManager);
        NotificationRemoteInputManager notificationRemoteInputManager2 = this.mRemoteInputManager;
        RemoteInputController remoteInputController2 = notificationRemoteInputManager2.mRemoteInputController;
        if (remoteInputController2 != null) {
            Objects.requireNonNull(statusBarKeyguardViewManager);
            remoteInputController2.mCallbacks.add(statusBarKeyguardViewManager);
        } else {
            notificationRemoteInputManager2.mControllerCallbacks.add(statusBarKeyguardViewManager);
        }
        getNavigationBarManager().setKeyguardStateController(keyguardStateController2);
        this.mCentralSurfacesEx.initKeyguard(getNotificationShadeWindowViewController(), (NotificationPanelViewController) shadeSurface2);
        Trace.endSection();
        this.mKeyguardUpdateMonitor.registerCallback(this.mUpdateCallback);
        DozeServiceHost dozeServiceHost = this.mDozeServiceHost;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager3 = this.mStatusBarKeyguardViewManager;
        NotificationShadeWindowViewController notificationShadeWindowViewController3 = getNotificationShadeWindowViewController();
        View view2 = this.mAmbientIndicationContainer;
        dozeServiceHost.mCentralSurfaces = this;
        dozeServiceHost.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager3;
        dozeServiceHost.mNotificationShadeWindowViewController = notificationShadeWindowViewController3;
        dozeServiceHost.mAmbientIndicationContainer = view2;
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        this.mBatteryController.observe(this.mLifecycle, this.mBatteryStateChangeCallback);
        this.mLifecycle.setCurrentState(Lifecycle.State.RESUMED);
        this.mAccessibilityFloatingMenuController.init();
        registerCallbacks();
        this.mFalsingManager.addFalsingBeliefListener(this.mFalsingBeliefListener);
        PluginManager pluginManager = this.mPluginManager;
        AnonymousClass5 anonymousClass52 = new AnonymousClass5();
        anonymousClass52.this$0 = this;
        anonymousClass52.mOverlays = new ArraySet();
        VarHandle.storeStoreFence();
        pluginManager.addPluginListener(anonymousClass52, OverlayPlugin.class, true);
        Optional optional2 = this.mStartingSurfaceOptional;
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda14 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(2);
        centralSurfacesImpl$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        optional2.ifPresent(centralSurfacesImpl$$ExternalSyntheticLambda14);
        this.mCentralSurfacesEx.onCentralSurfacesStartComplete(this, this.mActivityIntentHelper, (NotificationActivityStarter) this.mNotificationActivityStarterLazy.get(), this.mStackScrollerController, (NotificationPanelViewController) this.mShadeSurface);
        ((OplusStatusBarDependencyEx) DependencyEx.sDependency.getDependency(OplusStatusBarDependencyEx.class)).getOplusSeedingCardControllerEx().addSeedlingPluginListener();
    }

    public final void updateDozingState() {
        boolean z = false;
        if (Trace.isTagEnabled(4096L)) {
            Trace.asyncTraceForTrackEnd(4096L, "Dozing", 0);
            Trace.asyncTraceForTrackBegin(4096L, "Dozing", String.valueOf(this.mDozing), 0);
        }
        Trace.beginSection("CentralSurfaces#updateDozingState");
        boolean zIsVisible = this.mKeyguardStateController.isVisible();
        DozeParameters dozeParameters = this.mDozeParameters;
        boolean z2 = zIsVisible || (this.mDozing && dozeParameters.mScreenOffAnimationController.shouldDelayKeyguardShow());
        if ((!this.mDozing && this.mDozeServiceHost.mAnimateWakeup && this.mBiometricUnlockController.getMode() != 1) || (this.mDozing && dozeParameters.mControlScreenOffAnimation && z2)) {
            z = true;
        }
        this.mShadeSurface.setDozing(this.mDozing, z);
        Trace.endSection();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateIsKeyguard(boolean r22) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.CentralSurfacesImpl.updateIsKeyguard(boolean):boolean");
    }

    public final void updateNotificationPanelTouchState() {
        boolean z = !(this.mDeviceInteractive || this.mDozeServiceHost.mPulsing) || (isGoingToSleep() && !this.mDozeParameters.mControlScreenOffAnimation);
        this.mShadeLogger.logUpdateNotificationPanelTouchState(z, isGoingToSleep(), !r2.mControlScreenOffAnimation, !this.mDeviceInteractive, !this.mDozeServiceHost.mPulsing);
        this.mShadeSurface.setTouchAndAnimationDisabled(z);
        ((OplusSeparateNotificationAndQSEx) this.mSeparateNotificationAndQS.get()).setTouchAndAnimationDisabled(z);
    }

    public final void updatePanelExpansionForKeyguard() {
        if (this.mState != 1 || this.mBiometricUnlockController.getMode() == 1 || this.mBouncerShowing) {
            return;
        }
        this.mShadeController.instantExpandShade();
    }

    public final void updateReportRejectedTouchVisibility() {
        View view = this.mReportRejectedTouch;
        if (view == null) {
            return;
        }
        if (this.mState == 1 && !this.mDozing) {
            this.mFalsingCollector.getClass();
        }
        view.setVisibility(4);
    }

    public final void updateResources() throws Resources.NotFoundException {
        ShadeSurface shadeSurface = this.mShadeSurface;
        if (shadeSurface != null) {
            shadeSurface.updateResources();
        }
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
        if (statusBarKeyguardViewManager != null) {
            statusBarKeyguardViewManager.mPrimaryBouncerInteractor.updateResources();
        }
        NotificationMenuRowExt notificationMenuRowExt = this.mNotificationMenuRowExt;
        if (notificationMenuRowExt != null) {
            ((NotificationMenuRowExtImpl) notificationMenuRowExt).updateResources();
        }
        this.mContext.getResources().getDimensionPixelSize(R.dimen.physical_power_button_center_screen_location_y);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateScrimController() {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.CentralSurfacesImpl.updateScrimController():void");
    }

    public final void updateTheme() {
        Executor executor = this.mUiBgExecutor;
        CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda5 = new CentralSurfacesImpl$$ExternalSyntheticLambda5(4);
        centralSurfacesImpl$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(centralSurfacesImpl$$ExternalSyntheticLambda5);
        boolean zSupportsDarkText = this.mColorExtractor.getNeutralColors().supportsDarkText();
        int i = zSupportsDarkText ? R.style.Theme_SystemUI_LightWallpaper : R.style.Theme_SystemUI;
        if (this.mContext.getThemeResId() != i) {
            Log.d("CentralSurfaces", "updateTheme, lockDarkText: " + zSupportsDarkText + ", caller: " + (LogUtil.panicEnabled ? Debug.getCallers(20) : "***"));
            this.mContext.setTheme(i);
            this.mConfigurationController.notifyThemeChanged();
        }
    }

    public final void userActivity() {
        if (this.mState == 1) {
            ((KeyguardViewMediator.AnonymousClass5) this.mKeyguardViewMediatorCallback).this$0.userActivity();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$6, reason: invalid class name */
    public final class AnonymousClass6 implements ScrimController.Callback, ActivityTransitionAnimator.Callback, ShadeController.ShadeVisibilityListener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Callback
        public int getBackgroundColor(TaskInfo taskInfo) {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            return centralSurfacesImpl.mCentralSurfacesEx.getBackgroundColor(taskInfo, centralSurfacesImpl.mStartingSurfaceOptional);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Callback
        public void hideKeyguardWithAnimation(IRemoteTransition iRemoteTransition) {
            DelayableExecutor delayableExecutor = this.this$0.mMainExecutor;
            CentralSurfacesImpl$20$$ExternalSyntheticLambda0 centralSurfacesImpl$20$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$20$$ExternalSyntheticLambda0(1);
            centralSurfacesImpl$20$$ExternalSyntheticLambda0.f$0 = this;
            centralSurfacesImpl$20$$ExternalSyntheticLambda0.f$1 = iRemoteTransition;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$20$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Callback
        public boolean isOnKeyguard() {
            return ((KeyguardStateControllerImpl) this.this$0.mKeyguardStateController).mShowing;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Callback
        public boolean isTransitionInterrupt() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            return centralSurfacesImpl.mCentralSurfacesEx.isTransitionInterrupt(centralSurfacesImpl.mShadeSurface);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public void onCancelled() {
            onFinished();
        }

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public void onFinished() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            if (((KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController).mKeyguardFadingAway) {
                centralSurfacesImpl.mStatusBarKeyguardViewManager.onKeyguardFadedAway();
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Callback
        public void hideKeyguardWithAnimation(IRemoteAnimationRunner iRemoteAnimationRunner) {
            DelayableExecutor delayableExecutor = this.this$0.mMainExecutor;
            CentralSurfacesImpl$20$$ExternalSyntheticLambda0 centralSurfacesImpl$20$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$20$$ExternalSyntheticLambda0(0);
            centralSurfacesImpl$20$$ExternalSyntheticLambda0.f$0 = this;
            centralSurfacesImpl$20$$ExternalSyntheticLambda0.f$1 = iRemoteAnimationRunner;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$20$$ExternalSyntheticLambda0);
        }
    }
}
