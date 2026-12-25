package com.android.systemui.shade;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RenderEffect;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.MathUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.app.animation.InterpolatorsAndroidX;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.internal.os.BackgroundThread;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.util.LatencyTracker;
import com.android.keyguard.ActiveUnlockConfig;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusDoubleClickSleepEx;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusKeyguardStatusViewControllerEx;
import com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx;
import com.android.keyguard.OplusKeyguardUpdateMonitorEx;
import com.android.keyguard.OplusLegacyLockIconViewController;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.dagger.KeyguardStatusBarViewComponent;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DejankUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.brightness.data.repository.BrightnessMirrorShowingRepository;
import com.android.systemui.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.common.domain.interactor.SysUIStateDisplaysInteractor;
import com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingTouchHandlingView;
import com.android.systemui.doze.DozeLog;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpsysTableLogger;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.media.MediaSeedlingControlEx;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.model.StateChange;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.gestural.Utilities;
import com.android.systemui.notification.stackednotification.StackedNotificationEx;
import com.android.systemui.panelanimation.LevelPositionAlgorithm;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.panelanimation.qs.QSPanelOverScrollAnimationEx;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.qs.deprecated.PagedTileLayout$2$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.shade.NPVCDownEventState;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.shade.ShadeControllerImpl;
import com.android.systemui.shade.data.repository.FlingInfo;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.GestureRecorder;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.PulseExpansionHandler;
import com.android.systemui.statusbar.QsFrameTranslateController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.notification.AnimatableProperty;
import com.android.systemui.statusbar.notification.ConversationNotificationManager;
import com.android.systemui.statusbar.notification.DynamicPrivacyController;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.PropertyAnimator;
import com.android.systemui.statusbar.notification.ViewGroupFadeHelper;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt;
import com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx;
import com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor;
import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithm;
import com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithmEx;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewController;
import com.android.systemui.statusbar.phone.LockscreenGestureLogger;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.android.systemui.statusbar.phone.ShadeTouchableRegionManager;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.phone.TapAgainViewController;
import com.android.systemui.statusbar.phone.UnlockedScreenOffAnimationController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.RemoteInputViewExt;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.unfold.SysUIUnfoldComponent;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.JankUtils;
import com.android.systemui.util.SeparateModeHelper;
import com.android.systemui.util.Utils;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.notification.base.NotificationPanelViewExt;
import com.oplus.systemui.notification.headsup.OplusHeadsUp;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.shade.NotificationPanelViewControllerExImp;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplusos.keyguard.OplusLockIconViewController;
import com.oplusos.keyguard.wallpaper.OplusWallpaperSlideConfigHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.GlobalUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.PerformanceUtils;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPanelViewController implements ShadeSurface, Dumpable, BrightnessMirrorShowingInteractor {
    public boolean isFirstFrame;
    public final ShadeAccessibilityDelegate mAccessibilityDelegate;
    public final AccessibilityManager mAccessibilityManager;
    public final ActivityStarter mActivityStarter;
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public int mAmbientIndicationBottomPadding;
    public final AmbientState mAmbientState;
    public boolean mAnimateAfterExpanding;
    public boolean mAnimateNextPositionUpdate;
    public boolean mAnimatingOnDown;
    public int mBarState;
    public boolean mBlockClockDragDownFlag;
    public boolean mBlockingExpansionForCurrentTouch;
    public final BlurConfig mBlurConfig;
    public RenderEffect mBlurRenderEffect;
    public boolean mBouncerShowing;
    public final BrightnessMirrorShowingRepository mBrightnessMirrorShowingRepository;
    public String mCause;
    public CentralSurfaces mCentralSurfaces;

    @VisibleForTesting
    public KeyguardClockPositionAlgorithm mClockPositionAlgorithm;
    public final KeyguardClockPositionAlgorithm.Result mClockPositionResult;
    public boolean mCollapsedAndHeadsUpOnDown;
    public boolean mCollapsedOnDown;
    public final CommandQueue mCommandQueue;
    public final ConfigurationController mConfigurationController;
    public final ConfigurationListener mConfigurationListener;
    public final ConversationNotificationManager mConversationNotificationManager;
    public int mCurrentPanelState;
    public final NotificationShadeDepthController mDepthController;
    public final DeviceEntryFaceAuthInteractor mDeviceEntryFaceAuthInteractor;
    public final int mDisplayId;
    public int mDisplayLeftInset;
    public int mDisplayRightInset;
    public int mDisplayTopInset;
    public OplusDoubleClickSleepEx mDoubleClickSleep;
    public long mDownTime;
    public float mDownX;
    public float mDownY;
    public final DozeLog mDozeLog;
    public final DozeParameters mDozeParameters;
    public boolean mDozing;
    public boolean mDozingOnDown;
    public final DreamingToLockscreenTransitionViewModel mDreamingToLockscreenTransitionViewModel;
    public float mEmptyDragAmount;
    public float mExpandedFraction;
    public float mExpandedHeight;
    public boolean mExpanding;
    public boolean mExpandingFromHeadsUp;
    public float mExpansionDragDownAmountPx;
    public final NotificationPanelViewControllerEx mExt;
    public final FalsingCollector mFalsingCollector;
    public final FalsingManager mFalsingManager;
    public final NotificationPanelViewController$$ExternalSyntheticLambda11 mFalsingTapListener;
    public int mFixedDuration;
    public final FlingAnimationUtils mFlingAnimationUtils;
    public final FlingAnimationUtils mFlingAnimationUtilsClosing;
    public final FlingAnimationUtils mFlingAnimationUtilsDismissing;
    public final NotificationPanelViewController$$ExternalSyntheticLambda4 mFlingCollapseRunnable;
    public final FragmentService mFragmentService;
    public boolean mGestureWaitForTouchSlop;
    public final NotificationGutsManager mGutsManager;
    public boolean mHandlingPointerUp;
    public boolean mHasLayoutedSinceDown;
    public boolean mHasVibratedOnOpen;
    public boolean mHeadsUpAnimatingAway;
    public final NotificationPanelViewController$$ExternalSyntheticLambda4 mHeadsUpExistenceChangedRunnable;
    public int mHeadsUpInset;
    public HeadsUpManager mHeadsUpManager;
    public boolean mHeadsUpPinnedMode;
    public int mHeadsUpStartHeight;
    public HeadsUpTouchHelper mHeadsUpTouchHelper;
    public ValueAnimator mHeightAnimator;
    public Runnable mHideExpandedRunnable;
    public float mHintDistance;
    public boolean mIgnoreXTouchSlop;
    public float mInitialExpandX;
    public float mInitialExpandY;
    public float mInitialOffsetOnTouch;
    public float mInitialTouchExpandedFraction;
    public boolean mInitialTouchFromKeyguard;
    public int mInitialTouchMaxPanelHeight;
    public boolean mInstantExpanding;
    public final MutableStateFlow mIsBrightnessMirrorShowing;
    public boolean mIsExpandingOrCollapsing;
    public boolean mIsFlinging;
    public boolean mIsFullWidth;
    public boolean mIsGestureNavigation;
    public boolean mIsPanelCollapseOnQQS;
    public boolean mIsSpringBackAnimation;
    public boolean mIsTransoringToQS;
    public boolean mIsWidgetClick;
    public final KeyguardBypassController mKeyguardBypassController;
    public final KeyguardClockInteractor mKeyguardClockInteractor;
    public final KeyguardIndicationController mKeyguardIndicationController;
    public final KeyguardInteractor mKeyguardInteractor;
    public final KeyguardMediaController mKeyguardMediaController;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardStatusBarViewComponent.Factory mKeyguardStatusBarViewComponentFactory;
    public KeyguardStatusBarViewController mKeyguardStatusBarViewController;
    public final KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public final Optional mKeyguardUnfoldTransition;
    public final NPVCDownEventState.Buffer mLastDownEvents;
    public float mLastGesturedOverExpansion;
    public boolean mListenForHeadsUp;
    public final ILockScreenExtStateController mLockScreenExtStateController;
    public final LockscreenGestureLogger mLockscreenGestureLogger;
    public final LockscreenShadeTransitionController mLockscreenShadeTransitionController;
    public final OplusLockscreenShadeTransitionControllerEx mLockscreenShadeTransitionControllerEx;
    public final MSDLPlayer mMSDLPlayer;
    public final CoroutineDispatcher mMainDispatcher;
    public int mMaxOverscrollAmountForPulse;
    public final NotificationPanelViewController$$ExternalSyntheticLambda4 mMaybeHideExpandedRunnable;
    public final MediaDataManager mMediaDataManager;
    public final MediaHierarchyManager mMediaHierarchyManager;
    public final MediaSeedlingControlEx mMediaSeedlingControlEx;
    public final MetricsLogger mMetricsLogger;
    public float mMinFraction;
    public boolean mMotionAborted;
    public int mNavigationBarBottomHeight;
    public final NavigationBarController mNavigationBarController;
    public float mNextCollapseSpeedUpFactor;
    public boolean mNoticesClick;
    public NotificationsQuickSettingsContainer mNotificationContainerParent;
    public final NotificationListContainer mNotificationListContainer;
    public final NotificationPanelViewExt mNotificationPanelViewExt;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final NotificationStackScrollLayoutController mNotificationStackScrollLayoutController;
    public final boolean mNotificationsDragEnabled;
    public final NotificationsQSContainerController mNotificationsQSContainerController;
    public int mOldLayoutDirection;
    public int mOldPanelWidth;
    public final NotificationPanelViewController$$ExternalSyntheticLambda3 mOnEmptySpaceClickListener;
    public final ShadeHeadsUpChangedListener mOnHeadsUpChangedListener;
    public OpenCloseListener mOpenCloseListener;
    public final Lazy mOplusKeyguardBottomAreaControllerLazy;
    public final OplusKeyguardStatusViewControllerEx mOplusKeyguardStatusViewControllerEx;
    public final Lazy mOplusKeyguardUnlockAnimationController;
    public final OplusLockIconViewController mOplusLockIconViewController;
    public final Lazy mOplusPictorialEngineControllerExLazy;
    public float mOverExpansion;
    public final QSPanelOverScrollAnimationEx mOverScrollAnimationEx;
    public float mOverStretchAmount;
    public int mPanelAlpha;
    public final AnimatableProperty.AnonymousClass6 mPanelAlphaAnimator;
    public Runnable mPanelAlphaEndAction;
    public final AnimationProperties mPanelAlphaInPropertiesAnimator;
    public final AnimationProperties mPanelAlphaInPropertiesAnimatorEx;
    public final AnimationProperties mPanelAlphaOutPropertiesAnimator;
    public final AnimationProperties mPanelAlphaOutPropertiesAnimatorEx;
    public final PanelAnimationEx mPanelAnimationEx;
    public boolean mPanelClosedOnDown;
    public boolean mPanelClosedOrGoingCloseOnInterceptDown;
    public float mPanelFlingOvershootAmount;
    public final AnonymousClass10 mPanelTranslationYChangeListener;
    public boolean mPanelUpdateWhenAnimatorEnds;
    public final NotificationPanelViewController$$ExternalSyntheticLambda4 mPostCollapseRunnable;
    public final PowerInteractor mPowerInteractor;
    public final PulseExpansionHandler mPulseExpansionHandler;
    public boolean mPulsing;
    public final FlingAnimationUtils mQSFlingAnimationUtils;
    public final QuickSettingsControllerImpl mQsController;
    public Resources mResources;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public final ScrimController mScrimController;
    public final ShadeAnimationInteractor mShadeAnimationInteractor;
    public final Lazy mShadeDisplaysRepository;
    public final ShadeExpansionStateManager mShadeExpansionStateManager;
    public final ShadeFoldAnimatorImpl mShadeFoldAnimator;
    public final ShadeHeaderController mShadeHeaderController;
    public final ShadeHeadsUpTrackerImpl mShadeHeadsUpTracker;
    public final ShadeLogger mShadeLog;
    public final ShadeRepository mShadeRepository;
    public final ShadeTouchableRegionManager mShadeTouchableRegionManager;
    public final AnonymousClass9 mShadeViewStateProvider;
    public final SharedNotificationContainer mSharedNotificationContainer;
    public final SharedNotificationContainerInteractor mSharedNotificationContainerInteractor;
    public boolean mShouldTranslation;
    public boolean mShowIconsWhenExpanded;
    public float mSlopMultiplier;
    public boolean mSplitShadeEnabled;
    public int mSplitShadeFullTransitionDistance;
    public int mSplitShadeScrimTransitionDistance;
    public final SplitShadeStateController mSplitShadeStateController;
    public int mStackScrollerMeasuringPass;
    public int mStatusBarHeaderHeightKeyguard;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public long mStatusBarLongPressDowntime;
    public int mStatusBarMinHeight;
    public final IStatusBarService mStatusBarService;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public final StatusBarStateListener mStatusBarStateListener;
    public final SysUIStateDisplaysInteractor mSysUIStateDisplaysInteractor;
    public final SystemClock mSystemClock;
    public final TapAgainViewController mTapAgainViewController;

    @VisibleForTesting
    Set<Animator> mTestSetOfAnimatorsUsed;
    public int mThemeResId;
    public boolean mTouchAboveFalsingThreshold;
    public boolean mTouchDisabled;
    public float mTouchDownX;
    public float mTouchDownY;
    public final TouchHandler mTouchHandler;
    public int mTouchSlop;
    public boolean mTouchSlopExceeded;
    public boolean mTouchStartedInEmptyArea;
    public ExpandableNotificationRow mTrackedHeadsUpNotification;
    public final ArrayList mTrackingHeadsUpListeners;
    public int mTrackingPointer;
    public TrackingStartedListener mTrackingStartedListener;
    public final UnlockedScreenOffAnimationController mUnlockedScreenOffAnimationController;
    public boolean mUpdateFlingOnLayout;
    public float mUpdateFlingVelocity;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public boolean mUpwardsWhenThresholdReached;
    public boolean mUseExternalTouch;
    public final VelocityTracker mVelocityTracker;
    public final boolean mVibrateOnOpening;
    public final NotificationPanelView mView;
    public String mViewName;
    public final NotificationWakeUpCoordinator mWakeUpCoordinator;
    public final WindowRootViewBlurInteractor mWindowRootViewBlurInteractor;
    public static final boolean DEBUG_LOGCAT = Log.isLoggable("NotificationPanelView", 3);
    public static final int PANEL_ALPHA_OUT_DURATION = 120;
    public static final int PANEL_ALPHA_IN_DURATION = ThemeUtilsKt.OPACITY_55;
    public static final Rect M_DUMMY_DIRTY_RECT = new Rect(0, 0, 1, 1);
    public static final Rect EMPTY_RECT = new Rect();
    public static final boolean DISABLE_LONG_PRESS_EXPAND = Build.HARDWARE.equals("cutf_cvm");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationPanelViewController$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardFadingAwayChanged() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            notificationPanelViewController.updateExpandedHeightToMaxHeight();
            notificationPanelViewController.getExt().setKeyguardStyleClockVisibility(notificationPanelViewController.mStatusBarStateController.getState(), ((KeyguardStateControllerImpl) notificationPanelViewController.mKeyguardStateController).mKeyguardFadingAway, "NPVC.onKeyguardFadingAwayChanged");
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            ShadeAnimationInteractor shadeAnimationInteractor = notificationPanelViewController.mShadeAnimationInteractor;
            KeyguardStateController keyguardStateController = notificationPanelViewController.mKeyguardStateController;
            if (((KeyguardStateControllerImpl) keyguardStateController).mShowing && notificationPanelViewController.isLaunchingActivity$1()) {
                if (LogUtil.getNormalDebug()) {
                    boolean z = NotificationPanelViewController.DEBUG_LOGCAT;
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_NOTIFICATION, "NotificationPanelView", new StringBuilder("onKeyguardShowingChanged isShowing="), ((KeyguardStateControllerImpl) keyguardStateController).mShowing);
                }
                shadeAnimationInteractor.setIsLaunchingActivity(false, "NotificationPanelViewController.onKeyguardShowingChanged", false);
                shadeAnimationInteractor.setIsQsLaunchingActivity(false);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationPanelViewController$10, reason: invalid class name */
    public final class AnonymousClass10 implements PanelAnimationEx.PanelTranslationYChangeListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.panelanimation.PanelAnimationEx.PanelTranslationYChangeListener
        public final void onTranslationYChanged() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            PanelAnimationEx panelAnimationEx = notificationPanelViewController.mPanelAnimationEx;
            if (panelAnimationEx == null || !panelAnimationEx.getUseLayeredAnimation()) {
                return;
            }
            notificationPanelViewController.requestScrollerTopPaddingUpdate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationPanelViewController$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationPanelViewController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        private final void onViewDetachedFromWindow$com$android$systemui$shade$NotificationPanelViewController$2(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            switch (this.$r8$classId) {
                case 0:
                    NotificationPanelViewController notificationPanelViewController = this.this$0;
                    notificationPanelViewController.mViewName = notificationPanelViewController.mResources.getResourceName(notificationPanelViewController.mView.getId());
                    break;
                default:
                    NotificationPanelViewController notificationPanelViewController2 = this.this$0;
                    notificationPanelViewController2.mFragmentService.getFragmentHostManager(notificationPanelViewController2.mView).addTagListener(this.this$0.mQsController.getQsFragmentListener());
                    boolean zIsOplusLogic = this.this$0.mExt.isOplusLogic();
                    NotificationPanelViewController notificationPanelViewController3 = this.this$0;
                    StatusBarStateListener statusBarStateListener = notificationPanelViewController3.mStatusBarStateListener;
                    SysuiStatusBarStateController sysuiStatusBarStateController = notificationPanelViewController3.mStatusBarStateController;
                    if (zIsOplusLogic) {
                        ((StatusBarStateControllerImpl) sysuiStatusBarStateController).addCallback(statusBarStateListener, 4);
                    } else {
                        sysuiStatusBarStateController.addCallback(statusBarStateListener);
                    }
                    NotificationPanelViewController notificationPanelViewController4 = this.this$0;
                    notificationPanelViewController4.mStatusBarStateListener.onStateChanged(notificationPanelViewController4.mStatusBarStateController.getState(), true);
                    NotificationPanelViewController notificationPanelViewController5 = this.this$0;
                    notificationPanelViewController5.mConfigurationController.addCallback(notificationPanelViewController5.mConfigurationListener);
                    this.this$0.mConfigurationListener.onThemeChanged();
                    NotificationPanelViewController notificationPanelViewController6 = this.this$0;
                    notificationPanelViewController6.mFalsingManager.addTapListener(notificationPanelViewController6.mFalsingTapListener);
                    this.this$0.mKeyguardIndicationController.init();
                    PanelAnimationEx panelAnimationEx = this.this$0.mPanelAnimationEx;
                    if (panelAnimationEx != null) {
                        panelAnimationEx.getTranslationYValue().addCallback(this.this$0.mPanelTranslationYChangeListener);
                    }
                    OplusDoubleClickSleepEx oplusDoubleClickSleepEx = this.this$0.mDoubleClickSleep;
                    if (oplusDoubleClickSleepEx != null) {
                        oplusDoubleClickSleepEx.create();
                        break;
                    }
                    break;
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            switch (this.$r8$classId) {
                case 0:
                    break;
                default:
                    NotificationPanelViewController notificationPanelViewController = this.this$0;
                    notificationPanelViewController.mFragmentService.getFragmentHostManager(notificationPanelViewController.mView).removeTagListener(this.this$0.mQsController.getQsFragmentListener());
                    NotificationPanelViewController notificationPanelViewController2 = this.this$0;
                    notificationPanelViewController2.mStatusBarStateController.removeCallback(notificationPanelViewController2.mStatusBarStateListener);
                    NotificationPanelViewController notificationPanelViewController3 = this.this$0;
                    notificationPanelViewController3.mConfigurationController.removeCallback(notificationPanelViewController3.mConfigurationListener);
                    NotificationPanelViewController notificationPanelViewController4 = this.this$0;
                    notificationPanelViewController4.mFalsingManager.removeTapListener(notificationPanelViewController4.mFalsingTapListener);
                    PanelAnimationEx panelAnimationEx = this.this$0.mPanelAnimationEx;
                    if (panelAnimationEx != null) {
                        panelAnimationEx.getTranslationYValue().removeCallback(this.this$0.mPanelTranslationYChangeListener);
                    }
                    OplusDoubleClickSleepEx oplusDoubleClickSleepEx = this.this$0.mDoubleClickSleep;
                    if (oplusDoubleClickSleepEx != null) {
                        oplusDoubleClickSleepEx.destroy();
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationPanelViewController$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 implements ShadeStateListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.shade.ShadeStateListener
        public final void onNotificationPanelStateChanged(int i) {
            boolean z = NotificationPanelViewController.DEBUG_LOGCAT;
            PagedTileLayout$2$$ExternalSyntheticOutline0.m(i, "onNotificationPanelStateChanged: state=", LogUtil.TAG_COMMON, "NotificationPanelView");
            this.this$0.onPanelStateChanged$1(i);
        }

        @Override // com.android.systemui.shade.ShadeStateListener
        public final void onPanelStateChanged(int i) {
            boolean z = NotificationPanelViewController.DEBUG_LOGCAT;
            PagedTileLayout$2$$ExternalSyntheticOutline0.m(i, "onPanelStateChanged: state=", LogUtil.TAG_COMMON, "NotificationPanelView");
            this.this$0.mExt.onPanelStateChanged(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationPanelViewController$4, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass4 implements KeyguardUnlockAnimationController.KeyguardUnlockAnimationListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.keyguard.KeyguardUnlockAnimationController.KeyguardUnlockAnimationListener
        public final void onUnlockAnimationFinished() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            ((OplusKeyguardUnlockAnimationControllerEx) notificationPanelViewController.mOplusKeyguardUnlockAnimationController.get()).onUnlockAnimationFinished(notificationPanelViewController);
            notificationPanelViewController.mExt.unlockAnimationFinished();
            notificationPanelViewController.positionClockAndNotifications(true);
            ScrimController scrimController = notificationPanelViewController.mScrimController;
            scrimController.mAnimatingPanelExpansionOnUnlock = false;
            scrimController.applyAndDispatchState();
        }

        @Override // com.android.systemui.keyguard.KeyguardUnlockAnimationController.KeyguardUnlockAnimationListener
        public final void onUnlockAnimationStarted(boolean z, boolean z2) {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            KeyguardStateController keyguardStateController = notificationPanelViewController.mKeyguardStateController;
            notificationPanelViewController.mDepthController.setBlursDisabledForUnlock(notificationPanelViewController.isTracking());
            Lazy lazy = notificationPanelViewController.mOplusKeyguardUnlockAnimationController;
            ((OplusKeyguardUnlockAnimationControllerEx) lazy.get()).onUnlockAnimationStarted(notificationPanelViewController);
            if (!z || z2) {
                return;
            }
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
            boolean z3 = keyguardStateControllerImpl.mShowing && keyguardStateControllerImpl.mCanDismissLockScreen && !notificationPanelViewController.mStatusBarKeyguardViewManager.needsFullscreenBouncer();
            boolean zIsUnlockToLauncher = ((OplusKeyguardUnlockAnimationControllerEx) lazy.get()).isUnlockToLauncher();
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("unlockAnimationStarted: isFastUnlock=", " isUnlockToLauncher=", " isFlinging=", z3, zIsUnlockToLauncher);
            sbM.append(notificationPanelViewController.mIsFlinging);
            Log.d("NotificationPanelView", sbM.toString());
            if ((notificationPanelViewController.isTracking() || notificationPanelViewController.mIsFlinging) && !(z3 && zIsUnlockToLauncher)) {
                notificationPanelViewController.onTrackingStopped("unlockAnimationStarted", false);
                notificationPanelViewController.instantCollapse();
                return;
            }
            if (notificationPanelViewController.mIsFlinging) {
                keyguardStateControllerImpl.mFlingingToDismissKeyguard = false;
                keyguardStateControllerImpl.mFlingingToDismissKeyguardDuringSwipeGesture = false;
                keyguardStateControllerImpl.mSnappingKeyguardBackAfterSwipe = false;
            }
            ((OplusKeyguardUnlockAnimationControllerEx) lazy.get()).onUnlockAnimationStartedOld(notificationPanelViewController);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationPanelViewController$7, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass7 implements ViewTreeObserver.OnGlobalLayoutListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            if (!notificationPanelViewController.mInstantExpanding) {
                notificationPanelViewController.mView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                return;
            }
            if (notificationPanelViewController.mNotificationShadeWindowController.getWindowRootView().isVisibleToUser()) {
                this.this$0.mView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                NotificationPanelViewController notificationPanelViewController2 = this.this$0;
                if (notificationPanelViewController2.mAnimateAfterExpanding) {
                    notificationPanelViewController2.notifyExpandingStarted();
                    NotificationPanelViewController notificationPanelViewController3 = this.this$0;
                    notificationPanelViewController3.mQsController.beginJankMonitoring(notificationPanelViewController3.isFullyCollapsed());
                    this.this$0.fling("onGlobalLayout", 0.0f, true, false, 1.0f);
                } else {
                    notificationPanelViewController2.mExt.onExpandFractionNoAnimBefore();
                    this.this$0.setExpandedFraction(1.0f);
                    this.this$0.mExt.onExpandFractionNoAnimAfter();
                }
                this.this$0.mInstantExpanding = false;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationPanelViewController$9, reason: invalid class name */
    public final class AnonymousClass9 implements ShadeViewStateProvider {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.shade.ShadeViewStateProvider
        public float getLockscreenShadeDragProgress() {
            return this.this$0.mQsController.getLockscreenShadeDragProgress();
        }

        @Override // com.android.systemui.shade.ShadeViewStateProvider
        public float getPanelViewExpandedHeight() {
            return this.this$0.getExpandedHeight();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ConfigurationListener implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.updateResources();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            boolean z = NotificationPanelViewController.DEBUG_LOGCAT;
            notificationPanelViewController.debugLog("onDensityOrFontScaleChanged", new Object[0]);
            notificationPanelViewController.loadDimens();
            notificationPanelViewController.reInflateViews();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onLayoutDirectionChanged(boolean z) {
            boolean z2 = NotificationPanelViewController.DEBUG_LOGCAT;
            LogUtil.i(LogUtil.TAG_STATUSBAR, "NotificationPanelView", "onLayoutDirectionChanged");
            this.this$0.mExt.updateDirection();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            boolean z = NotificationPanelViewController.DEBUG_LOGCAT;
            notificationPanelViewController.debugLog("onThemeChanged", new Object[0]);
            int themeResId = notificationPanelViewController.mView.getContext().getThemeResId();
            LogUtil.i(LogUtil.TAG_STATUSBAR, "NotificationPanelView", Fragment$5$$ExternalSyntheticOutline0.m(new StringBuilder("mThemeResId is "), notificationPanelViewController.mThemeResId, themeResId, " themeResId is"));
            if (notificationPanelViewController.mThemeResId == themeResId) {
                return;
            }
            notificationPanelViewController.mThemeResId = themeResId;
            notificationPanelViewController.reInflateViews();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class HeadsUpNotificationViewControllerImpl implements HeadsUpTouchHelper.HeadsUpNotificationViewController {
        public HeadsUpNotificationViewControllerImpl() {
        }

        @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
        public int getSplitStatusBarHeight() {
            NotificationPanelViewController notificationPanelViewController = NotificationPanelViewController.this;
            return notificationPanelViewController.mExt.getSplitStatusBarHeight(true, notificationPanelViewController.mView.getResources());
        }

        @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
        public void setHeadsUpDraggingStartingHeight(int i) {
            NotificationPanelViewController.this.setHeadsUpDraggingStartingHeight(i);
        }

        @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
        public void setNoticesClick(boolean z) {
            NotificationPanelViewController.this.mNoticesClick = z;
        }

        @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
        public final void setTrackedHeadsUp(ExpandableNotificationRow expandableNotificationRow, String str) {
            if (expandableNotificationRow != null) {
                NotificationPanelViewController notificationPanelViewController = NotificationPanelViewController.this;
                ShadeHeadsUpTrackerImpl.m6657$$Nest$mupdateTrackingHeadsUp(notificationPanelViewController.mShadeHeadsUpTracker, expandableNotificationRow, str.concat(" => NPVC.HUNVCI.setTrackedHeadsUp"));
                notificationPanelViewController.mExpandingFromHeadsUp = true;
            }
        }

        @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
        public void setTrackingHeadsUpGroupBehaviorChild(boolean z) {
            NotificationPanelViewController.this.mExt.setTrackingHeadsUpGroupBehaviorChild(z);
        }

        @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
        public final void startExpand(float f, float f2, float f3) {
            NotificationPanelViewController.m6656$$Nest$mstartExpandMotion(NotificationPanelViewController.this, f, f2, true, f3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class NsslHeightChangedListener implements ExpandableView.OnHeightChangedListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.statusbar.notification.row.ExpandableView.OnHeightChangedListener
        public final void onHeightChanged(ExpandableView expandableView, boolean z, String str) {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            if (expandableView == null && notificationPanelViewController.mQsController.getExpanded()) {
                return;
            }
            if (z) {
                boolean z2 = NotificationPanelViewController.DEBUG_LOGCAT;
                notificationPanelViewController.mAnimateNextPositionUpdate = true;
            }
            ExpandableView firstChildNotGone = notificationPanelViewController.mNotificationStackScrollLayoutController.getFirstChildNotGone();
            ExpandableNotificationRow expandableNotificationRow = firstChildNotGone instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) firstChildNotGone : null;
            if (expandableNotificationRow != null && (expandableView == expandableNotificationRow || expandableNotificationRow.getNotificationParent() == expandableNotificationRow)) {
                notificationPanelViewController.requestScrollerTopPaddingUpdate();
            }
            notificationPanelViewController.updateExpandedHeightToMaxHeight();
        }

        @Override // com.android.systemui.statusbar.notification.row.ExpandableView.OnHeightChangedListener
        public final void onReset(ExpandableView expandableView) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ShadeAccessibilityDelegate extends View.AccessibilityDelegate {
        public ShadeAccessibilityDelegate() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD.getId() && i != AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP.getId()) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            NotificationPanelViewController.this.mStatusBarKeyguardViewManager.showPrimaryBouncer("NotificationPanelViewController#performAccessibilityAction", true);
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ShadeFoldAnimatorImpl implements ShadeFoldAnimator {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.shade.ShadeFoldAnimator
        public final void cancelFoldToAodAnimation() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            notificationPanelViewController.cancelAnimation();
            notificationPanelViewController.resetAlpha();
            notificationPanelViewController.resetTranslation();
        }

        @Override // com.android.systemui.shade.ShadeFoldAnimator
        public final void prepareFoldToAodAnimation() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            notificationPanelViewController.setDozing(true, false);
            NotificationPanelView notificationPanelView = notificationPanelViewController.mView;
            notificationPanelView.setTranslationX(-notificationPanelView.getResources().getDimensionPixelSize(R.dimen.below_clock_padding_start));
            notificationPanelView.setAlpha(0.0f);
        }

        @Override // com.android.systemui.shade.ShadeFoldAnimator
        public final void startFoldToAodAnimation(Runnable runnable, Runnable runnable2, Runnable runnable3) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ShadeHeadsUpChangedListener implements OnHeadsUpChangedListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpPinned(NotificationEntry notificationEntry) {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            if (notificationPanelViewController.isKeyguardShowing()) {
                return;
            }
            notificationPanelViewController.mNotificationStackScrollLayoutController.generateHeadsUpAnimation(notificationEntry, true);
        }

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpPinnedModeChanged(boolean z) {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = notificationPanelViewController.mNotificationStackScrollLayoutController;
            NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda4 = notificationPanelViewController.mHeadsUpExistenceChangedRunnable;
            if (z) {
                notificationPanelViewController$$ExternalSyntheticLambda4.run();
            } else {
                notificationPanelViewController.mExt.cancelHeadUpSpringBackAnimator(true);
                if (notificationStackScrollLayoutController.mView.mHeadsUpGoingAwayAnimationsAllowed) {
                    notificationPanelViewController.setHeadsUpAnimatingAway(true);
                    notificationStackScrollLayoutController.runAfterAnimationFinished$1(notificationPanelViewController$$ExternalSyntheticLambda4);
                } else {
                    notificationPanelViewController$$ExternalSyntheticLambda4.run();
                }
            }
            boolean z2 = NotificationPanelViewController.DEBUG_LOGCAT;
            notificationPanelViewController.updateGestureExclusionRect();
            notificationPanelViewController.mHeadsUpPinnedMode = z;
            notificationPanelViewController.updateVisibility$9();
        }

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpUnPinned(NotificationEntry notificationEntry) {
            ExpandableNotificationRow expandableNotificationRow;
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            if (!notificationPanelViewController.isFullyCollapsed() || (expandableNotificationRow = notificationEntry.row) == null || !expandableNotificationRow.mIsHeadsUp || notificationPanelViewController.isKeyguardShowing()) {
                return;
            }
            notificationPanelViewController.mNotificationStackScrollLayoutController.generateHeadsUpAnimation(notificationEntry, false);
            ExpandableNotificationRow expandableNotificationRow2 = notificationEntry.row;
            if (expandableNotificationRow2 != null) {
                expandableNotificationRow2.markHeadsUpSeen();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShadeHeadsUpTrackerImpl implements ShadeHeadsUpTracker {
        public /* synthetic */ NotificationPanelViewController this$0;

        /* renamed from: -$$Nest$mupdateTrackingHeadsUp, reason: not valid java name */
        public static void m6657$$Nest$mupdateTrackingHeadsUp(ShadeHeadsUpTrackerImpl shadeHeadsUpTrackerImpl, ExpandableNotificationRow expandableNotificationRow, String str) {
            NotificationPanelViewController notificationPanelViewController = shadeHeadsUpTrackerImpl.this$0;
            notificationPanelViewController.mTrackedHeadsUpNotification = expandableNotificationRow;
            for (int i = 0; i < notificationPanelViewController.mTrackingHeadsUpListeners.size(); i++) {
                ((BiConsumer) notificationPanelViewController.mTrackingHeadsUpListeners.get(i)).accept(expandableNotificationRow, str.concat(" => updateTrackingHeadsUp"));
            }
        }

        @Override // com.android.systemui.shade.ShadeHeadsUpTracker
        public final void addTrackingHeadsUpListener(BiConsumer biConsumer) {
            this.this$0.mTrackingHeadsUpListeners.add(biConsumer);
        }

        @Override // com.android.systemui.shade.ShadeHeadsUpTracker
        @Nullable
        public ExpandableNotificationRow getTrackedHeadsUpNotification() {
            return this.this$0.mTrackedHeadsUpNotification;
        }

        @Override // com.android.systemui.shade.ShadeHeadsUpTracker
        public final void removeTrackingHeadsUpListener(BiConsumer biConsumer) {
            this.this$0.mTrackingHeadsUpListeners.remove(biConsumer);
        }

        @Override // com.android.systemui.shade.ShadeHeadsUpTracker
        public void setHeadsUpAppearanceController(HeadsUpAppearanceController headsUpAppearanceController) {
            boolean z = NotificationPanelViewController.DEBUG_LOGCAT;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ShadeLayoutChangeListener implements View.OnLayoutChangeListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            DejankUtils.startDetectingBlockingIpcs("NVP#onLayout");
            this.this$0.updateExpandedHeightToMaxHeight();
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            int i9 = 1;
            notificationPanelViewController.mHasLayoutedSinceDown = true;
            int i10 = 0;
            if (notificationPanelViewController.mUpdateFlingOnLayout) {
                notificationPanelViewController.cancelHeightAnimator();
                NotificationPanelView notificationPanelView = notificationPanelViewController.mView;
                notificationPanelView.removeCallbacks(notificationPanelViewController.mFlingCollapseRunnable);
                notificationPanelView.removeCallbacks(notificationPanelViewController.mPostCollapseRunnable);
                NotificationPanelViewController notificationPanelViewController2 = this.this$0;
                notificationPanelViewController2.fling("onLayoutChange", notificationPanelViewController2.mUpdateFlingVelocity, true, false, 1.0f);
                NotificationPanelViewController notificationPanelViewController3 = this.this$0;
                notificationPanelViewController3.mUpdateFlingOnLayout = false;
                notificationPanelViewController3.mExt.removeRequestLayoutRunnable();
            }
            this.this$0.setIsFullWidth(false);
            int iUpdateHeightsOnShadeLayoutChange = this.this$0.mQsController.updateHeightsOnShadeLayoutChange();
            this.this$0.positionClockAndNotifications(false);
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0.mQsController;
            if (quickSettingsControllerImpl.getExpanded() && quickSettingsControllerImpl.mFullyExpanded) {
                quickSettingsControllerImpl.mExpansionHeight = quickSettingsControllerImpl.mMaxExpansionHeight;
                QuickSettingsControllerImpl.ExpansionHeightSetToMaxListener expansionHeightSetToMaxListener = quickSettingsControllerImpl.mExpansionHeightSetToMaxListener;
                if (expansionHeightSetToMaxListener != null) {
                    ((NotificationPanelViewController$$ExternalSyntheticLambda3) expansionHeightSetToMaxListener).onExpansionHeightSetToMax(true);
                }
                if (quickSettingsControllerImpl.getMaxExpansionHeight() != iUpdateHeightsOnShadeLayoutChange) {
                    int maxExpansionHeight = quickSettingsControllerImpl.getMaxExpansionHeight();
                    ValueAnimator valueAnimator = quickSettingsControllerImpl.mSizeChangeAnimator;
                    if (valueAnimator != null) {
                        iUpdateHeightsOnShadeLayoutChange = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        quickSettingsControllerImpl.mSizeChangeAnimator.cancel();
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iUpdateHeightsOnShadeLayoutChange, maxExpansionHeight);
                    quickSettingsControllerImpl.mSizeChangeAnimator = valueAnimatorOfInt;
                    valueAnimatorOfInt.setDuration(300L);
                    quickSettingsControllerImpl.mSizeChangeAnimator.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
                    ValueAnimator valueAnimator2 = quickSettingsControllerImpl.mSizeChangeAnimator;
                    QuickSettingsControllerImpl$$ExternalSyntheticLambda3 quickSettingsControllerImpl$$ExternalSyntheticLambda3 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda3(i9);
                    quickSettingsControllerImpl$$ExternalSyntheticLambda3.f$0 = quickSettingsControllerImpl;
                    VarHandle.storeStoreFence();
                    valueAnimator2.addUpdateListener(quickSettingsControllerImpl$$ExternalSyntheticLambda3);
                    quickSettingsControllerImpl.mSizeChangeAnimator.addListener(new QuickSettingsControllerImpl.AnonymousClass2(quickSettingsControllerImpl, i10));
                    quickSettingsControllerImpl.mSizeChangeAnimator.start();
                }
            } else if (quickSettingsControllerImpl.getExpanded() || quickSettingsControllerImpl.mExpansionAnimator != null) {
                quickSettingsControllerImpl.mShadeLog.v("onLayoutChange: qs expansion not set");
            } else {
                quickSettingsControllerImpl.setExpansionHeight(quickSettingsControllerImpl.getMinExpansionHeight() + quickSettingsControllerImpl.mLastOverscroll);
            }
            NotificationPanelViewController notificationPanelViewController4 = this.this$0;
            notificationPanelViewController4.updateExpandedHeight$1(notificationPanelViewController4.getExpandedHeight());
            NotificationPanelViewController notificationPanelViewController5 = this.this$0;
            if (notificationPanelViewController5.mBarState == 1) {
                notificationPanelViewController5.mKeyguardStatusBarViewController.updateViewState$1();
            }
            notificationPanelViewController5.mQsController.updateExpansion();
            this.this$0.updateHorizontalStackPosition();
            QuickSettingsControllerImpl quickSettingsControllerImpl2 = this.this$0.mQsController;
            if (quickSettingsControllerImpl2.mSizeChangeAnimator != null && quickSettingsControllerImpl2.isQsFragmentCreated()) {
                QS qs = quickSettingsControllerImpl2.mQs;
                qs.setHeightOverride(qs.getDesiredHeight());
            }
            this.this$0.updateMaxHeadsUpTranslation();
            this.this$0.updateGestureExclusionRect();
            DejankUtils.stopDetectingBlockingIpcs("NVP#onLayout");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class TouchHandler implements View.OnTouchListener, Gefingerpoken {
        public boolean mDownFlag;
        public long mLastInterceptDownTime;
        public long mLastTouchDownTime;
        public /* synthetic */ NotificationPanelViewController this$0;

        public final void dispatchCustomTouchEvent(MotionEvent motionEvent) {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            notificationPanelViewController.mNoticesClick = notificationPanelViewController.mExt.resetNoticesClick(notificationPanelViewController.mNotificationStackScrollLayoutController, motionEvent, notificationPanelViewController.mTrackingPointer, notificationPanelViewController.mNoticesClick);
            if (notificationPanelViewController.isOnKeyguard() && !notificationPanelViewController.mDozingOnDown && !notificationPanelViewController.mQsController.getExpanded() && !notificationPanelViewController.isFullyCollapsed() && notificationPanelViewController.isPanelExpanded() && !notificationPanelViewController.mNoticesClick && !notificationPanelViewController.mIsWidgetClick && !((CentralSurfacesImpl) notificationPanelViewController.mCentralSurfaces).mBouncerShowing && notificationPanelViewController.mDoubleClickSleep != null && !((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isInFingerViewArea((int) motionEvent.getX(), (int) motionEvent.getY())) {
                notificationPanelViewController.mDoubleClickSleep.onTouchEvent(motionEvent);
            }
            if (notificationPanelViewController.mStatusBarStateController.getState() == 0) {
                ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class)).gpuBoomForTouchEvent(motionEvent);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:147:0x028a  */
        /* JADX WARN: Removed duplicated region for block: B:162:0x02fb  */
        /* JADX WARN: Removed duplicated region for block: B:217:0x03fb  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0115  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean handleTouch(android.view.MotionEvent r14) {
            /*
                Method dump skipped, instructions count: 1511
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.TouchHandler.handleTouch(android.view.MotionEvent):boolean");
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            boolean z;
            int pointerId;
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            if (!notificationPanelViewController.mExt.shouldSendCancelEvent((ViewGroup) notificationPanelViewController.mView.getRootView(), motionEvent)) {
                if (this.this$0.mNotificationStackScrollLayoutController.getExt() != null && this.this$0.mNotificationStackScrollLayoutController.getExt().getSwipeFromSideEmpty()) {
                    if (LogUtil.getNormalDebug()) {
                        boolean z2 = NotificationPanelViewController.DEBUG_LOGCAT;
                        LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationPanelView", "return true for swipe from side empty");
                    }
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    if (this.this$0.mPanelAnimationEx != null && motionEvent.getDownTime() != this.mLastInterceptDownTime) {
                        this.this$0.mPanelAnimationEx.setBreakCollapse(false);
                        this.mLastInterceptDownTime = motionEvent.getDownTime();
                    }
                    this.this$0.mExt.resetZoomAnimationParams();
                }
                QS qs = this.this$0.mQsController.mQs;
                boolean zDisallowPanelTouches = qs != null ? qs.disallowPanelTouches() : false;
                NotificationPanelViewController notificationPanelViewController2 = this.this$0;
                ShadeLogger shadeLogger = notificationPanelViewController2.mShadeLog;
                if (zDisallowPanelTouches) {
                    shadeLogger.logMotionEvent(motionEvent, "NPVC not intercepting touch, panel touches disallowed");
                    return false;
                }
                if (notificationPanelViewController2.mScrimController.mOccludeAnimationPlaying) {
                    shadeLogger.v("NotificationPanelViewController MotionEvent intercepted when occlude anim playing");
                    return true;
                }
                if (((OplusKeyguardBottomAreaControllerEx) notificationPanelViewController2.mOplusKeyguardBottomAreaControllerLazy.get()).isEnterPictorialSlidePage()) {
                    this.this$0.mShadeLog.v("NotificationPanelViewController MotionEvent not intercepted: isEnterPictorialSlidePage");
                    return false;
                }
                if (((OplusLockscreenShadeTransitionControllerEx) DependencyEx.sDependency.getDependency(OplusLockscreenShadeTransitionControllerEx.class)).isAnimatingToExpand()) {
                    this.this$0.mShadeLog.logMotionEvent(motionEvent, "NPVC not intercepting touch, animating to lockscreen notification center");
                    return false;
                }
                boolean zIsAnimatingToCollapse = ((OplusLockscreenShadeTransitionControllerEx) DependencyEx.sDependency.getDependency(OplusLockscreenShadeTransitionControllerEx.class)).isAnimatingToCollapse();
                NotificationPanelViewController notificationPanelViewController3 = this.this$0;
                if (zIsAnimatingToCollapse) {
                    notificationPanelViewController3.mShadeLog.logMotionEvent(motionEvent, "NPVC not intercepting touch, animating to lockscreen");
                    return false;
                }
                NotificationPanelViewController.m6651$$Nest$minitDownStates(notificationPanelViewController3, motionEvent);
                NotificationPanelViewController notificationPanelViewController4 = this.this$0;
                if (((CentralSurfacesImpl) notificationPanelViewController4.mCentralSurfaces).mBouncerShowing) {
                    notificationPanelViewController4.mShadeLog.v("NotificationPanelViewController MotionEvent intercepted: bouncer is showing");
                    return true;
                }
                if (notificationPanelViewController4.mCommandQueue.panelsEnabled()) {
                    NotificationPanelViewController notificationPanelViewController5 = this.this$0;
                    if (notificationPanelViewController5.mNotificationStackScrollLayoutController.mLongPressedView == null && notificationPanelViewController5.mHeadsUpTouchHelper.onInterceptTouchEvent(motionEvent)) {
                        this.this$0.mMetricsLogger.count("panel_open", 1);
                        this.this$0.mMetricsLogger.count("panel_open_peek", 1);
                        this.this$0.mShadeLog.v("NotificationPanelViewController MotionEvent intercepted: HeadsUpTouchHelper");
                        return true;
                    }
                }
                NotificationPanelViewController notificationPanelViewController6 = this.this$0;
                if (!notificationPanelViewController6.mQsController.shouldQuickSettingsIntercept(notificationPanelViewController6.mDownX, notificationPanelViewController6.mDownY, 0.0f, motionEvent) && this.this$0.mPulseExpansionHandler.onInterceptTouchEvent(motionEvent)) {
                    this.this$0.mShadeLog.v("NotificationPanelViewController MotionEvent intercepted: PulseExpansionHandler");
                    return true;
                }
                if (!this.this$0.isFullyCollapsed() && this.this$0.mQsController.onIntercept(motionEvent)) {
                    this.this$0.debugLog("onQsIntercept true", new Object[0]);
                    this.this$0.mShadeLog.v("NotificationPanelViewController MotionEvent intercepted: QsIntercept");
                    return true;
                }
                boolean zOnIntercept = ((OplusKeyguardBottomAreaControllerEx) this.this$0.mOplusKeyguardBottomAreaControllerLazy.get()).onIntercept(motionEvent);
                NotificationPanelViewController notificationPanelViewController7 = this.this$0;
                if (zOnIntercept) {
                    notificationPanelViewController7.mShadeLog.v("NotificationPanelViewController MotionEvent intercepted: OplusKeyguardBottomArea Intercept");
                    return false;
                }
                if (notificationPanelViewController7.mExt.updateIsBeingDraggedOnTouchDown(motionEvent)) {
                    this.this$0.mShadeLog.v("NotificationPanelViewController MotionEvent : updateIsBeingDraggedOnTouchDown");
                }
                NotificationPanelViewController notificationPanelViewController8 = this.this$0;
                boolean z3 = notificationPanelViewController8.mNotificationsDragEnabled;
                boolean z4 = notificationPanelViewController8.mInstantExpanding;
                if (z4 || !z3 || notificationPanelViewController8.mTouchDisabled) {
                    notificationPanelViewController8.mShadeLog.logNotInterceptingTouchInstantExpanding(z4, !z3, notificationPanelViewController8.mTouchDisabled);
                    return false;
                }
                if (notificationPanelViewController8.mMotionAborted && motionEvent.getActionMasked() != 0) {
                    NotificationPanelViewController notificationPanelViewController9 = this.this$0;
                    notificationPanelViewController9.mShadeLog.logMotionEventStatusBarState(motionEvent, notificationPanelViewController9.mStatusBarStateController.getState(), "NPVC MotionEvent not intercepted: non-down action, motion was aborted");
                    return false;
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.this$0.mTrackingPointer);
                if (iFindPointerIndex < 0) {
                    this.this$0.mTrackingPointer = motionEvent.getPointerId(0);
                    iFindPointerIndex = 0;
                }
                float x = motionEvent.getX(iFindPointerIndex);
                float y = motionEvent.getY(iFindPointerIndex);
                boolean zCanCollapsePanelOnTouch = this.this$0.canCollapsePanelOnTouch();
                boolean zIsTrackpadThreeFingerSwipe = Utilities.isTrackpadThreeFingerSwipe(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    NotificationPanelViewController notificationPanelViewController10 = this.this$0;
                    notificationPanelViewController10.mIsWidgetClick = notificationPanelViewController10.mExt.resetWidgetClick(motionEvent);
                    NotificationPanelViewController notificationPanelViewController11 = this.this$0;
                    notificationPanelViewController11.mAnimatingOnDown = (notificationPanelViewController11.mHeightAnimator == null || notificationPanelViewController11.mIsSpringBackAnimation) ? false : true;
                    ((SystemClockImpl) notificationPanelViewController11.mSystemClock).getClass();
                    notificationPanelViewController11.mDownTime = android.os.SystemClock.uptimeMillis();
                    NotificationPanelViewController notificationPanelViewController12 = this.this$0;
                    notificationPanelViewController12.mPanelClosedOrGoingCloseOnInterceptDown = notificationPanelViewController12.isFullyCollapsed();
                    StringBuilder sb = new StringBuilder("onInterceptTouchEvent mAnimatingOnDown ");
                    sb.append(this.this$0.mAnimatingOnDown);
                    sb.append(" mClosing ");
                    sb.append(this.this$0.isClosing());
                    sb.append(" mIsSpringBackAnimation ");
                    ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_NOTIFICATION, "NotificationPanelView", sb, this.this$0.mIsSpringBackAnimation);
                    NotificationPanelViewController notificationPanelViewController13 = this.this$0;
                    if (notificationPanelViewController13.mAnimatingOnDown && notificationPanelViewController13.isClosing()) {
                        PanelAnimationEx panelAnimationEx = this.this$0.mPanelAnimationEx;
                        if (panelAnimationEx != null) {
                            panelAnimationEx.setBreakCollapse(true);
                        }
                        this.this$0.cancelHeightAnimator();
                        NotificationPanelViewController notificationPanelViewController14 = this.this$0;
                        notificationPanelViewController14.mTouchSlopExceeded = true;
                        notificationPanelViewController14.mPanelClosedOrGoingCloseOnInterceptDown = true;
                        notificationPanelViewController14.mShadeLog.v("NotificationPanelViewController MotionEvent intercepted: mAnimatingOnDown: true, isClosing(): true");
                        return true;
                    }
                    PanelAnimationEx panelAnimationEx2 = this.this$0.mPanelAnimationEx;
                    if (panelAnimationEx2 != null && panelAnimationEx2.isBreakCollapse()) {
                        LogUtil.i(LogUtil.TAG_NOTIFICATION, "NotificationPanelView", "onInterceptTouchEvent isBreakCollapse true");
                        return true;
                    }
                    if (!this.this$0.isTracking() || this.this$0.isFullyCollapsed()) {
                        NotificationPanelViewController notificationPanelViewController15 = this.this$0;
                        notificationPanelViewController15.mInitialExpandY = y;
                        notificationPanelViewController15.mInitialExpandX = x;
                        notificationPanelViewController15.mExt.setPreY(y);
                    } else {
                        this.this$0.mShadeLog.d("not setting mInitialExpandY in onInterceptTouch");
                    }
                    NotificationPanelViewController notificationPanelViewController16 = this.this$0;
                    NotificationStackScrollLayoutController notificationStackScrollLayoutController = notificationPanelViewController16.mNotificationStackScrollLayoutController;
                    float x2 = notificationPanelViewController16.mSharedNotificationContainer.getX() + notificationStackScrollLayoutController.getX();
                    notificationPanelViewController16.mTouchStartedInEmptyArea = !(!notificationStackScrollLayoutController.mView.isBelowLastNotification(x - x2, y) && x2 <= x && x <= notificationStackScrollLayoutController.getWidth() + x2);
                    NotificationPanelViewController notificationPanelViewController17 = this.this$0;
                    notificationPanelViewController17.mTouchSlopExceeded = false;
                    notificationPanelViewController17.mMotionAborted = false;
                    notificationPanelViewController17.setPanelClosedOnDown(notificationPanelViewController17.isFullyCollapsed());
                    NotificationPanelViewController notificationPanelViewController18 = this.this$0;
                    notificationPanelViewController18.mShadeLog.logPanelClosedOnDown("intercept down touch", notificationPanelViewController18.mPanelClosedOnDown, notificationPanelViewController18.mExpandedFraction);
                    NotificationPanelViewController notificationPanelViewController19 = this.this$0;
                    notificationPanelViewController19.mCollapsedAndHeadsUpOnDown = false;
                    notificationPanelViewController19.mHasLayoutedSinceDown = false;
                    notificationPanelViewController19.mUpdateFlingOnLayout = false;
                    notificationPanelViewController19.mTouchAboveFalsingThreshold = false;
                    NotificationPanelViewController.m6649$$Nest$maddMovement(notificationPanelViewController19, motionEvent);
                    this.this$0.mExt.onOneshotTouchEvent(motionEvent);
                    return false;
                }
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        NotificationPanelViewController notificationPanelViewController20 = this.this$0;
                        PanelAnimationEx panelAnimationEx3 = notificationPanelViewController20.mPanelAnimationEx;
                        if (panelAnimationEx3 == null || !panelAnimationEx3.isNotInterceptTouchEvent(notificationPanelViewController20.mNotificationStackScrollLayoutController)) {
                            NotificationPanelViewController notificationPanelViewController21 = this.this$0;
                            float f = y - notificationPanelViewController21.mInitialExpandY;
                            NotificationPanelViewController.m6649$$Nest$maddMovement(notificationPanelViewController21, motionEvent);
                            NotificationPanelViewController notificationPanelViewController22 = this.this$0;
                            boolean z5 = notificationPanelViewController22.mPanelClosedOnDown && !notificationPanelViewController22.mCollapsedAndHeadsUpOnDown;
                            if (zCanCollapsePanelOnTouch || notificationPanelViewController22.mTouchStartedInEmptyArea || z5 || (notificationPanelViewController22.mAnimatingOnDown && !SeparateModeHelper.INSTANCE.getSeparateMode())) {
                                float fAbs = Math.abs(f);
                                NotificationPanelViewController notificationPanelViewController23 = this.this$0;
                                int classification = motionEvent.getClassification();
                                int i = notificationPanelViewController23.mTouchSlop;
                                float f2 = classification == 1 ? i * notificationPanelViewController23.mSlopMultiplier : i;
                                double dAbs = Math.abs(x - this.this$0.mInitialExpandX);
                                NotificationPanelViewController notificationPanelViewController24 = this.this$0;
                                z = false;
                                if (notificationPanelViewController24.mTouchStartedInEmptyArea) {
                                    notificationPanelViewController24.mShadeLog.v("mTouchStartedInEmptyArea = true");
                                    dAbs *= Math.tan(OplusWallpaperSlideConfigHelper.getInstance().getCustomAngleInRadians());
                                }
                                if ((f < (-f2) || ((z5 || this.this$0.mAnimatingOnDown) && fAbs > f2)) && fAbs > dAbs) {
                                    this.this$0.cancelHeightAnimator();
                                    NotificationPanelViewController notificationPanelViewController25 = this.this$0;
                                    NotificationPanelViewController.m6656$$Nest$mstartExpandMotion(notificationPanelViewController25, x, y, true, notificationPanelViewController25.mExpandedHeight);
                                    StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("onInterceptTouchEvent true canCollapsePanel ", " mTouchStartedInEmptyArea ", zCanCollapsePanelOnTouch);
                                    KeyguardLogger$$ExternalSyntheticOutline0.m(" openShadeWithoutHun ", " mAnimatingOnDown ", sbM, this.this$0.mTouchStartedInEmptyArea, z5);
                                    sbM.append(this.this$0.mAnimatingOnDown);
                                    sbM.append(" mPanelClosedOnDown ");
                                    sbM.append(this.this$0.mPanelClosedOnDown);
                                    sbM.append(" mCollapsedAndHeadsUpOnDown ");
                                    ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_NOTIFICATION, "NotificationPanelView", sbM, this.this$0.mCollapsedAndHeadsUpOnDown);
                                    ShadeLogger shadeLogger2 = this.this$0.mShadeLog;
                                    StringBuilder sbM2 = RowView$$ExternalSyntheticOutline0.m("NotificationPanelViewController MotionEvent intercepted: startExpandMotion canCollapsePanel ", " mTouchStartedInEmptyArea ", zCanCollapsePanelOnTouch);
                                    KeyguardLogger$$ExternalSyntheticOutline0.m(" openShadeWithoutHun ", " mAnimatingOnDown ", sbM2, this.this$0.mTouchStartedInEmptyArea, z5);
                                    sbM2.append(this.this$0.mAnimatingOnDown);
                                    sbM2.append(" mPanelClosedOnDown ");
                                    sbM2.append(this.this$0.mPanelClosedOnDown);
                                    sbM2.append(" mCollapsedAndHeadsUpOnDown ");
                                    sbM2.append(this.this$0.mCollapsedAndHeadsUpOnDown);
                                    shadeLogger2.v(sbM2.toString());
                                    return true;
                                }
                            } else {
                                z = false;
                            }
                            boolean zIsScrolledToTop = this.this$0.mNotificationStackScrollLayoutController.mView.mScrollAdapter.isScrolledToTop();
                            boolean z6 = this.this$0.mInitialExpandY > ((OplusStackScrollAlgorithmEx) DependencyEx.sDependency.getDependency(OplusStackScrollAlgorithmEx.class)).calculateNotificationStackDrawStart(this.this$0.mNotificationStackScrollLayoutController.getView(), this.this$0.mAmbientState) ? true : z;
                            NotificationPanelViewController notificationPanelViewController26 = this.this$0;
                            PanelAnimationEx panelAnimationEx4 = notificationPanelViewController26.mPanelAnimationEx;
                            if (panelAnimationEx4 == null) {
                                return z;
                            }
                            float f3 = x - notificationPanelViewController26.mInitialExpandX;
                            float f4 = y - notificationPanelViewController26.mInitialExpandY;
                            int classification2 = motionEvent.getClassification();
                            int i2 = notificationPanelViewController26.mTouchSlop;
                            if (!panelAnimationEx4.isInterceptTouchEvent(f3, f4, classification2 == 1 ? i2 * notificationPanelViewController26.mSlopMultiplier : i2, zIsScrolledToTop, this.this$0.mNotificationStackScrollLayoutController, z6)) {
                                return z;
                            }
                            this.this$0.cancelHeightAnimator();
                            NotificationPanelViewController notificationPanelViewController27 = this.this$0;
                            NotificationPanelViewController.m6656$$Nest$mstartExpandMotion(notificationPanelViewController27, x, y, true, notificationPanelViewController27.mExpandedHeight);
                            this.this$0.mShadeLog.v("NotificationPanelViewController MotionEvent intercepted: startExpandMotion");
                            return true;
                        }
                    } else if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            NotificationPanelViewController notificationPanelViewController28 = this.this$0;
                            notificationPanelViewController28.mShadeLog.logMotionEventStatusBarState(motionEvent, notificationPanelViewController28.mStatusBarStateController.getState(), "onInterceptTouchEvent: pointer down action");
                            if (!zIsTrackpadThreeFingerSwipe && this.this$0.mStatusBarStateController.getState() == 1) {
                                NotificationPanelViewController notificationPanelViewController29 = this.this$0;
                                notificationPanelViewController29.mMotionAborted = true;
                                notificationPanelViewController29.mVelocityTracker.clear();
                                return false;
                            }
                        } else if (actionMasked == 6 && !zIsTrackpadThreeFingerSwipe && this.this$0.mTrackingPointer == (pointerId = motionEvent.getPointerId(motionEvent.getActionIndex()))) {
                            int i3 = motionEvent.getPointerId(0) != pointerId ? 0 : 1;
                            this.this$0.mTrackingPointer = motionEvent.getPointerId(i3);
                            this.this$0.mExt.onActionPointerUpdate(motionEvent.getY(i3), this.this$0.mInitialExpandY);
                            this.this$0.mInitialExpandX = motionEvent.getX(i3);
                            this.this$0.mInitialExpandY = motionEvent.getY(i3);
                            return false;
                        }
                    }
                }
                this.this$0.mVelocityTracker.clear();
                NotificationPanelViewController notificationPanelViewController30 = this.this$0;
                notificationPanelViewController30.mNoticesClick = false;
                notificationPanelViewController30.mIsWidgetClick = false;
                return false;
            }
            return false;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return onTouchEvent(motionEvent);
        }

        /* JADX WARN: Code restructure failed: missing block: B:99:0x01a4, code lost:
        
            if (((com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx) r10.this$0.mOplusKeyguardBottomAreaControllerLazy.get()).onTouchEvent(r11) != false) goto L100;
         */
        @Override // com.android.systemui.Gefingerpoken
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean onTouchEvent(android.view.MotionEvent r11) {
            /*
                Method dump skipped, instructions count: 746
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.TouchHandler.onTouchEvent(android.view.MotionEvent):boolean");
        }
    }

    public static /* synthetic */ void $r8$lambda$NKjDHD0r6nOlHgcztKF9uAro84M(NotificationPanelViewController notificationPanelViewController) {
        notificationPanelViewController.setHeadsUpAnimatingAway(false);
        notificationPanelViewController.updateExpansionAndVisibility("HeadsUpExistenceChangedRunnable");
    }

    public static void $r8$lambda$oU0iyU3glq5iNfEBMu7gToR1im8(NotificationPanelViewController notificationPanelViewController, float f, Boolean bool) {
        float fMin;
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = notificationPanelViewController.mExt;
        PanelAnimationEx panelAnimationEx = notificationPanelViewController.mPanelAnimationEx;
        QuickSettingsControllerImpl quickSettingsControllerImpl = notificationPanelViewController.mQsController;
        float maxPanelTransitionDistance = notificationPanelViewController.getMaxPanelTransitionDistance();
        if (notificationPanelViewController.mSplitShadeEnabled || notificationPanelViewController.mHeightAnimator == null) {
            notificationPanelViewController.mExpandedHeight = Math.min(f, maxPanelTransitionDistance);
        } else {
            notificationPanelViewController.mExpandedHeight = f;
        }
        if (panelAnimationEx != null && panelAnimationEx.isEndHeightAnimator(notificationPanelViewController.mExpandedHeight, notificationPanelViewController.isClosing())) {
            notificationPanelViewController.mExpandedHeight = 0.0f;
            ValueAnimator valueAnimator = notificationPanelViewController.mHeightAnimator;
            if (valueAnimator != null) {
                valueAnimator.end();
            }
        }
        float fCalculatePanelHeightExpanded = 1.0f;
        if (notificationPanelViewController.mSplitShadeEnabled) {
            fMin = Math.min(1.0f, maxPanelTransitionDistance == 0.0f ? 0.0f : notificationPanelViewController.mExpandedHeight / maxPanelTransitionDistance);
        } else {
            fMin = maxPanelTransitionDistance == 0.0f ? 0.0f : notificationPanelViewController.mExpandedHeight / maxPanelTransitionDistance;
        }
        quickSettingsControllerImpl.getQsExt().setIsPanelClosing(fMin < notificationPanelViewController.mExpandedFraction);
        notificationPanelViewController.mExpandedFraction = fMin;
        notificationPanelViewController.mShadeRepository.setLegacyShadeExpansion(fMin);
        panelAnimationEx.updatePanelAnimatorFraction(notificationPanelViewController.mExpandedFraction, bool.booleanValue(), notificationPanelViewController.isFirstFrame && (notificationPanelViewController.mPanelClosedOrGoingCloseOnInterceptDown || notificationPanelViewController.mPanelClosedOnDown), notificationPanelViewController.mVelocityTracker.getYVelocity());
        notificationPanelViewController.isFirstFrame = false;
        float f2 = notificationPanelViewController.mExpandedHeight;
        float f3 = notificationPanelViewController.mExpandedFraction;
        quickSettingsControllerImpl.mShadeExpandedHeight = f2;
        quickSettingsControllerImpl.mShadeExpandedFraction = f3;
        quickSettingsControllerImpl.mMediaHierarchyManager.setShadeExpandedFraction(f3);
        notificationPanelViewController.mExpansionDragDownAmountPx = f;
        quickSettingsControllerImpl.getQsExt().setExpandedFraction(notificationPanelViewController.mExpandedFraction);
        notificationPanelViewController.mAmbientState.setExpansionFraction(notificationPanelViewController.mExpandedFraction);
        float f4 = notificationPanelViewController.mExpandedHeight;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = notificationPanelViewController.mNotificationStackScrollLayoutController;
        if (f4 <= 0.0f) {
            notificationPanelViewController.mShadeLog.logExpansionChanged("onHeightUpdated: fully collapsed.", notificationPanelViewController.mExpandedFraction, notificationPanelViewController.isExpanded(), notificationPanelViewController.isTracking(), notificationPanelViewController.mExpansionDragDownAmountPx);
        } else if (notificationPanelViewController.isFullyExpanded()) {
            notificationPanelViewController.mShadeLog.logExpansionChanged("onHeightUpdated: fully expanded.", notificationPanelViewController.mExpandedFraction, notificationPanelViewController.isExpanded(), notificationPanelViewController.isTracking(), notificationPanelViewController.mExpansionDragDownAmountPx);
        }
        if (!quickSettingsControllerImpl.getExpanded() || quickSettingsControllerImpl.isExpandImmediate() || (notificationPanelViewController.mIsExpandingOrCollapsing && quickSettingsControllerImpl.getExpandedWhenExpandingStarted())) {
            if (notificationPanelViewController.mStackScrollerMeasuringPass > 2) {
                notificationPanelViewController.debugLog("Unstable notification panel height. Aborting.", new Object[0]);
            } else {
                notificationPanelViewController.positionClockAndNotifications(false);
            }
        }
        PanelAnimationEx panelAnimationEx2 = quickSettingsControllerImpl.mPanelAnimationEx;
        boolean z = !(panelAnimationEx2 != null && panelAnimationEx2.getUseLayeredAnimation() && ((NotificationPanelViewController) quickSettingsControllerImpl.mPanelViewControllerLazy.get()).isClosing()) && (quickSettingsControllerImpl.isExpandImmediate() || (quickSettingsControllerImpl.getExpanded() && !quickSettingsControllerImpl.isTracking() && quickSettingsControllerImpl.mExpansionAnimator == null && !quickSettingsControllerImpl.mExpansionFromOverscroll));
        boolean z2 = (notificationPanelViewController.mSplitShadeEnabled && ((Boolean) notificationPanelViewController.mHeadsUpManager.isTrackingHeadsUp().getValue()).booleanValue() && f4 <= ((float) notificationPanelViewController.mHeadsUpStartHeight)) ? false : true;
        if (z && z2) {
            if (notificationPanelViewController.mSplitShadeEnabled) {
                quickSettingsControllerImpl.updateMinHeight();
            } else if (notificationPanelViewController.isKeyguardShowing()) {
                fCalculatePanelHeightExpanded = f4 / notificationPanelViewController.getMaxPanelHeight();
            } else {
                float layoutMinHeight = notificationStackScrollLayoutController.getLayoutMinHeight() + notificationStackScrollLayoutController.getIntrinsicPadding();
                fCalculatePanelHeightExpanded = (f4 - layoutMinHeight) / (quickSettingsControllerImpl.calculatePanelHeightExpanded(notificationPanelViewController.mClockPositionResult.stackScrollerPadding) - layoutMinHeight);
            }
            float maxExpansionHeight = (fCalculatePanelHeightExpanded * (quickSettingsControllerImpl.getMaxExpansionHeight() - quickSettingsControllerImpl.getMinExpansionHeight())) + quickSettingsControllerImpl.getMinExpansionHeight();
            if (notificationPanelViewController.isKeyguardShowing()) {
                notificationPanelViewController.mPanelAnimationEx.expandedForKeyguardQsImmediate(maxExpansionHeight - notificationPanelViewController.getMinExpansionHeight(), false, "setExpansionHeight on keyguard", 0.0f, notificationPanelViewController.getMinExpansionHeight(), quickSettingsControllerImpl.getMaxExpansionHeight());
            }
            quickSettingsControllerImpl.setExpansionHeight(maxExpansionHeight);
        }
        notificationPanelViewController.updateExpandedHeight$1(f4);
        if (notificationPanelViewController.mBarState == 1) {
            notificationPanelViewController.mKeyguardStatusBarViewController.updateViewState$1();
        }
        quickSettingsControllerImpl.updateExpansion();
        notificationPanelViewControllerEx.updateNotificationScaleLevel();
        boolean zIsFullyCollapsed = notificationPanelViewController.isFullyCollapsed();
        boolean z3 = !zIsFullyCollapsed;
        if (notificationPanelViewController.isPanelExpanded() != z3) {
            notificationPanelViewController.setExpandedOrAwaitingInputTransfer(z3);
            panelAnimationEx.setCurShadeExpanded(z3);
            notificationPanelViewController.updateSystemUiStateFlags();
            if (zIsFullyCollapsed) {
                quickSettingsControllerImpl.closeQsCustomizer();
            }
            notificationPanelViewController.updateHorizontalStackPosition();
        }
        notificationPanelViewController.updateGestureExclusionRect();
        notificationPanelViewControllerEx.onHeightUpdatedExt(f4, quickSettingsControllerImpl, notificationPanelViewController.mSplitShadeEnabled);
        if (((KeyguardStateControllerImpl) notificationPanelViewController.mKeyguardStateController).mShowing && (notificationPanelViewController.isExpanded() || notificationPanelViewControllerEx.isKeepNpvWhenUnlockForOneshot())) {
            notificationPanelViewController.mShadeExpansionStateManager.onPanelExpansionChanged(notificationPanelViewController.mExpandedFraction, notificationPanelViewController.isExpanded(), notificationPanelViewController.isTracking(), "setExpandedHeightInternal", PanelType.NOTIFICATION_PANEL);
        } else {
            notificationPanelViewController.updateExpansionAndVisibility("setExpandedHeightInternal");
        }
    }

    /* renamed from: $r8$lambda$rvE9FThb0ys5pSU-Re4c0QQ3jpI, reason: not valid java name */
    public static /* synthetic */ void m6648$r8$lambda$rvE9FThb0ys5pSURe4c0QQ3jpI(NotificationPanelViewController notificationPanelViewController, float f, float f2, float f3, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        if (f > 0.0f || (f2 == 0.0f && f3 != 0.0f)) {
            notificationPanelViewController.setOverExpansionInternal(MathUtils.lerp(f3, notificationPanelViewController.mPanelFlingOvershootAmount * f, ((PathInterpolator) Interpolators.FAST_OUT_SLOW_IN).getInterpolation(valueAnimator.getAnimatedFraction())));
        }
        notificationPanelViewController.setExpandedHeightInternal(((Float) valueAnimator2.getAnimatedValue()).floatValue(), Boolean.FALSE);
    }

    /* renamed from: -$$Nest$maddMovement, reason: not valid java name */
    public static void m6649$$Nest$maddMovement(NotificationPanelViewController notificationPanelViewController, MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        notificationPanelViewController.mVelocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0183  */
    /* renamed from: -$$Nest$mendMotionEvent, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m6650$$Nest$mendMotionEvent(com.android.systemui.shade.NotificationPanelViewController r26, android.view.MotionEvent r27, float r28, float r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 757
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.m6650$$Nest$mendMotionEvent(com.android.systemui.shade.NotificationPanelViewController, android.view.MotionEvent, float, float, boolean):void");
    }

    /* renamed from: -$$Nest$minitDownStates, reason: not valid java name */
    public static void m6651$$Nest$minitDownStates(NotificationPanelViewController notificationPanelViewController, MotionEvent motionEvent) {
        QuickSettingsControllerImpl quickSettingsControllerImpl = notificationPanelViewController.mQsController;
        if (motionEvent.getActionMasked() == 0) {
            notificationPanelViewController.mDozingOnDown = notificationPanelViewController.mDozing;
            notificationPanelViewController.mDownX = motionEvent.getX();
            notificationPanelViewController.mDownY = motionEvent.getY();
            boolean zIsFullyCollapsed = notificationPanelViewController.isFullyCollapsed();
            notificationPanelViewController.mCollapsedOnDown = zIsFullyCollapsed;
            quickSettingsControllerImpl.setCollapsedOnDown(zIsFullyCollapsed);
            float f = notificationPanelViewController.mDownX;
            float f2 = notificationPanelViewController.mDownY;
            QuickSettingsControllerEx quickSettingsControllerEx = quickSettingsControllerImpl.mQsExt;
            notificationPanelViewController.mIsPanelCollapseOnQQS = (quickSettingsControllerImpl.mCollapsedOnDown || quickSettingsControllerImpl.mBarState == 1 || quickSettingsControllerImpl.getExpanded() || quickSettingsControllerEx.isOnLockscreenNtfCenter() || quickSettingsControllerEx.isCoveringOrCoveredQs() || f < quickSettingsControllerImpl.mQsFrame.getX() || f > quickSettingsControllerImpl.mQsFrame.getX() + ((float) quickSettingsControllerImpl.mQsFrame.getWidth()) || f2 > ((float) quickSettingsControllerImpl.mPanelExt.getQQSBottom())) ? false : true;
            notificationPanelViewController.mListenForHeadsUp = notificationPanelViewController.mCollapsedOnDown && notificationPanelViewController.mHeadsUpManager.hasPinnedHeadsUp();
            NPVCDownEventState.Buffer buffer = notificationPanelViewController.mLastDownEvents;
            long eventTime = motionEvent.getEventTime();
            float f3 = notificationPanelViewController.mDownX;
            float f4 = notificationPanelViewController.mDownY;
            boolean z = quickSettingsControllerImpl.mFullyExpanded;
            quickSettingsControllerImpl.mTouchAboveFalsingThreshold = z;
            buffer.insert(eventTime, f3, f4, z, notificationPanelViewController.mDozingOnDown, notificationPanelViewController.mCollapsedOnDown, notificationPanelViewController.mIsPanelCollapseOnQQS, notificationPanelViewController.mListenForHeadsUp);
        }
    }

    /* renamed from: -$$Nest$mspringBack, reason: not valid java name */
    public static void m6655$$Nest$mspringBack(NotificationPanelViewController notificationPanelViewController) {
        PanelAnimationEx panelAnimationEx;
        if (notificationPanelViewController.mOverExpansion == 0.0f || ((panelAnimationEx = notificationPanelViewController.mPanelAnimationEx) != null && panelAnimationEx.getUseLayeredAnimation())) {
            notificationPanelViewController.onFlingEnd(false);
            return;
        }
        notificationPanelViewController.mIsSpringBackAnimation = true;
        notificationPanelViewController.mAmbientState.getExt().setSpringBackAnimation(notificationPanelViewController.mIsSpringBackAnimation);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(notificationPanelViewController.mOverExpansion, 0.0f);
        NotificationPanelViewController$$ExternalSyntheticLambda33 notificationPanelViewController$$ExternalSyntheticLambda33 = new NotificationPanelViewController$$ExternalSyntheticLambda33();
        notificationPanelViewController$$ExternalSyntheticLambda33.f$0 = notificationPanelViewController;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(notificationPanelViewController$$ExternalSyntheticLambda33);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.shade.NotificationPanelViewController.8
            public boolean mCancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                NotificationPanelViewController notificationPanelViewController2 = NotificationPanelViewController.this;
                notificationPanelViewController2.mIsSpringBackAnimation = false;
                notificationPanelViewController2.mAmbientState.getExt().setSpringBackAnimation(NotificationPanelViewController.this.mIsSpringBackAnimation);
                NotificationPanelViewController.this.onFlingEnd(this.mCancelled);
            }
        });
        notificationPanelViewController.setAnimator(valueAnimatorOfFloat);
        valueAnimatorOfFloat.start();
    }

    /* renamed from: -$$Nest$mstartExpandMotion, reason: not valid java name */
    public static void m6656$$Nest$mstartExpandMotion(NotificationPanelViewController notificationPanelViewController, float f, float f2, boolean z, float f3) {
        notificationPanelViewController.mWindowRootViewBlurInteractor.setTrackingShadeMotion(true);
        if (!notificationPanelViewController.mHandlingPointerUp && !notificationPanelViewController.mStatusBarStateController.isDozing()) {
            notificationPanelViewController.mQsController.beginJankMonitoring(notificationPanelViewController.isFullyCollapsed());
        }
        notificationPanelViewController.mInitialOffsetOnTouch = f3;
        notificationPanelViewController.mInitialTouchExpandedFraction = notificationPanelViewController.mExpandedFraction;
        notificationPanelViewController.mInitialTouchMaxPanelHeight = notificationPanelViewController.getMaxPanelTransitionDistance();
        if (!notificationPanelViewController.isTracking() || notificationPanelViewController.isFullyCollapsed()) {
            notificationPanelViewController.mInitialExpandY = f2;
            notificationPanelViewController.mInitialExpandX = f;
            notificationPanelViewController.mExt.setPreY(f2);
        } else {
            notificationPanelViewController.mShadeLog.d("not setting mInitialExpandY in startExpandMotion");
        }
        notificationPanelViewController.mInitialTouchFromKeyguard = ((KeyguardStateControllerImpl) notificationPanelViewController.mKeyguardStateController).mShowing;
        if (z) {
            notificationPanelViewController.mTouchSlopExceeded = true;
            notificationPanelViewController.setExpandedHeight(notificationPanelViewController.mInitialOffsetOnTouch);
            notificationPanelViewController.onTrackingStarted$2();
        }
    }

    public NotificationPanelViewController(NotificationPanelView notificationPanelView, NotificationWakeUpCoordinator notificationWakeUpCoordinator, PulseExpansionHandler pulseExpansionHandler, DynamicPrivacyController dynamicPrivacyController, KeyguardBypassController keyguardBypassController, FalsingManager falsingManager, FalsingCollector falsingCollector, KeyguardStateController keyguardStateController, StatusBarStateController statusBarStateController, NotificationShadeWindowController notificationShadeWindowController, DozeLog dozeLog, DozeParameters dozeParameters, CommandQueue commandQueue, VibratorHelper vibratorHelper, LatencyTracker latencyTracker, AccessibilityManager accessibilityManager, int i, KeyguardUpdateMonitor keyguardUpdateMonitor, MetricsLogger metricsLogger, ShadeLogger shadeLogger, ConfigurationController configurationController, Provider provider, ShadeTouchableRegionManager shadeTouchableRegionManager, ConversationNotificationManager conversationNotificationManager, MediaHierarchyManager mediaHierarchyManager, StatusBarKeyguardViewManager statusBarKeyguardViewManager, NotificationGutsManager notificationGutsManager, NotificationsQSContainerController notificationsQSContainerController, NotificationStackScrollLayoutController notificationStackScrollLayoutController, KeyguardStatusBarViewComponent.Factory factory, LockscreenShadeTransitionController lockscreenShadeTransitionController, ScrimController scrimController, MediaDataManager mediaDataManager, NotificationShadeDepthController notificationShadeDepthController, AmbientState ambientState, KeyguardMediaController keyguardMediaController, TapAgainViewController tapAgainViewController, NavigationModeController navigationModeController, NavigationBarController navigationBarController, QuickSettingsControllerImpl quickSettingsControllerImpl, FragmentService fragmentService, IStatusBarService iStatusBarService, ShadeHeaderController shadeHeaderController, ScreenOffAnimationController screenOffAnimationController, LockscreenGestureLogger lockscreenGestureLogger, ShadeExpansionStateManager shadeExpansionStateManager, ShadeRepository shadeRepository, Optional<SysUIUnfoldComponent> optional, SysUiState sysUiState, SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor, KeyguardUnlockAnimationController keyguardUnlockAnimationController, KeyguardIndicationController keyguardIndicationController, NotificationListContainer notificationListContainer, UnlockedScreenOffAnimationController unlockedScreenOffAnimationController, SystemClock systemClock, KeyguardClockInteractor keyguardClockInteractor, AlternateBouncerInteractor alternateBouncerInteractor, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, CoroutineDispatcher coroutineDispatcher, KeyguardTransitionInteractor keyguardTransitionInteractor, DumpManager dumpManager, KeyguardTouchHandlingViewModel.Factory factory2, KeyguardInteractor keyguardInteractor, ActivityStarter activityStarter, SharedNotificationContainerInteractor sharedNotificationContainerInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, ShadeAnimationInteractor shadeAnimationInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, NotificationPanelViewControllerEx notificationPanelViewControllerEx, SplitShadeStateController splitShadeStateController, PowerInteractor powerInteractor, KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm, MSDLPlayer mSDLPlayer, BrightnessMirrorShowingRepository brightnessMirrorShowingRepository, BlurConfig blurConfig, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, PanelAnimationEx panelAnimationEx, MediaSeedlingControlEx mediaSeedlingControlEx, NotificationPanelViewExt notificationPanelViewExt, OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx, ILockScreenExtStateController iLockScreenExtStateController, OplusKeyguardStatusViewControllerEx oplusKeyguardStatusViewControllerEx, OplusLockIconViewController oplusLockIconViewController, SharedNotificationContainer sharedNotificationContainer, QSPanelOverScrollAnimationEx qSPanelOverScrollAnimationEx, Lazy lazy5, WindowRootViewBlurInteractor windowRootViewBlurInteractor) {
        ShadeHeadsUpChangedListener shadeHeadsUpChangedListener = new ShadeHeadsUpChangedListener();
        shadeHeadsUpChangedListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnHeadsUpChangedListener = shadeHeadsUpChangedListener;
        ConfigurationListener configurationListener = new ConfigurationListener();
        configurationListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = configurationListener;
        StatusBarStateListener statusBarStateListener = new StatusBarStateListener();
        statusBarStateListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateListener = statusBarStateListener;
        this.mView = null;
        int i2 = 0;
        this.mVelocityTracker = VelocityTracker.obtain(0);
        NotificationPanelViewController$$ExternalSyntheticLambda11 notificationPanelViewController$$ExternalSyntheticLambda11 = new NotificationPanelViewController$$ExternalSyntheticLambda11();
        notificationPanelViewController$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFalsingTapListener = notificationPanelViewController$$ExternalSyntheticLambda11;
        this.mAccessibilityDelegate = new ShadeAccessibilityDelegate();
        TouchHandler touchHandler = new TouchHandler();
        touchHandler.this$0 = this;
        touchHandler.mLastTouchDownTime = -1L;
        touchHandler.mLastInterceptDownTime = -1L;
        VarHandle.storeStoreFence();
        this.mTouchHandler = touchHandler;
        this.mStatusBarLongPressDowntime = -1L;
        this.mExpandedHeight = 0.0f;
        this.mDisplayTopInset = 0;
        this.mDisplayRightInset = 0;
        this.mDisplayLeftInset = 0;
        this.mClockPositionResult = new KeyguardClockPositionAlgorithm.Result();
        ShadeHeadsUpTrackerImpl shadeHeadsUpTrackerImpl = new ShadeHeadsUpTrackerImpl();
        shadeHeadsUpTrackerImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShadeHeadsUpTracker = shadeHeadsUpTrackerImpl;
        ShadeFoldAnimatorImpl shadeFoldAnimatorImpl = new ShadeFoldAnimatorImpl();
        shadeFoldAnimatorImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShadeFoldAnimator = shadeFoldAnimatorImpl;
        this.mTrackingHeadsUpListeners = new ArrayList();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.mIsBrightnessMirrorShowing = MutableStateFlow;
        int i3 = 1;
        NotificationPanelViewController$$ExternalSyntheticLambda2 notificationPanelViewController$$ExternalSyntheticLambda2 = new NotificationPanelViewController$$ExternalSyntheticLambda2(i3);
        notificationPanelViewController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        AnimatableProperty.AnonymousClass6 anonymousClass6From = AnimatableProperty.from("panelAlpha", notificationPanelViewController$$ExternalSyntheticLambda2, new NotificationPanelViewController$$ExternalSyntheticLambda19(i3), R.id.panel_alpha_animator_tag, R.id.panel_alpha_animator_start_tag, R.id.panel_alpha_animator_end_tag);
        this.mPanelAlphaAnimator = anonymousClass6From;
        AnimationProperties duration = new AnimationProperties().setDuration(PANEL_ALPHA_OUT_DURATION);
        duration.setCustomInterpolator(anonymousClass6From.getProperty(), Interpolators.ALPHA_OUT);
        this.mPanelAlphaOutPropertiesAnimator = duration;
        AnimationProperties duration2 = new AnimationProperties().setDuration(PANEL_ALPHA_IN_DURATION);
        NotificationPanelViewController$$ExternalSyntheticLambda5 notificationPanelViewController$$ExternalSyntheticLambda5 = new NotificationPanelViewController$$ExternalSyntheticLambda5(i3);
        notificationPanelViewController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        AnimationProperties animationEndAction = duration2.setAnimationEndAction(notificationPanelViewController$$ExternalSyntheticLambda5);
        animationEndAction.setCustomInterpolator(anonymousClass6From.getProperty(), Interpolators.ALPHA_IN);
        this.mPanelAlphaInPropertiesAnimator = animationEndAction;
        AnimationProperties duration3 = new AnimationProperties().setDuration(200L);
        Property property = anonymousClass6From.getProperty();
        PathInterpolator pathInterpolator = ScrimControllerEx.PANEL_TRANSITION_INTERPOLATOR;
        duration3.setCustomInterpolator(property, pathInterpolator);
        this.mPanelAlphaOutPropertiesAnimatorEx = duration3;
        AnimationProperties duration4 = new AnimationProperties().setDuration(200L);
        duration4.setCustomInterpolator(anonymousClass6From.getProperty(), pathInterpolator);
        int i4 = 2;
        NotificationPanelViewController$$ExternalSyntheticLambda5 notificationPanelViewController$$ExternalSyntheticLambda52 = new NotificationPanelViewController$$ExternalSyntheticLambda5(i4);
        notificationPanelViewController$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPanelAlphaInPropertiesAnimatorEx = duration4.setAnimationEndAction(notificationPanelViewController$$ExternalSyntheticLambda52);
        this.mCurrentPanelState = 0;
        this.mHasVibratedOnOpen = false;
        this.mFixedDuration = -1;
        this.mLastGesturedOverExpansion = -1.0f;
        this.mExpandedFraction = 0.0f;
        this.mIsTransoringToQS = false;
        this.mExpansionDragDownAmountPx = 0.0f;
        this.mNextCollapseSpeedUpFactor = 1.0f;
        this.mUseExternalTouch = false;
        this.mPanelClosedOrGoingCloseOnInterceptDown = true;
        this.mBlockClockDragDownFlag = false;
        this.mEmptyDragAmount = 0.0f;
        NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda4 = new NotificationPanelViewController$$ExternalSyntheticLambda4(i4);
        notificationPanelViewController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFlingCollapseRunnable = notificationPanelViewController$$ExternalSyntheticLambda4;
        NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda42 = new NotificationPanelViewController$$ExternalSyntheticLambda4(3);
        notificationPanelViewController$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHeadsUpExistenceChangedRunnable = notificationPanelViewController$$ExternalSyntheticLambda42;
        NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda43 = new NotificationPanelViewController$$ExternalSyntheticLambda4(4);
        notificationPanelViewController$$ExternalSyntheticLambda43.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMaybeHideExpandedRunnable = notificationPanelViewController$$ExternalSyntheticLambda43;
        this.mBlurRenderEffect = null;
        NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda44 = new NotificationPanelViewController$$ExternalSyntheticLambda4(5);
        notificationPanelViewController$$ExternalSyntheticLambda44.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPostCollapseRunnable = notificationPanelViewController$$ExternalSyntheticLambda44;
        this.mAmbientIndicationBottomPadding = 0;
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        anonymousClass9.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShadeViewStateProvider = anonymousClass9;
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPanelTranslationYChangeListener = anonymousClass10;
        this.mBlurConfig = blurConfig;
        this.mWindowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.mExt = notificationPanelViewControllerEx;
        notificationPanelViewControllerEx.bind$1(this);
        this.mOplusKeyguardBottomAreaControllerLazy = lazy2;
        this.mOplusKeyguardUnlockAnimationController = lazy3;
        this.mPanelAnimationEx = panelAnimationEx;
        this.mOverScrollAnimationEx = qSPanelOverScrollAnimationEx;
        this.mMediaSeedlingControlEx = mediaSeedlingControlEx;
        this.mNotificationPanelViewExt = notificationPanelViewExt;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass1);
        this.mAmbientState = ambientState;
        this.mView = notificationPanelView;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.mLockscreenGestureLogger = lockscreenGestureLogger;
        this.mShadeExpansionStateManager = shadeExpansionStateManager;
        this.mShadeRepository = shadeRepository;
        this.mShadeAnimationInteractor = shadeAnimationInteractor;
        this.mShadeLog = shadeLogger;
        this.mGutsManager = notificationGutsManager;
        this.mDreamingToLockscreenTransitionViewModel = dreamingToLockscreenTransitionViewModel;
        this.mKeyguardTransitionInteractor = keyguardTransitionInteractor;
        this.mSharedNotificationContainerInteractor = sharedNotificationContainerInteractor;
        this.mKeyguardInteractor = keyguardInteractor;
        this.mPowerInteractor = powerInteractor;
        this.mClockPositionAlgorithm = keyguardClockPositionAlgorithm;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i2);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.addOnAttachStateChangeListener(anonymousClass2);
        ShadeLayoutChangeListener shadeLayoutChangeListener = new ShadeLayoutChangeListener();
        shadeLayoutChangeListener.this$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.addOnLayoutChangeListener(shadeLayoutChangeListener);
        notificationPanelView.setOnTouchListener(getTouchHandler());
        this.mResources = notificationPanelView.getResources();
        this.mKeyguardStateController = keyguardStateController;
        this.mQsController = quickSettingsControllerImpl;
        NotificationPanelViewController$$ExternalSyntheticLambda3 notificationPanelViewController$$ExternalSyntheticLambda3 = new NotificationPanelViewController$$ExternalSyntheticLambda3();
        notificationPanelViewController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnEmptySpaceClickListener = notificationPanelViewController$$ExternalSyntheticLambda3;
        this.mKeyguardIndicationController = keyguardIndicationController;
        this.mStatusBarStateController = (SysuiStatusBarStateController) statusBarStateController;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        FlingAnimationUtils.Builder builder = (FlingAnimationUtils.Builder) provider.get();
        this.mFlingAnimationUtils = builder.reset().setMaxLengthSeconds(0.6f).setSpeedUpFactor(0.6f).build();
        this.mQSFlingAnimationUtils = builder.reset().setMaxLengthSeconds(0.4f).build();
        this.mFlingAnimationUtilsClosing = builder.reset().setMaxLengthSeconds(0.5f).setSpeedUpFactor(0.6f).build();
        this.mFlingAnimationUtilsDismissing = builder.reset().setMaxLengthSeconds(0.5f).setSpeedUpFactor(0.6f).setX2(0.6f).setY2(0.84f).build();
        this.mFalsingManager = falsingManager;
        this.mDozeLog = dozeLog;
        this.mNotificationsDragEnabled = this.mResources.getBoolean(R.bool.config_enableNotificationShadeDrag);
        this.mMSDLPlayer = mSDLPlayer;
        this.mVibrateOnOpening = this.mResources.getBoolean(R.bool.config_vibrateOnIconAnimation);
        this.mShadeTouchableRegionManager = shadeTouchableRegionManager;
        this.mSystemClock = systemClock;
        this.mKeyguardMediaController = keyguardMediaController;
        this.mMetricsLogger = metricsLogger;
        this.mConfigurationController = configurationController;
        this.mMediaHierarchyManager = mediaHierarchyManager;
        this.mNotificationsQSContainerController = notificationsQSContainerController;
        this.mNotificationListContainer = notificationListContainer;
        this.mNavigationBarController = navigationBarController;
        notificationsQSContainerController.init();
        this.mNotificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.mKeyguardStatusBarViewComponentFactory = factory;
        this.mDepthController = notificationShadeDepthController;
        this.mFragmentService = fragmentService;
        this.mStatusBarService = iStatusBarService;
        this.mSplitShadeStateController = splitShadeStateController;
        this.mSplitShadeEnabled = splitShadeStateController.shouldUseSplitNotificationShade(this.mResources);
        notificationPanelView.setWillNotDraw(true);
        this.mShadeHeaderController = shadeHeaderController;
        this.mFalsingCollector = falsingCollector;
        this.mWakeUpCoordinator = notificationWakeUpCoordinator;
        this.mMainDispatcher = coroutineDispatcher;
        this.mAccessibilityManager = accessibilityManager;
        notificationPanelView.getRootView().setAccessibilityPaneTitle(determineAccessibilityPaneTitle());
        setAlpha(255, false);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationPanelView", "constructor alpha:255");
        }
        this.mCommandQueue = commandQueue;
        this.mDisplayId = i;
        this.mPulseExpansionHandler = pulseExpansionHandler;
        this.mDozeParameters = dozeParameters;
        this.mScrimController = scrimController;
        this.mMediaDataManager = mediaDataManager;
        this.mTapAgainViewController = tapAgainViewController;
        this.mThemeResId = notificationPanelView.getContext().getThemeResId();
        this.mSysUIStateDisplaysInteractor = sysUIStateDisplaysInteractor;
        this.mShadeDisplaysRepository = lazy5;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        this.mLockscreenShadeTransitionController = lockscreenShadeTransitionController;
        this.mLockscreenShadeTransitionControllerEx = oplusLockscreenShadeTransitionControllerEx;
        this.mLockScreenExtStateController = iLockScreenExtStateController;
        this.mOplusKeyguardStatusViewControllerEx = oplusKeyguardStatusViewControllerEx;
        this.mOplusLockIconViewController = oplusLockIconViewController;
        this.mSharedNotificationContainer = sharedNotificationContainer;
        NotificationPanelViewController$$ExternalSyntheticLambda12 notificationPanelViewController$$ExternalSyntheticLambda12 = new NotificationPanelViewController$$ExternalSyntheticLambda12();
        notificationPanelViewController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        dynamicPrivacyController.mListeners.add(notificationPanelViewController$$ExternalSyntheticLambda12);
        NotificationPanelViewController$$ExternalSyntheticLambda3 notificationPanelViewController$$ExternalSyntheticLambda32 = new NotificationPanelViewController$$ExternalSyntheticLambda3();
        notificationPanelViewController$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        quickSettingsControllerImpl.setExpansionHeightListener(notificationPanelViewController$$ExternalSyntheticLambda32);
        NotificationPanelViewController$$ExternalSyntheticLambda3 notificationPanelViewController$$ExternalSyntheticLambda33 = new NotificationPanelViewController$$ExternalSyntheticLambda3();
        notificationPanelViewController$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        quickSettingsControllerImpl.setApplyClippingImmediatelyListener(notificationPanelViewController$$ExternalSyntheticLambda33);
        NotificationPanelViewController$$ExternalSyntheticLambda3 notificationPanelViewController$$ExternalSyntheticLambda34 = new NotificationPanelViewController$$ExternalSyntheticLambda3();
        notificationPanelViewController$$ExternalSyntheticLambda34.f$0 = this;
        VarHandle.storeStoreFence();
        quickSettingsControllerImpl.setFlingQsWithoutClickListener(notificationPanelViewController$$ExternalSyntheticLambda34);
        NotificationPanelViewController$$ExternalSyntheticLambda3 notificationPanelViewController$$ExternalSyntheticLambda35 = new NotificationPanelViewController$$ExternalSyntheticLambda3();
        notificationPanelViewController$$ExternalSyntheticLambda35.f$0 = this;
        VarHandle.storeStoreFence();
        quickSettingsControllerImpl.setExpansionHeightSetToMaxListener(notificationPanelViewController$$ExternalSyntheticLambda35);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        shadeExpansionStateManager.addStateListener(anonymousClass3);
        this.mConversationNotificationManager = conversationNotificationManager;
        this.mScreenOffAnimationController = screenOffAnimationController;
        this.mUnlockedScreenOffAnimationController = unlockedScreenOffAnimationController;
        this.mLastDownEvents = new NPVCDownEventState.Buffer();
        this.mDeviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        NotificationPanelViewController$$ExternalSyntheticLambda17 notificationPanelViewController$$ExternalSyntheticLambda17 = new NotificationPanelViewController$$ExternalSyntheticLambda17();
        notificationPanelViewController$$ExternalSyntheticLambda17.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsGestureNavigation = QuickStepContract.isGesturalMode(navigationModeController.addListener(notificationPanelViewController$$ExternalSyntheticLambda17));
        notificationPanelView.setBackgroundColor(0);
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.addOnAttachStateChangeListener(anonymousClass22);
        if (notificationPanelView.isAttachedToWindow()) {
            anonymousClass22.onViewAttachedToWindow(notificationPanelView);
        }
        NotificationPanelViewController$$ExternalSyntheticLambda18 notificationPanelViewController$$ExternalSyntheticLambda18 = new NotificationPanelViewController$$ExternalSyntheticLambda18();
        notificationPanelViewController$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.setOnApplyWindowInsetsListener(notificationPanelViewController$$ExternalSyntheticLambda18);
        this.mKeyguardUnfoldTransition = optional.map(new NotificationPanelViewController$$ExternalSyntheticLambda19(i2));
        this.mKeyguardClockInteractor = keyguardClockInteractor;
        UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = (UdfpsAccessibilityOverlayOverlappingTouchHandlingView) notificationPanelView.requireViewById(R.id.keyguard_long_press);
        NotificationPanelViewController$$ExternalSyntheticLambda20 notificationPanelViewController$$ExternalSyntheticLambda20 = new NotificationPanelViewController$$ExternalSyntheticLambda20();
        notificationPanelViewController$$ExternalSyntheticLambda20.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardTouchViewBinder.bind(udfpsAccessibilityOverlayOverlappingTouchHandlingView, factory2, notificationPanelViewController$$ExternalSyntheticLambda20, falsingManager);
        this.mActivityStarter = activityStarter;
        this.mBrightnessMirrorShowingRepository = brightnessMirrorShowingRepository;
        MutableStateFlow.setValue((Boolean) brightnessMirrorShowingRepository.isShowing().getValue());
        onFinishInflate();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        keyguardUnlockAnimationController.addKeyguardUnlockAnimationListener(anonymousClass4);
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        this.mOplusPictorialEngineControllerExLazy = lazy;
        lazy.get();
        dumpManager.registerDumpable(this);
        notificationPanelViewControllerEx.init(notificationPanelView);
    }

    private float getOpeningHeight() {
        return this.mNotificationStackScrollLayoutController.getOpeningHeight();
    }

    private int getShadeDisplayId() {
        return ((Integer) ((ShadeDisplaysRepository) this.mShadeDisplaysRepository.get()).getPendingDisplayId().getValue()).intValue();
    }

    private ShadeExpansionStateManager getShadeExpansionStateManager() {
        return this.mShadeExpansionStateManager;
    }

    private WakefulnessModel getWakefulness() {
        return (WakefulnessModel) this.mPowerInteractor.getDetailedWakefulness().getValue();
    }

    public static boolean isTwoFingerSwipeTrackpadEvent(MotionEvent motionEvent) {
        return motionEvent.getSource() == 8194 && motionEvent.getToolType(0) == 1 && motionEvent.getClassification() == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlphaInternal(float f) {
        this.mKeyguardInteractor.setPanelAlpha(f / 255.0f);
        this.mView.setPanelAlphaInternal(f);
    }

    private void setAnimator(ValueAnimator valueAnimator) {
        Set<Animator> set = this.mTestSetOfAnimatorsUsed;
        if (set != null && valueAnimator != null) {
            set.add(valueAnimator);
        }
        this.mHeightAnimator = valueAnimator;
        if (valueAnimator == null && this.mPanelUpdateWhenAnimatorEnds) {
            this.mPanelUpdateWhenAnimatorEnds = false;
            updateExpandedHeightToMaxHeight();
        }
    }

    private void setClosingWithAlphaFadeout(boolean z) {
        this.mExt.hideQsPopup(z);
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        if (z || !((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutController.getView().mExt).shouldHoldNoOverlappingRendering()) {
            notificationStackScrollLayoutController.mView.mForceNoOverlappingRendering = z;
        }
    }

    private void setExpandedOrAwaitingInputTransfer(boolean z) {
        this.mShadeRepository.setLegacyExpandedOrAwaitingInputTransfer(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeadsUpAnimatingAway(boolean z) {
        this.mHeadsUpAnimatingAway = z;
        this.mNotificationStackScrollLayoutController.setHeadsUpAnimatingAway(z);
        updateVisibility$9();
    }

    private void setHeadsUpManager(HeadsUpManager headsUpManager) {
        HeadsUpManager paneViewHeadsUpManager = ((OplusHeadsUp) DependencyEx.sDependency.getDependency(OplusHeadsUp.class)).getPaneViewHeadsUpManager(headsUpManager);
        this.mHeadsUpManager = paneViewHeadsUpManager;
        boolean z = NotificationExtFlag.OPLUS_HEADSUP;
        if (!z) {
            paneViewHeadsUpManager.addListener(this.mOnHeadsUpChangedListener);
        }
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        if (z) {
            this.mHeadsUpTouchHelper = ((OplusHeadsUp) DependencyEx.sDependency.getDependency(OplusHeadsUp.class)).createHeadsUpTouchHelper(headsUpManager, this.mStatusBarService, notificationStackScrollLayoutController.getHeadsUpCallback(), new HeadsUpNotificationViewControllerImpl());
        } else {
            this.mHeadsUpTouchHelper = new HeadsUpTouchHelper(headsUpManager, this.mStatusBarService, notificationStackScrollLayoutController.getHeadsUpCallback(), new HeadsUpNotificationViewControllerImpl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsFullWidth(boolean z) {
        this.mIsFullWidth = z;
        this.mScrimController.setClipsQsScrim(z);
        this.mNotificationStackScrollLayoutController.setIsFullWidth(z);
        this.mQsController.setNotificationPanelFullWidth(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListening(boolean z) {
        this.mQsController.setListening(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOverExpansionInternal(float f) {
        this.mLastGesturedOverExpansion = -1.0f;
        setOverExpansion(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPanelClosedOnDown(boolean z) {
        this.mPanelClosedOnDown = z;
        GlobalUtils.panelClosedOnDown = z;
    }

    private void setPanelScrimMinFraction(float f) {
        this.mMinFraction = f;
        this.mDepthController.setPanelPullDownMinFraction(f);
        this.mScrimController.setPanelScrimMinFraction(this.mMinFraction);
    }

    private void setShowShelfOnly(boolean z) {
        this.mNotificationStackScrollLayoutController.setShouldShowShelfOnly(z && !this.mSplitShadeEnabled);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final void animateCollapseQs(boolean z) {
        if (this.mSplitShadeEnabled) {
            collapse(1.0f, true, false);
            return;
        }
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        ValueAnimator valueAnimator = quickSettingsControllerImpl.mExpansionAnimator;
        if (valueAnimator != null) {
            if (!quickSettingsControllerImpl.mAnimatorExpand) {
                return;
            }
            float f = quickSettingsControllerImpl.mExpansionHeight;
            valueAnimator.cancel();
            quickSettingsControllerImpl.setExpansionHeight(f);
        }
        quickSettingsControllerImpl.flingQs(0.0f, z ? 2 : 1, null, false);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void blockExpansionForCurrentTouch() {
        this.mBlockingExpansionForCurrentTouch = isTracking();
    }

    public final int calculatePanelHeightShade() {
        int i = this.mBarState;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        if (i == 1 && this.mKeyguardBypassController.getBypassEnabled()) {
            return notificationStackScrollLayoutController.getHeight();
        }
        int iEnsurePanelMaxHeight = getExt().ensurePanelMaxHeight(notificationStackScrollLayoutController.getHeight() - notificationStackScrollLayoutController.getEmptyBottomMargin(), this.mSplitShadeEnabled);
        return this.mBarState == 1 ? Math.max(iEnsurePanelMaxHeight, notificationStackScrollLayoutController.getIntrinsicContentHeight()) : iEnsurePanelMaxHeight;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final boolean canBeCollapsed$1() {
        return !(isFullyCollapsed() || isTracking() || isClosing()) || this.mIsTransoringToQS;
    }

    @VisibleForTesting
    public boolean canCollapsePanelOnTouch() {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl.getExpanded() || this.mBarState != 1) {
            boolean zIsAnimRunning = this.mLockscreenShadeTransitionControllerEx.isAnimRunning();
            NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView.mScrollAdapter.this$0;
            if (notificationStackScrollLayout.getOwnScrollY() < notificationStackScrollLayout.getScrollRange() || zIsAnimRunning) {
                if (this.mSplitShadeEnabled) {
                    return false;
                }
                if (!quickSettingsControllerImpl.getExpanded() && !this.mIsPanelCollapseOnQQS) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void cancelAnimation() {
        this.mView.animate().cancel();
    }

    @VisibleForTesting
    public void cancelHeightAnimator() {
        ValueAnimator valueAnimator = this.mHeightAnimator;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                this.mPanelUpdateWhenAnimatorEnds = false;
            }
            this.mHeightAnimator.cancel();
        }
        endClosing$1();
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void cancelPendingCollapse() {
        this.mView.removeCallbacks(this.mMaybeHideExpandedRunnable);
    }

    public final void closeQsIfPossible() {
        boolean z = isShadeFullyExpanded() || isExpandingOrCollapsing();
        if (this.mSplitShadeEnabled && z) {
            return;
        }
        this.mQsController.closeQs();
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.ShadeViewController
    public final void collapse(boolean z, float f, String str) {
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("collapse canBeCollapsed() ");
            sb.append(canBeCollapsed$1());
            sb.append(" cause ");
            sb.append(str);
            sb.append(" delayed ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, "NotificationPanelView", sb, z);
        }
        GlobalUtils.panelClosedOnDown = false;
        if (canBeCollapsed$1()) {
            if (this.mQsController.getExpanded()) {
                this.mQsController.setExpandImmediate(true);
                setShowShelfOnly(true);
            }
            debugLog("collapse: %s", this);
            if (canBeCollapsed$1()) {
                cancelHeightAnimator();
                notifyExpandingStarted();
                setClosing(true);
                this.mUpdateFlingOnLayout = false;
                if (!z) {
                    fling(str, 0.0f, false, false, f);
                } else {
                    this.mNextCollapseSpeedUpFactor = f;
                    this.mView.postDelayed(this.mFlingCollapseRunnable, 120L);
                }
            }
        }
    }

    public final void collapseNotifPanelWithoutAnimate() {
        LogUtil.i(LogUtil.TAG_QS, "NotificationPanelView", "collapseNotifPanelWithoutAnimate");
        this.mIsTransoringToQS = true;
        if (isTracking()) {
            onTrackingStopped("collapseNotifPanelWithoutAnimate", false);
        }
        this.mFixedDuration = 0;
        collapse(false, 1.0f, "collapseWithDuration");
        this.mFixedDuration = -1;
        ((LevelPositionAlgorithm) DependencyEx.sDependency.getDependency(LevelPositionAlgorithm.class)).releaseAlgorithm(0.0f);
        this.mIsTransoringToQS = false;
    }

    public final ValueAnimator createHeightAnimator(float f, float f2, float f3) {
        float f4 = this.mOverExpansion;
        ValueAnimator heightAnimator = this.mPanelAnimationEx.getHeightAnimator(this.mExpandedHeight, f, f3, this, this.mFixedDuration);
        Set<Animator> set = this.mTestSetOfAnimatorsUsed;
        if (set != null && heightAnimator != null) {
            set.add(heightAnimator);
        }
        NotificationPanelViewController$$ExternalSyntheticLambda9 notificationPanelViewController$$ExternalSyntheticLambda9 = new NotificationPanelViewController$$ExternalSyntheticLambda9();
        notificationPanelViewController$$ExternalSyntheticLambda9.f$0 = this;
        notificationPanelViewController$$ExternalSyntheticLambda9.f$1 = f2;
        notificationPanelViewController$$ExternalSyntheticLambda9.f$2 = f;
        notificationPanelViewController$$ExternalSyntheticLambda9.f$3 = f4;
        notificationPanelViewController$$ExternalSyntheticLambda9.f$4 = heightAnimator;
        VarHandle.storeStoreFence();
        heightAnimator.addUpdateListener(notificationPanelViewController$$ExternalSyntheticLambda9);
        return heightAnimator;
    }

    public final void debugLog(String str, Object... objArr) {
        if (DEBUG_LOGCAT) {
            Log.d("NotificationPanelView", (this.mViewName != null ? DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), this.mViewName, IssueRecordingState.TAG_TITLE_DELIMITER) : "").concat(String.format(str, objArr)));
        }
    }

    public final String determineAccessibilityPaneTitle() {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl != null && quickSettingsControllerImpl.isCustomizing()) {
            return this.mResources.getString(R.string.accessibility_desc_quick_settings_edit);
        }
        if (quickSettingsControllerImpl == null || quickSettingsControllerImpl.getExpansionHeight() == 0.0f || !quickSettingsControllerImpl.getFullyExpanded()) {
            int i = this.mBarState;
            Resources resources = this.mResources;
            return i == 1 ? resources.getString(R.string.accessibility_desc_lock_screen) : resources.getString(R.string.accessibility_desc_notification_shade);
        }
        boolean z = this.mSplitShadeEnabled;
        Resources resources2 = this.mResources;
        return z ? resources2.getString(R.string.accessibility_desc_qs_notification_shade) : resources2.getString(R.string.accessibility_desc_quick_settings);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("NotificationPanelView:");
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.increaseIndent();
        printWriterAsIndenting.print("gestureExclusionRect=");
        Region regionCalculateTouchableRegion = this.mShadeTouchableRegionManager.calculateTouchableRegion();
        Rect bounds = (!isFullyCollapsed() || regionCalculateTouchableRegion == null) ? null : regionCalculateTouchableRegion.getBounds();
        if (bounds == null) {
            bounds = EMPTY_RECT;
        }
        printWriterAsIndenting.println(bounds);
        printWriterAsIndenting.print("isClosing()=");
        printWriterAsIndenting.println(isClosing());
        printWriterAsIndenting.print("isPanelExpanded()=");
        printWriterAsIndenting.println(isPanelExpanded());
        printWriterAsIndenting.print("isTracking()=");
        printWriterAsIndenting.println(isTracking());
        printWriterAsIndenting.print("mAllowExpandForSmallExpansion=");
        printWriterAsIndenting.println(false);
        printWriterAsIndenting.print("mAnimateAfterExpanding=");
        printWriterAsIndenting.println(this.mAnimateAfterExpanding);
        printWriterAsIndenting.print("mAnimateNextPositionUpdate=");
        printWriterAsIndenting.println(this.mAnimateNextPositionUpdate);
        printWriterAsIndenting.print("mAnimatingOnDown=");
        printWriterAsIndenting.println(this.mAnimatingOnDown);
        printWriterAsIndenting.print("mBarState=");
        printWriterAsIndenting.println(this.mBarState);
        printWriterAsIndenting.print("mBlockingExpansionForCurrentTouch=");
        printWriterAsIndenting.println(this.mBlockingExpansionForCurrentTouch);
        printWriterAsIndenting.print("mBouncerShowing=");
        printWriterAsIndenting.println(this.mBouncerShowing);
        printWriterAsIndenting.print("mCollapsedAndHeadsUpOnDown=");
        printWriterAsIndenting.println(this.mCollapsedAndHeadsUpOnDown);
        printWriterAsIndenting.print("mCollapsedOnDown=");
        printWriterAsIndenting.println(this.mCollapsedOnDown);
        printWriterAsIndenting.print("mDisplayLeftInset=");
        printWriterAsIndenting.println(this.mDisplayLeftInset);
        printWriterAsIndenting.print("mDisplayRightInset=");
        printWriterAsIndenting.println(this.mDisplayRightInset);
        printWriterAsIndenting.print("mDisplayTopInset=");
        printWriterAsIndenting.println(this.mDisplayTopInset);
        printWriterAsIndenting.print("mDownTime=");
        printWriterAsIndenting.println(this.mDownTime);
        printWriterAsIndenting.print("mDownX=");
        printWriterAsIndenting.println(this.mDownX);
        printWriterAsIndenting.print("mDownY=");
        printWriterAsIndenting.println(this.mDownY);
        printWriterAsIndenting.print("mExpandLatencyTracking=");
        printWriterAsIndenting.println(false);
        printWriterAsIndenting.print("mExpandedFraction=");
        printWriterAsIndenting.println(this.mExpandedFraction);
        printWriterAsIndenting.print("mExpandedHeight=");
        printWriterAsIndenting.println(this.mExpandedHeight);
        printWriterAsIndenting.print("mExpansionDragDownAmountPx=");
        printWriterAsIndenting.println(this.mExpansionDragDownAmountPx);
        printWriterAsIndenting.print("mExpanding=");
        printWriterAsIndenting.println(this.mExpanding);
        printWriterAsIndenting.print("mExpandingFromHeadsUp=");
        printWriterAsIndenting.println(this.mExpandingFromHeadsUp);
        printWriterAsIndenting.print("mExpectingSynthesizedDown=");
        printWriterAsIndenting.println(false);
        printWriterAsIndenting.print("mFixedDuration=");
        printWriterAsIndenting.println(this.mFixedDuration);
        printWriterAsIndenting.print("mGestureWaitForTouchSlop=");
        printWriterAsIndenting.println(this.mGestureWaitForTouchSlop);
        printWriterAsIndenting.print("mHasLayoutedSinceDown=");
        printWriterAsIndenting.println(this.mHasLayoutedSinceDown);
        printWriterAsIndenting.print("mHasVibratedOnOpen=");
        printWriterAsIndenting.println(this.mHasVibratedOnOpen);
        printWriterAsIndenting.print("mHeadsUpAnimatingAway=");
        printWriterAsIndenting.println(this.mHeadsUpAnimatingAway);
        printWriterAsIndenting.print("mHeadsUpInset=");
        printWriterAsIndenting.println(this.mHeadsUpInset);
        printWriterAsIndenting.print("mHeadsUpPinnedMode=");
        printWriterAsIndenting.println(this.mHeadsUpPinnedMode);
        printWriterAsIndenting.print("mHintDistance=");
        printWriterAsIndenting.println(this.mHintDistance);
        printWriterAsIndenting.print("mIgnoreXTouchSlop=");
        printWriterAsIndenting.println(this.mIgnoreXTouchSlop);
        printWriterAsIndenting.print("mInitialExpandX=");
        printWriterAsIndenting.println(this.mInitialExpandX);
        printWriterAsIndenting.print("mInitialExpandY=");
        printWriterAsIndenting.println(this.mInitialExpandY);
        printWriterAsIndenting.print("mInitialOffsetOnTouch=");
        printWriterAsIndenting.println(this.mInitialOffsetOnTouch);
        printWriterAsIndenting.print("mInitialTouchFromKeyguard=");
        printWriterAsIndenting.println(this.mInitialTouchFromKeyguard);
        printWriterAsIndenting.print("mInterpolatedDarkAmount=");
        printWriterAsIndenting.println(0.0f);
        printWriterAsIndenting.print("mIsExpandingOrCollapsing=");
        printWriterAsIndenting.println(this.mIsExpandingOrCollapsing);
        printWriterAsIndenting.print("mIsFlinging=");
        printWriterAsIndenting.println(this.mIsFlinging);
        printWriterAsIndenting.print("mIsFullWidth=");
        printWriterAsIndenting.println(this.mIsFullWidth);
        printWriterAsIndenting.print("mIsLaunchAnimationRunning=");
        printWriterAsIndenting.println(isLaunchingActivity$1());
        printWriterAsIndenting.print("mIsPanelCollapseOnQQS=");
        printWriterAsIndenting.println(this.mIsPanelCollapseOnQQS);
        printWriterAsIndenting.print("mIsSpringBackAnimation=");
        printWriterAsIndenting.println(this.mIsSpringBackAnimation);
        printWriterAsIndenting.print("mIsGestureNavigation=");
        printWriterAsIndenting.println(this.mIsGestureNavigation);
        printWriterAsIndenting.print("mLastEventSynthesizedDown=");
        printWriterAsIndenting.println(false);
        printWriterAsIndenting.print("mLastGesturedOverExpansion=");
        printWriterAsIndenting.println(this.mLastGesturedOverExpansion);
        printWriterAsIndenting.print("mLinearDarkAmount=");
        printWriterAsIndenting.println(0.0f);
        printWriterAsIndenting.print("mListenForHeadsUp=");
        printWriterAsIndenting.println(this.mListenForHeadsUp);
        printWriterAsIndenting.print("mMinFraction=");
        printWriterAsIndenting.println(this.mMinFraction);
        printWriterAsIndenting.print("mNavigationBarBottomHeight=");
        printWriterAsIndenting.println(this.mNavigationBarBottomHeight);
        printWriterAsIndenting.print("mMotionAborted=");
        printWriterAsIndenting.println(this.mMotionAborted);
        printWriterAsIndenting.print("mOldLayoutDirection=");
        printWriterAsIndenting.println(this.mOldLayoutDirection);
        printWriterAsIndenting.print("mOverExpansion=");
        printWriterAsIndenting.println(this.mOverExpansion);
        printWriterAsIndenting.print("mOverStretchAmount=");
        printWriterAsIndenting.println(this.mOverStretchAmount);
        printWriterAsIndenting.print("mPanelAlpha=");
        printWriterAsIndenting.println(this.mPanelAlpha);
        printWriterAsIndenting.print("mPanelClosedOnDown=");
        printWriterAsIndenting.println(this.mPanelClosedOnDown);
        printWriterAsIndenting.print("mPanelFlingOvershootAmount=");
        printWriterAsIndenting.println(this.mPanelFlingOvershootAmount);
        printWriterAsIndenting.print("mPanelUpdateWhenAnimatorEnds=");
        printWriterAsIndenting.println(this.mPanelUpdateWhenAnimatorEnds);
        printWriterAsIndenting.print("mPulsing=");
        printWriterAsIndenting.println(this.mPulsing);
        printWriterAsIndenting.print("mShowIconsWhenExpanded=");
        printWriterAsIndenting.println(this.mShowIconsWhenExpanded);
        printWriterAsIndenting.print("mSlopMultiplier=");
        printWriterAsIndenting.println(this.mSlopMultiplier);
        printWriterAsIndenting.print("mStackScrollerMeasuringPass=");
        printWriterAsIndenting.println(this.mStackScrollerMeasuringPass);
        printWriterAsIndenting.print("mStatusBarHeaderHeightKeyguard=");
        printWriterAsIndenting.println(this.mStatusBarHeaderHeightKeyguard);
        printWriterAsIndenting.print("mStatusBarMinHeight=");
        printWriterAsIndenting.println(this.mStatusBarMinHeight);
        printWriterAsIndenting.print("mTouchAboveFalsingThreshold=");
        printWriterAsIndenting.println(this.mTouchAboveFalsingThreshold);
        printWriterAsIndenting.print("mTouchDisabled=");
        printWriterAsIndenting.println(this.mTouchDisabled);
        printWriterAsIndenting.print("mTouchSlop=");
        printWriterAsIndenting.println(this.mTouchSlop);
        printWriterAsIndenting.print("mTouchSlopExceededBeforeDown=");
        printWriterAsIndenting.println(false);
        printWriterAsIndenting.print("mTouchStartedInEmptyArea=");
        printWriterAsIndenting.println(this.mTouchStartedInEmptyArea);
        printWriterAsIndenting.print("mTrackingPointer=");
        printWriterAsIndenting.println(this.mTrackingPointer);
        printWriterAsIndenting.print("mUpdateFlingOnLayout=");
        printWriterAsIndenting.println(this.mUpdateFlingOnLayout);
        printWriterAsIndenting.print("mUpdateFlingVelocity=");
        printWriterAsIndenting.println(this.mUpdateFlingVelocity);
        printWriterAsIndenting.print("mUpwardsWhenThresholdReached=");
        printWriterAsIndenting.println(this.mUpwardsWhenThresholdReached);
        printWriterAsIndenting.print("mUseExternalTouch=");
        printWriterAsIndenting.println(this.mUseExternalTouch);
        printWriterAsIndenting.print("mViewName=");
        printWriterAsIndenting.println(this.mViewName);
        printWriterAsIndenting.print("mSplitShadeFullTransitionDistance=");
        printWriterAsIndenting.println(this.mSplitShadeFullTransitionDistance);
        printWriterAsIndenting.print("mSplitShadeScrimTransitionDistance=");
        printWriterAsIndenting.println(this.mSplitShadeScrimTransitionDistance);
        printWriterAsIndenting.print("mMinExpandHeight=");
        printWriterAsIndenting.println(0.0f);
        printWriterAsIndenting.println("shouldPanelBeVisible:" + shouldPanelBeVisible());
        printWriterAsIndenting.println("isExpanded():" + isExpanded());
        printWriterAsIndenting.print("mAmbientIndicationBottomPadding=");
        printWriterAsIndenting.println(this.mAmbientIndicationBottomPadding);
        NotificationPanelView notificationPanelView = this.mView;
        Object tag = notificationPanelView.getRootView().getTag(notificationPanelView.getRootView().getId());
        if (tag instanceof Region) {
            printWriterAsIndenting.println("exclusionRegion:" + ((Region) tag).getBounds());
        }
        Trace.beginSection("Table<DownEvents>");
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.mKeyguardStatusBarViewController;
        if (keyguardStatusBarViewController != null) {
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("KeyguardStatusBarView:", "  mExplicitAlpha: ", printWriter), keyguardStatusBarViewController.mExplicitAlpha, printWriter, "  alpha: ");
            sbM.append(((KeyguardStatusBarView) keyguardStatusBarViewController.mView).getAlpha());
            printWriter.println(sbM.toString());
            printWriter.println("  visibility: " + ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).getVisibility());
            ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).dump(printWriter, strArr);
        }
        new DumpsysTableLogger("NotificationPanelView", NPVCDownEventState.TABLE_HEADERS, this.mLastDownEvents.toList()).printTableData(printWriterAsIndenting);
        Trace.endSection();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final boolean enableKeyguardClockDragAnim() {
        OplusKeyguardUpdateMonitorEx oplusKeyguardUpdateMonitorEx = this.mUpdateMonitor.mOplusKeyguardUpdateMonitor;
        oplusKeyguardUpdateMonitorEx.getClass();
        return oplusKeyguardUpdateMonitorEx instanceof OplusKeyguardUpdateMonitorExImpl;
    }

    public final void endClosing$1() {
        if (isClosing()) {
            setClosing(false);
            this.mWindowRootViewBlurInteractor.setTrackingShadeMotion(false);
            OpenCloseListener openCloseListener = this.mOpenCloseListener;
            if (openCloseListener != null) {
                ((ShadeControllerImpl.AnonymousClass2) openCloseListener).this$0.onClosingFinished();
            }
            setClosingWithAlphaFadeout(false);
            NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
            notificationPanelViewControllerEx.getClass();
            if (notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp) {
                return;
            }
            this.mMediaHierarchyManager.closeGuts();
        }
    }

    public final void expand(boolean z) {
        if (isFullyCollapsed() || isCollapsing()) {
            this.mInstantExpanding = true;
            this.mAnimateAfterExpanding = z;
            this.mUpdateFlingOnLayout = false;
            cancelHeightAnimator();
            NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda4 = this.mFlingCollapseRunnable;
            NotificationPanelView notificationPanelView = this.mView;
            notificationPanelView.removeCallbacks(notificationPanelViewController$$ExternalSyntheticLambda4);
            notificationPanelView.removeCallbacks(this.mPostCollapseRunnable);
            if (isTracking()) {
                onTrackingStopped("expand", true);
            }
            if (this.mExpanding) {
                notifyExpandingFinished();
            }
            updateExpansionAndVisibility("expand");
            ViewTreeObserver viewTreeObserver = notificationPanelView.getViewTreeObserver();
            AnonymousClass7 anonymousClass7 = new AnonymousClass7();
            anonymousClass7.this$0 = this;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnGlobalLayoutListener(anonymousClass7);
            notificationPanelView.requestLayout();
        }
        setListening(true);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void expandToNotifications() {
        if (this.mSplitShadeEnabled && (isShadeFullyExpanded() || isExpandingOrCollapsing())) {
            return;
        }
        this.mExt.unpinAllHeadsUp(this.mHeadsUpManager);
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl.getExpanded()) {
            quickSettingsControllerImpl.flingQs(0.0f, 1, null, false);
        } else {
            this.mWindowRootViewBlurInteractor.setTrackingShadeMotion(true);
            expand(true);
        }
    }

    public final void expandToQs() {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl.isExpansionEnabled()) {
            quickSettingsControllerImpl.setExpandImmediate(true);
            setShowShelfOnly(true);
        }
        if (this.mSplitShadeEnabled && isKeyguardShowing()) {
            this.mLockscreenShadeTransitionController.goToLockedShade(null, true);
        } else if (isFullyCollapsed()) {
            this.mWindowRootViewBlurInteractor.setTrackingShadeMotion(true);
            expand(true);
        } else {
            quickSettingsControllerImpl.traceQsJank(true, false);
            quickSettingsControllerImpl.flingQs(0.0f, 0, null, false);
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void fadeOut(long j, long j2, Runnable runnable) {
        NotificationPanelView notificationPanelView = this.mView;
        notificationPanelView.animate().cancel();
        notificationPanelView.animate().alpha(0.0f).setStartDelay(j).setDuration(j2).setInterpolator(Interpolators.ALPHA_OUT).withLayer().withEndAction(runnable);
    }

    public final void fling(String str, float f, boolean z, boolean z2, float f2) {
        float maxPanelTransitionDistance = z ? getMaxPanelTransitionDistance() : 0.0f;
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
        notificationPanelViewControllerEx.collectNotificationPanelChangeTime(z);
        if (this.mExt.isSlideBackToKgOnNotifiCenter(z, maxPanelTransitionDistance, f, z2, this.mQsController, this.mStatusBarStateController)) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "NotificationPanelView", "fling slideBackToKgOnNotifiCenter");
                return;
            }
            return;
        }
        if (z) {
            notificationPanelViewControllerEx.unpinAllHeadsUp(this.mHeadsUpManager);
        } else {
            setClosing(true);
            CentralSurfaces centralSurfaces = this.mCentralSurfaces;
            if (centralSurfaces != null && centralSurfaces.getSeparateNotificationAndQS() != null && !this.mCentralSurfaces.getSeparateNotificationAndQS().enableSeparateNotificationAndQS()) {
                notificationPanelViewControllerEx.onQsClosingBegin();
            }
        }
        PanelAnimationEx panelAnimationEx = this.mPanelAnimationEx;
        if (panelAnimationEx != null) {
            this.mUpdateFlingOnLayout = panelAnimationEx.shouldUpdateFlingOnLayout(this.mUpdateFlingOnLayout, z);
        }
        flingToHeight(f, z, maxPanelTransitionDistance, f2, z2, str);
    }

    @VisibleForTesting
    public void flingToHeight(final float f, final boolean z, float f2, float f3, boolean z2, String str) {
        float f4 = f2;
        QsStatisticUtil.collectCollapsedQsPrimaryExpandEvent(z, this.mView.getContext());
        LogUtil.i(LogUtil.TAG_QS, "NotificationPanelView", "flingToHeight--vel:" + f + ",expand:" + z + ",target:" + f4 + ",collapseSpeedUpFactor:" + f3 + ",expandBecauseOfFalsing:" + z2 + "mExpandedHeight:" + this.mExpandedHeight + ",cause: " + str);
        this.mCause = str;
        boolean z3 = this.mSplitShadeEnabled;
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
        float suitableSpeed = notificationPanelViewControllerEx.getSuitableSpeed(f, z3, z, f4);
        this.mQsController.setLastShadeFlingWasExpanding(z);
        HeadsUpTouchHelper headsUpTouchHelper = this.mHeadsUpTouchHelper;
        if (headsUpTouchHelper != null) {
            headsUpTouchHelper.notifyFling(!z);
        }
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.mFlingingToDismissKeyguard = !z;
        keyguardStateControllerImpl.mFlingingToDismissKeyguardDuringSwipeGesture = !z && keyguardStateControllerImpl.mDismissingFromTouch;
        keyguardStateControllerImpl.mSnappingKeyguardBackAfterSwipe = z;
        boolean zIsKeyguardShowing = isKeyguardShowing();
        Lazy lazy = this.mOplusKeyguardUnlockAnimationController;
        if (!zIsKeyguardShowing || z) {
            ((OplusKeyguardUnlockAnimationControllerEx) lazy.get()).recordUnlockSwipeVelocity(0.0f);
        } else {
            ((OplusKeyguardUnlockAnimationControllerEx) lazy.get()).recordUnlockSwipeVelocity(f);
        }
        setClosingWithAlphaFadeout((z || isKeyguardShowing() || getFadeoutAlpha() != 1.0f) ? false : true);
        this.mNotificationStackScrollLayoutController.setPanelFlinging(true);
        this.mShadeRepository.setCurrentFling(new FlingInfo(z, suitableSpeed, UUID.randomUUID()));
        if (f4 == this.mExpandedHeight && this.mOverExpansion == 0.0f) {
            notificationPanelViewControllerEx.tryToFastUnlockForSlideUp(f4, z);
            onFlingEnd(false);
            return;
        }
        this.mIsFlinging = true;
        boolean z4 = z && this.mStatusBarStateController.getState() != 1 && this.mOverExpansion == 0.0f && suitableSpeed >= 0.0f;
        final boolean z5 = (z4 || (this.mOverExpansion != 0.0f && z)) && !(notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp);
        float fLerp = z4 ? (this.mOverExpansion / this.mPanelFlingOvershootAmount) + MathUtils.lerp(0.2f, 1.0f, MathUtils.saturate(suitableSpeed / (this.mFlingAnimationUtils.getHighVelocityPxPerSecond() * 0.5f))) : 0.0f;
        ValueAnimator valueAnimator = this.mHeightAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorCreateHeightAnimator = notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp ? createHeightAnimator(f4, 0.0f, suitableSpeed) : createHeightAnimator(f4, fLerp, suitableSpeed);
        if (z) {
            maybeVibrateOnOpening();
            float f5 = (!z2 || suitableSpeed >= 0.0f) ? suitableSpeed : 0.0f;
            this.mFlingAnimationUtils.apply(valueAnimatorCreateHeightAnimator, this.mExpandedHeight, (fLerp * this.mPanelFlingOvershootAmount) + f4, f5, r5.getHeight());
            if (f5 == 0.0f) {
                valueAnimatorCreateHeightAnimator.setDuration(350L);
            }
            int i = this.mFixedDuration;
            if (i != -1) {
                valueAnimatorCreateHeightAnimator.setDuration(i);
            }
            notificationPanelViewControllerEx.setFlingToHeightInterpolatorIfNeeded(valueAnimatorCreateHeightAnimator);
        } else {
            this.mHasVibratedOnOpen = false;
            if (this.mBarState == 0 || (!keyguardStateControllerImpl.mCanDismissLockScreen && isTracking())) {
                f4 = f2;
                this.mFlingAnimationUtilsClosing.apply(valueAnimatorCreateHeightAnimator, this.mExpandedHeight, f4, suitableSpeed, r5.getHeight());
            } else if (suitableSpeed == 0.0f) {
                valueAnimatorCreateHeightAnimator.setInterpolator(Interpolators.PANEL_CLOSE_ACCELERATED);
                valueAnimatorCreateHeightAnimator.setDuration((long) (((this.mExpandedHeight / r5.getHeight()) * 100.0f) + 200.0f));
            } else {
                this.mFlingAnimationUtilsDismissing.apply(valueAnimatorCreateHeightAnimator, this.mExpandedHeight, f4, suitableSpeed, r5.getHeight());
                f4 = f2;
            }
            boolean z6 = this.mHeadsUpManager.hasPinnedHeadsUp() || this.mHeadsUpAnimatingAway || this.mTrackedHeadsUpNotification != null;
            PanelAnimationEx panelAnimationEx = this.mPanelAnimationEx;
            if (panelAnimationEx != null && panelAnimationEx.getUseLayeredAnimation() && !z6) {
                panelAnimationEx.setupPanelCloseAnimationDuration(valueAnimatorCreateHeightAnimator);
            }
            if (suitableSpeed == 0.0f) {
                valueAnimatorCreateHeightAnimator.setDuration((long) (valueAnimatorCreateHeightAnimator.getDuration() / f3));
            }
            int i2 = this.mFixedDuration;
            if (i2 != -1) {
                valueAnimatorCreateHeightAnimator.setDuration(i2);
            }
            valueAnimatorCreateHeightAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.shade.NotificationPanelViewController.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    View view;
                    NotificationPanelViewController notificationPanelViewController = NotificationPanelViewController.this;
                    if (notificationPanelViewController.mNotificationContainerParent == null) {
                        return;
                    }
                    float fLerp2 = MathUtils.lerp(1.0f, 0.9f, 0.0f);
                    NotificationsQuickSettingsContainer notificationsQuickSettingsContainer = notificationPanelViewController.mNotificationContainerParent;
                    boolean z7 = notificationPanelViewController.mSplitShadeEnabled;
                    if (notificationsQuickSettingsContainer.mStackScroller != null && (view = notificationsQuickSettingsContainer.mQSContainer) != null) {
                        view.getBoundsOnScreen(notificationsQuickSettingsContainer.mUpperRect);
                        notificationsQuickSettingsContainer.mStackScroller.getBoundsOnScreen(notificationsQuickSettingsContainer.mBoundingBoxRect);
                        notificationsQuickSettingsContainer.mBoundingBoxRect.union(notificationsQuickSettingsContainer.mUpperRect);
                        float fCenterX = notificationsQuickSettingsContainer.mBoundingBoxRect.centerX();
                        float fCenterY = notificationsQuickSettingsContainer.mBoundingBoxRect.centerY();
                        notificationsQuickSettingsContainer.mQSContainer.setPivotX(fCenterX);
                        notificationsQuickSettingsContainer.mQSContainer.setPivotY(fCenterY);
                        notificationsQuickSettingsContainer.mQSContainer.setScaleX(fLerp2);
                        notificationsQuickSettingsContainer.mQSContainer.setScaleY(fLerp2);
                        notificationsQuickSettingsContainer.mStackScroller.setPivotX(z7 ? 0.0f : fCenterX);
                        notificationsQuickSettingsContainer.mStackScroller.setPivotY(fCenterY);
                        notificationsQuickSettingsContainer.mStackScroller.setScaleX(fLerp2);
                        notificationsQuickSettingsContainer.mStackScroller.setScaleY(fLerp2);
                    }
                    ScrimController scrimController = notificationPanelViewController.mScrimController;
                    scrimController.mNotificationsScrim.setScaleX(fLerp2);
                    scrimController.mNotificationsScrim.setScaleY(fLerp2);
                }
            });
        }
        valueAnimatorCreateHeightAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.shade.NotificationPanelViewController.6
            public boolean mBeginFlag = false;
            public boolean mCancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (!z5 || this.mCancelled) {
                    NotificationPanelViewController.this.onFlingEnd(this.mCancelled);
                } else {
                    NotificationPanelViewController.m6655$$Nest$mspringBack(NotificationPanelViewController.this);
                }
                if (z || !this.mBeginFlag) {
                    return;
                }
                boolean separateMode = SeparateModeHelper.INSTANCE.getSeparateMode();
                NotificationPanelView notificationPanelView = NotificationPanelViewController.this.mView;
                if (separateMode) {
                    JankUtils.gfxSceneEnd(notificationPanelView.getContext(), 5);
                } else {
                    JankUtils.gfxSceneEnd(notificationPanelView.getContext(), 8);
                }
                this.mBeginFlag = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                if (!NotificationPanelViewController.this.mStatusBarStateController.isDozing()) {
                    NotificationPanelViewController notificationPanelViewController = NotificationPanelViewController.this;
                    notificationPanelViewController.mQsController.beginJankMonitoring(notificationPanelViewController.isFullyCollapsed());
                }
                if (!z) {
                    PerformanceUtils.notifySFAnimating(400);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                        Log.d("SystemUi--Common", "PerformanceUtils-->NFOrPanelClose notifySFAnimating done");
                    }
                }
                if (z || NotificationPanelViewController.this.mBarState == 1 || f >= 0.0f) {
                    return;
                }
                this.mBeginFlag = true;
                boolean separateMode = SeparateModeHelper.INSTANCE.getSeparateMode();
                NotificationPanelView notificationPanelView = NotificationPanelViewController.this.mView;
                if (separateMode) {
                    JankUtils.gfxSceneBegin(notificationPanelView.getContext(), 5, JankUtils.NS_CLOSE, 0L, 4L, true);
                } else {
                    JankUtils.gfxSceneBegin(notificationPanelView.getContext(), 8, JankUtils.PANEL_CLOSE, 0L, 4L, true);
                }
                JankUtils.callGcSupression(800);
            }
        });
        if (!this.mScrimController.mScreenOn) {
            valueAnimatorCreateHeightAnimator.setDuration(1L);
        }
        setAnimator(valueAnimatorCreateHeightAnimator);
        valueAnimatorCreateHeightAnimator.start();
        notificationPanelViewControllerEx.tryToFastUnlockForSlideUp(f4, z);
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public int getBarState() {
        return this.mBarState;
    }

    public KeyguardClockPositionAlgorithm.Result getClockPositionResult() {
        return this.mClockPositionResult;
    }

    public float getCurrentExpandVelocity() {
        this.mVelocityTracker.computeCurrentVelocity(1000);
        return this.mVelocityTracker.getYVelocity();
    }

    public float getDisplayDensity() {
        return this.mView.getContext().getResources().getConfiguration().densityDpi;
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public float getEmptyDragAmount() {
        return this.mEmptyDragAmount;
    }

    public float getExpandedFraction() {
        return this.mExpandedFraction;
    }

    public float getExpandedHeight() {
        return this.mExpandedHeight;
    }

    public NotificationPanelViewControllerEx getExt() {
        return this.mExt;
    }

    public float getFadeoutAlpha() {
        if (this.mQsController.getMinExpansionHeight() == 0) {
            return 1.0f;
        }
        return (float) Math.pow(Math.max(0.0f, Math.min(getExpandedHeight() / r0.getMinExpansionHeight(), 1.0f)), 0.75d);
    }

    public int getFalsingThreshold() {
        return (int) (this.mQsController.getFalsingThreshold() * ShadeViewController.getFalsingThresholdFactor(getWakefulness()));
    }

    public ValueAnimator getHeightAnimator() {
        return this.mHeightAnimator;
    }

    public int getKeyguardNotificationStaticPadding() {
        if (!isKeyguardShowing()) {
            return 0;
        }
        boolean bypassEnabled = this.mKeyguardBypassController.getBypassEnabled();
        KeyguardClockPositionAlgorithm.Result result = this.mClockPositionResult;
        if (bypassEnabled) {
            int i = this.mHeadsUpInset;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
            return !notificationStackScrollLayoutController.mView.mAmbientState.isPulseExpanding() ? i : (int) MathUtils.lerp(i, result.stackScrollerPadding, notificationStackScrollLayoutController.mView.calculateAppearFractionBypassInternal());
        }
        OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx = this.mLockscreenShadeTransitionControllerEx;
        if (oplusLockscreenShadeTransitionControllerEx.isAnimatingToExpand()) {
            return oplusLockscreenShadeTransitionControllerEx.getNtfTopPaddingInLockscreenNtfCenter();
        }
        oplusLockscreenShadeTransitionControllerEx.setNtfTopPaddingInLockscreen(result.stackScrollerPadding);
        return result.stackScrollerPadding + ((int) oplusLockscreenShadeTransitionControllerEx.getNotificationDragAmount());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getMaxPanelHeight() {
        /*
            r5 = this;
            int r0 = r5.mStatusBarMinHeight
            int r1 = r5.mBarState
            r2 = 1
            com.android.systemui.shade.QuickSettingsControllerImpl r3 = r5.mQsController
            if (r1 == r2) goto L19
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController r1 = r5.mNotificationStackScrollLayoutController
            int r1 = r1.getNotGoneChildCount()
            if (r1 != 0) goto L19
            int r1 = r3.getMinExpansionHeight()
            int r0 = java.lang.Math.max(r0, r1)
        L19:
            boolean r1 = r5.mSplitShadeEnabled
            com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithm$Result r2 = r5.mClockPositionResult
            if (r1 == 0) goto L2d
            com.android.systemui.shade.NotificationPanelViewControllerEx r1 = r5.mExt
            r1.getClass()
            boolean r1 = r1 instanceof com.oplus.systemui.shade.NotificationPanelViewControllerExImp
            if (r1 == 0) goto L2d
            int r1 = r5.calculatePanelHeightShade()
            goto L57
        L2d:
            boolean r1 = r3.isExpandImmediate()
            if (r1 != 0) goto L51
            boolean r1 = r3.getExpanded()
            if (r1 != 0) goto L51
            boolean r1 = r5.mIsExpandingOrCollapsing
            if (r1 == 0) goto L43
            boolean r1 = r3.getExpandedWhenExpandingStarted()
            if (r1 != 0) goto L51
        L43:
            boolean r1 = r5.mPulsing
            if (r1 != 0) goto L51
            boolean r1 = r5.mSplitShadeEnabled
            if (r1 == 0) goto L4c
            goto L51
        L4c:
            int r1 = r5.calculatePanelHeightShade()
            goto L57
        L51:
            int r1 = r2.stackScrollerPadding
            int r1 = r3.calculatePanelHeightExpanded(r1)
        L57:
            int r0 = java.lang.Math.max(r0, r1)
            if (r0 != 0) goto La2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "maxPanelHeight is invalid. mOverExpansion: "
            r1.<init>(r4)
            float r4 = r5.mOverExpansion
            r1.append(r4)
            java.lang.String r4 = ", calculatePanelHeightQsExpanded: "
            r1.append(r4)
            int r2 = r2.stackScrollerPadding
            int r2 = r3.calculatePanelHeightExpanded(r2)
            r1.append(r2)
            java.lang.String r2 = ", calculatePanelHeightShade: "
            r1.append(r2)
            int r2 = r5.calculatePanelHeightShade()
            r1.append(r2)
            java.lang.String r2 = ", mStatusBarMinHeight = "
            r1.append(r2)
            int r5 = r5.mStatusBarMinHeight
            r1.append(r5)
            java.lang.String r5 = ", mQsMinExpansionHeight = "
            r1.append(r5)
            int r5 = r3.getMinExpansionHeight()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r1 = "NotificationPanelView"
            android.util.Log.wtf(r1, r5)
        La2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.getMaxPanelHeight():int");
    }

    @VisibleForTesting
    public int getMaxPanelTransitionDistance() {
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
        notificationPanelViewControllerEx.getClass();
        if ((notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp) || !this.mSplitShadeEnabled || this.mBarState != 0) {
            return getMaxPanelHeight();
        }
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        if ((headsUpManager == null || !((Boolean) headsUpManager.isTrackingHeadsUp().getValue()).booleanValue()) && !this.mExpandingFromHeadsUp) {
            return this.mSplitShadeFullTransitionDistance;
        }
        return (int) Math.min(getMaxPanelHeight(), Math.max(this.mSplitShadeFullTransitionDistance, this.mHeadsUpStartHeight * 2.5d));
    }

    public int getMinExpansionHeight() {
        return this.mQsController.getMinExpansionHeight();
    }

    public float getMinFraction() {
        return this.mMinFraction;
    }

    public int getNavigationBarBottomHeight() {
        return this.mNavigationBarBottomHeight;
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public ViewGroup getNpv() {
        return getView();
    }

    public float getOverStretchAmount() {
        return this.mOverStretchAmount;
    }

    public QuickSettingsController getQsController() {
        return this.mQsController;
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.ShadeViewController
    public ShadeHeadsUpTracker getShadeHeadsUpTracker() {
        return this.mShadeHeadsUpTracker;
    }

    @VisibleForTesting
    public StatusBarStateController getStatusBarStateController() {
        return this.mStatusBarStateController;
    }

    @VisibleForTesting
    public StatusBarStateController.StateListener getStatusBarStateListener() {
        return this.mStatusBarStateListener;
    }

    @VisibleForTesting
    public TouchHandler getTouchHandler() {
        return this.mTouchHandler;
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public StateFlow getUdfpsTransitionToFullShadeProgress() {
        return this.mShadeRepository.getUdfpsTransitionToFullShadeProgress();
    }

    public ViewGroup getView() {
        return this.mView;
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.ShadeViewController
    public final boolean handleExternalInterceptTouch(MotionEvent motionEvent) {
        try {
            this.mUseExternalTouch = true;
            return this.mTouchHandler.onInterceptTouchEvent(motionEvent);
        } finally {
            this.mUseExternalTouch = false;
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.ShadeViewController
    public final boolean handleExternalTouch(MotionEvent motionEvent) {
        TouchHandler touchHandler = this.mTouchHandler;
        try {
            this.mUseExternalTouch = true;
            int action = motionEvent.getAction();
            NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
            if (action == 1 || motionEvent.getAction() == 3) {
                notificationPanelViewControllerEx.setStatusBarEventDownTime(null);
            } else if (notificationPanelViewControllerEx.getStatusBarEventDownTime() == null || motionEvent.getDownTime() != notificationPanelViewControllerEx.getStatusBarEventDownTime().longValue()) {
                notificationPanelViewControllerEx.setStatusBarEventDownTime(Long.valueOf(motionEvent.getDownTime()));
            }
            touchHandler.dispatchCustomTouchEvent(motionEvent);
            if (isLaunchingActivity$1()) {
                if (motionEvent.getAction() == 0) {
                    LogUtil.i(LogUtil.TAG_QS, "NotificationPanelView", "handleExternalTouch return for isLaunchingActivity=true");
                }
                this.mUseExternalTouch = false;
                return false;
            }
            CentralSurfaces centralSurfaces = this.mCentralSurfaces;
            if (centralSurfaces == null || centralSurfaces.getSeparateNotificationAndQS() == null || !this.mCentralSurfaces.getSeparateNotificationAndQS().enableSeparateNotificationAndQS()) {
                boolean zOnTouchEvent = touchHandler.onTouchEvent(motionEvent);
                this.mUseExternalTouch = false;
                return zOnTouchEvent;
            }
            boolean zHandleExternalTouch = this.mCentralSurfaces.getSeparateNotificationAndQS().handleExternalTouch(motionEvent);
            this.mUseExternalTouch = false;
            return zHandleExternalTouch;
        } catch (Throwable th) {
            this.mUseExternalTouch = false;
            throw th;
        }
    }

    public final boolean hasVisibleNotifications() {
        return ((Boolean) ((StackedNotificationEx) DependencyEx.sDependency.getDependency(StackedNotificationEx.class)).isAnyNotificationVisibleForClock().getValue()).booleanValue() || this.mMediaSeedlingControlEx.hasVisibleOplusSeedlingCard(this.mMediaHierarchyManager);
    }

    public final void hideQsWithoutAnimateInKeyguard() {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        quickSettingsControllerImpl.setExpansionHeight(0.0f);
        quickSettingsControllerImpl.mPanelAnimationEx.expandedForKeyguardQs(false, true, "hide Qs when mode change", 0.0f, quickSettingsControllerImpl.getMinExpansionHeight(), quickSettingsControllerImpl.getMaxExpansionHeight());
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void initDependencies(CentralSurfaces centralSurfaces, GestureRecorder gestureRecorder, Runnable runnable, HeadsUpManager headsUpManager) {
        setHeadsUpManager(headsUpManager);
        this.mCentralSurfaces = centralSurfaces;
        this.mHideExpandedRunnable = runnable;
        this.mNotificationStackScrollLayoutController.setNotificationPanelController(this);
        this.mExt.setOnEmptySpaceClickListener(this.mOnEmptySpaceClickListener);
        this.mLockscreenShadeTransitionControllerEx.setNotificationPanelController(this);
    }

    public final void instantCollapse() {
        cancelHeightAnimator();
        NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda4 = this.mFlingCollapseRunnable;
        NotificationPanelView notificationPanelView = this.mView;
        notificationPanelView.removeCallbacks(notificationPanelViewController$$ExternalSyntheticLambda4);
        notificationPanelView.removeCallbacks(this.mPostCollapseRunnable);
        setExpandedFraction(0.0f);
        if (this.mExpanding) {
            notifyExpandingFinished();
        }
        if (this.mInstantExpanding) {
            this.mInstantExpanding = false;
            updateExpansionAndVisibility("instantCollapse");
        }
    }

    @VisibleForTesting
    public boolean isClosing() {
        return ((Boolean) this.mShadeRepository.getLegacyIsClosing().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isCollapsing() {
        return isClosing() || isLaunchingActivity$1();
    }

    public final boolean isDirectionUpwards(float f, float f2) {
        float f3 = f - this.mInitialExpandX;
        float f4 = f2 - this.mInitialExpandY;
        return f4 < 0.0f && Math.abs(f4) >= Math.abs(f3);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final boolean isExpanded() {
        if (this.mExpandedFraction > 0.0f || this.mInstantExpanding || isTracking() || this.mHeightAnimator != null) {
            return true;
        }
        return (this.mUnlockedScreenOffAnimationController.lightRevealAnimationPlaying && !this.mIsSpringBackAnimation) || isPanelVisibleBecauseOfHeadsUp();
    }

    public final boolean isExpandingOrCollapsing() {
        float lockscreenShadeDragProgress = this.mQsController.getLockscreenShadeDragProgress();
        if (this.mIsExpandingOrCollapsing) {
            return true;
        }
        return 0.0f < lockscreenShadeDragProgress && lockscreenShadeDragProgress < 1.0f;
    }

    public final boolean isFalseTouch(float f, float f2, int i) {
        FalsingManager falsingManager = this.mFalsingManager;
        if (falsingManager.isClassifierEnabled()) {
            return falsingManager.isFalseTouch(i);
        }
        if (!this.mTouchAboveFalsingThreshold) {
            return true;
        }
        if (this.mUpwardsWhenThresholdReached) {
            return false;
        }
        return !isDirectionUpwards(f, f2);
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isFullyCollapsed() {
        return this.mExpandedFraction <= 0.0f;
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isFullyExpanded() {
        return this.mExpandedHeight >= ((float) getMaxPanelTransitionDistance());
    }

    public final boolean isKeyguardShowing() {
        return this.mBarState == 1;
    }

    public final boolean isLaunchingActivity$1() {
        return ((Boolean) this.mShadeAnimationInteractor.isLaunchingActivity().getValue()).booleanValue();
    }

    public final boolean isOnKeyguard() {
        return this.mBarState == 1;
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isPanelExpanded() {
        return ((Boolean) this.mShadeRepository.getLegacyExpandedOrAwaitingInputTransfer().getValue()).booleanValue();
    }

    public final boolean isPanelVisibleBecauseOfHeadsUp() {
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        return ((headsUpManager != null && headsUpManager.hasPinnedHeadsUp()) || this.mHeadsUpAnimatingAway) && this.mBarState == 0;
    }

    public final boolean isShadeFullyExpanded() {
        int i = this.mBarState;
        return i == 0 ? isFullyExpanded() : i == 2 || this.mQsController.computeExpansionFraction() == 1.0f;
    }

    @Override // com.android.systemui.brightness.domain.interactor.BrightnessMirrorShowingInteractor
    public final StateFlow isShowing() {
        return this.mIsBrightnessMirrorShowing;
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isTracking() {
        return ((Boolean) this.mShadeRepository.getLegacyShadeTracking().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final boolean isViewEnabled() {
        return this.mView.isEnabled();
    }

    @VisibleForTesting
    public void loadDimens() {
        NotificationPanelView notificationPanelView = this.mView;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(notificationPanelView.getContext());
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mSlopMultiplier = viewConfiguration.getScaledAmbiguousGestureMultiplier();
        this.mHintDistance = this.mResources.getDimension(R.dimen.hint_move_distance);
        this.mPanelFlingOvershootAmount = this.mResources.getDimension(R.dimen.panel_overshoot_amount);
        this.mStatusBarMinHeight = SystemBarUtils.getStatusBarHeight(notificationPanelView.getContext());
        this.mStatusBarHeaderHeightKeyguard = Utils.getStatusBarHeaderHeightKeyguard(notificationPanelView.getContext());
        KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm = this.mClockPositionAlgorithm;
        Context context = notificationPanelView.getContext();
        Resources resources = this.mResources;
        keyguardClockPositionAlgorithm.getClass();
        keyguardClockPositionAlgorithm.mSplitShadeTopNotificationsMargin = LargeScreenHeaderHelper.getLargeScreenHeaderHeight(context);
        keyguardClockPositionAlgorithm.mSplitShadeTargetTopMargin = resources.getDimensionPixelSize(R.dimen.keyguard_split_shade_top_margin);
        this.mHeadsUpInset = this.mResources.getDimensionPixelSize(R.dimen.heads_up_status_bar_padding) + SystemBarUtils.getStatusBarHeight(notificationPanelView.getContext());
        this.mMaxOverscrollAmountForPulse = this.mResources.getDimensionPixelSize(R.dimen.pulse_expansion_max_top_overshoot);
        this.mSplitShadeScrimTransitionDistance = this.mResources.getDimensionPixelSize(R.dimen.split_shade_scrim_transition_distance);
        this.mQsController.loadDimens();
        this.mExt.loadDimens();
    }

    public final void maybeVibrateOnOpening() {
        int i;
        if (!this.mVibrateOnOpening || (i = this.mBarState) == 1 || i == 2 || this.mHasVibratedOnOpen) {
            return;
        }
        performHapticFeedback(12);
        this.mHasVibratedOnOpen = true;
        this.mShadeLog.v("Vibrating on opening, mHasVibratedOnOpen=true");
    }

    public final void notifyExpandingFinished() {
        endClosing$1();
        if (this.mExpanding) {
            this.mExpanding = false;
            this.mWindowRootViewBlurInteractor.setTrackingShadeMotion(false);
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            notificationStackScrollLayout.setCheckForLeaveBehind(false);
            notificationStackScrollLayout.mIsExpansionChanging = false;
            notificationStackScrollLayout.mAmbientState.setExpansionChanging(false);
            if (!notificationStackScrollLayout.mIsExpanded) {
                notificationStackScrollLayout.resetScrollPosition();
                notificationStackScrollLayout.mResetUserExpandedStatesRunnable.run();
                notificationStackScrollLayout.clearTemporaryViews();
                for (int i = 0; i < notificationStackScrollLayout.getChildCount(); i++) {
                    ExpandableView expandableView = (ExpandableView) notificationStackScrollLayout.getChildAt(i);
                    if (expandableView instanceof ExpandableNotificationRow) {
                        ((ExpandableNotificationRow) expandableView).setUserSwipingToExpandRow(false);
                    }
                }
                notificationStackScrollLayout.resetAllSwipeState();
            }
            ((NotificationStackScrollLayoutControllerExt) notificationStackScrollLayoutController.mNotificationStackScrollLayoutControllerExt.get()).showEmptyShadeViewWhenExpansionStopped(notificationStackScrollLayoutController);
            this.mHeadsUpManager.onExpandingFinished();
            this.mConversationNotificationManager.onNotificationPanelExpandStateChanged(isFullyCollapsed());
            this.mIsExpandingOrCollapsing = false;
            NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
            notificationPanelViewControllerEx.getClass();
            boolean z = notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp;
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
            if (!z) {
                MediaHierarchyManager mediaHierarchyManager = this.mMediaHierarchyManager;
                mediaHierarchyManager.setCollapsingShadeFromQS(false);
                mediaHierarchyManager.setQsExpanded(quickSettingsControllerImpl.getExpanded());
            }
            if (isFullyCollapsed()) {
                NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda4 = new NotificationPanelViewController$$ExternalSyntheticLambda4(6);
                notificationPanelViewController$$ExternalSyntheticLambda4.f$0 = this;
                VarHandle.storeStoreFence();
                DejankUtils.postAfterTraversal(notificationPanelViewController$$ExternalSyntheticLambda4);
                NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda42 = new NotificationPanelViewController$$ExternalSyntheticLambda4(7);
                notificationPanelViewController$$ExternalSyntheticLambda42.f$0 = this;
                VarHandle.storeStoreFence();
                this.mView.postOnAnimation(notificationPanelViewController$$ExternalSyntheticLambda42);
            } else {
                setListening(true);
            }
            if (z || this.mBarState != 0) {
                ShadeLogger shadeLogger = this.mShadeLog;
                shadeLogger.d("onExpandingFinished called");
                if (this.mSplitShadeEnabled && !quickSettingsControllerImpl.getExpanded()) {
                    shadeLogger.d("onExpandingFinished called before QS got expanded");
                }
                quickSettingsControllerImpl.setExpandImmediate(false);
            }
            setShowShelfOnly(false);
            quickSettingsControllerImpl.setTwoFingerExpandPossible(false);
            ShadeHeadsUpTrackerImpl.m6657$$Nest$mupdateTrackingHeadsUp(this.mShadeHeadsUpTracker, null, "NPVC.onExpandingFinished");
            this.mExpandingFromHeadsUp = false;
            setPanelScrimMinFraction(0.0f);
            setKeyguardStatusBarAlpha(-1.0f);
            notificationPanelViewControllerEx.onExpandingFinished(this.mExpandedHeight, quickSettingsControllerImpl, this.mSplitShadeEnabled, this.mCause);
            notificationPanelViewControllerEx.onExpandingFinishedStatic(this.mBarState, isFullyExpanded(), isFullyCollapsed());
        }
    }

    @VisibleForTesting
    public void notifyExpandingStarted() {
        if (this.mExpanding) {
            return;
        }
        DejankUtils.notifyRendererOfExpensiveFrame(this.mView, "notifyExpandingStarted");
        this.mExpanding = true;
        this.mIsExpandingOrCollapsing = true;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        boolean fullyExpanded = quickSettingsControllerImpl.getFullyExpanded();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = quickSettingsControllerImpl.mNotificationStackScrollLayoutController;
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mIsExpansionChanging = true;
        notificationStackScrollLayout.mAmbientState.setExpansionChanging(true);
        notificationStackScrollLayoutController.checkSnoozeLeavebehind();
        quickSettingsControllerImpl.mExpandedWhenExpandingStarted = fullyExpanded;
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = quickSettingsControllerImpl.mPanelExt;
        notificationPanelViewControllerEx.getClass();
        if (!(notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp)) {
            quickSettingsControllerImpl.mMediaHierarchyManager.setCollapsingShadeFromQS(quickSettingsControllerImpl.mExpandedWhenExpandingStarted && !quickSettingsControllerImpl.mAnimating);
        }
        if (quickSettingsControllerImpl.getExpanded()) {
            quickSettingsControllerImpl.onExpansionStarted();
        }
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final void onBackPressed() {
        closeQsIfPossible();
    }

    public final boolean onEmptySpaceClick(float f, float f2) {
        int i = this.mBarState;
        if (i == 0) {
            this.mView.post(this.mPostCollapseRunnable);
            return false;
        }
        if (i != 1) {
            if (i == 2 && !this.mQsController.getExpanded()) {
                this.mLockScreenExtStateController.gotoKeyguardState(true, "NPVC-onMiddleClicked", 0.0f, null);
                return true;
            }
        } else if (!this.mDozingOnDown) {
            this.mShadeLog.v("onMiddleClicked on Keyguard, mDozingOnDown: false");
            DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor = this.mDeviceEntryFaceAuthInteractor;
            deviceEntryFaceAuthInteractor.onNotificationPanelClicked();
            if (deviceEntryFaceAuthInteractor.canFaceAuthRun()) {
                this.mUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.UNLOCK_INTENT_LEGACY, "lockScreenEmptySpaceTap");
            } else {
                this.mLockscreenGestureLogger.write(188, 0, 0);
                new UiEventLoggerImpl().log(LockscreenGestureLogger.LockscreenUiEvent.LOCKSCREEN_LOCK_SHOW_HINT);
                this.mKeyguardIndicationController.showActionToUnlock();
                this.mKeyguardClockInteractor.handleFidgetTap(f, f2);
            }
            ((OplusLegacyLockIconViewController) this.mOplusLockIconViewController).mOplusLockIconViewController.showImmersiveToastIfNeed();
        }
        return true;
    }

    @VisibleForTesting
    public void onFinishInflate() {
        loadDimens();
        NotificationPanelView notificationPanelView = this.mView;
        KeyguardStatusBarViewComponent keyguardStatusBarViewComponentBuild = this.mKeyguardStatusBarViewComponentFactory.build((KeyguardStatusBarView) notificationPanelView.findViewById(R.id.keyguard_header), this.mShadeViewStateProvider);
        this.mKeyguardStatusBarViewController = keyguardStatusBarViewComponentBuild.getKeyguardStatusBarViewController();
        keyguardStatusBarViewComponentBuild.init();
        this.mKeyguardStatusBarViewController.init();
        this.mNotificationContainerParent = (NotificationsQuickSettingsContainer) notificationPanelView.findViewById(R.id.notification_container_parent);
        NsslHeightChangedListener nsslHeightChangedListener = new NsslHeightChangedListener();
        nsslHeightChangedListener.this$0 = this;
        VarHandle.storeStoreFence();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        notificationStackScrollLayoutController.setOnHeightChangedListener(nsslHeightChangedListener);
        notificationStackScrollLayoutController.setOnEmptySpaceClickListener(this.mOnEmptySpaceClickListener);
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        quickSettingsControllerImpl.getClass();
        LogUtil.i(LogUtil.TAG_QS, "QuickSettingsController", "QuickSettingsControllerImpl init");
        NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = quickSettingsControllerImpl.mNotificationStackScrollLayoutController;
        QuickSettingsControllerImpl.NsslOverscrollTopChangedListener nsslOverscrollTopChangedListener = new QuickSettingsControllerImpl.NsslOverscrollTopChangedListener();
        nsslOverscrollTopChangedListener.this$0 = quickSettingsControllerImpl;
        VarHandle.storeStoreFence();
        notificationStackScrollLayoutController2.setOverscrollTopChangedListener(nsslOverscrollTopChangedListener);
        QuickSettingsControllerImpl$$ExternalSyntheticLambda9 quickSettingsControllerImpl$$ExternalSyntheticLambda9 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda9(2);
        quickSettingsControllerImpl$$ExternalSyntheticLambda9.f$0 = quickSettingsControllerImpl;
        VarHandle.storeStoreFence();
        notificationStackScrollLayoutController2.setOnStackYChanged(quickSettingsControllerImpl$$ExternalSyntheticLambda9);
        int i = 3;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda9 quickSettingsControllerImpl$$ExternalSyntheticLambda92 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda9(i);
        quickSettingsControllerImpl$$ExternalSyntheticLambda92.f$0 = quickSettingsControllerImpl;
        VarHandle.storeStoreFence();
        notificationStackScrollLayoutController2.setOnScrollListener(quickSettingsControllerImpl$$ExternalSyntheticLambda92);
        LogUtil.i(LogUtil.TAG_QS, "QuickSettingsController", "initNotificationStackScrollLayoutController end");
        JavaAdapter javaAdapter = quickSettingsControllerImpl.mJavaAdapter;
        Flow flowIsExpandToQsEnabled = quickSettingsControllerImpl.mShadeInteractor.isExpandToQsEnabled();
        int i2 = 0;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda9 quickSettingsControllerImpl$$ExternalSyntheticLambda93 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda9(i2);
        quickSettingsControllerImpl$$ExternalSyntheticLambda93.f$0 = quickSettingsControllerImpl;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowIsExpandToQsEnabled, quickSettingsControllerImpl$$ExternalSyntheticLambda93);
        Flow flowIsUmoOnCommunal = ((CommunalTransitionViewModel) quickSettingsControllerImpl.mCommunalTransitionViewModelLazy.get()).isUmoOnCommunal();
        QuickSettingsControllerImpl$$ExternalSyntheticLambda9 quickSettingsControllerImpl$$ExternalSyntheticLambda94 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda9(1);
        quickSettingsControllerImpl$$ExternalSyntheticLambda94.f$0 = quickSettingsControllerImpl;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowIsUmoOnCommunal, quickSettingsControllerImpl$$ExternalSyntheticLambda94);
        NotificationPanelViewController$$ExternalSyntheticLambda2 notificationPanelViewController$$ExternalSyntheticLambda2 = new NotificationPanelViewController$$ExternalSyntheticLambda2(i2);
        notificationPanelViewController$$ExternalSyntheticLambda2.f$0 = notificationStackScrollLayoutController;
        VarHandle.storeStoreFence();
        this.mShadeHeadsUpTracker.addTrackingHeadsUpListener(notificationPanelViewController$$ExternalSyntheticLambda2);
        this.mDoubleClickSleep = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDoubleClickSleep();
        this.mWakeUpCoordinator.setStackScroller(notificationStackScrollLayoutController);
        NotificationPanelViewController$$ExternalSyntheticLambda3 notificationPanelViewController$$ExternalSyntheticLambda3 = new NotificationPanelViewController$$ExternalSyntheticLambda3();
        notificationPanelViewController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.setRtlChangeListener(notificationPanelViewController$$ExternalSyntheticLambda3);
        notificationPanelView.setAccessibilityDelegate(this.mAccessibilityDelegate);
        if (this.mSplitShadeEnabled) {
            updateResources();
        }
        this.mTapAgainViewController.init();
        ShadeHeaderController shadeHeaderController = this.mShadeHeaderController;
        shadeHeaderController.init();
        NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda4 = new NotificationPanelViewController$$ExternalSyntheticLambda4(i2);
        notificationPanelViewController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        shadeHeaderController.setShadeCollapseAction(notificationPanelViewController$$ExternalSyntheticLambda4);
        Flow lockscreenAlpha = this.mDreamingToLockscreenTransitionViewModel.getLockscreenAlpha();
        NotificationPanelViewController$$ExternalSyntheticLambda5 notificationPanelViewController$$ExternalSyntheticLambda5 = new NotificationPanelViewController$$ExternalSyntheticLambda5(i);
        notificationPanelViewController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        CoroutineDispatcher coroutineDispatcher = this.mMainDispatcher;
        JavaAdapterKt.collectFlow(notificationPanelView, lockscreenAlpha, notificationPanelViewController$$ExternalSyntheticLambda5, coroutineDispatcher);
        Flow flowTransition = this.mKeyguardTransitionInteractor.transition(Edge.Companion.create(KeyguardState.AOD, KeyguardState.LOCKSCREEN));
        NotificationPanelViewController$$ExternalSyntheticLambda5 notificationPanelViewController$$ExternalSyntheticLambda52 = new NotificationPanelViewController$$ExternalSyntheticLambda5(i2);
        notificationPanelViewController$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationPanelView, flowTransition, notificationPanelViewController$$ExternalSyntheticLambda52, coroutineDispatcher);
        StateFlow stateFlow = this.mKeyguardInteractor.primaryBouncerShowing;
        NotificationPanelViewController$$ExternalSyntheticLambda5 notificationPanelViewController$$ExternalSyntheticLambda53 = new NotificationPanelViewController$$ExternalSyntheticLambda5(4);
        notificationPanelViewController$$ExternalSyntheticLambda53.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationPanelView, stateFlow, notificationPanelViewController$$ExternalSyntheticLambda53);
        StateFlow stateFlowIsLaunchingActivity = this.mShadeAnimationInteractor.isLaunchingActivity();
        NotificationPanelViewController$$ExternalSyntheticLambda5 notificationPanelViewController$$ExternalSyntheticLambda54 = new NotificationPanelViewController$$ExternalSyntheticLambda5(5);
        notificationPanelViewController$$ExternalSyntheticLambda54.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationPanelView, stateFlowIsLaunchingActivity, notificationPanelViewController$$ExternalSyntheticLambda54, coroutineDispatcher);
        this.mExt.onFinishInflateExt(notificationPanelView);
        StateFlow stateFlowIsShowing = this.mBrightnessMirrorShowingRepository.isShowing();
        NotificationPanelViewController$$ExternalSyntheticLambda5 notificationPanelViewController$$ExternalSyntheticLambda55 = new NotificationPanelViewController$$ExternalSyntheticLambda5(6);
        notificationPanelViewController$$ExternalSyntheticLambda55.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationPanelView, stateFlowIsShowing, notificationPanelViewController$$ExternalSyntheticLambda55);
    }

    @VisibleForTesting
    public void onFlingEnd(boolean z) {
        PanelAnimationEx panelAnimationEx = this.mPanelAnimationEx;
        if (panelAnimationEx != null && !panelAnimationEx.getUseLayeredAnimation()) {
            panelAnimationEx.pullDownNotificationPanelAnimatorEnd();
        }
        int i = 0;
        this.mIsFlinging = false;
        setOverExpansionInternal(0.0f);
        setAnimator(null);
        if (panelAnimationEx != null) {
            panelAnimationEx.resetHeightAnimator();
            panelAnimationEx.releaseNavigationBarInvertColor();
        }
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.mFlingingToDismissKeyguard = false;
        keyguardStateControllerImpl.mFlingingToDismissKeyguardDuringSwipeGesture = false;
        keyguardStateControllerImpl.mSnappingKeyguardBackAfterSwipe = false;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (z) {
            quickSettingsControllerImpl.getClass();
            Executor executor = BackgroundThread.getExecutor();
            QuickSettingsControllerImpl$$ExternalSyntheticLambda0 quickSettingsControllerImpl$$ExternalSyntheticLambda0 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda0(1);
            quickSettingsControllerImpl$$ExternalSyntheticLambda0.f$0 = quickSettingsControllerImpl;
            VarHandle.storeStoreFence();
            executor.execute(quickSettingsControllerImpl$$ExternalSyntheticLambda0);
        } else {
            quickSettingsControllerImpl.getClass();
            Executor executor2 = BackgroundThread.getExecutor();
            QuickSettingsControllerImpl$$ExternalSyntheticLambda0 quickSettingsControllerImpl$$ExternalSyntheticLambda02 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda0(i);
            quickSettingsControllerImpl$$ExternalSyntheticLambda02.f$0 = quickSettingsControllerImpl;
            VarHandle.storeStoreFence();
            executor2.execute(quickSettingsControllerImpl$$ExternalSyntheticLambda02);
            notifyExpandingFinished();
        }
        if (keyguardStateControllerImpl.mShowing && this.mExt.isKeepNpvWhenUnlockForOneshot()) {
            this.mShadeExpansionStateManager.onPanelExpansionChanged(this.mExpandedFraction, isExpanded(), isTracking(), "FlingEnd", PanelType.NOTIFICATION_PANEL);
        } else {
            updateExpansionAndVisibility("FlingEnd");
        }
        this.mNotificationStackScrollLayoutController.setPanelFlinging(false);
        this.mShadeLog.d("onFlingEnd called");
        quickSettingsControllerImpl.setExpandImmediate(false);
        this.mShadeRepository.setCurrentFling(null);
    }

    public final void onPanelStateChanged$1(int i) {
        this.mShadeLog.logPanelStateChanged(i);
        this.mAmbientState.getExt().setIsShadeOpening(i == 1);
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        quickSettingsControllerImpl.updateExpansionEnabledAmbient();
        NotificationPanelView notificationPanelView = this.mView;
        if (i == 2 && this.mCurrentPanelState != i) {
            quickSettingsControllerImpl.setExpandImmediate(false);
            notificationPanelView.sendAccessibilityEvent(32);
        }
        if (i == 1) {
            if (this.mSplitShadeEnabled && !isKeyguardShowing()) {
                quickSettingsControllerImpl.setExpandImmediate(true);
            }
            OpenCloseListener openCloseListener = this.mOpenCloseListener;
            if (openCloseListener != null) {
                ((ShadeControllerImpl.AnonymousClass2) openCloseListener).this$0.makeExpandedVisible(false);
            }
        }
        if (i == 0) {
            quickSettingsControllerImpl.setExpandImmediate(false);
            notificationPanelView.post(this.mMaybeHideExpandedRunnable);
        }
        this.mCurrentPanelState = i;
    }

    @VisibleForTesting
    public void onQsSetExpansionHeightCalled(boolean z) {
        ScrimController scrimController = this.mScrimController;
        if (scrimController.getExt() != null) {
            scrimController.getExt().setQsFullyExpanded(z);
        }
        requestScrollerTopPaddingUpdate();
        this.mKeyguardStatusBarViewController.updateViewState$1();
        int barState = getBarState();
        if (barState == 2 || barState == 1) {
            positionClockAndNotifications(false);
        }
        if (this.mAccessibilityManager.isEnabled()) {
            this.mView.getRootView().setAccessibilityPaneTitle(determineAccessibilityPaneTitle());
        }
        if (this.mFalsingManager.isUnlockingDisabled() || !z) {
            return;
        }
        this.mFalsingCollector.getClass();
    }

    public final void onSplitShadeEnabledChanged() {
        this.mShadeLog.logSplitShadeChanged(this.mSplitShadeEnabled);
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        quickSettingsControllerImpl.setOverScrollAmount(0);
        ScrimController scrimController = this.mScrimController;
        scrimController.setNotificationsOverScrollAmount(0);
        if (!isKeyguardShowing() && isPanelExpanded()) {
            quickSettingsControllerImpl.setExpanded(this.mSplitShadeEnabled);
        }
        if (isKeyguardShowing() && quickSettingsControllerImpl.getExpanded() && this.mSplitShadeEnabled) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet()) {
                ((StatusBarStateControllerImpl) this.mStatusBarStateController).setState(2, false);
            }
        }
        NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda4 = new NotificationPanelViewController$$ExternalSyntheticLambda4(1);
        notificationPanelViewController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mView.post(notificationPanelViewController$$ExternalSyntheticLambda4);
        quickSettingsControllerImpl.updateQsState();
        scrimController.getExt().setSplitEnableForNotificationScrim(this.mSplitShadeEnabled);
        this.mNotificationStackScrollLayoutController.getExt().updateSplitShadeNotificationActions();
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.ShadeViewController
    public final void onStatusBarLongPress(MotionEvent motionEvent) {
        Log.i("NotificationPanelView", "Status Bar was long pressed.");
        boolean z = this.mTouchDisabled;
        ShadeLogger shadeLogger = this.mShadeLog;
        if (z) {
            shadeLogger.d("Touch disabled. Long press expansion ignored.");
            return;
        }
        if (this.mBarState == 1) {
            shadeLogger.d("Lockscreen Status Bar was long pressed. Expansion not supported.");
            return;
        }
        if (DISABLE_LONG_PRESS_EXPAND) {
            Log.i("NotificationPanelView", "Ignoring status Bar long press on virtualized test device.");
            return;
        }
        this.mStatusBarLongPressDowntime = motionEvent.getDownTime();
        if (isTracking()) {
            onTrackingStopped("onStatusBarLongPress", true);
        }
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl.getExpanded()) {
            return;
        }
        performHapticFeedback(12);
        if (!isExpanded() || this.mBarState == 1) {
            shadeLogger.d("Status Bar was long pressed. Expanding to Notifications.");
            expandToNotifications();
        } else {
            shadeLogger.d("Status Bar was long pressed. Expanding to QS.");
            quickSettingsControllerImpl.flingQs(0.0f, 0, null, false);
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void onThemeChanged() {
        this.mConfigurationListener.onThemeChanged();
    }

    public final void onTrackingStarted$2() {
        LogUtil.i(LogUtil.TAG_QS, "NotificationPanelView", "onTrackingStarted:");
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        boolean zIsExpanded = isExpanded();
        boolean z = this.mExpandingFromHeadsUp;
        HeadsUpTouchHelper headsUpTouchHelper = this.mHeadsUpTouchHelper;
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
        notificationPanelViewControllerEx.unPinEntryWhenTrackingStart(headsUpManager, zIsExpanded, z, headsUpTouchHelper);
        endClosing$1();
        this.mShadeRepository.setLegacyShadeTracking(true);
        TrackingStartedListener trackingStartedListener = this.mTrackingStartedListener;
        if (trackingStartedListener != null) {
            ((ShadeControllerImpl$$ExternalSyntheticLambda6) trackingStartedListener).f$0.runPostCollapseActions();
        }
        notifyExpandingStarted();
        updateExpansionAndVisibility("TrackingStarted");
        ScrimController scrimController = this.mScrimController;
        scrimController.mDarkenWhileDragging = !((KeyguardStateControllerImpl) scrimController.mKeyguardStateController).mCanDismissLockScreen;
        if (!scrimController.mKeyguardUnlockAnimationController.isPlayingCannedUnlockAnimation()) {
            scrimController.mAnimatingPanelExpansionOnUnlock = false;
        }
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl.getFullyExpanded()) {
            quickSettingsControllerImpl.setExpandImmediate(true);
            setShowShelfOnly(true);
        }
        NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mPanelTracking = true;
        notificationStackScrollLayout.mAmbientState.setPanelTracking(true);
        notificationStackScrollLayout.resetExposedMenuView$1();
        cancelPendingCollapse();
        notificationPanelViewControllerEx.onTrackingStarted();
        notificationPanelViewControllerEx.resetHeadsUpAnimationStatus();
    }

    public final void onTrackingStopped(String str, boolean z) {
        int i;
        LogUtil.i(LogUtil.TAG_QS, "NotificationPanelView", DozeLogger$$ExternalSyntheticOutline0.m("onTrackingStopped-expand:", " reason ", str, z));
        this.mShadeRepository.setLegacyShadeTracking(false);
        boolean zEquals = "endMotionEvent".equals(str);
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
        if (zEquals && notificationPanelViewControllerEx.isKeepNpvWhenUnlockForOneshot()) {
            this.mShadeExpansionStateManager.onPanelExpansionChanged(this.mExpandedFraction, isExpanded(), isTracking(), "TrackingStopped", PanelType.NOTIFICATION_PANEL);
        } else {
            updateExpansionAndVisibility("TrackingStopped");
        }
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        if (z) {
            notificationStackScrollLayoutController.mView.setOverScrollAmount(0.0f, true, true, true);
        } else {
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
            if (quickSettingsControllerImpl.isCustomizing()) {
                quickSettingsControllerImpl.closeQsCustomizer();
            }
        }
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mPanelTracking = false;
        notificationStackScrollLayout.mAmbientState.setPanelTracking(false);
        this.mDepthController.setBlursDisabledForUnlock(false);
        if (z && ((i = this.mBarState) == 1 || i == 2)) {
            ((OplusKeyguardBottomAreaControllerEx) this.mOplusKeyguardBottomAreaControllerLazy.get()).reset(true);
        }
        notificationPanelViewControllerEx.onTrackingStopped();
    }

    public final void performHapticFeedback(int i) {
        MSDLToken mSDLToken = i != 12 ? i != 17 ? null : MSDLToken.FAILURE : MSDLToken.SWIPE_THRESHOLD_INDICATOR;
        if (mSDLToken != null) {
            this.mMSDLPlayer.playToken(mSDLToken, null);
        }
    }

    public final void positionClockAndNotifications(boolean z) {
        boolean zIsKeyguardShowing = isKeyguardShowing();
        if (zIsKeyguardShowing || z) {
            updateClockAppearance();
        }
        this.mNotificationStackScrollLayoutController.setIntrinsicPadding(!zIsKeyguardShowing ? this.mSplitShadeEnabled ? 0 : this.mQsController.getHeaderHeight() : this.mClockPositionResult.stackScrollerPaddingExpanded);
        this.mStackScrollerMeasuringPass++;
        requestScrollerTopPaddingUpdate();
        this.mStackScrollerMeasuringPass = 0;
        this.mAnimateNextPositionUpdate = false;
        this.mExt.updateLockIconAlphaAndScale();
    }

    @VisibleForTesting
    public void reInflateViews() {
        debugLog("reInflateViews", new Object[0]);
        LogUtil.i(LogUtil.TAG_STATUSBAR, "NotificationPanelView", "reInflateViews");
        Trace.traceBegin(8L, "NotificationPanelViewController#reInflateViews");
        updateResources();
        SysuiStatusBarStateController sysuiStatusBarStateController = this.mStatusBarStateController;
        sysuiStatusBarStateController.getDozeAmount();
        sysuiStatusBarStateController.getInterpolatedDozeAmount();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll().onReInflate(this.mView.getContext());
        Trace.traceEnd(8L);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void requestScrollerTopPaddingUpdate() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.requestScrollerTopPaddingUpdate():void");
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void resetAlpha() {
        this.mView.setAlpha(1.0f);
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void resetTranslation() {
        this.mView.setTranslationX(0.0f);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void resetViewGroupFade() {
        ViewGroupFadeHelper.reset(this.mView);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void resetViews(boolean z) {
        this.mGutsManager.closeAndSaveGuts(true, true, true, true);
        if (!z || isFullyCollapsed()) {
            closeQsIfPossible();
        } else {
            animateCollapseQs(true);
        }
        if (z && !this.mCentralSurfaces.getSeparateNotificationAndQS().isFullyCollapsed()) {
            this.mCentralSurfaces.getSeparateNotificationAndQS().collapseQSPanel(false, true, false);
        }
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        notificationStackScrollLayoutController.mView.setOverScrollAmount(0.0f, true, z, !z);
        notificationStackScrollLayoutController.mView.resetScrollPosition();
        ((OplusKeyguardBottomAreaControllerEx) this.mOplusKeyguardBottomAreaControllerLazy.get()).reset(false);
        AmbientState ambientState = this.mAmbientState;
        ambientState.getExt().setHeadTrackingHeight(0.0f);
        if (ambientState.getTrackedHeadsUpRow() != null) {
            ambientState.getTrackedHeadsUpRow().setScaleX(1.0f);
            ambientState.getTrackedHeadsUpRow().getViewState().setScaleX(1.0f);
        }
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void setAlpha(int i, boolean z) {
        if (this.mPanelAlpha != i) {
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mPanelAlpha, LogUtil.TAG_NOTIFICATION, "NotificationPanelView", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "alpha:", " mPanelAlpha:"));
            }
            this.mPanelAlpha = i;
            NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
            notificationPanelViewControllerEx.getClass();
            boolean z2 = notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp;
            AnimatableProperty.AnonymousClass6 anonymousClass6 = this.mPanelAlphaAnimator;
            NotificationPanelView notificationPanelView = this.mView;
            if (z2) {
                PropertyAnimator.setProperty(notificationPanelView, anonymousClass6, i, i == 255 ? this.mPanelAlphaInPropertiesAnimatorEx : this.mPanelAlphaOutPropertiesAnimatorEx, z);
            } else {
                PropertyAnimator.setProperty(notificationPanelView, anonymousClass6, i, i == 255 ? this.mPanelAlphaInPropertiesAnimator : this.mPanelAlphaOutPropertiesAnimator, z);
            }
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.ShadeViewController
    public void setAlphaChangeAnimationEndAction(Runnable runnable) {
        this.mPanelAlphaEndAction = runnable;
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.ShadeViewController
    public void setAmbientIndicationBottomPadding(int i) {
        if (this.mAmbientIndicationBottomPadding != i) {
            this.mAmbientIndicationBottomPadding = i;
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public void setBlockClockDragFlag(boolean z) {
        LogUtil.i("Keyguard", "NotificationPanelView", KeyguardLogger$$ExternalSyntheticOutline0.m(new StringBuilder("setBlockClockDragFlag "), this.mBlockClockDragDownFlag, " to ", z));
        this.mBlockClockDragDownFlag = z;
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public void setBouncerShowing(boolean z) {
        this.mBouncerShowing = z;
        updateVisibility$9();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setClosing(boolean r4) {
        /*
            r3 = this;
            com.android.systemui.shade.data.repository.ShadeRepository r0 = r3.mShadeRepository
            r0.setLegacyIsClosing(r4)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController r0 = r3.mNotificationStackScrollLayoutController
            com.android.systemui.shade.NotificationPanelViewControllerEx r1 = r3.mExt
            r1.notifyClosingChanged(r0, r4)
            com.android.systemui.statusbar.notification.stack.AmbientState r0 = r3.mAmbientState
            r0.setIsClosing(r4)
            com.android.systemui.statusbar.phone.CentralSurfaces r4 = r3.mCentralSurfaces
            if (r4 == 0) goto L48
            com.android.systemui.shade.OplusSeparateNotificationAndQSEx r4 = r4.getSeparateNotificationAndQS()
            if (r4 == 0) goto L48
            com.android.systemui.statusbar.phone.CentralSurfaces r4 = r3.mCentralSurfaces
            com.android.systemui.shade.OplusSeparateNotificationAndQSEx r4 = r4.getSeparateNotificationAndQS()
            boolean r4 = r4.isFullyCollapsed()
            if (r4 == 0) goto L48
            boolean r4 = r3.isClosing()
            if (r4 == 0) goto L3b
            com.android.systemui.statusbar.policy.KeyguardStateController r4 = r3.mKeyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r4 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r4
            boolean r0 = r4.mShowing
            if (r0 == 0) goto L39
            boolean r4 = r4.mOccluded
            if (r4 == 0) goto L3b
        L39:
            r4 = 1
            goto L3c
        L3b:
            r4 = 0
        L3c:
            com.android.systemui.shade.NotificationPanelView r0 = r3.mView
            android.view.View r0 = r0.getRootView()
            java.lang.String r2 = "setClosing"
            r1.setTouchExclusionRegion(r4, r0, r2)
        L48:
            boolean r4 = r3.isCollapsing()
            if (r4 == 0) goto L53
            com.android.systemui.shade.QuickSettingsControllerImpl r3 = r3.mQsController
            r3.closeQsCustomizer()
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.setClosing(boolean):void");
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void setDozing(boolean z, boolean z2) {
        if (z == this.mDozing) {
            return;
        }
        NotificationPanelView notificationPanelView = this.mView;
        notificationPanelView.setDozing(z);
        this.mDozing = z;
        this.mNotificationStackScrollLayoutController.mView.setDozing(z);
        KeyguardInteractor keyguardInteractor = this.mKeyguardInteractor;
        keyguardInteractor.setAnimateDozingTransitions(z2);
        this.mKeyguardStatusBarViewController.setDozing(this.mDozing);
        this.mQsController.setDozing(this.mDozing);
        int i = this.mBarState;
        if (i == 1 || i == 2) {
            keyguardInteractor.setAnimateDozingTransitions(z2);
            if (!this.mDozing && z2) {
                this.mKeyguardStatusBarViewController.animateKeyguardStatusBarIn();
            }
        }
        ((StatusBarStateControllerImpl) this.mStatusBarStateController).setAndInstrumentDozeAmount(notificationPanelView, z ? 1.0f : 0.0f, z2);
        updateKeyguardStatusViewAlignment();
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public void setEmptyDragAmount(float f) {
        if (this.mBlockClockDragDownFlag) {
            return;
        }
        float f2 = 0.2f * f;
        this.mEmptyDragAmount = f2;
        LogUtil.i("Keyguard", "NotificationPanelView", "setEmptyDragAmount amount:" + f + ", emptyDragAmount:" + f2);
        positionClockAndNotifications(false);
    }

    @VisibleForTesting
    public void setExpandedFraction(float f) {
        setExpandedHeight(getMaxPanelTransitionDistance() * f);
    }

    @VisibleForTesting
    public void setExpandedHeight(float f) {
        debugLog("setExpandedHeight(%.1f)", Float.valueOf(f));
        setExpandedHeightInternal(f, Boolean.FALSE);
    }

    public final void setExpandedHeightInternal(float f, Boolean bool) {
        if (Float.isNaN(f)) {
            Log.wtf("NotificationPanelView", "ExpandedHeight set to NaN");
        }
        NotificationPanelViewController$$ExternalSyntheticLambda1 notificationPanelViewController$$ExternalSyntheticLambda1 = new NotificationPanelViewController$$ExternalSyntheticLambda1();
        notificationPanelViewController$$ExternalSyntheticLambda1.f$0 = this;
        notificationPanelViewController$$ExternalSyntheticLambda1.f$1 = f;
        notificationPanelViewController$$ExternalSyntheticLambda1.f$2 = bool;
        VarHandle.storeStoreFence();
        ((NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController).batchApplyWindowLayoutParams(notificationPanelViewController$$ExternalSyntheticLambda1);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setHeadsUpDraggingStartingHeight(int r5) {
        /*
            r4 = this;
            r4.mHeadsUpStartHeight = r5
            boolean r5 = r4.mSplitShadeEnabled
            if (r5 == 0) goto L26
            com.android.systemui.shade.NotificationPanelViewControllerEx r5 = r4.mExt
            r5.getClass()
            boolean r5 = r5 instanceof com.oplus.systemui.shade.NotificationPanelViewControllerExImp
            if (r5 != 0) goto L26
            int r5 = r4.mHeadsUpStartHeight
            double r0 = (double) r5
            r2 = 4612811918334230528(0x4004000000000000, double:2.5)
            double r0 = r0 * r2
            int r5 = r4.mSplitShadeFullTransitionDistance
            double r2 = (double) r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L20
            int r5 = r4.getMaxPanelTransitionDistance()
        L20:
            float r5 = (float) r5
            int r0 = r4.mHeadsUpStartHeight
        L23:
            float r0 = (float) r0
            float r0 = r0 / r5
            goto L33
        L26:
            int r5 = r4.getMaxPanelHeight()
            float r5 = (float) r5
            r0 = 0
            int r1 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r1 <= 0) goto L33
            int r0 = r4.mHeadsUpStartHeight
            goto L23
        L33:
            r4.setPanelScrimMinFraction(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.setHeadsUpDraggingStartingHeight(int):void");
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public void setImportantForAccessibility(int i) {
        this.mView.setImportantForAccessibility(i);
    }

    public void setInitialTouchFromKeyguard(boolean z) {
        this.mInitialTouchFromKeyguard = z;
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public void setKeyguardStatusBarAlpha(float f) {
        this.mKeyguardStatusBarViewController.setAlpha(f);
    }

    @Override // com.android.systemui.brightness.domain.interactor.BrightnessMirrorShowingInteractor
    public void setMirrorShowing(boolean z) {
        this.mBrightnessMirrorShowingRepository.setMirrorShowing(z);
    }

    public void setOpenCloseListener(OpenCloseListener openCloseListener) {
        this.mOpenCloseListener = openCloseListener;
    }

    @VisibleForTesting
    public void setOverExpansion(float f) {
        if (f == this.mOverExpansion) {
            return;
        }
        this.mOverExpansion = f;
        boolean z = this.mSplitShadeEnabled;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (z) {
            int i = (int) f;
            quickSettingsControllerImpl.setOverScrollAmount(i);
            this.mScrimController.setNotificationsOverScrollAmount(i);
        } else {
            QsFrameTranslateController qsFrameTranslateController = quickSettingsControllerImpl.mQsFrameTranslateController;
            ((NotificationPanelViewController) quickSettingsControllerImpl.mPanelViewControllerLazy.get()).getNavigationBarBottomHeight();
            quickSettingsControllerImpl.mAmbientState.getStackTopMargin();
            qsFrameTranslateController.getClass();
            quickSettingsControllerImpl.setOverScrollAmount((int) f);
        }
        this.mNotificationStackScrollLayoutController.setOverExpansion(f);
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public void setOverStretchAmount(float f) {
        float height = f / this.mView.getHeight();
        Interpolator interpolator = Interpolators.EMPHASIZED;
        float fExp = (float) (1.0d - Math.exp(height * (-4.0f)));
        if (0.0f > fExp) {
            fExp = 0.0f;
        }
        this.mOverStretchAmount = fExp * this.mMaxOverscrollAmountForPulse;
        positionClockAndNotifications(true);
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public void setPulsing(boolean z) {
        this.mPulsing = z;
        DozeParameters dozeParameters = this.mDozeParameters;
        boolean z2 = !dozeParameters.getDisplayNeedsBlanking() && dozeParameters.getAlwaysOn();
        if (z2) {
            this.mAnimateNextPositionUpdate = true;
        }
        if (!this.mPulsing && !this.mDozing) {
            this.mAnimateNextPositionUpdate = false;
        }
        NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
        if (notificationStackScrollLayout.mPulsing || z) {
            notificationStackScrollLayout.mPulsing = z;
            notificationStackScrollLayout.mAmbientState.setPulsing(z);
            notificationStackScrollLayout.mSwipeHelper.setPulsing(z);
            notificationStackScrollLayout.updateNotificationAnimationStates();
            notificationStackScrollLayout.updateAlgorithmHeightAndPadding();
            notificationStackScrollLayout.updateContentHeight();
            notificationStackScrollLayout.requestChildrenUpdate$1();
            notificationStackScrollLayout.notifyHeightChangeListener(null, z2);
        }
        updateKeyguardStatusViewAlignment();
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.ShadeViewController
    public void setQsScrimEnabled(boolean z) {
        this.mQsController.setScrimEnabled(z);
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public void setTouchAndAnimationDisabled(boolean z) {
        this.mTouchDisabled = z;
        if (z) {
            cancelHeightAnimator();
            if (isTracking()) {
                onTrackingStopped("setTouchAndAnimationDisabled", true);
            }
            ((LevelPositionAlgorithm) DependencyEx.sDependency.getDependency(LevelPositionAlgorithm.class)).releaseAlgorithm(0.0f);
            this.mCause = "setTouchAndAnimationDisabled";
            notifyExpandingFinished();
            ((OplusKeyguardBottomAreaControllerEx) this.mOplusKeyguardBottomAreaControllerLazy.get()).reset(false);
        }
        this.mNotificationStackScrollLayoutController.setAnimationsEnabled(!z);
    }

    public void setTrackingStartedListener(TrackingStartedListener trackingStartedListener) {
        this.mTrackingStartedListener = trackingStartedListener;
    }

    public final boolean shouldPanelBeVisible() {
        boolean z = this.mHeadsUpAnimatingAway || this.mHeadsUpPinnedMode;
        this.mShadeLog.v("headsUpAnimatingAway : " + this.mHeadsUpAnimatingAway + " headsUpPinnedMode: " + this.mHeadsUpPinnedMode + " bouncerShowing: " + this.mBouncerShowing + " mExpandedFraction: " + this.mExpandedFraction + " mInstantExpanding: " + this.mInstantExpanding + " mTracking: " + isTracking() + " mHeightAnimator: " + this.mHeightAnimator + " mIsSpringBackAnimation: " + this.mIsSpringBackAnimation + " isPanelVisibleBecauseOfHeadsUp: " + isPanelVisibleBecauseOfHeadsUp());
        return (z || isExpanded() || this.mBouncerShowing) && !this.mIsTransoringToQS;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void showAodUi() {
        setDozing(true, false);
        SysuiStatusBarStateController sysuiStatusBarStateController = this.mStatusBarStateController;
        sysuiStatusBarStateController.setUpcomingState(1);
        sysuiStatusBarStateController.setState(1);
        setExpandedFraction(1.0f);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void transitionToExpandedShade(long j) {
        if (!this.mCentralSurfaces.getSeparateNotificationAndQS().enableSeparateNotificationAndQS() || !this.mCentralSurfaces.getSeparateNotificationAndQS().isFullyExpanded()) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
            notificationStackScrollLayout.mExt.resetAllClearButtonVisibility(notificationStackScrollLayout.mStatusBarState, notificationStackScrollLayout.mNotificationPanelController, notificationStackScrollLayout.mShouldUseSplitNotificationShade);
            notificationStackScrollLayout.mGoToFullShadeNeedsAnimation = true;
            notificationStackScrollLayout.mGoToFullShadeDelay = j;
            notificationStackScrollLayout.mNeedsAnimation = true;
            notificationStackScrollLayout.requestChildrenUpdate$1();
        }
        this.mView.requestLayout();
        this.mAnimateNextPositionUpdate = true;
    }

    public final void updateClockAppearance() {
        ClockSize clockSize = this.mSplitShadeEnabled ? ((!this.mMediaDataManager.hasActiveMedia() || (this.mDozing && this.mDozeParameters.getAlwaysOn())) && !hasVisibleNotifications()) ? ClockSize.LARGE : ClockSize.SMALL : hasVisibleNotifications() ? ClockSize.SMALL : ClockSize.LARGE;
        this.mKeyguardClockInteractor.setClockSize(clockSize);
        updateKeyguardStatusViewAlignment();
        ScreenOffAnimationController screenOffAnimationController = this.mScreenOffAnimationController;
        screenOffAnimationController.shouldExpandNotifications();
        getExt().getKeyguardStyleClockHeight();
        this.mOplusKeyguardStatusViewControllerEx.setupPanelViewController(this);
        KeyguardClockPositionAlgorithmEx ext = this.mClockPositionAlgorithm.getExt();
        float f = this.mEmptyDragAmount;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        boolean z = quickSettingsControllerImpl.mVisible;
        ext.canScaleFadePanel = false;
        ext.emptyDragAmount = f;
        ext.isHintAnimationRunning = false;
        ext.isQsVisible = z;
        KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm = this.mClockPositionAlgorithm;
        float f2 = this.mOverStretchAmount;
        boolean bypassEnabled = this.mKeyguardBypassController.getBypassEnabled();
        int headerHeight = quickSettingsControllerImpl.getHeaderHeight();
        boolean z2 = this.mSplitShadeEnabled;
        this.mOplusLockIconViewController.getLockHeight();
        keyguardClockPositionAlgorithm.mOverStretchAmount = f2;
        keyguardClockPositionAlgorithm.mBypassEnabled = bypassEnabled;
        keyguardClockPositionAlgorithm.mUnlockedStackScrollerPadding = headerHeight;
        keyguardClockPositionAlgorithm.mIsSplitShade = z2;
        float expandedFraction = screenOffAnimationController.shouldExpandNotifications() ? 1.0f : getExpandedFraction();
        KeyguardClockPositionAlgorithmEx ext2 = this.mClockPositionAlgorithm.getExt();
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
        ext2.setupAfter(expandedFraction, notificationPanelViewControllerEx.computeNotificationScaleFraction());
        this.mClockPositionAlgorithm.run(this.mClockPositionResult);
        notificationPanelViewControllerEx.updateNotificationScaleLevel();
    }

    public final void updateExpandedHeight$1(float f) {
        boolean zIsTracking = isTracking();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        if (zIsTracking) {
            notificationStackScrollLayoutController.setExpandingVelocity(getCurrentExpandVelocity());
        }
        if (this.mKeyguardBypassController.getBypassEnabled() && isKeyguardShowing()) {
            f = getMaxPanelHeight();
        }
        notificationStackScrollLayoutController.setExpandedHeight(f);
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
        boolean zShouldShowIconsWhenExpanded = notificationPanelViewControllerEx.shouldShowIconsWhenExpanded();
        if (!zShouldShowIconsWhenExpanded && (notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp) && this.mExpandingFromHeadsUp) {
            zShouldShowIconsWhenExpanded = true;
        }
        if (zShouldShowIconsWhenExpanded != this.mShowIconsWhenExpanded) {
            this.mShowIconsWhenExpanded = zShouldShowIconsWhenExpanded;
            boolean zIsKeyguardShowing = isKeyguardShowing();
            int i = this.mDisplayId;
            CommandQueue commandQueue = this.mCommandQueue;
            if (zIsKeyguardShowing) {
                commandQueue.recomputeDisableFlags(i, false);
            } else {
                commandQueue.recomputeDisableFlags(i, true);
            }
        }
    }

    public final void updateExpandedHeightToMaxHeight() {
        this.mExt.cancelRequestPanelHeightUpdateAction();
        float maxPanelHeight = getMaxPanelHeight();
        if (isFullyCollapsed() || maxPanelHeight == this.mExpandedHeight) {
            return;
        }
        if (isTracking() && !this.mBlockingExpansionForCurrentTouch) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
            if (!quickSettingsControllerImpl.mConflictingExpansionGesture || !quickSettingsControllerImpl.getExpanded()) {
                return;
            }
        }
        if (this.mHeightAnimator == null || this.mIsSpringBackAnimation) {
            setExpandedHeight(maxPanelHeight);
        } else {
            this.mPanelUpdateWhenAnimatorEnds = true;
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void updateExpansionAndVisibility(String str) {
        this.mShadeExpansionStateManager.onPanelExpansionChanged(this.mExpandedFraction, isExpanded(), isTracking(), str, PanelType.NOTIFICATION_PANEL);
        updateVisibility$9();
    }

    public final void updateGestureExclusionRect() {
        Region regionCalculateTouchableRegion = this.mShadeTouchableRegionManager.calculateTouchableRegion();
        Rect bounds = (!isFullyCollapsed() || regionCalculateTouchableRegion == null) ? null : regionCalculateTouchableRegion.getBounds();
        if (bounds == null) {
            bounds = EMPTY_RECT;
        }
        this.mView.setSystemGestureExclusionRects(bounds.isEmpty() ? Collections.EMPTY_LIST : Collections.singletonList(bounds));
    }

    public final void updateHorizontalStackPosition() {
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mExt;
        notificationPanelViewControllerEx.getClass();
        if (notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp) {
            boolean zIsPanelExpanded = isPanelExpanded();
            boolean zHasPinnedHeadsUp = this.mHeadsUpManager.hasPinnedHeadsUp();
            boolean z = this.mHeadsUpAnimatingAway;
            boolean z2 = false;
            boolean z3 = this.mTrackedHeadsUpNotification != null;
            boolean z4 = this.mBarState == 0;
            int width = this.mView.getWidth();
            if (z4 && this.mSplitShadeEnabled && (zHasPinnedHeadsUp || ((z && !zIsPanelExpanded) || z3))) {
                z2 = true;
            }
            if (z2 == this.mShouldTranslation && width == this.mOldPanelWidth) {
                return;
            }
            this.mShouldTranslation = z2;
            this.mOldPanelWidth = width;
            float width2 = r7.getWidth() / 2.0f;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            float width3 = notificationStackScrollLayout.getWidth() / 2.0f;
            float left = z2 ? width2 - (notificationStackScrollLayoutController.getLeft() + width3) : 0.0f;
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("updateHorizontalPosition: shouldTranslation=", z2, ";offsetX=", left, ";parentCenterX=");
            sbM.append(width2);
            sbM.append(";getLeft=");
            sbM.append(notificationStackScrollLayoutController.getLeft());
            sbM.append(";centerX=");
            sbM.append(width3);
            Log.i("StackScrollerController", sbM.toString());
            notificationStackScrollLayout.setTranslationX(left);
        }
    }

    public final void updateKeyguardStatusViewAlignment() {
        boolean z = true;
        if (this.mSplitShadeEnabled && hasVisibleNotifications() && (this.mNotificationListContainer.hasPulsingNotifications() || !this.mDozing || !this.mDozeParameters.getAlwaysOn())) {
            z = false;
        }
        Optional optional = this.mKeyguardUnfoldTransition;
        NotificationPanelViewController$$ExternalSyntheticLambda30 notificationPanelViewController$$ExternalSyntheticLambda30 = new NotificationPanelViewController$$ExternalSyntheticLambda30();
        notificationPanelViewController$$ExternalSyntheticLambda30.f$0 = z;
        VarHandle.storeStoreFence();
        optional.ifPresent(notificationPanelViewController$$ExternalSyntheticLambda30);
    }

    public final void updateMaxHeadsUpTranslation() {
        if (NotificationExtFlag.OPLUS_HEADSUP) {
            return;
        }
        int height = this.mView.getHeight();
        int i = this.mNavigationBarBottomHeight;
        NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mAmbientState.setMaxHeadsUpTranslation(height - i);
        notificationStackScrollLayout.mHeadsUpAnimator.setHeadsUpAppearHeightBottom(height);
        notificationStackScrollLayout.mHeadsUpAnimator.setStackTopMargin(notificationStackScrollLayout.mAmbientState.getStackTopMargin());
        notificationStackScrollLayout.requestChildrenUpdate$1();
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void updateResources() {
        try {
            Trace.beginSection("NSSLC#updateResources");
            Resources resources = this.mView.getContext().getResources();
            this.mResources = resources;
            boolean zShouldUseSplitNotificationShade = this.mSplitShadeStateController.shouldUseSplitNotificationShade(resources);
            boolean z = this.mSplitShadeEnabled != zShouldUseSplitNotificationShade;
            this.mSplitShadeEnabled = zShouldUseSplitNotificationShade;
            Log.d("NotificationPanelView", "updateResources mSplitShadeEnabled=" + this.mSplitShadeEnabled + " orientation=" + this.mResources.getConfiguration().orientation + " mResources hash=" + this.mResources);
            this.mQsController.updateResources();
            this.mNotificationsQSContainerController.updateResources();
            updateKeyguardStatusViewAlignment();
            this.mKeyguardMediaController.refreshMediaPosition("NotificationPanelViewController.updateResources");
            this.mScrimController.getExt().setSplitEnableForNotificationScrim(this.mSplitShadeEnabled);
            if (z) {
                if (isPanelVisibleBecauseOfHeadsUp()) {
                    onPanelStateChanged$1(0);
                }
                onSplitShadeEnabledChanged();
            }
            this.mSplitShadeFullTransitionDistance = this.mResources.getDimensionPixelSize(R.dimen.split_shade_full_transition_distance);
            this.mNotificationStackScrollLayoutController.getView().dispatchConfigurationChanged(this.mResources.getConfiguration());
            this.mExt.onUpdateResourcesEnd();
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void updateSystemUiStateFlags() {
        CentralSurfaces centralSurfaces = this.mCentralSurfaces;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        boolean z = false;
        StateChange flag = new StateChange().setFlag(1073741824L, isPanelExpanded() && !isCollapsing()).setFlag(4L, isFullyExpanded() && !quickSettingsControllerImpl.getExpanded()).setFlag(2048L, (centralSurfaces != null && centralSurfaces.getSeparateNotificationAndQS() != null && this.mCentralSurfaces.getSeparateNotificationAndQS().enableSeparateNotificationAndQS() && this.mCentralSurfaces.getSeparateNotificationAndQS().isFullyExpanded()) || (isFullyExpanded() && quickSettingsControllerImpl.getExpanded()));
        CentralSurfaces centralSurfaces2 = this.mCentralSurfaces;
        if (centralSurfaces2 != null && centralSurfaces2.getSeparateNotificationAndQS() != null && !this.mCentralSurfaces.getSeparateNotificationAndQS().isFullyCollapsed() && !this.mCentralSurfaces.getSeparateNotificationAndQS().isClosing()) {
            z = true;
        }
        this.mSysUIStateDisplaysInteractor.setFlagsExclusivelyToDisplay(this.mDisplayId, flag.setFlag(1099511627776L, z));
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void updateTouchableRegion() {
        NotificationPanelView notificationPanelView = this.mView;
        notificationPanelView.requestLayout();
        this.mNotificationShadeWindowController.setForceWindowCollapsed(true);
        NotificationPanelViewController$$ExternalSyntheticLambda4 notificationPanelViewController$$ExternalSyntheticLambda4 = new NotificationPanelViewController$$ExternalSyntheticLambda4(9);
        notificationPanelViewController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.post(notificationPanelViewController$$ExternalSyntheticLambda4);
    }

    public final void updateVisibility$9() {
        boolean zShouldPanelBeVisible = shouldPanelBeVisible();
        boolean z = SeparateModeHelper.INSTANCE.getSeparateMode() && this.mCentralSurfaces.getSeparateNotificationAndQS().enableSeparateNotificationAndQS() && this.mCentralSurfaces.getSeparateNotificationAndQS().isFullyExpanded();
        NotificationPanelView notificationPanelView = this.mView;
        if (!zShouldPanelBeVisible && !z) {
            ((RemoteInputViewExt) DependencyEx.sDependency.getDependency(RemoteInputViewExt.class)).forceUnRegister(notificationPanelView.getViewRootImpl());
        }
        this.mNotificationPanelViewExt.updatePanelViewVisibility(zShouldPanelBeVisible);
        PanelAnimationEx panelAnimationEx = this.mPanelAnimationEx;
        if (panelAnimationEx != null) {
            panelAnimationEx.updateVisibility(zShouldPanelBeVisible, notificationPanelView);
        }
        notificationPanelView.setVisibility(zShouldPanelBeVisible ? 0 : 4);
    }

    @Override // com.android.systemui.shade.ShadeSurface, com.android.systemui.shade.ShadeViewController
    public ShadeFoldAnimatorImpl getShadeFoldAnimator() {
        return this.mShadeFoldAnimator;
    }

    public final void collapse(float f, boolean z, boolean z2) {
        if (z && !((Boolean) this.mShadeAnimationInteractor.isQsLaunchingActivity().getValue()).booleanValue() && !isFullyCollapsed()) {
            collapse(z2, f, "collapse");
            return;
        }
        resetViews(false);
        setExpandedFraction(0.0f);
        getShadeExpansionStateManager().updateState(PanelType.NOTIFICATION_PANEL, 0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class StatusBarStateListener implements StatusBarStateController.StateListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
        }

        public final void onStateChanged(int i, boolean z) {
            QS qs;
            long keyguardFadingAwayDelay;
            long shortenedFadingAwayDuration;
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            NotificationPanelViewControllerEx notificationPanelViewControllerEx = notificationPanelViewController.mExt;
            KeyguardStateController keyguardStateController = notificationPanelViewController.mKeyguardStateController;
            QuickSettingsControllerImpl quickSettingsControllerImpl = notificationPanelViewController.mQsController;
            StatusBarStateControllerImpl statusBarStateControllerImpl = (StatusBarStateControllerImpl) notificationPanelViewController.mStatusBarStateController;
            boolean z2 = statusBarStateControllerImpl.getState() == 0 && statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide;
            boolean z3 = ((KeyguardStateControllerImpl) keyguardStateController).mKeyguardFadingAway;
            int i2 = notificationPanelViewController.mBarState;
            boolean z4 = i == 1;
            boolean z5 = NotificationPanelViewController.DEBUG_LOGCAT;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("oldState = ", i2, i, ", onStateChanged statusBarState: ", ", goingToFullShade = ");
            sbM.append(z2);
            sbM.append(", keyguardFadingAway = ");
            sbM.append(z3);
            Log.i("NotificationPanelView", sbM.toString());
            if (i == 1) {
                notificationPanelViewControllerEx.setTouchExclusionRegion(false, notificationPanelViewController.mView.getRootView(), "statusBarState is keyguard");
            }
            notificationPanelViewController.getExt().setKeyguardStyleClockVisibility(i, z3, ActionsConstraints$$ExternalSyntheticOutline0.m(i, "NPVC.onStateChanged(", ")"));
            ((OplusKeyguardBottomAreaControllerEx) notificationPanelViewController.mOplusKeyguardBottomAreaControllerLazy.get()).setBottomAreaVisibility(i);
            notificationPanelViewController.mBarState = i;
            notificationPanelViewControllerEx.refreshMediaPosition();
            notificationPanelViewControllerEx.checkUpdateScaleFadePanelAllowedState();
            quickSettingsControllerImpl.setBarState(i);
            boolean z6 = i == 1 && (i2 == 0 || i2 == 2);
            if (notificationPanelViewController.mSplitShadeEnabled && z6) {
                quickSettingsControllerImpl.closeQs();
            }
            if (i2 == 1 && (z2 || i == 2)) {
                if (((KeyguardStateControllerImpl) keyguardStateController).mKeyguardFadingAway) {
                    keyguardFadingAwayDelay = keyguardStateController.getKeyguardFadingAwayDelay();
                    shortenedFadingAwayDuration = keyguardStateController.getShortenedFadingAwayDuration();
                } else {
                    keyguardFadingAwayDelay = 0;
                    shortenedFadingAwayDuration = 360;
                }
                if (notificationPanelViewController.mLockScreenExtStateController.isLockScreenNtfCenterState()) {
                    ((KeyguardStatusBarView) notificationPanelViewController.mKeyguardStatusBarViewController.mView).setTopClipping(0);
                } else {
                    StringBuilder sbM2 = TimerSpan$$ExternalSyntheticOutline0.m(keyguardFadingAwayDelay, "startDelay = ", ", duration: ");
                    sbM2.append(shortenedFadingAwayDuration);
                    Log.i("NotificationPanelView", sbM2.toString());
                    KeyguardStatusBarViewController keyguardStatusBarViewController = notificationPanelViewController.mKeyguardStatusBarViewController;
                    keyguardStatusBarViewController.mLogger.log("KeyguardStatusBarViewController", LogLevel.DEBUG, "animating status bar out");
                    androidx.core.animation.ValueAnimator valueAnimatorOfFloat = androidx.core.animation.ValueAnimator.ofFloat(((KeyguardStatusBarView) keyguardStatusBarViewController.mView).getAlpha(), 0.0f);
                    valueAnimatorOfFloat.addUpdateListener(keyguardStatusBarViewController.mAnimatorUpdateListener);
                    valueAnimatorOfFloat.setStartDelay(keyguardFadingAwayDelay);
                    valueAnimatorOfFloat.setDuration(shortenedFadingAwayDuration);
                    valueAnimatorOfFloat.setInterpolator(InterpolatorsAndroidX.LINEAR_OUT_SLOW_IN);
                    KeyguardStatusBarViewController.AnonymousClass6 anonymousClass6 = new KeyguardStatusBarViewController.AnonymousClass6();
                    anonymousClass6.this$0 = keyguardStatusBarViewController;
                    VarHandle.storeStoreFence();
                    valueAnimatorOfFloat.addListener(anonymousClass6);
                    valueAnimatorOfFloat.start(false);
                }
                quickSettingsControllerImpl.updateMinHeight();
            } else if (i2 == 2 && i == 1) {
                notificationPanelViewController.mNotificationStackScrollLayoutController.mView.resetScrollPosition();
            } else {
                if (i2 != 0 || i != 1 || !notificationPanelViewController.mScreenOffAnimationController.isKeyguardShowDelayed() || z) {
                    notificationPanelViewController.mShadeLog.logKeyguardStatudBarVisibiliy(z4, notificationPanelViewController.mDozing && notificationPanelViewController.mDozeParameters.getAlwaysOn(), z, i2, i);
                    KeyguardStatusBarViewController keyguardStatusBarViewController2 = notificationPanelViewController.mKeyguardStatusBarViewController;
                    int i3 = keyguardStatusBarViewController2.mDisableStateTracker.isDisabled ? 4 : z4 ? 0 : 4;
                    ((KeyguardStatusBarView) keyguardStatusBarViewController2.mView).setAlpha(1.0f);
                    ((KeyguardStatusBarView) keyguardStatusBarViewController2.mView).setVisibility(i3);
                }
                if (z4 && i2 != notificationPanelViewController.mBarState && (qs = quickSettingsControllerImpl.mQs) != null) {
                    qs.hideImmediately();
                }
            }
            if (z4) {
                notificationPanelViewController.mKeyguardInteractor.setAnimateDozingTransitions(false);
            }
            quickSettingsControllerImpl.updateQsState();
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            onStateChanged(i, false);
        }
    }
}
