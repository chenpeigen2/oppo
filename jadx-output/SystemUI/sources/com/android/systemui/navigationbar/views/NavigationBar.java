package com.android.systemui.navigationbar.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.provider.DeviceConfig;
import android.provider.Settings;
import android.telecom.TelecomManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.LetterboxDetails;
import com.android.internal.view.AppearanceRegion;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.R;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.navigationbar.NavBarHelper;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.NavigationBarEx;
import com.android.systemui.navigationbar.NavigationBarGestureEx;
import com.android.systemui.navigationbar.NavigationBarViewControlEx;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.UtilsStaticToolsEx;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.navigationbar.gestural.QuickswitchOrientedNavHandle;
import com.android.systemui.navigationbar.otherbusiness.circlesearch.OplusCircleToSearchManagerEx;
import com.android.systemui.navigationbar.views.NavigationBarTransitions;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.navigationbar.views.buttons.ButtonDispatcher;
import com.android.systemui.navigationbar.views.buttons.ButtonInterface;
import com.android.systemui.navigationbar.views.buttons.DeadZone;
import com.android.systemui.navigationbar.views.buttons.KeyButtonView;
import com.android.systemui.navigationbar.views.buttons.NavBarButtonClickLogger;
import com.android.systemui.navigationbar.views.buttons.NavbarOrientationTrackingLogger;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.recents.Recents;
import com.android.systemui.rotation.RotationPolicyWrapper;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shared.navigationbar.RegionSamplingHelper;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.shared.rotation.FloatingRotationButton;
import com.android.systemui.shared.rotation.FloatingRotationButtonPositionCalculator;
import com.android.systemui.shared.rotation.RotationButton;
import com.android.systemui.shared.rotation.RotationButtonController;
import com.android.systemui.shared.rotation.RotationButtonController$$ExternalSyntheticLambda0;
import com.android.systemui.shared.rotation.RotationPolicyUtil;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.AutoHideUiElement;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.data.repository.LightBarControllerStore;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;
import com.android.systemui.statusbar.phone.AutoHideControllerStore;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.ViewController;
import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.pip.Pip;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import com.oplusos.systemui.navigationbar.OplusNavigationBarView;
import com.oplusos.systemui.util.OpUtils;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NavigationBar extends ViewController implements CommandQueue.Callbacks, KeyguardStateController.Callback {
    public final NavigationBar$$ExternalSyntheticLambda0 canUpdateIconRunnable;
    public final AnonymousClass13 deviceProvisionedListener;
    public final AccessibilityManager mAccessibilityManager;
    public int mAppearance;
    public final Lazy mAssistManagerLazy;
    public final NavigationBar$$ExternalSyntheticLambda0 mAutoDim;
    public AutoHideController mAutoHideController;
    public final AutoHideControllerStore mAutoHideControllerStore;
    public final AnonymousClass3 mAutoHideUiElement;
    public final Optional mBackAnimation;
    public int mBehavior;
    public boolean mCanUpdateIcon;
    public final Lazy mCentralSurfacesOptionalLazy;
    public final CommandQueue mCommandQueue;
    public final ConfigurationController mConfigurationController;
    public final Context mContext;
    public int mCurrentRotation;
    public final DeadZone mDeadZone;
    public final AnonymousClass8 mDepthListener;
    public final DeviceConfigProxy mDeviceConfigProxy;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public int mDisabledFlags1;
    public int mDisabledFlags2;
    public int mDisplayId;
    public final DisplayTracker mDisplayTracker;
    public final EdgeBackGestureHandler mEdgeBackGestureHandler;
    public final NavigationBar$$ExternalSyntheticLambda0 mEnableLayoutTransitions;
    public boolean mFirstDisabled;
    public final AnonymousClass2 mForceRefreshMedianLumaRunnable;
    public NavigationBarFrame mFrame;
    public final AnonymousClass1 mGameModeListener;
    public final Handler mHandler;
    public Optional mHomeButtonLongPressDurationMs;
    public boolean mHomeButtonLongPressHapticEnabled;
    public boolean mImeVisible;
    public final InputMethodManager mInputMethodManager;
    public final Binder mInsetsSourceOwner;
    public boolean mIsNotUpdate;
    public boolean mIsOnDefaultDisplay;
    public boolean mIsRegionDarkSplitScreen;
    public boolean mIsRegionDarkWhenNotUpdate;
    public final KeyguardStateController mKeyguardStateController;
    public long mLastLockToAppLongPress;
    public final AnonymousClass5 mLauncherProxyListener;
    public final LauncherProxyService mLauncherProxyService;
    public int mLayoutDirection;
    public LightBarController mLightBarController;
    public final LightBarControllerStore mLightBarControllerStore;
    public Locale mLocale;
    public boolean mLongPressHomeEnabled;
    public final MetricsLogger mMetricsLogger;
    public final AnonymousClass15 mModeChangedListener;
    public final NavBarButtonClickLogger mNavBarButtonClickLogger;
    public final NavBarHelper mNavBarHelper;
    public int mNavBarMode;
    public NavigationBarViewControlEx mNavBarViewControlEx;
    public int mNavbarFlags;
    public final NavbarOrientationTrackingLogger mNavbarOrientationTrackingLogger;
    public final AnonymousClass4 mNavbarTaskbarStateUpdater;
    public final NavigationBarGestureEx mNavigationBarGestureEx;
    public final NavigationBarTransitions mNavigationBarTransitions;
    public int mNavigationBarWindowState;
    public final NavigationModeController mNavigationModeController;
    public final NotificationRemoteInputManager mNotificationRemoteInputManager;
    public final NotificationShadeDepthController mNotificationShadeDepthController;
    public final NavigationBar$$ExternalSyntheticLambda19 mOnComputeInternalInsetsListener;
    public final AnonymousClass7 mOnPropertiesChangedListener;
    public final NavigationBar$$ExternalSyntheticLambda0 mOnVariableDurationHomeLongClick;
    public OplusNavigationBarView mOplusNavigationBarView;
    public QuickswitchOrientedNavHandle mOrientationHandle;
    public NavigationBar$$ExternalSyntheticLambda22 mOrientationHandleGlobalLayoutListener;
    public final AnonymousClass6 mOrientationHandleIntensityListener;
    public WindowManager.LayoutParams mOrientationParams;
    public Rect mOrientedHandleSamplingRegion;
    public Optional mOverrideHomeButtonLongPressDurationMs;
    public Optional mOverrideHomeButtonLongPressSlopMultiplier;
    public final PanelExpansionInteractor mPanelExpansionInteractor;
    public final Optional mPipOptional;
    public final Handler mRSampleHandler;
    public final Optional mRecentsOptional;
    public final RegionSamplingHelper mRegionSamplingHelper;
    public final Rect mSamplingBounds;
    public final Bundle mSavedState;
    public boolean mScreenPinningActive;
    public final ShadeViewController mShadeViewController;
    public boolean mShowOrientedHandleForImmersiveMode;
    public int mStartingQuickSwitchRotation;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public final StatusBarStateController mStatusBarStateController;
    public final SysUiState mSysUiFlagsContainer;
    public final TaskStackChangeListeners mTaskStackChangeListeners;
    public final AnonymousClass10 mTaskStackListener;
    public final AnonymousClass16 mTouchHandler;
    public boolean mTransientShown;
    public boolean mTransientShownFromGestureOnSystemBar;
    public int mTransitionMode;
    public final UiEventLogger mUiEventLogger;
    public int mUiMode;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserContextProvider mUserContextProvider;
    public final UserTracker mUserTracker;
    public UtilsStaticToolsEx mUtilsStaticToolsEx;
    public final NavigationBar$$ExternalSyntheticLambda8 mVolumeStateListener;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final AnonymousClass9 mWakefulnessObserver;
    public final WindowManager mWindowManager;
    public final AnonymousClass11 onOverlayChanged;
    public final NavigationBar$$ExternalSyntheticLambda0 updateRegionDarkRunnable;
    public final NavigationBar$$ExternalSyntheticLambda0 updateSplitScreenRegionDarkRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements IObserverListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.oplusos.systemui.common.observer.IObserverListener
        public final void onChange(boolean z) {
            NavigationBar navigationBar = this.this$0;
            SysUiState sysUiState = navigationBar.mSysUiFlagsContainer;
            if (sysUiState != null) {
                boolean zOplusAllowSystemGestureIgnoringBarVisibility = navigationBar.mNavigationBarGestureEx.oplusAllowSystemGestureIgnoringBarVisibility();
                TaskbarDelegate$1$$ExternalSyntheticOutline0.m("game mode change update sysui flag oplusAllowSystemGestureIgnoringBarVisibility = ", LogUtil.TAG_NAVBAR, "NavigationBar", zOplusAllowSystemGestureIgnoringBarVisibility);
                sysUiState.setFlag(131072L, zOplusAllowSystemGestureIgnoringBarVisibility).commitUpdate();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$10, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass10 implements TaskStackChangeListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onLockTaskModeChanged(int i) {
            NavigationBar navigationBar = this.this$0;
            boolean z = i == 2;
            navigationBar.mScreenPinningActive = z;
            ((SysUiStateImpl) navigationBar.mSysUiFlagsContainer.setFlag(1L, z)).commitUpdate(navigationBar.mDisplayId);
            ((NavigationBarView) navigationBar.mView).setInScreenPinning(navigationBar.mScreenPinningActive);
            navigationBar.updateScreenPinningGestures();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$11, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass11 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onOverlayChanged() {
            NavigationModeController navigationModeController;
            NavigationBar navigationBar = this.this$0;
            EdgeBackGestureHandler edgeBackGestureHandler = navigationBar.mEdgeBackGestureHandler;
            if (edgeBackGestureHandler == null || (navigationModeController = navigationBar.mNavigationModeController) == null || !QuickStepContract.isGesturalMode(navigationModeController.getCurrentInteractionMode())) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "onOverlayChanged");
            }
            edgeBackGestureHandler.updateCurrentUserResources();
            navigationBar.repositionNavigationBar(navigationBar.mCurrentRotation);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$13, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass13 implements DeviceProvisionedController.DeviceProvisionedListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
        public final void onUserSetupChanged() {
            DeviceProvisionedController deviceProvisionedController;
            NavigationBar navigationBar = this.this$0;
            if (navigationBar.mView == null || (deviceProvisionedController = navigationBar.mDeviceProvisionedController) == null) {
                return;
            }
            boolean zIsCurrentUserSetup = ((DeviceProvisionedControllerImpl) deviceProvisionedController).isCurrentUserSetup();
            NavigationBarView navigationBarView = (NavigationBarView) navigationBar.mView;
            navigationBarView.mOpenWizard = zIsCurrentUserSetup;
            navigationBarView.updateNavButtonIcons();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$15, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass15 implements NavigationModeController.ModeChangedListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
        public final void onNavigationModeChanged(int i) {
            NavigationBar navigationBar = this.this$0;
            navigationBar.mNavBarMode = i;
            if (!QuickStepContract.isGesturalMode(i) && navigationBar.getBarTransitions() != null) {
                navigationBar.getBarTransitions().setBackgroundOverrideAlpha(1.0f);
            }
            navigationBar.setNavBarMode(i);
            navigationBar.repositionNavigationBar(navigationBar.mCurrentRotation);
            if (navigationBar.mNavBarMode != 2 || navigationBar.mOrientationHandle == null) {
                navigationBar.resetSecondaryHandle();
            }
            ((NavigationBarView) navigationBar.mView).setShouldShowSwipeUpUi(navigationBar.mLauncherProxyService.shouldShowSwipeUpUI());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$16, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass16 implements Gefingerpoken {
        public boolean mDeadZoneConsuming;
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            NavigationBar navigationBar = this.this$0;
            if (!QuickStepContract.isGesturalMode(navigationBar.mNavBarMode) || !navigationBar.mImeVisible || motionEvent.getAction() != 0) {
                return false;
            }
            SysUiStatsLog.write(304, (int) motionEvent.getX(), (int) motionEvent.getY());
            return false;
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            NavigationBar navigationBar = this.this$0;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.mDeadZoneConsuming = false;
            }
            if (navigationBar.mDeadZone.onTouchEvent(motionEvent) || this.mDeadZoneConsuming) {
                if (actionMasked == 0) {
                    ((NavigationBarView) navigationBar.mView).setSlippery(true);
                    this.mDeadZoneConsuming = true;
                    return false;
                }
                if (actionMasked == 1 || actionMasked == 3) {
                    ((NavigationBarView) navigationBar.mView).updateSlippery();
                    this.mDeadZoneConsuming = false;
                    return false;
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ NavigationBar this$0;

        @Override // java.lang.Runnable
        public final void run() {
            RegionSamplingHelper regionSamplingHelper = this.this$0.mRegionSamplingHelper;
            ((AnonymousClass3) regionSamplingHelper.mCallback).onRegionDarknessChanged(regionSamplingHelper.mCurrentMedianLuma < regionSamplingHelper.mLumaThreshold);
            regionSamplingHelper.mLastMedianLuma = regionSamplingHelper.mCurrentMedianLuma;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass3 implements RegionSamplingHelper.SamplingCallback, AutoHideUiElement {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public boolean isVisible() {
            return this.this$0.mTransientShown;
        }

        public void onRegionDarknessChanged(boolean z) {
            if (this.this$0.mRegionSamplingHelper.mNeedRestrainInvertColorWhenAnimation) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "onRegionDarknessChanged needRestrainInvertColorWhenAnimation is true");
                    return;
                }
                return;
            }
            NavigationBar navigationBar = this.this$0;
            if (!navigationBar.mCanUpdateIcon) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "onRegionDarknessChanged  mCanUpdateIcon = false");
                }
                NavigationBar navigationBar2 = this.this$0;
                navigationBar2.mIsRegionDarkWhenNotUpdate = z;
                navigationBar2.mIsNotUpdate = true;
                return;
            }
            navigationBar.mIsNotUpdate = false;
            if (navigationBar.mRSampleHandler.hasCallbacks(navigationBar.updateRegionDarkRunnable)) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "onRegionDarknessChanged  remove updateRegionDarkRunnable");
                }
                NavigationBar navigationBar3 = this.this$0;
                navigationBar3.mRSampleHandler.removeCallbacks(navigationBar3.updateRegionDarkRunnable);
            }
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("onRegionDarknessChanged, isRegionDark = ", LogUtil.TAG_NAVBAR, "NavigationBar", z);
            }
            if (OpUtils.sIsClosedSuperFirewall) {
                return;
            }
            NavigationBar navigationBar4 = this.this$0;
            navigationBar4.mIsRegionDarkSplitScreen = z;
            navigationBar4.getBarTransitions().getLightTransitionsController().setIconsDark(!z, true);
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public boolean shouldHideOnTouch() {
            return !this.this$0.mNotificationRemoteInputManager.isRemoteInputActive();
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public void synchronizeState() {
            this.this$0.checkNavBarModes();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$4, reason: invalid class name */
    public final class AnonymousClass4 implements NavBarHelper.NavbarTaskbarStateUpdater {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateAccessibilityServicesState() {
            this.this$0.updateAccessibilityStateFlags();
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateAssistantAvailable(boolean z, boolean z2) {
            NavigationBar navigationBar = this.this$0;
            if (navigationBar.mView == null) {
                return;
            }
            navigationBar.mLongPressHomeEnabled = z2;
            LauncherProxyService launcherProxyService = navigationBar.mLauncherProxyService;
            if (launcherProxyService.getProxy() != null) {
                try {
                    launcherProxyService.getProxy().onAssistantAvailable(z, z2);
                } catch (RemoteException unused) {
                    Log.w("NavigationBar", "Unable to send assistant availability data to launcher");
                }
            }
            navigationBar.reconfigureHomeLongClick();
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateRotationWatcherState(int i, Boolean bool) {
            View view;
            NavigationBar navigationBar = this.this$0;
            if (!navigationBar.mIsOnDefaultDisplay || (view = navigationBar.mView) == null) {
                return;
            }
            ((NavigationBarView) view).getRotationButtonController().onRotationWatcherChanged(i, bool);
            if (((NavigationBarView) navigationBar.mView).mCurrentRotation != i) {
                navigationBar.repositionNavigationBar(i);
            }
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateWallpaperVisibility(int i, boolean z) {
            this.this$0.mNavigationBarTransitions.setWallpaperVisibility(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$5, reason: invalid class name */
    public final class AnonymousClass5 implements LauncherProxyService.LauncherProxyListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void animateNavBarLongPress(boolean z, boolean z2, long j) {
            ButtonDispatcher homeHandle = ((NavigationBarView) this.this$0.mView).getHomeHandle();
            for (int i = 0; i < homeHandle.mViews.size(); i++) {
                if (homeHandle.mViews.get(i) instanceof ButtonInterface) {
                    ((ButtonInterface) homeHandle.mViews.get(i)).animateLongPress(z, j, z2);
                }
            }
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onConnectionChanged(boolean z) {
            NavigationBar navigationBar = this.this$0;
            NavigationBarView navigationBarView = (NavigationBarView) navigationBar.mView;
            LauncherProxyService launcherProxyService = navigationBar.mLauncherProxyService;
            navigationBarView.mLauncherProxyEnabled = launcherProxyService.mIsEnabled;
            navigationBarView.setShouldShowSwipeUpUi(launcherProxyService.shouldShowSwipeUpUI());
            navigationBar.updateScreenPinningGestures();
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onHomeRotationEnabled(boolean z) {
            ((NavigationBarView) this.this$0.mView).getRotationButtonController().setHomeRotationEnabled(z);
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onLauncherUnlockAnimationEnd() {
            NavigationBar navigationBar = this.this$0;
            Handler handler = navigationBar.mHandler;
            AnonymousClass2 anonymousClass2 = navigationBar.mForceRefreshMedianLumaRunnable;
            if (handler.hasCallbacks(anonymousClass2)) {
                handler.removeCallbacks(anonymousClass2);
            }
            handler.post(anonymousClass2);
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onOverviewShown() {
            ((NavigationBarView) this.this$0.mView).getRotationButtonController().mSkipOverrideUserLockPrefsOnce = !r1.mIsRecentsAnimationRunning;
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onPrioritizedRotation(int i) {
            NavigationBar navigationBar = this.this$0;
            navigationBar.mStartingQuickSwitchRotation = i;
            if (i == -1) {
                navigationBar.mShowOrientedHandleForImmersiveMode = false;
            }
            navigationBar.orientSecondaryHomeHandle();
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onTaskbarStatusUpdated$1(boolean z, boolean z2) {
            FloatingRotationButton floatingRotationButton = ((NavigationBarView) this.this$0.mView).getFloatingRotationButton();
            floatingRotationButton.mIsTaskbarVisible = z;
            floatingRotationButton.mIsTaskbarStashed = z2;
            if (floatingRotationButton.mIsShowing) {
                FloatingRotationButtonPositionCalculator.Position positionCalculatePosition = floatingRotationButton.mPositionCalculator.calculatePosition(floatingRotationButton.mDisplayRotation, z, z2);
                if (positionCalculatePosition.getTranslationX() == floatingRotationButton.mPosition.getTranslationX() && positionCalculatePosition.getTranslationY() == floatingRotationButton.mPosition.getTranslationY()) {
                    return;
                }
                floatingRotationButton.updateTranslation(true);
                floatingRotationButton.mPosition = positionCalculatePosition;
            }
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onToggleRecentApps() {
            ((NavigationBarView) this.this$0.mView).getRotationButtonController().mSkipOverrideUserLockPrefsOnce = !r1.mIsRecentsAnimationRunning;
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public void setAssistantOverridesRequested(int[] iArr) {
            ((AssistManager) this.this$0.mAssistManagerLazy.get()).setAssistantOverridesRequested(iArr);
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void setOverrideHomeButtonLongPress(long j, float f, boolean z) {
            Log.d("NavigationBar", "setOverrideHomeButtonLongPress receives: " + j + ";" + f + ";" + z);
            NavigationBar navigationBar = this.this$0;
            navigationBar.mOverrideHomeButtonLongPressDurationMs = Optional.of(Long.valueOf(j)).filter(new NavigationBar$$ExternalSyntheticLambda3(1));
            navigationBar.mOverrideHomeButtonLongPressSlopMultiplier = Optional.of(Float.valueOf(f)).filter(new NavigationBar$$ExternalSyntheticLambda3(2));
            navigationBar.mHomeButtonLongPressHapticEnabled = z;
            navigationBar.mOverrideHomeButtonLongPressDurationMs.ifPresent(new NavigationBar$$ExternalSyntheticLambda4(2));
            navigationBar.mOverrideHomeButtonLongPressSlopMultiplier.ifPresent(new NavigationBar$$ExternalSyntheticLambda4(3));
            if (navigationBar.mView != null) {
                navigationBar.reconfigureHomeLongClick();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass6 implements NavigationBarTransitions.DarkIntensityListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.navigationbar.views.NavigationBarTransitions.DarkIntensityListener
        public final void onDarkIntensity(float f) {
            this.this$0.mOrientationHandle.setDarkIntensity(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass7 implements DeviceConfig.OnPropertiesChangedListener {
        public /* synthetic */ NavigationBar this$0;

        public final void onPropertiesChanged(DeviceConfig.Properties properties) {
            if (properties.getKeyset().contains("home_button_long_press_duration_ms")) {
                this.this$0.mHomeButtonLongPressDurationMs = Optional.of(Long.valueOf(properties.getLong("home_button_long_press_duration_ms", 0L))).filter(new NavigationBar$$ExternalSyntheticLambda3(3));
                NavigationBar navigationBar = this.this$0;
                if (navigationBar.mView != null) {
                    navigationBar.reconfigureHomeLongClick();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$8, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass8 implements NotificationShadeDepthController.DepthListener {
        public boolean mHasBlurs;
        public /* synthetic */ NavigationBar this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$9, reason: invalid class name */
    public final class AnonymousClass9 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ NavigationBar this$0;

        public final void notifyScreenStateChanged(boolean z) {
            NavigationBar navigationBar = this.this$0;
            RegionSamplingHelper regionSamplingHelper = navigationBar.mRegionSamplingHelper;
            ((NavigationBarView) navigationBar.mView).updateNavButtonIcons();
            ((NavigationBarView) navigationBar.mView).mScreenOn = z;
            if (!z) {
                regionSamplingHelper.stop();
            } else if (navigationBar.getUtilsStaticToolsEx().canSamplingRegionMode(navigationBar.mNavigationBarTransitions.getMode())) {
                regionSamplingHelper.start(navigationBar.mSamplingBounds);
            }
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            notifyScreenStateChanged(false);
            this.this$0.mRegionSamplingHelper.stop();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            notifyScreenStateChanged(true);
            NavigationBar navigationBar = this.this$0;
            boolean zCanSamplingRegionMode = navigationBar.getUtilsStaticToolsEx().canSamplingRegionMode(navigationBar.mNavigationBarTransitions.getMode());
            RegionSamplingHelper regionSamplingHelper = navigationBar.mRegionSamplingHelper;
            if (zCanSamplingRegionMode) {
                regionSamplingHelper.start(navigationBar.mSamplingBounds);
            } else {
                regionSamplingHelper.stop();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    public final class NavBarActionEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ NavBarActionEvent[] $VALUES;
        public static final NavBarActionEvent NAVBAR_ASSIST_LONGPRESS;
        private final int mId = COUINumericKeyboard.FONT_VARIATION_DEFAULT;

        static {
            NavBarActionEvent navBarActionEvent = new NavBarActionEvent();
            NAVBAR_ASSIST_LONGPRESS = navBarActionEvent;
            $VALUES = new NavBarActionEvent[]{navBarActionEvent};
        }

        public static NavBarActionEvent valueOf(String str) {
            return (NavBarActionEvent) Enum.valueOf(NavBarActionEvent.class, str);
        }

        public static NavBarActionEvent[] values() {
            return (NavBarActionEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }
    }

    public static void $r8$lambda$VmJJ76k0zEpbKYUwD_NAtmsBhtM(NavigationBar navigationBar, Context context, OplusCircleToSearchManagerEx oplusCircleToSearchManagerEx, ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        ViewTreeObserver.InternalInsetsInfo internalInsetsInfo2;
        if (navigationBar.mEdgeBackGestureHandler.isHandlingGestures()) {
            internalInsetsInfo2 = internalInsetsInfo;
        } else {
            Region buttonLocations = navigationBar.getButtonLocations(false, false);
            navigationBar.mOplusNavigationBarView.getSwitchViewRegion(buttonLocations);
            internalInsetsInfo2 = internalInsetsInfo;
            if (navigationBar.getNavigationBarEx().updateInsetsTouchability(context, oplusCircleToSearchManagerEx, (NavigationBarView) navigationBar.mView, internalInsetsInfo2, buttonLocations)) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "insetsTouchRegion = " + internalInsetsInfo2.touchableRegion);
                    return;
                }
                return;
            }
            if (!navigationBar.mImeVisible) {
                internalInsetsInfo2.setTouchableInsets(0);
                return;
            }
            NavigationBarView navigationBarView = (NavigationBarView) navigationBar.mView;
            if (!navigationBarView.mImeDrawsImeNavBar || (navigationBarView.mNavbarFlags & 2) == 0) {
                internalInsetsInfo2.setTouchableInsets(0);
                return;
            }
        }
        internalInsetsInfo2.setTouchableInsets(3);
        internalInsetsInfo2.touchableRegion.set(navigationBar.getButtonLocations(false, false));
    }

    public NavigationBar(NavigationBarView navigationBarView, NavigationBarFrame navigationBarFrame, Bundle bundle, Context context, WindowManager windowManager, Lazy lazy, AccessibilityManager accessibilityManager, DeviceProvisionedController deviceProvisionedController, MetricsLogger metricsLogger, LauncherProxyService launcherProxyService, NavigationModeController navigationModeController, StatusBarStateController statusBarStateController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, SysUiState sysUiState, UserTracker userTracker, CommandQueue commandQueue, Optional<Pip> optional, Optional<Recents> optional2, Lazy lazy2, KeyguardStateController keyguardStateController, ShadeViewController shadeViewController, PanelExpansionInteractor panelExpansionInteractor, NotificationRemoteInputManager notificationRemoteInputManager, NotificationShadeDepthController notificationShadeDepthController, RotationPolicyWrapper rotationPolicyWrapper, Handler handler, Executor executor, Executor executor2, UiEventLogger uiEventLogger, NavBarHelper navBarHelper, LightBarControllerStore lightBarControllerStore, AutoHideControllerStore autoHideControllerStore, Optional<TelecomManager> optional3, InputMethodManager inputMethodManager, DeadZone deadZone, DeviceConfigProxy deviceConfigProxy, NavigationBarTransitions navigationBarTransitions, Optional<BackAnimation> optional4, UserContextProvider userContextProvider, ConfigurationController configurationController, WakefulnessLifecycle wakefulnessLifecycle, TaskStackChangeListeners taskStackChangeListeners, DisplayTracker displayTracker, NavBarButtonClickLogger navBarButtonClickLogger, NavbarOrientationTrackingLogger navbarOrientationTrackingLogger, NavigationBarGestureEx navigationBarGestureEx, OplusCircleToSearchManagerEx oplusCircleToSearchManagerEx) throws Resources.NotFoundException {
        super(navigationBarView);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mGameModeListener = anonymousClass1;
        this.mNavigationBarWindowState = 0;
        this.mOverrideHomeButtonLongPressDurationMs = Optional.empty();
        this.mOverrideHomeButtonLongPressSlopMultiplier = Optional.empty();
        this.mHomeButtonLongPressHapticEnabled = true;
        this.mNavBarMode = 0;
        this.mRSampleHandler = ThreadManager.getInstance().getMainHandler();
        this.mFirstDisabled = true;
        this.mStartingQuickSwitchRotation = -1;
        this.mCanUpdateIcon = true;
        this.mIsRegionDarkWhenNotUpdate = false;
        this.mIsNotUpdate = false;
        NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda0 = new NavigationBar$$ExternalSyntheticLambda0(1);
        navigationBar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.canUpdateIconRunnable = navigationBar$$ExternalSyntheticLambda0;
        NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda02 = new NavigationBar$$ExternalSyntheticLambda0(2);
        navigationBar$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.updateRegionDarkRunnable = navigationBar$$ExternalSyntheticLambda02;
        this.mSamplingBounds = new Rect();
        this.mInsetsSourceOwner = new Binder();
        this.mIsRegionDarkSplitScreen = false;
        NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda03 = new NavigationBar$$ExternalSyntheticLambda0(3);
        navigationBar$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.updateSplitScreenRegionDarkRunnable = navigationBar$$ExternalSyntheticLambda03;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mForceRefreshMedianLumaRunnable = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAutoHideUiElement = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNavbarTaskbarStateUpdater = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLauncherProxyListener = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOrientationHandleIntensityListener = anonymousClass6;
        NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda04 = new NavigationBar$$ExternalSyntheticLambda0(4);
        navigationBar$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAutoDim = navigationBar$$ExternalSyntheticLambda04;
        NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda05 = new NavigationBar$$ExternalSyntheticLambda0(5);
        navigationBar$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.mEnableLayoutTransitions = navigationBar$$ExternalSyntheticLambda05;
        NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda06 = new NavigationBar$$ExternalSyntheticLambda0(6);
        navigationBar$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnVariableDurationHomeLongClick = navigationBar$$ExternalSyntheticLambda06;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnPropertiesChangedListener = anonymousClass7;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDepthListener = anonymousClass8;
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        anonymousClass9.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass9;
        this.mScreenPinningActive = false;
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskStackListener = anonymousClass10;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        this.onOverlayChanged = anonymousClass11;
        AnonymousClass13 anonymousClass13 = new AnonymousClass13();
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        this.deviceProvisionedListener = anonymousClass13;
        AnonymousClass14 anonymousClass14 = new AnonymousClass14();
        anonymousClass14.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass14;
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        anonymousClass15.this$0 = this;
        VarHandle.storeStoreFence();
        this.mModeChangedListener = anonymousClass15;
        AnonymousClass16 anonymousClass16 = new AnonymousClass16();
        anonymousClass16.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTouchHandler = anonymousClass16;
        this.mFrame = navigationBarFrame;
        this.mContext = context;
        this.mSavedState = bundle;
        this.mWindowManager = windowManager;
        this.mAccessibilityManager = accessibilityManager;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mStatusBarStateController = statusBarStateController;
        this.mMetricsLogger = metricsLogger;
        this.mAssistManagerLazy = lazy;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.mSysUiFlagsContainer = sysUiState;
        this.mCentralSurfacesOptionalLazy = lazy2;
        this.mKeyguardStateController = keyguardStateController;
        this.mConfigurationController = configurationController;
        this.mShadeViewController = shadeViewController;
        this.mPanelExpansionInteractor = panelExpansionInteractor;
        this.mNotificationRemoteInputManager = notificationRemoteInputManager;
        this.mLauncherProxyService = launcherProxyService;
        this.mNavigationModeController = navigationModeController;
        this.mUserTracker = userTracker;
        this.mCommandQueue = commandQueue;
        this.mPipOptional = optional;
        this.mRecentsOptional = optional2;
        this.mDeadZone = deadZone;
        this.mDeviceConfigProxy = deviceConfigProxy;
        this.mNavigationBarTransitions = navigationBarTransitions;
        this.mBackAnimation = optional4;
        this.mHandler = handler;
        this.mUiEventLogger = uiEventLogger;
        this.mNavBarHelper = navBarHelper;
        this.mNotificationShadeDepthController = notificationShadeDepthController;
        this.mLightBarControllerStore = lightBarControllerStore;
        this.mAutoHideControllerStore = autoHideControllerStore;
        this.mInputMethodManager = inputMethodManager;
        this.mUserContextProvider = userContextProvider;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mTaskStackChangeListeners = taskStackChangeListeners;
        this.mDisplayTracker = displayTracker;
        this.mNavigationBarGestureEx = navigationBarGestureEx;
        Log.d("NavigationBar", "NavigationBar mEdgeBackGestureHandler  create  display id = " + context.getDisplayId());
        EdgeBackGestureHandler edgeBackGestureHandler = navBarHelper.getEdgeBackGestureHandler(context);
        this.mEdgeBackGestureHandler = edgeBackGestureHandler;
        this.mNavBarButtonClickLogger = navBarButtonClickLogger;
        this.mNavbarOrientationTrackingLogger = navbarOrientationTrackingLogger;
        getResources().getDimensionPixelSize(R.dimen.navigation_handle_sample_horizontal_margin);
        NavigationBar$$ExternalSyntheticLambda19 navigationBar$$ExternalSyntheticLambda19 = new NavigationBar$$ExternalSyntheticLambda19();
        navigationBar$$ExternalSyntheticLambda19.f$0 = this;
        navigationBar$$ExternalSyntheticLambda19.f$1 = context;
        navigationBar$$ExternalSyntheticLambda19.f$2 = oplusCircleToSearchManagerEx;
        VarHandle.storeStoreFence();
        this.mOnComputeInternalInsetsListener = navigationBar$$ExternalSyntheticLambda19;
        AnonymousClass3 anonymousClass32 = new AnonymousClass3();
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRegionSamplingHelper = new RegionSamplingHelper(navigationBarView, anonymousClass32, executor, executor2, new RegionSamplingHelper.SysuiCompositionSamplingListener());
        NavigationBar$$ExternalSyntheticLambda8 navigationBar$$ExternalSyntheticLambda8 = new NavigationBar$$ExternalSyntheticLambda8();
        navigationBar$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        this.mVolumeStateListener = navigationBar$$ExternalSyntheticLambda8;
        navigationBarView.setEdgeBackGestureHandler(edgeBackGestureHandler);
        navigationBarView.setDisplayTracker(displayTracker);
        navigationBarView.setRotationPolicyWrapper(rotationPolicyWrapper);
        navigationBarView.setBackgroundExecutor(executor2);
        this.mNavBarMode = navigationModeController.addListener(anonymousClass15);
        if (configurationController != null) {
            configurationController.addCallback(anonymousClass11);
        }
        if (keyguardStateController != null) {
            ((KeyguardStateControllerImpl) keyguardStateController).addCallback((KeyguardStateController.Callback) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NavigationBarEx getNavigationBarEx() {
        return ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNavigationbarEx(this);
    }

    private NavigationBarViewControlEx getNavigationBarViewControlEx() {
        if (this.mNavBarViewControlEx == null) {
            this.mNavBarViewControlEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNarBarViewControlEx();
        }
        return this.mNavBarViewControlEx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public UtilsStaticToolsEx getUtilsStaticToolsEx() {
        if (this.mUtilsStaticToolsEx == null) {
            this.mUtilsStaticToolsEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl();
        }
        return this.mUtilsStaticToolsEx;
    }

    private void setAutoHideController(AutoHideController autoHideController) {
        this.mAutoHideController = autoHideController;
        if (autoHideController != null) {
            autoHideController.setNavigationBar(this.mAutoHideUiElement);
        }
        ((NavigationBarView) this.mView).setAutoHideController(autoHideController);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCanUpdateIcon(boolean z) {
        this.mCanUpdateIcon = z;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("setCanUpdateIcon  mCanUpdateIcon");
            sb.append(this.mCanUpdateIcon);
            sb.append("  mIsNotUpdate = ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_NAVBAR, "NavigationBar", sb, this.mIsNotUpdate);
        }
        if (this.mCanUpdateIcon && this.mIsNotUpdate) {
            this.mIsNotUpdate = false;
            Handler handler = this.mRSampleHandler;
            NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda0 = this.updateRegionDarkRunnable;
            if (handler.hasCallbacks(navigationBar$$ExternalSyntheticLambda0)) {
                handler.removeCallbacks(navigationBar$$ExternalSyntheticLambda0);
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "setCanUpdateIcon updateRegionDarkRunnable");
            }
            handler.postDelayed(navigationBar$$ExternalSyntheticLambda0, 800L);
        }
    }

    private void setDisabled2Flags(int i) {
        View view = this.mView;
        if (view != null) {
            RotationButtonController rotationButtonController = ((NavigationBarView) view).getRotationButtonController();
            boolean z = RotationButtonController.OEM_DISALLOW_ROTATION_IN_SUW;
            if ((i & 16) == 0) {
                rotationButtonController.getClass();
            } else {
                rotationButtonController.setRotateSuggestionButtonState(false, true);
                rotationButtonController.mUiHandler.removeCallbacks(rotationButtonController.mRemoveRotationProposal);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNavBarMode(int i) {
        ((NavigationBarView) this.mView).setNavBarMode(i, this.mNavigationModeController.getImeDrawsImeNavBar());
        int i2 = QuickStepContract.$r8$clinit;
        boolean z = i == 0;
        RegionSamplingHelper regionSamplingHelper = this.mRegionSamplingHelper;
        regionSamplingHelper.setLumaThreshold(z);
        if (getUtilsStaticToolsEx().canSamplingRegionMode(this.mNavigationBarTransitions.getMode())) {
            regionSamplingHelper.start(this.mSamplingBounds);
        } else {
            regionSamplingHelper.stop();
        }
    }

    private void setNavbarFlags(int i) {
        int i2 = this.mNavbarFlags;
        if (i == i2) {
            return;
        }
        boolean z = (i & 1) != 0;
        if (z != ((i2 & 1) != 0)) {
            NavigationBarView navigationBarView = (NavigationBarView) this.mView;
            if (z) {
                navigationBarView.getClass();
            } else {
                NavigationBarView.NavTransitionListener navTransitionListener = navigationBarView.mTransitionListener;
                ButtonDispatcher backButton = navTransitionListener.this$0.getBackButton();
                if (!navTransitionListener.mBackTransitioning && backButton.getVisibility() == 0 && navTransitionListener.mHomeAppearing && navTransitionListener.this$0.getHomeButton().getAlpha() == 0.0f) {
                    navTransitionListener.this$0.getBackButton().setAlpha(0.0f);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(backButton, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setStartDelay(navTransitionListener.mStartDelay);
                    objectAnimatorOfFloat.setDuration(navTransitionListener.mDuration);
                    objectAnimatorOfFloat.setInterpolator(navTransitionListener.mInterpolator);
                    objectAnimatorOfFloat.start();
                }
            }
        }
        this.mImeVisible = (i & 2) != 0;
        ((NavigationBarView) this.mView).setNavbarFlags(i);
        this.mNavbarFlags = i;
    }

    private void setWindowVisible(boolean z) {
        this.mRegionSamplingHelper.setWindowVisible(z);
        ((NavigationBarView) this.mView).setWindowVisible(z);
    }

    public static void updateButtonLocation(Region region, View view, boolean z) {
        Rect rect = new Rect();
        if (z) {
            view.getBoundsOnScreen(rect);
        } else {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int i = iArr[0];
            rect.set(i, iArr[1], view.getWidth() + i, view.getHeight() + iArr[1]);
        }
        region.op(rect, Region.Op.UNION);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void abortTransient(int i, int i2) {
        if (i == this.mDisplayId && (WindowInsets.Type.navigationBars() & i2) != 0 && this.mTransientShown) {
            this.mTransientShown = false;
            this.mTransientShownFromGestureOnSystemBar = false;
            handleTransientChanged();
        }
    }

    public final void checkNavBarModes() {
        boolean z = ((Boolean) ((Optional) this.mCentralSurfacesOptionalLazy.get()).map(new NavigationBar$$ExternalSyntheticLambda29()).orElse(Boolean.FALSE)).booleanValue() && this.mNavigationBarWindowState != 2;
        if (getBarTransitions() != null) {
            getBarTransitions().transitionTo(this.mTransitionMode, z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0097, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        throw r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void destroyView() {
        /*
            r6 = this;
            com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler r0 = r6.mEdgeBackGestureHandler
            java.lang.String r1 = "NavigationBar"
            java.lang.String r2 = "NavigationBar destroyView removeNavTaskStateUpdater displayId = "
            java.lang.String r3 = "NavigationBar#destroyView"
            android.os.Trace.beginSection(r3)
            r3 = 0
            r6.setAutoHideController(r3)     // Catch: java.lang.Throwable -> L97
            com.android.systemui.statusbar.CommandQueue r4 = r6.mCommandQueue     // Catch: java.lang.Throwable -> L97
            r4.removeCallback(r6)     // Catch: java.lang.Throwable -> L97
            java.lang.String r4 = "NavigationBar#removeViewImmediate"
            android.os.Trace.beginSection(r4)     // Catch: java.lang.Throwable -> L97
            android.view.WindowManager r4 = r6.mWindowManager     // Catch: java.lang.IllegalArgumentException -> L2a java.lang.Throwable -> L92
            android.view.View r5 = r6.mView     // Catch: java.lang.IllegalArgumentException -> L2a java.lang.Throwable -> L92
            com.android.systemui.navigationbar.views.NavigationBarView r5 = (com.android.systemui.navigationbar.views.NavigationBarView) r5     // Catch: java.lang.IllegalArgumentException -> L2a java.lang.Throwable -> L92
            android.view.View r5 = r5.getRootView()     // Catch: java.lang.IllegalArgumentException -> L2a java.lang.Throwable -> L92
            r4.removeViewImmediate(r5)     // Catch: java.lang.IllegalArgumentException -> L2a java.lang.Throwable -> L92
        L26:
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L97
            goto L31
        L2a:
            r4 = move-exception
            java.lang.String r5 = "Failed to removed view from WindowManager. The View wasn't attached."
            android.util.Log.e(r1, r5, r4)     // Catch: java.lang.Throwable -> L92
            goto L26
        L31:
            com.android.systemui.statusbar.policy.DeviceProvisionedController r4 = r6.mDeviceProvisionedController     // Catch: java.lang.Throwable -> L97
            if (r4 == 0) goto L3c
            com.android.systemui.navigationbar.views.NavigationBar$13 r5 = r6.deviceProvisionedListener     // Catch: java.lang.Throwable -> L97
            com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl r4 = (com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl) r4     // Catch: java.lang.Throwable -> L97
            r4.removeCallback(r5)     // Catch: java.lang.Throwable -> L97
        L3c:
            com.android.systemui.navigationbar.NavigationModeController r4 = r6.mNavigationModeController     // Catch: java.lang.Throwable -> L97
            com.android.systemui.navigationbar.views.NavigationBar$15 r5 = r6.mModeChangedListener     // Catch: java.lang.Throwable -> L97
            r4.removeListener(r5)     // Catch: java.lang.Throwable -> L97
            r0.setStateChangeCallback(r3)     // Catch: java.lang.Throwable -> L97
            r0.setButtonForcedVisibleChangeCallback(r3)     // Catch: java.lang.Throwable -> L97
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L97
            if (r0 == 0) goto L66
            java.lang.String r0 = "NavBar"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L97
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L97
            android.content.Context r2 = r6.mContext     // Catch: java.lang.Throwable -> L97
            int r2 = r2.getDisplayId()     // Catch: java.lang.Throwable -> L97
            r3.append(r2)     // Catch: java.lang.Throwable -> L97
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L97
            com.oplusos.systemui.common.util.LogUtil.d(r0, r1, r2)     // Catch: java.lang.Throwable -> L97
        L66:
            com.android.systemui.navigationbar.NavBarHelper r0 = r6.mNavBarHelper     // Catch: java.lang.Throwable -> L97
            com.android.systemui.navigationbar.views.NavigationBar$4 r1 = r6.mNavbarTaskbarStateUpdater     // Catch: java.lang.Throwable -> L97
            android.content.Context r2 = r6.mContext     // Catch: java.lang.Throwable -> L97
            r0.removeNavTaskStateUpdater(r1, r2)     // Catch: java.lang.Throwable -> L97
            com.android.systemui.statusbar.NotificationShadeDepthController r0 = r6.mNotificationShadeDepthController     // Catch: java.lang.Throwable -> L97
            com.android.systemui.navigationbar.views.NavigationBar$8 r1 = r6.mDepthListener     // Catch: java.lang.Throwable -> L97
            r0.removeListener(r1)     // Catch: java.lang.Throwable -> L97
            com.android.systemui.util.DeviceConfigProxy r0 = r6.mDeviceConfigProxy     // Catch: java.lang.Throwable -> L97
            com.android.systemui.navigationbar.views.NavigationBar$7 r1 = r6.mOnPropertiesChangedListener     // Catch: java.lang.Throwable -> L97
            r0.getClass()     // Catch: java.lang.Throwable -> L97
            android.provider.DeviceConfig.removeOnPropertiesChangedListener(r1)     // Catch: java.lang.Throwable -> L97
            com.android.systemui.shared.system.TaskStackChangeListeners r0 = r6.mTaskStackChangeListeners     // Catch: java.lang.Throwable -> L97
            com.android.systemui.navigationbar.views.NavigationBar$10 r1 = r6.mTaskStackListener     // Catch: java.lang.Throwable -> L97
            r0.unregisterTaskStackListener(r1)     // Catch: java.lang.Throwable -> L97
            com.android.systemui.navigationbar.NavigationBarGestureEx r0 = r6.mNavigationBarGestureEx     // Catch: java.lang.Throwable -> L97
            com.android.systemui.navigationbar.views.NavigationBar$1 r6 = r6.mGameModeListener     // Catch: java.lang.Throwable -> L97
            r0.unRegisterGameModeListener(r6)     // Catch: java.lang.Throwable -> L97
            android.os.Trace.endSection()
            return
        L92:
            r6 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L97
            throw r6     // Catch: java.lang.Throwable -> L97
        L97:
            r6 = move-exception
            android.os.Trace.endSection()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.views.NavigationBar.destroyView():void");
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        int i4;
        if (i != this.mDisplayId) {
            return;
        }
        int i5 = 56623104 & i2;
        if (i5 != this.mDisabledFlags1 || this.mFirstDisabled) {
            this.mFirstDisabled = false;
            this.mDisabledFlags1 = i5;
            View view = this.mView;
            if (view != null) {
                ((NavigationBarView) view).setDisabledFlags(i2, this.mSysUiFlagsContainer);
            }
            updateScreenPinningGestures();
        }
        if (!this.mIsOnDefaultDisplay || (i4 = i3 & 16) == this.mDisabledFlags2) {
            return;
        }
        this.mDisabledFlags2 = i4;
        setDisabled2Flags(i4);
    }

    public final WindowManager.LayoutParams getBarLayoutParams(int i) throws Resources.NotFoundException {
        WindowManager windowManager = this.mWindowManager;
        WindowMetrics currentWindowMetrics = windowManager != null ? windowManager.getCurrentWindowMetrics() : null;
        WindowManager.LayoutParams barLayoutParamsForRotation = getBarLayoutParamsForRotation(i, currentWindowMetrics);
        barLayoutParamsForRotation.paramsForRotation = new WindowManager.LayoutParams[4];
        for (int i2 = 0; i2 <= 3; i2++) {
            barLayoutParamsForRotation.paramsForRotation[i2] = getBarLayoutParamsForRotation(i2, currentWindowMetrics);
        }
        return barLayoutParamsForRotation;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.WindowManager.LayoutParams getBarLayoutParamsForRotation(int r18, android.view.WindowMetrics r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.views.NavigationBar.getBarLayoutParamsForRotation(int, android.view.WindowMetrics):android.view.WindowManager$LayoutParams");
    }

    public NavigationBarTransitions getBarTransitions() {
        return this.mNavigationBarTransitions;
    }

    public final Region getButtonLocations(boolean z, boolean z2) {
        if (z2 && !z) {
            z2 = false;
        }
        Region region = new Region();
        Map<View, Rect> buttonTouchRegionCache = ((NavigationBarView) this.mView).getButtonTouchRegionCache();
        updateButtonLocation(region, buttonTouchRegionCache, ((NavigationBarView) this.mView).getBackButton(), z, z2);
        updateButtonLocation(region, buttonTouchRegionCache, ((NavigationBarView) this.mView).getHomeButton(), z, z2);
        updateButtonLocation(region, buttonTouchRegionCache, ((NavigationBarView) this.mView).getRecentsButton(), z, z2);
        updateButtonLocation(region, buttonTouchRegionCache, ((NavigationBarView) this.mView).getImeSwitchButton(), z, z2);
        updateButtonLocation(region, buttonTouchRegionCache, ((NavigationBarView) this.mView).getAccessibilityButton(), z, z2);
        if (z && ((NavigationBarView) this.mView).getFloatingRotationButton().mIsShowing) {
            updateButtonLocation(region, ((NavigationBarView) this.mView).getFloatingRotationButton().getCurrentView(), true);
        }
        return region;
    }

    public int getNavbarFlags() {
        return this.mNavbarFlags;
    }

    public NavigationBarView getView() {
        return (NavigationBarView) this.mView;
    }

    public final void handleTransientChanged() {
        boolean z = this.mTransientShown;
        this.mEdgeBackGestureHandler.mIsNavBarShownTransiently = z;
        NavBarHelper navBarHelper = this.mNavBarHelper;
        navBarHelper.mNavBarShowTransientState.put(this.mDisplayId, Boolean.valueOf(z));
        int iTransitionMode = NavBarHelper.transitionMode(this.mAppearance, this.mTransientShown);
        if (this.mTransitionMode != iTransitionMode) {
            this.mTransitionMode = iTransitionMode;
            checkNavBarModes();
            AutoHideController autoHideController = this.mAutoHideController;
            if (autoHideController != null) {
                ((AutoHideControllerImpl) autoHideController).touchAutoHide();
            }
            LightBarController lightBarController = this.mLightBarController;
            if (lightBarController != null) {
                LightBarControllerImpl lightBarControllerImpl = (LightBarControllerImpl) lightBarController;
                lightBarControllerImpl.onNavigationBarAppearanceChanged(lightBarControllerImpl.mAppearance, iTransitionMode, true, lightBarControllerImpl.mNavbarColorManagedByIme);
            }
        }
    }

    public final boolean isNavBarWindowVisible$1() {
        return this.mNavigationBarWindowState == 0;
    }

    public final void logNavbarOrientation(String str) {
        View view = this.mView;
        boolean z = view != null && ((NavigationBarView) view).getVisibility() == 0;
        QuickswitchOrientedNavHandle quickswitchOrientedNavHandle = this.mOrientationHandle;
        this.mNavbarOrientationTrackingLogger.logPrimaryAndSecondaryVisibility(str, z, this.mShowOrientedHandleForImmersiveMode, quickswitchOrientedNavHandle != null && quickswitchOrientedNavHandle.getVisibility() == 0, this.mCurrentRotation, this.mStartingQuickSwitchRotation);
    }

    public final void onBarTransition(int i) {
        RegionSamplingHelper regionSamplingHelper = this.mRegionSamplingHelper;
        if (i != 4 && i != 3 && i != 9) {
            regionSamplingHelper.start(this.mSamplingBounds);
        } else {
            regionSamplingHelper.stop();
            getBarTransitions().getLightTransitionsController().setIconsDark(!OplusDarkModeUtil.isNightMode(this.mContext), true);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        int rotation = configuration.windowConfiguration.getRotation();
        Locale locale = this.mContext.getResources().getConfiguration().locale;
        int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale(locale);
        if (!locale.equals(this.mLocale) || layoutDirectionFromLocale != this.mLayoutDirection) {
            this.mLocale = locale;
            this.mLayoutDirection = layoutDirectionFromLocale;
            View view = this.mView;
            if (view != null) {
                ((NavigationBarView) view).setLayoutDirection(layoutDirectionFromLocale);
            }
        }
        repositionNavigationBar(rotation);
        this.mEdgeBackGestureHandler.onConfigurationChanged(configuration);
        if (this.mNavBarMode == 2 && this.mOrientationHandle != null && rotation != this.mCurrentRotation) {
            this.mCurrentRotation = rotation;
            orientSecondaryHomeHandle();
        }
        int i = configuration.uiMode;
        if (i != this.mUiMode) {
            this.mUiMode = i;
            onBarTransition(this.mNavigationBarTransitions.getMode());
        }
    }

    public boolean onHomeLongClick(View view) {
        if (((NavigationBarView) this.mView).getRecentsButton().getVisibility() != 0 && this.mScreenPinningActive) {
            return onLongPressNavigationButtons(R.id.home, view);
        }
        int i = 0;
        if (((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isDeviceProvisioned() && (this.mDisabledFlags1 & 33554432) == 0) {
            this.mMetricsLogger.action(239);
            this.mUiEventLogger.log(NavBarActionEvent.NAVBAR_ASSIST_LONGPRESS);
            ((Optional) this.mCentralSurfacesOptionalLazy.get()).ifPresent(new NavigationBar$$ExternalSyntheticLambda4(i));
        }
        return false;
    }

    public boolean onHomeTouch(View view, MotionEvent motionEvent) {
        return false;
    }

    public void onImeSwitcherClick(View view) {
        this.mNavBarButtonClickLogger.logImeSwitcherClick();
        this.mInputMethodManager.showInputMethodPickerFromSystem(true, 0, this.mDisplayId);
        this.mUiEventLogger.log(KeyButtonView.NavBarButtonEvent.NAVBAR_IME_SWITCHER_BUTTON_TAP);
    }

    public boolean onImeSwitcherLongClick(View view) {
        this.mNavBarButtonClickLogger.logImeSwitcherClick();
        this.mInputMethodManager.showInputMethodPickerFromSystem(true, 0, this.mDisplayId);
        this.mUiEventLogger.log(KeyButtonView.NavBarButtonEvent.NAVBAR_IME_SWITCHER_BUTTON_LONGPRESS);
        return true;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        NavBarHelper navBarHelper = this.mNavBarHelper;
        NavigationBarView navigationBarView = (NavigationBarView) this.mView;
        NavigationBarTransitions navigationBarTransitions = this.mNavigationBarTransitions;
        navigationBarView.setBarTransitions(navigationBarTransitions);
        ((NavigationBarView) this.mView).setTouchHandler(this.mTouchHandler);
        setNavBarMode(this.mNavBarMode);
        NavigationBarView navigationBarView2 = (NavigationBarView) this.mView;
        Objects.requireNonNull(navigationBarView2);
        int i = 0;
        NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda0 = new NavigationBar$$ExternalSyntheticLambda0(i);
        navigationBar$$ExternalSyntheticLambda0.f$0 = navigationBarView2;
        VarHandle.storeStoreFence();
        EdgeBackGestureHandler edgeBackGestureHandler = this.mEdgeBackGestureHandler;
        edgeBackGestureHandler.setStateChangeCallback(navigationBar$$ExternalSyntheticLambda0);
        NavigationBar$$ExternalSyntheticLambda1 navigationBar$$ExternalSyntheticLambda1 = new NavigationBar$$ExternalSyntheticLambda1(i);
        navigationBar$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.setButtonForcedVisibleChangeCallback(navigationBar$$ExternalSyntheticLambda1);
        NavigationBar$$ExternalSyntheticLambda2 navigationBar$$ExternalSyntheticLambda2 = new NavigationBar$$ExternalSyntheticLambda2();
        navigationBar$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        navigationBarTransitions.mListeners.add(navigationBar$$ExternalSyntheticLambda2);
        ((NavigationBarView) this.mView).updateRotationButton();
        DeviceProvisionedController deviceProvisionedController = this.mDeviceProvisionedController;
        if (deviceProvisionedController != null) {
            NavigationBarView navigationBarView3 = (NavigationBarView) this.mView;
            DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisionedController;
            navigationBarView3.mOpenWizard = deviceProvisionedControllerImpl.isCurrentUserSetup();
            navigationBarView3.updateNavButtonIcons();
            deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) this.deviceProvisionedListener);
        }
        onKeyguardShowingChanged();
        ((NavigationBarView) this.mView).setVisibility(this.mStatusBarKeyguardViewManager.isNavBarVisible() ? 0 : 4);
        try {
            this.mWindowManager.addView(this.mFrame, getBarLayoutParams(this.mContext.getResources().getConfiguration().windowConfiguration.getRotation()));
        } catch (WindowManager.BadTokenException | WindowManager.InvalidDisplayException e) {
            Log.e("NavigationBar", "Unable to add view to WindowManager. Display with id " + this.mDisplayId + " does not exist anymore", e);
        }
        int displayId = this.mContext.getDisplayId();
        this.mDisplayId = displayId;
        this.mIsOnDefaultDisplay = displayId == this.mDisplayTracker.getDefaultDisplayId();
        NavBarHelper.CurrentSysuiState currentSysuiState = navBarHelper.getCurrentSysuiState();
        int i2 = currentSysuiState.mWindowStateDisplayId;
        int i3 = this.mDisplayId;
        if (i2 == i3) {
            this.mNavigationBarWindowState = currentSysuiState.mWindowState;
        }
        this.mTransientShown = (navBarHelper.mNavBarShowTransientState.contains(i3) ? (Boolean) navBarHelper.mNavBarShowTransientState.get(i3) : Boolean.FALSE).booleanValue();
        CommandQueue commandQueue = this.mCommandQueue;
        commandQueue.addCallback((CommandQueue.Callbacks) this);
        this.mDeviceConfigProxy.getClass();
        this.mHomeButtonLongPressDurationMs = Optional.of(Long.valueOf(DeviceConfig.getLong("systemui", "home_button_long_press_duration_ms", 0L))).filter(new NavigationBar$$ExternalSyntheticLambda3(0));
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "NavigationBar registerNavTaskStateUpdater  displayId = " + this.mContext.getDisplayId());
        }
        navBarHelper.registerNavTaskStateUpdater(this.mNavbarTaskbarStateUpdater, this.mContext);
        Handler handler = this.mHandler;
        Objects.requireNonNull(handler);
        ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
        concurrencyHelpers$$ExternalSyntheticLambda0.f$0 = handler;
        VarHandle.storeStoreFence();
        DeviceConfig.addOnPropertiesChangedListener("systemui", concurrencyHelpers$$ExternalSyntheticLambda0, this.mOnPropertiesChangedListener);
        Bundle bundle = this.mSavedState;
        if (bundle != null) {
            this.mDisabledFlags1 = bundle.getInt("disabled_state", 0);
            this.mDisabledFlags2 = this.mSavedState.getInt("disabled2_state", 0);
            this.mAppearance = this.mSavedState.getInt("appearance", 0);
            this.mBehavior = this.mSavedState.getInt("behavior", 0);
            this.mTransientShown = this.mSavedState.getBoolean("transient_state", false);
        }
        commandQueue.recomputeDisableFlags(this.mDisplayId, false);
        this.mNotificationShadeDepthController.addListener(this.mDepthListener);
        this.mTaskStackChangeListeners.registerTaskStackListener(this.mTaskStackListener);
        this.mNavigationBarGestureEx.registerGameModeListener(this.mGameModeListener);
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        View view;
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        if (keyguardStateController == null || (view = this.mView) == null) {
            return;
        }
        NavigationBarView navigationBarView = (NavigationBarView) view;
        boolean z = ((KeyguardStateControllerImpl) keyguardStateController).mShowing;
        if (navigationBarView.isKeyguardShowing != z) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarView", KeyguardLogger$$ExternalSyntheticOutline0.m(new StringBuilder("isKeyguardShowing ="), navigationBarView.isKeyguardShowing, ",lastKeyguardShowing =", z));
            }
            navigationBarView.isKeyguardShowing = z;
            navigationBarView.updateNavButtonIcons();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008e A[Catch: RemoteException -> 0x0033, TRY_ENTER, TryCatch #0 {RemoteException -> 0x0033, blocks: (B:3:0x0001, B:10:0x0028, B:11:0x002d, B:43:0x008e, B:46:0x009b, B:33:0x006b, B:7:0x001a, B:15:0x0036, B:19:0x0040, B:23:0x004f, B:27:0x005c, B:22:0x0049, B:28:0x005f, B:35:0x0071, B:39:0x007a), top: B:49:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onLongPressNavigationButtons(int r12, android.view.View r13) {
        /*
            r11 = this;
            r0 = 0
            android.app.IActivityTaskManager r1 = android.app.ActivityTaskManager.getService()     // Catch: android.os.RemoteException -> L33
            android.view.accessibility.AccessibilityManager r2 = r11.mAccessibilityManager     // Catch: android.os.RemoteException -> L33
            boolean r2 = r2.isTouchExplorationEnabled()     // Catch: android.os.RemoteException -> L33
            boolean r3 = r1.isInLockTaskMode()     // Catch: android.os.RemoteException -> L33
            r4 = 2131362191(0x7f0a018f, float:1.8344156E38)
            r5 = 2131364861(0x7f0a0bfd, float:1.834957E38)
            r6 = 1
            if (r3 == 0) goto L5f
            if (r2 != 0) goto L5f
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L47
            long r7 = r11.mLastLockToAppLongPress     // Catch: java.lang.Throwable -> L47
            long r7 = r2 - r7
            r9 = 200(0xc8, double:9.9E-322)
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 >= 0) goto L36
            r1.stopSystemLockTaskMode()     // Catch: android.os.RemoteException -> L33
            android.view.View r11 = r11.mView     // Catch: android.os.RemoteException -> L33
        L2d:
            com.android.systemui.navigationbar.views.NavigationBarView r11 = (com.android.systemui.navigationbar.views.NavigationBarView) r11     // Catch: android.os.RemoteException -> L33
            r11.updateNavButtonIcons()     // Catch: android.os.RemoteException -> L33
            return r6
        L33:
            r11 = move-exception
            goto L9c
        L36:
            int r1 = r13.getId()     // Catch: java.lang.Throwable -> L47
            if (r1 != r4) goto L5b
            android.view.View r1 = r11.mView
            if (r12 != r5) goto L49
            com.android.systemui.navigationbar.views.NavigationBarView r1 = (com.android.systemui.navigationbar.views.NavigationBarView) r1     // Catch: java.lang.Throwable -> L47
            com.android.systemui.navigationbar.views.buttons.ButtonDispatcher r12 = r1.getRecentsButton()     // Catch: java.lang.Throwable -> L47
            goto L4f
        L47:
            r11 = move-exception
            goto L9b
        L49:
            com.android.systemui.navigationbar.views.NavigationBarView r1 = (com.android.systemui.navigationbar.views.NavigationBarView) r1     // Catch: java.lang.Throwable -> L47
            com.android.systemui.navigationbar.views.buttons.ButtonDispatcher r12 = r1.getHomeButton()     // Catch: java.lang.Throwable -> L47
        L4f:
            android.view.View r12 = r12.getCurrentView()     // Catch: java.lang.Throwable -> L47
            boolean r12 = r12.isPressed()     // Catch: java.lang.Throwable -> L47
            if (r12 != 0) goto L5b
            r12 = r6
            goto L5c
        L5b:
            r12 = r0
        L5c:
            r11.mLastLockToAppLongPress = r2     // Catch: java.lang.Throwable -> L47
            goto L8c
        L5f:
            int r7 = r13.getId()     // Catch: java.lang.Throwable -> L47
            if (r7 != r4) goto L67
            r12 = r6
            goto L8c
        L67:
            if (r2 == 0) goto L71
            if (r3 == 0) goto L71
            r1.stopSystemLockTaskMode()     // Catch: android.os.RemoteException -> L33
            android.view.View r11 = r11.mView     // Catch: android.os.RemoteException -> L33
            goto L2d
        L71:
            int r1 = r13.getId()     // Catch: java.lang.Throwable -> L47
            if (r1 != r12) goto L8b
            if (r12 != r5) goto L7a
            goto L9a
        L7a:
            android.view.View r12 = r11.mView     // Catch: java.lang.Throwable -> L47
            com.android.systemui.navigationbar.views.NavigationBarView r12 = (com.android.systemui.navigationbar.views.NavigationBarView) r12     // Catch: java.lang.Throwable -> L47
            com.android.systemui.navigationbar.views.buttons.ButtonDispatcher r12 = r12.getHomeButton()     // Catch: java.lang.Throwable -> L47
            android.view.View r12 = r12.getCurrentView()     // Catch: java.lang.Throwable -> L47
            boolean r11 = r11.onHomeLongClick(r12)     // Catch: java.lang.Throwable -> L47
            return r11
        L8b:
            r12 = r0
        L8c:
            if (r12 == 0) goto L9a
            com.android.systemui.navigationbar.views.buttons.KeyButtonView r13 = (com.android.systemui.navigationbar.views.buttons.KeyButtonView) r13     // Catch: android.os.RemoteException -> L33
            r11 = 128(0x80, float:1.8E-43)
            r13.sendEvent(r0, r11)     // Catch: android.os.RemoteException -> L33
            r11 = 2
            r13.sendAccessibilityEvent(r11)     // Catch: android.os.RemoteException -> L33
            return r6
        L9a:
            return r0
        L9b:
            throw r11     // Catch: android.os.RemoteException -> L33
        L9c:
            java.lang.String r12 = "NavigationBar"
            java.lang.String r13 = "Unable to reach activity manager"
            android.util.Log.d(r12, r13, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.views.NavigationBar.onLongPressNavigationButtons(int, android.view.View):boolean");
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onRecentsAnimationStateChanged(boolean z) {
        ((NavigationBarView) this.mView).getRotationButtonController().setRecentsAnimationRunning(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onRotationProposal(int i, boolean z) {
        View view = this.mView;
        if (view != null && ((NavigationBarView) view).isAttachedToWindow()) {
            int i2 = this.mDisabledFlags2;
            boolean z2 = RotationButtonController.OEM_DISALLOW_ROTATION_IN_SUW;
            boolean z3 = false;
            boolean z4 = (i2 & 16) != 0;
            RotationButtonController rotationButtonController = ((NavigationBarView) this.mView).getRotationButtonController();
            if (z4) {
                return;
            }
            Handler handler = rotationButtonController.mUiHandler;
            RotationButtonController$$ExternalSyntheticLambda0 rotationButtonController$$ExternalSyntheticLambda0 = rotationButtonController.mCancelPendingRotationProposal;
            if (rotationButtonController.mRotationButton == null) {
                return;
            }
            if (Settings.Secure.getInt(rotationButtonController.mContext.getContentResolver(), "user_setup_complete", 0) == 0 && RotationButtonController.OEM_DISALLOW_ROTATION_IN_SUW) {
                return;
            }
            int iIntValue = ((Integer) rotationButtonController.mWindowRotationProvider.get()).intValue();
            RotationButton rotationButton = rotationButtonController.mRotationButton;
            rotationButton.getClass();
            if (((FloatingRotationButton) rotationButton).getCurrentView() != null) {
                if (rotationButtonController.mHomeRotationEnabled || !rotationButtonController.mIsRecentsAnimationRunning) {
                    if (!z) {
                        rotationButtonController.setRotateSuggestionButtonState(false);
                        return;
                    }
                    if (i == iIntValue) {
                        handler.removeCallbacks(rotationButtonController.mRemoveRotationProposal);
                        rotationButtonController.setRotateSuggestionButtonState(false);
                        return;
                    }
                    Log.i("RotationButtonController", "onRotationProposal(rotation=" + i + ")");
                    rotationButtonController.mLastRotationSuggestion = i;
                    if ((iIntValue != 0 || i != 1) && ((iIntValue == 0 && i == 2) || ((iIntValue == 0 && i == 3) || ((iIntValue == 1 && i == 0) || ((iIntValue != 1 || i != 2) && ((iIntValue == 1 && i == 3) || ((iIntValue == 2 && i == 0) || ((iIntValue == 2 && i == 1) || ((iIntValue != 2 || i != 3) && ((iIntValue != 3 || i != 0) && ((iIntValue == 3 && i == 1) || (iIntValue == 3 && i == 2)))))))))))) {
                        z3 = true;
                    }
                    if (iIntValue == 0 || iIntValue == 2) {
                        rotationButtonController.mIconResId = z3 ? rotationButtonController.mIconCcwStart0ResId : rotationButtonController.mIconCwStart0ResId;
                    } else {
                        rotationButtonController.mIconResId = z3 ? rotationButtonController.mIconCcwStart90ResId : rotationButtonController.mIconCwStart90ResId;
                    }
                    ((FloatingRotationButton) rotationButtonController.mRotationButton).updateIcon(rotationButtonController.mLightIconColor, rotationButtonController.mDarkIconColor);
                    if (rotationButtonController.canShowRotationButton()) {
                        rotationButtonController.showAndLogRotationSuggestion();
                        return;
                    }
                    rotationButtonController.mPendingRotationSuggestion = true;
                    handler.removeCallbacks(rotationButtonController$$ExternalSyntheticLambda0);
                    handler.postDelayed(rotationButtonController$$ExternalSyntheticLambda0, 20000L);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onSystemBarAttributesChanged(int i, int i2, AppearanceRegion[] appearanceRegionArr, boolean z, int i3, int i4, String str, LetterboxDetails[] letterboxDetailsArr) {
        if (i != this.mDisplayId) {
            if (getUtilsStaticToolsEx().isEnableExternalDisplay(this.mContext, i)) {
                LauncherProxyService launcherProxyService = this.mLauncherProxyService;
                launcherProxyService.onSystemBarAttributesChanged(i, i3);
                launcherProxyService.onOplusSystemBarAttributesChanged(i, i3, i2, str);
                return;
            }
            return;
        }
        boolean z2 = false;
        if (this.mAppearance != i2) {
            this.mAppearance = i2;
            int iTransitionMode = NavBarHelper.transitionMode(i2, this.mTransientShown);
            if (this.mTransitionMode != iTransitionMode) {
                this.mTransitionMode = iTransitionMode;
                checkNavBarModes();
                AutoHideController autoHideController = this.mAutoHideController;
                if (autoHideController != null) {
                    ((AutoHideControllerImpl) autoHideController).touchAutoHide();
                }
                z2 = true;
            }
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "onSystemBarAttributesChanged: newAppearance:" + Integer.toHexString(this.mAppearance) + " nbModeChanged:" + z2 + " mNavigationBarMode:" + this.mTransitionMode + " oldBehavior:" + Integer.toHexString(this.mBehavior) + " newBehavior:" + Integer.toHexString(i3) + " pacgkageName: " + str);
        }
        LightBarController lightBarController = this.mLightBarController;
        if (lightBarController != null) {
            ((LightBarControllerImpl) lightBarController).onNavigationBarAppearanceChanged(i2, this.mTransitionMode, z2, z);
        }
        if (this.mBehavior != i3) {
            this.mBehavior = i3;
            View view = this.mView;
            if (view != null) {
                ((NavigationBarView) view).setBehavior(i3);
            }
            updateSystemUiStateFlags();
        }
    }

    public final void onSystemFoldModeChange() {
        NavigationBarTransitions navigationBarTransitions = this.mNavigationBarTransitions;
        if (navigationBarTransitions.getMode() == 4 || navigationBarTransitions.getMode() == 7 || navigationBarTransitions.getMode() == 3 || navigationBarTransitions.getMode() == 9) {
            return;
        }
        setCanUpdateIcon(false);
        Handler handler = this.mRSampleHandler;
        NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda0 = this.canUpdateIconRunnable;
        if (handler.hasCallbacks(navigationBar$$ExternalSyntheticLambda0)) {
            handler.removeCallbacks(navigationBar$$ExternalSyntheticLambda0);
        }
        handler.postDelayed(navigationBar$$ExternalSyntheticLambda0, 1000L);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        Display display = ((NavigationBarView) this.mView).getDisplay();
        ((NavigationBarView) this.mView).setComponents(this.mRecentsOptional);
        if (((Optional) this.mCentralSurfacesOptionalLazy.get()).isPresent()) {
            NavigationBarView navigationBarView = (NavigationBarView) this.mView;
            navigationBarView.getClass();
            navigationBarView.mPanelExpansionInteractor = this.mPanelExpansionInteractor;
            ShadeViewController shadeViewController = this.mShadeViewController;
            if (shadeViewController != null) {
                shadeViewController.updateSystemUiStateFlags();
            }
        }
        ((NavigationBarView) this.mView).setDisabledFlags(this.mDisabledFlags1, this.mSysUiFlagsContainer);
        NavigationBarView navigationBarView2 = (NavigationBarView) this.mView;
        NavigationBar$$ExternalSyntheticLambda8 navigationBar$$ExternalSyntheticLambda8 = new NavigationBar$$ExternalSyntheticLambda8();
        navigationBar$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        navigationBarView2.setOnVerticalChangedListener(navigationBar$$ExternalSyntheticLambda8);
        NavigationBarView navigationBarView3 = (NavigationBarView) this.mView;
        NavigationBar$$ExternalSyntheticLambda9 navigationBar$$ExternalSyntheticLambda9 = new NavigationBar$$ExternalSyntheticLambda9(0);
        navigationBar$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        navigationBarView3.setOnTouchListener(navigationBar$$ExternalSyntheticLambda9);
        if (this.mSavedState != null) {
            getBarTransitions().getLightTransitionsController().restoreState(this.mSavedState);
        }
        setWindowVisible(isNavBarWindowVisible$1());
        ((NavigationBarView) this.mView).setBehavior(this.mBehavior);
        setNavBarMode(this.mNavBarMode);
        repositionNavigationBar(this.mCurrentRotation);
        NavigationBarView navigationBarView4 = (NavigationBarView) this.mView;
        NavigationBar$$ExternalSyntheticLambda8 navigationBar$$ExternalSyntheticLambda82 = new NavigationBar$$ExternalSyntheticLambda8();
        navigationBar$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        navigationBarView4.setUpdateActiveTouchRegionsCallback(navigationBar$$ExternalSyntheticLambda82);
        ((NavigationBarView) this.mView).getViewTreeObserver().addOnComputeInternalInsetsListener(this.mOnComputeInternalInsetsListener);
        Optional optional = this.mPipOptional;
        NavigationBarView navigationBarView5 = (NavigationBarView) this.mView;
        Objects.requireNonNull(navigationBarView5);
        NavigationBar$$ExternalSyntheticLambda1 navigationBar$$ExternalSyntheticLambda1 = new NavigationBar$$ExternalSyntheticLambda1(1);
        navigationBar$$ExternalSyntheticLambda1.f$0 = navigationBarView5;
        VarHandle.storeStoreFence();
        optional.ifPresent(navigationBar$$ExternalSyntheticLambda1);
        Optional optional2 = this.mBackAnimation;
        NavigationBarView navigationBarView6 = (NavigationBarView) this.mView;
        Objects.requireNonNull(navigationBarView6);
        NavigationBar$$ExternalSyntheticLambda1 navigationBar$$ExternalSyntheticLambda12 = new NavigationBar$$ExternalSyntheticLambda1(2);
        navigationBar$$ExternalSyntheticLambda12.f$0 = navigationBarView6;
        VarHandle.storeStoreFence();
        optional2.ifPresent(navigationBar$$ExternalSyntheticLambda12);
        prepareNavigationBarView();
        checkNavBarModes();
        this.mUserTracker.addCallback(this.mUserChangedCallback, this.mContext.getMainExecutor());
        this.mWakefulnessLifecycle.addObserver(this.mWakefulnessObserver);
        ((NavigationBarView) this.mView).updateNavButtonIcons();
        this.mLauncherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) this.mLauncherProxyListener);
        updateSystemUiStateFlags();
        if (this.mIsOnDefaultDisplay) {
            RotationButtonController rotationButtonController = ((NavigationBarView) this.mView).getRotationButtonController();
            Boolean boolIsRotationLocked = RotationPolicyUtil.isRotationLocked(this.mContext);
            if (LogUtil.getNormalDebug()) {
                StringBuilder sb = new StringBuilder("NavigationBarFragment, onViewCreated, before setRotationLockedAtAngle, isTablet:");
                FeatureOption.INSTANCE.getClass();
                sb.append(FeatureOption.isTablet());
                sb.append("isCfwDirect:");
                ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_COMMON, "NavigationBar", sb, OpUtils.sIsClosedSuperFirewall);
            }
            if (display != null && boolIsRotationLocked.booleanValue()) {
                FeatureOption.INSTANCE.getClass();
                if ((!FeatureOption.isTablet() || OpUtils.sIsClosedSuperFirewall) && !FeatureOption.isFoldDevice()) {
                    rotationButtonController.mRotationPolicyWrapper.setRotationLockAtAngle(boolIsRotationLocked.booleanValue(), display.getRotation(), "NavigationBar#onViewAttached");
                }
            }
        } else {
            this.mDisabledFlags2 |= 16;
        }
        setDisabled2Flags(this.mDisabledFlags2);
        if (!this.mContext.getResources().getBoolean(R.bool.config_disableStartingRotationInRecent) && this.mNavBarMode == 2) {
            QuickswitchOrientedNavHandle quickswitchOrientedNavHandle = new QuickswitchOrientedNavHandle(this.mContext);
            this.mOrientationHandle = quickswitchOrientedNavHandle;
            quickswitchOrientedNavHandle.setId(R.id.secondary_home_handle);
            if (getBarTransitions() != null) {
                NavigationBarTransitions barTransitions = getBarTransitions();
                barTransitions.mDarkIntensityListeners.add(this.mOrientationHandleIntensityListener);
                barTransitions.mLightTransitionsController.getCurrentDarkIntensity();
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2024, 536871224, -3);
            this.mOrientationParams = layoutParams;
            layoutParams.setTitle("SecondaryHomeHandle" + this.mContext.getDisplayId());
            WindowManager.LayoutParams layoutParams2 = this.mOrientationParams;
            layoutParams2.privateFlags = layoutParams2.privateFlags | 4160;
            try {
                this.mWindowManager.addView(this.mOrientationHandle, layoutParams2);
            } catch (WindowManager.BadTokenException | WindowManager.InvalidDisplayException e) {
                Log.e("NavigationBar", "Unable to add view to WindowManager. Display with id " + this.mDisplayId + " does not exist anymore", e);
            }
            this.mOrientationHandle.setVisibility(8);
            logNavbarOrientation("initSecondaryHomeHandleForRotation");
            this.mOrientationParams.setFitInsetsTypes(0);
            NavigationBar$$ExternalSyntheticLambda22 navigationBar$$ExternalSyntheticLambda22 = new NavigationBar$$ExternalSyntheticLambda22();
            navigationBar$$ExternalSyntheticLambda22.f$0 = this;
            VarHandle.storeStoreFence();
            this.mOrientationHandleGlobalLayoutListener = navigationBar$$ExternalSyntheticLambda22;
            this.mOrientationHandle.getViewTreeObserver().addOnGlobalLayoutListener(this.mOrientationHandleGlobalLayoutListener);
        }
        setLightBarController((LightBarController) this.mLightBarControllerStore.forDisplay(this.mDisplayId));
        int i = this.mDisplayId;
        if (i == 0) {
            setAutoHideController((AutoHideController) this.mAutoHideControllerStore.forDisplay(i));
        }
        int iTransitionMode = NavBarHelper.transitionMode(this.mAppearance, this.mTransientShown);
        this.mTransitionMode = iTransitionMode;
        checkNavBarModes();
        AutoHideController autoHideController = this.mAutoHideController;
        if (autoHideController != null) {
            ((AutoHideControllerImpl) autoHideController).touchAutoHide();
        }
        LightBarController lightBarController = this.mLightBarController;
        if (lightBarController != null) {
            ((LightBarControllerImpl) lightBarController).onNavigationBarAppearanceChanged(this.mAppearance, iTransitionMode, true, false);
        }
        OplusNavigationBarView oplusNavigationBarView = (OplusNavigationBarView) getView();
        this.mOplusNavigationBarView = oplusNavigationBarView;
        oplusNavigationBarView.updateViewVisible$1();
        getNavigationBarEx().addChildrenModeObserver();
        getNavigationBarEx().registerSplitScreenListener();
        getNavigationBarEx().addVolumeAnimStateChangeListener(this.mVolumeStateListener);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "onViewDetachedFromWindow(): mOplusNavigationBarView = " + this.mOplusNavigationBarView);
        }
        getNavigationBarViewControlEx().removePositionsSwitchControllerListener(this.mOplusNavigationBarView);
        View view = this.mView;
        if (view != null) {
            ((NavigationBarView) view).setUpdateActiveTouchRegionsCallback(null);
            getBarTransitions().mLightTransitionsController.destroy();
        }
        this.mLauncherProxyService.removeCallback((LauncherProxyService.LauncherProxyListener) this.mLauncherProxyListener);
        this.mUserTracker.removeCallback(this.mUserChangedCallback);
        this.mWakefulnessLifecycle.removeObserver(this.mWakefulnessObserver);
        if (this.mOrientationHandle != null) {
            resetSecondaryHandle();
            if (getBarTransitions() != null) {
                getBarTransitions().mDarkIntensityListeners.remove(this.mOrientationHandleIntensityListener);
            }
            try {
                this.mWindowManager.removeView(this.mOrientationHandle);
            } catch (IllegalArgumentException e) {
                Log.e("NavigationBar", "Trying to remove a View that is not attached", e);
            }
            this.mOrientationHandle.getViewTreeObserver().removeOnGlobalLayoutListener(this.mOrientationHandleGlobalLayoutListener);
        }
        View view2 = this.mView;
        if (view2 != null) {
            ((NavigationBarView) view2).getViewTreeObserver().removeOnComputeInternalInsetsListener(this.mOnComputeInternalInsetsListener);
        }
        NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda0 = this.mAutoDim;
        Handler handler = this.mHandler;
        handler.removeCallbacks(navigationBar$$ExternalSyntheticLambda0);
        handler.removeCallbacks(this.mOnVariableDurationHomeLongClick);
        handler.removeCallbacks(this.mEnableLayoutTransitions);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBar", "NavigationBar onViewDetached removeNavTaskStateUpdater displayId = " + this.mContext.getDisplayId());
        }
        this.mNavBarHelper.removeNavTaskStateUpdater(this.mNavbarTaskbarStateUpdater, this.mContext);
        Optional optional = this.mPipOptional;
        NavigationBarView navigationBarView = (NavigationBarView) this.mView;
        Objects.requireNonNull(navigationBarView);
        NavigationBar$$ExternalSyntheticLambda1 navigationBar$$ExternalSyntheticLambda1 = new NavigationBar$$ExternalSyntheticLambda1(3);
        navigationBar$$ExternalSyntheticLambda1.f$0 = navigationBarView;
        VarHandle.storeStoreFence();
        optional.ifPresent(navigationBar$$ExternalSyntheticLambda1);
        this.mFrame = null;
        this.mOrientationHandle = null;
        getNavigationBarEx().removeChildrenModeObserver();
        getNavigationBarEx().unRegisterSplitScreenListener();
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        if (keyguardStateController != null) {
            ((KeyguardStateControllerImpl) keyguardStateController).removeCallback(this);
        }
        ConfigurationController configurationController = this.mConfigurationController;
        if (configurationController != null) {
            configurationController.removeCallback(this.onOverlayChanged);
        }
        ((NavigationBarView) this.mView).setOnTouchListener(null);
        getNavigationBarEx().removeVolumeAnimStateChangeListener(this.mVolumeStateListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void orientSecondaryHomeHandle() {
        /*
            r7 = this;
            int r0 = r7.mNavBarMode
            r1 = 2
            if (r0 != r1) goto La2
            com.android.systemui.navigationbar.gestural.QuickswitchOrientedNavHandle r0 = r7.mOrientationHandle
            if (r0 == 0) goto La2
            int r0 = r7.mStartingQuickSwitchRotation
            r2 = -1
            if (r0 != r2) goto L12
            r7.resetSecondaryHandle()
            return
        L12:
            int r3 = r7.mCurrentRotation
            int r3 = r0 - r3
            if (r3 >= 0) goto L1a
            int r3 = r3 + 4
        L1a:
            if (r0 == r2) goto L1e
            if (r3 != r2) goto L38
        L1e:
            java.lang.String r0 = "secondary nav delta rotation: "
            java.lang.String r2 = " current: "
            java.lang.StringBuilder r0 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r3, r0, r2)
            int r2 = r7.mCurrentRotation
            r0.append(r2)
            java.lang.String r2 = " starting: "
            r0.append(r2)
            int r2 = r7.mStartingQuickSwitchRotation
            java.lang.String r4 = "NavigationBar"
            androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0.m(r2, r4, r0)
        L38:
            android.view.WindowManager r0 = r7.mWindowManager
            android.view.WindowMetrics r0 = r0.getCurrentWindowMetrics()
            android.graphics.Rect r0 = r0.getBounds()
            com.android.systemui.navigationbar.gestural.QuickswitchOrientedNavHandle r2 = r7.mOrientationHandle
            r2.setDeltaRotation(r3)
            r2 = 3
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L62
            if (r3 == r4) goto L55
            if (r3 == r1) goto L62
            if (r3 == r2) goto L55
            r0 = r5
            r1 = r0
            goto L76
        L55:
            int r0 = r0.height()
            android.view.View r1 = r7.mView
            com.android.systemui.navigationbar.views.NavigationBarView r1 = (com.android.systemui.navigationbar.views.NavigationBarView) r1
            int r1 = r1.getHeight()
            goto L76
        L62:
            boolean r1 = r7.mShowOrientedHandleForImmersiveMode
            if (r1 != 0) goto L6a
            r7.resetSecondaryHandle()
            return
        L6a:
            int r1 = r0.width()
            android.view.View r0 = r7.mView
            com.android.systemui.navigationbar.views.NavigationBarView r0 = (com.android.systemui.navigationbar.views.NavigationBarView) r0
            int r0 = r0.getHeight()
        L76:
            android.view.WindowManager$LayoutParams r6 = r7.mOrientationParams
            if (r3 != 0) goto L7d
            r2 = 80
            goto L81
        L7d:
            if (r3 != r4) goto L80
            goto L81
        L80:
            r2 = 5
        L81:
            r6.gravity = r2
            r6.height = r0
            r6.width = r1
            android.view.WindowManager r0 = r7.mWindowManager
            com.android.systemui.navigationbar.gestural.QuickswitchOrientedNavHandle r1 = r7.mOrientationHandle
            r0.updateViewLayout(r1, r6)
            android.view.View r0 = r7.mView
            com.android.systemui.navigationbar.views.NavigationBarView r0 = (com.android.systemui.navigationbar.views.NavigationBarView) r0
            r1 = 8
            r0.setVisibility(r1)
            com.android.systemui.navigationbar.gestural.QuickswitchOrientedNavHandle r0 = r7.mOrientationHandle
            r0.setVisibility(r5)
            java.lang.String r0 = "orientSecondaryHomeHandle"
            r7.logNavbarOrientation(r0)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.views.NavigationBar.orientSecondaryHomeHandle():void");
    }

    public final void prepareNavigationBarView() {
        ((NavigationBarView) this.mView).reorient();
        ButtonDispatcher recentsButton = ((NavigationBarView) this.mView).getRecentsButton();
        NavigationBar$$ExternalSyntheticLambda23 navigationBar$$ExternalSyntheticLambda23 = new NavigationBar$$ExternalSyntheticLambda23(0);
        navigationBar$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        recentsButton.setOnClickListener(navigationBar$$ExternalSyntheticLambda23);
        int i = 1;
        NavigationBar$$ExternalSyntheticLambda9 navigationBar$$ExternalSyntheticLambda9 = new NavigationBar$$ExternalSyntheticLambda9(i);
        navigationBar$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        recentsButton.setOnTouchListener(navigationBar$$ExternalSyntheticLambda9);
        ButtonDispatcher homeButton = ((NavigationBarView) this.mView).getHomeButton();
        int i2 = 2;
        NavigationBar$$ExternalSyntheticLambda9 navigationBar$$ExternalSyntheticLambda92 = new NavigationBar$$ExternalSyntheticLambda9(i2);
        navigationBar$$ExternalSyntheticLambda92.f$0 = this;
        VarHandle.storeStoreFence();
        homeButton.setOnTouchListener(navigationBar$$ExternalSyntheticLambda92);
        NavBarButtonClickLogger navBarButtonClickLogger = this.mNavBarButtonClickLogger;
        homeButton.setNavBarButtonClickLogger(navBarButtonClickLogger);
        ((NavigationBarView) this.mView).getBackButton().setNavBarButtonClickLogger(navBarButtonClickLogger);
        reconfigureHomeLongClick();
        ButtonDispatcher accessibilityButton = ((NavigationBarView) this.mView).getAccessibilityButton();
        NavigationBar$$ExternalSyntheticLambda23 navigationBar$$ExternalSyntheticLambda232 = new NavigationBar$$ExternalSyntheticLambda23(i);
        navigationBar$$ExternalSyntheticLambda232.f$0 = this;
        VarHandle.storeStoreFence();
        accessibilityButton.setOnClickListener(navigationBar$$ExternalSyntheticLambda232);
        NavigationBar$$ExternalSyntheticLambda5 navigationBar$$ExternalSyntheticLambda5 = new NavigationBar$$ExternalSyntheticLambda5(1);
        navigationBar$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        accessibilityButton.setOnLongClickListener(navigationBar$$ExternalSyntheticLambda5);
        updateAccessibilityStateFlags();
        ButtonDispatcher imeSwitchButton = ((NavigationBarView) this.mView).getImeSwitchButton();
        NavigationBar$$ExternalSyntheticLambda23 navigationBar$$ExternalSyntheticLambda233 = new NavigationBar$$ExternalSyntheticLambda23(i2);
        navigationBar$$ExternalSyntheticLambda233.f$0 = this;
        VarHandle.storeStoreFence();
        imeSwitchButton.setOnClickListener(navigationBar$$ExternalSyntheticLambda233);
        updateScreenPinningGestures();
    }

    public final void reconfigureHomeLongClick() {
        View view = this.mView;
        if (view == null || ((NavigationBarView) view).getHomeButton().getCurrentView() == null) {
            return;
        }
        if (this.mHomeButtonLongPressDurationMs.isPresent() || this.mOverrideHomeButtonLongPressDurationMs.isPresent() || this.mOverrideHomeButtonLongPressSlopMultiplier.isPresent() || !this.mLongPressHomeEnabled) {
            ((NavigationBarView) this.mView).getHomeButton().getCurrentView().setLongClickable(false);
            ((NavigationBarView) this.mView).getHomeButton().getCurrentView().setHapticFeedbackEnabled(false);
            ((NavigationBarView) this.mView).getHomeButton().setOnLongClickListener(null);
            return;
        }
        ((NavigationBarView) this.mView).getHomeButton().getCurrentView().setLongClickable(true);
        ((NavigationBarView) this.mView).getHomeButton().getCurrentView().setHapticFeedbackEnabled(this.mHomeButtonLongPressHapticEnabled);
        ButtonDispatcher homeButton = ((NavigationBarView) this.mView).getHomeButton();
        NavigationBar$$ExternalSyntheticLambda5 navigationBar$$ExternalSyntheticLambda5 = new NavigationBar$$ExternalSyntheticLambda5(2);
        navigationBar$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        homeButton.setOnLongClickListener(navigationBar$$ExternalSyntheticLambda5);
    }

    public final void repositionNavigationBar(int i) {
        View view = this.mView;
        if (view == null || !((NavigationBarView) view).isAttachedToWindow()) {
            return;
        }
        prepareNavigationBarView();
        this.mWindowManager.updateViewLayout(this.mFrame, getBarLayoutParams(i));
    }

    public final void resetSecondaryHandle() {
        QuickswitchOrientedNavHandle quickswitchOrientedNavHandle = this.mOrientationHandle;
        if (quickswitchOrientedNavHandle != null) {
            quickswitchOrientedNavHandle.setVisibility(8);
        }
        View view = this.mView;
        if (view != null) {
            ((NavigationBarView) view).setVisibility(0);
        }
        logNavbarOrientation("resetSecondaryHandle");
        setOrientedHandleSamplingRegion(null);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setImeWindowStatus(int i, int i2, int i3, boolean z) {
        if (i != this.mDisplayId) {
            return;
        }
        int iUpdateNavbarFlagsFromIme = Utilities.updateNavbarFlagsFromIme(this.mNavbarFlags, i3, this.mNavBarHelper.isImeVisible(i2), z);
        if (iUpdateNavbarFlagsFromIme == this.mNavbarFlags) {
            return;
        }
        setNavbarFlags(iUpdateNavbarFlagsFromIme);
        if (this.mIsOnDefaultDisplay) {
            ((Optional) this.mCentralSurfacesOptionalLazy.get()).ifPresent(new NavigationBar$$ExternalSyntheticLambda4(1));
        } else {
            checkNavBarModes();
        }
        updateSystemUiStateFlags();
    }

    public void setLightBarController(LightBarController lightBarController) {
        this.mLightBarController = lightBarController;
        if (lightBarController != null) {
            ((LightBarControllerImpl) lightBarController).setNavigationBar(getBarTransitions().getLightTransitionsController());
        }
    }

    public void setNavigationBarLumaSamplingEnabled(boolean z) {
        RegionSamplingHelper regionSamplingHelper = this.mRegionSamplingHelper;
        if (z) {
            regionSamplingHelper.start(this.mSamplingBounds);
        } else {
            regionSamplingHelper.stop();
        }
    }

    public void setOrientedHandleSamplingRegion(Rect rect) {
        this.mOrientedHandleSamplingRegion = rect;
        this.mRegionSamplingHelper.updateSamplingRect();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setWindowState(int i, int i2, int i3) {
        if (i == this.mDisplayId && i2 == 2 && this.mNavigationBarWindowState != i3) {
            this.mNavigationBarWindowState = i3;
            updateSystemUiStateFlags();
            this.mShowOrientedHandleForImmersiveMode = i3 == 2;
            if (this.mOrientationHandle != null && this.mStartingQuickSwitchRotation != -1) {
                orientSecondaryHomeHandle();
            }
            setWindowVisible(isNavBarWindowVisible$1());
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showTransient(int i, int i2, boolean z) {
        if (i != this.mDisplayId || (WindowInsets.Type.navigationBars() & i2) == 0 || this.mTransientShown) {
            return;
        }
        this.mTransientShown = true;
        this.mTransientShownFromGestureOnSystemBar = z;
        handleTransientChanged();
    }

    public final void updateAccessibilityStateFlags() {
        NavBarHelper navBarHelper = this.mNavBarHelper;
        this.mLongPressHomeEnabled = navBarHelper.getLongPressHomeEnabled();
        if (this.mView != null) {
            long a11yButtonState = navBarHelper.getA11yButtonState();
            boolean z = (16 & a11yButtonState) != 0;
            boolean z2 = (a11yButtonState & 32) != 0;
            NavigationBarView navigationBarView = (NavigationBarView) this.mView;
            navigationBarView.getAccessibilityButton().setLongClickable(z2);
            navigationBarView.mContextualButtonGroup.setButtonVisibility(R.id.accessibility_button, z);
        }
        updateSystemUiStateFlags();
    }

    public final void updateScreenPinningGestures() {
        NavigationBar$$ExternalSyntheticLambda5 navigationBar$$ExternalSyntheticLambda5;
        View view = this.mView;
        if (view == null) {
            return;
        }
        ButtonDispatcher backButton = ((NavigationBarView) view).getBackButton();
        ButtonDispatcher recentsButton = ((NavigationBarView) this.mView).getRecentsButton();
        if (this.mScreenPinningActive) {
            if (((NavigationBarView) this.mView).getRecentsButton().getVisibility() == 0) {
                navigationBar$$ExternalSyntheticLambda5 = new NavigationBar$$ExternalSyntheticLambda5(0);
                navigationBar$$ExternalSyntheticLambda5.f$0 = this;
                VarHandle.storeStoreFence();
            } else {
                navigationBar$$ExternalSyntheticLambda5 = new NavigationBar$$ExternalSyntheticLambda5(3);
                navigationBar$$ExternalSyntheticLambda5.f$0 = this;
                VarHandle.storeStoreFence();
            }
            backButton.setOnLongClickListener(navigationBar$$ExternalSyntheticLambda5);
            NavigationBar$$ExternalSyntheticLambda5 navigationBar$$ExternalSyntheticLambda52 = new NavigationBar$$ExternalSyntheticLambda5(0);
            navigationBar$$ExternalSyntheticLambda52.f$0 = this;
            VarHandle.storeStoreFence();
            recentsButton.setOnLongClickListener(navigationBar$$ExternalSyntheticLambda52);
        } else {
            backButton.setOnLongClickListener(null);
            recentsButton.setOnLongClickListener(null);
        }
        backButton.setLongClickable(this.mScreenPinningActive);
        recentsButton.setLongClickable(this.mScreenPinningActive);
    }

    public final void updateSystemUiStateFlags() {
        long a11yButtonState = this.mNavBarHelper.getA11yButtonState();
        boolean z = (a11yButtonState & 16) != 0;
        boolean z2 = (a11yButtonState & 32) != 0;
        if (this.mDisplayId == 0) {
            this.mSysUiFlagsContainer.setFlag(16L, z).setFlag(32L, z2).setFlag(2L, !isNavBarWindowVisible$1()).setFlag(262144L, (this.mNavbarFlags & 2) != 0).setFlag(1048576L, (this.mNavbarFlags & 4) != 0).setFlag(68719476736L, (this.mNavbarFlags & 1) != 0).setFlag(131072L, this.mNavigationBarGestureEx.oplusAllowSystemGestureIgnoringBarVisibility()).commitUpdate();
            return;
        }
        Log.w("NavigationBar", "Ignoring flag update for mDisplayId: " + this.mDisplayId);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.NavigationBar$14, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass14 implements UserTracker.Callback {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            NavigationBar navigationBar = this.this$0;
            navigationBar.updateAccessibilityStateFlags();
            navigationBar.getNavigationBarEx().userSwitchedNavigationBarHeightInsets((NavigationBarView) navigationBar.mView, navigationBar.mFrame, navigationBar.mWindowManager, navigationBar.getBarLayoutParams(navigationBar.mContext.getResources().getConfiguration().windowConfiguration.getRotation()));
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }

    public static void updateButtonLocation(Region region, Map map, ButtonDispatcher buttonDispatcher, boolean z, boolean z2) {
        View currentView;
        if (buttonDispatcher == null || (currentView = buttonDispatcher.getCurrentView()) == null || buttonDispatcher.getVisibility() != 0) {
            return;
        }
        if (z2 && map.containsKey(currentView)) {
            region.op((Rect) map.get(currentView), Region.Op.UNION);
        } else {
            updateButtonLocation(region, currentView, z);
        }
    }
}
