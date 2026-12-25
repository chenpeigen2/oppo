package com.android.systemui.shade;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Fragment;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.os.BackgroundThread;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.DejankUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.gestural.Utilities;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.panelanimation.qs.QSPanelOverScrollAnimationEx;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.PulseExpansionHandler;
import com.android.systemui.statusbar.QsFrameTranslateController;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.LockscreenGestureLogger;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ShadeTouchableRegionManager;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.CastController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.LargeScreenUtils;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.oplus.systemui.shade.NotificationPanelViewControllerExImp;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class QuickSettingsControllerImpl implements QuickSettingsController, Dumpable {
    public final AccessibilityManager mAccessibilityManager;
    public final ActiveNotificationsInteractor mActiveNotificationsInteractor;
    public final AmbientState mAmbientState;
    public boolean mAnimateNextNotificationBounds;
    public boolean mAnimating;
    public boolean mAnimatingHidden;
    public boolean mAnimatingHiddenFromCollapsed;
    public boolean mAnimatorExpand;
    public ApplyClippingImmediatelyListener mApplyClippingImmediatelyListener;
    public int mBarState;
    public Insets mCachedGestureInsets;
    public int mCachedWindowWidth;
    public final CastController mCastController;
    public boolean mCollapsedOnDown;
    public final Lazy mCommunalTransitionViewModelLazy;
    public boolean mConflictingExpansionGesture;
    public final NotificationShadeDepthController mDepthController;
    public final DeviceEntryFaceAuthInteractor mDeviceEntryFaceAuthInteractor;
    public int mDistanceForFullShadeTransition;
    public boolean mDozing;
    public boolean mEnableClipping;
    public boolean mExpandedWhenExpandingStarted;
    public ValueAnimator mExpansionAnimator;
    public boolean mExpansionFromOverscroll;
    public float mExpansionHeight;
    public ExpansionHeightListener mExpansionHeightListener;
    public ExpansionHeightSetToMaxListener mExpansionHeightSetToMaxListener;
    public final FalsingManager mFalsingManager;
    public int mFalsingThreshold;
    public FlingQsWithoutClickListener mFlingQsWithoutClickListener;
    public boolean mFullyExpanded;
    public float mInitialHeightOnTouch;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public final Lazy mInteractionJankMonitorLazy;
    public boolean mIsFullWidth;
    public boolean mIsPulseExpansionResettingAnimator;
    public boolean mIsTranslationResettingAnimator;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardBypassController mKeyguardBypassController;
    public final KeyguardStateController mKeyguardStateController;
    public KeyguardStatusBarView mKeyguardStatusBar;
    public int mLargeScreenShadeHeaderHeight;
    public float mLastOverscroll;
    public boolean mLastShadeFlingWasExpanding;
    public final LightBarController mLightBarController;
    public final LockscreenGestureLogger mLockscreenGestureLogger;
    public int mLockscreenNotificationPadding;
    public final LockscreenShadeTransitionController mLockscreenShadeTransitionController;
    public int mMaxExpansionHeight;
    public final MediaDataManager mMediaDataManager;
    public final MediaHierarchyManager mMediaHierarchyManager;
    public final MetricsLogger mMetricsLogger;
    public int mMinExpansionHeight;
    public long mNotificationBoundsAnimationDuration;
    public final NotificationStackScrollLayoutController mNotificationStackScrollLayoutController;
    public final Lazy mOplusLockscreenShadeTransitionControllerLazy;
    public final QSPanelOverScrollAnimationEx mOverScrollAnimationEx;
    public final PanelAnimationEx mPanelAnimationEx;
    public boolean mPanelClosedOrGoingCloseOnDown;
    public final NotificationPanelViewControllerEx mPanelExt;
    public final NotificationPanelView mPanelView;
    public final Lazy mPanelViewControllerLazy;
    public final PulseExpansionHandler mPulseExpansionHandler;
    public boolean mQQsVisible;
    public final AnonymousClass1 mQqsHeightListener;
    public QS mQs;
    public final QuickSettingsControllerImpl$$ExternalSyntheticLambda0 mQsCollapseExpandAction;
    public final QuickSettingsControllerEx mQsExt;
    public final FrameLayout mQsFrame;
    public final QsFrameTranslateController mQsFrameTranslateController;
    public final QuickSettingsControllerImpl$$ExternalSyntheticLambda4 mQsHeightListener;
    public final QuickSettingsControllerImpl$$ExternalSyntheticLambda6 mQsScrollListener;
    public VelocityTracker mQsVelocityTracker;
    public boolean mQsVisible;
    public float mQuickQsHeaderHeight;
    public final ScreenRecordUxController mRecordingController;
    public final NotificationRemoteInputManager mRemoteInputManager;
    public final Resources mResources;
    public int mScreenCornerRadius;
    public final ScrimController mScrimController;
    public int mScrimCornerRadius;
    public final Lazy mSeparateNotificationAndQSEx;
    public float mShadeExpandedFraction;
    public final ShadeHeaderController mShadeHeaderController;
    public final ShadeInteractor mShadeInteractor;
    public final ShadeLogger mShadeLog;
    public final ShadeRepository mShadeRepository;
    public final ShadeTouchableRegionManager mShadeTouchableRegionManager;
    public ValueAnimator mSizeChangeAnimator;
    public float mSlopMultiplier;
    public boolean mSplitShadeEnabled;
    public int mSplitShadeNotificationsScrimMarginBottom;
    public final NotificationStackScrollLayoutExt mStackExt;
    public boolean mStackScrollerOverscrolling;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public int mStatusBarMinHeight;
    public boolean mTouchAboveFalsingThreshold;
    public int mTouchSlop;
    public int mTrackingPointer;
    public int mTransitionToFullShadePosition;
    public float mTransitioningToFullShadeProgress;
    public float mTranslationForFullShadeTransition;
    public boolean mTwoFingerExpandPossible;
    public boolean mUseLargeScreenShadeHeader;
    public boolean mVisible;
    public final WindowManagerProvider mWindowManagerProvider;
    public boolean mScrimEnabled = true;
    public int mDisplayRightInset = 0;
    public int mDisplayLeftInset = 0;
    public float mShadeExpandedHeight = 0.0f;
    public boolean mExpansionEnabledPolicy = true;
    public boolean mExpansionEnabledAmbient = true;
    public boolean mLastMediaVisibility = false;
    public final Region mInterceptRegion = new Region();
    public final Rect mClippingAnimationEndBounds = new Rect();
    public final Rect mLastClipBounds = new Rect();
    public ValueAnimator mClippingAnimator = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.QuickSettingsControllerImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements QS.QqsHeightListener {
        public /* synthetic */ QuickSettingsControllerImpl this$0;

        @Override // com.android.systemui.plugins.qs.QS.QqsHeightListener
        public final void onQqsHeightChanged() {
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0;
            quickSettingsControllerImpl.updateHeightsOnShadeLayoutChange();
            ((NotificationPanelViewController) quickSettingsControllerImpl.mPanelViewControllerLazy.get()).positionClockAndNotifications(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.QuickSettingsControllerImpl$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ QuickSettingsControllerImpl this$0;

        public /* synthetic */ AnonymousClass2(QuickSettingsControllerImpl quickSettingsControllerImpl, int i) {
            this.$r8$classId = i;
            this.this$0 = quickSettingsControllerImpl;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mSizeChangeAnimator = null;
                    break;
                default:
                    QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0;
                    quickSettingsControllerImpl.mClippingAnimator = null;
                    quickSettingsControllerImpl.mIsTranslationResettingAnimator = false;
                    quickSettingsControllerImpl.mIsPulseExpansionResettingAnimator = false;
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ApplyClippingImmediatelyListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ExpansionHeightListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ExpansionHeightSetToMaxListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface FlingQsWithoutClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class LockscreenShadeTransitionCallback implements LockscreenShadeTransitionController.Callback {
        public /* synthetic */ QuickSettingsControllerImpl this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class NsslOverscrollTopChangedListener implements NotificationStackScrollLayout.OnOverscrollTopChangedListener {
        public /* synthetic */ QuickSettingsControllerImpl this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class QsFragmentListener implements FragmentHostManager.FragmentListener {
        public int mLastDisplayIdWithMediaVisibilityChange;
        public /* synthetic */ QuickSettingsControllerImpl this$0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.android.systemui.fragments.FragmentHostManager.FragmentListener
        public final void onFragmentViewCreated(Fragment fragment) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0;
            QS qs = (QS) fragment;
            quickSettingsControllerImpl.mQs = qs;
            qs.setPanelView(quickSettingsControllerImpl.mQsHeightListener);
            quickSettingsControllerImpl.mQs.setCollapseExpandAction(quickSettingsControllerImpl.mQsCollapseExpandAction);
            quickSettingsControllerImpl.mQs.setHeaderClickable(quickSettingsControllerImpl.isExpansionEnabled());
            quickSettingsControllerImpl.mQs.setOverscrolling(quickSettingsControllerImpl.mStackScrollerOverscrolling);
            quickSettingsControllerImpl.mQs.setInSplitShade(quickSettingsControllerImpl.mSplitShadeEnabled);
            quickSettingsControllerImpl.mQs.setIsNotificationPanelFullWidth(quickSettingsControllerImpl.mIsFullWidth);
            quickSettingsControllerImpl.mQs.setQqsHeightListener(quickSettingsControllerImpl.mQqsHeightListener);
            View view = quickSettingsControllerImpl.mQs.getView();
            QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0 quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0 = new QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0();
            quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            view.addOnLayoutChangeListener(quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0);
            QS qs2 = quickSettingsControllerImpl.mQs;
            QuickSettingsControllerImpl$$ExternalSyntheticLambda9 quickSettingsControllerImpl$$ExternalSyntheticLambda9 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda9(4);
            quickSettingsControllerImpl$$ExternalSyntheticLambda9.f$0 = this;
            VarHandle.storeStoreFence();
            qs2.setCollapsedMediaVisibilityChangedListener(quickSettingsControllerImpl$$ExternalSyntheticLambda9);
            quickSettingsControllerImpl.mLockscreenShadeTransitionController.setQS(quickSettingsControllerImpl.mQs);
            quickSettingsControllerImpl.mQsExt.setQs(quickSettingsControllerImpl.mQs);
            QS qs3 = quickSettingsControllerImpl.mQs;
            Objects.requireNonNull(qs3);
            QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2 quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2 = new QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2(0);
            quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2.f$0 = qs3;
            VarHandle.storeStoreFence();
            QS qs4 = quickSettingsControllerImpl.mQs;
            Objects.requireNonNull(qs4);
            QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2 quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda22 = new QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2(1);
            quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda22.f$0 = qs4;
            VarHandle.storeStoreFence();
            QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4 quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4 = new QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4();
            quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            quickSettingsControllerImpl.mNotificationStackScrollLayoutController.setQsHeaderBoundsProvider(new QSHeaderBoundsProvider(quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2, quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda22, quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4));
            quickSettingsControllerImpl.mQs.setScrollListener(quickSettingsControllerImpl.mQsScrollListener);
            quickSettingsControllerImpl.mQs.setExpanded(quickSettingsControllerImpl.getExpanded());
            quickSettingsControllerImpl.updateExpansion();
        }

        @Override // com.android.systemui.fragments.FragmentHostManager.FragmentListener
        public final void onFragmentViewDestroyed(Fragment fragment) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0;
            if (fragment == quickSettingsControllerImpl.mQs) {
                quickSettingsControllerImpl.mNotificationStackScrollLayoutController.setQsHeaderBoundsProvider(null);
                quickSettingsControllerImpl.mQs = null;
            }
        }
    }

    public QuickSettingsControllerImpl(Lazy lazy, NotificationPanelView notificationPanelView, QsFrameTranslateController qsFrameTranslateController, PulseExpansionHandler pulseExpansionHandler, NotificationRemoteInputManager notificationRemoteInputManager, StatusBarKeyguardViewManager statusBarKeyguardViewManager, LightBarController lightBarController, NotificationStackScrollLayoutController notificationStackScrollLayoutController, LockscreenShadeTransitionController lockscreenShadeTransitionController, NotificationShadeDepthController notificationShadeDepthController, ShadeHeaderController shadeHeaderController, ShadeTouchableRegionManager shadeTouchableRegionManager, Provider provider, PerDisplayRepository perDisplayRepository, Lazy lazy2, KeyguardStateController keyguardStateController, KeyguardBypassController keyguardBypassController, ScrimController scrimController, MediaDataManager mediaDataManager, MediaHierarchyManager mediaHierarchyManager, AmbientState ambientState, ScreenRecordUxController screenRecordUxController, FalsingManager falsingManager, AccessibilityManager accessibilityManager, LockscreenGestureLogger lockscreenGestureLogger, MetricsLogger metricsLogger, Lazy lazy3, ShadeLogger shadeLogger, DumpManager dumpManager, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, ShadeRepository shadeRepository, ShadeInteractor shadeInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, JavaAdapter javaAdapter, CastController castController, SplitShadeStateController splitShadeStateController, Lazy lazy4, Lazy lazy5, NotificationPanelViewControllerEx notificationPanelViewControllerEx, QuickSettingsControllerEx quickSettingsControllerEx, PanelAnimationEx panelAnimationEx, QSPanelOverScrollAnimationEx qSPanelOverScrollAnimationEx, Lazy lazy6, Lazy lazy7, WindowManagerProvider windowManagerProvider) {
        QuickSettingsControllerImpl$$ExternalSyntheticLambda4 quickSettingsControllerImpl$$ExternalSyntheticLambda4 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda4();
        quickSettingsControllerImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mQsHeightListener = quickSettingsControllerImpl$$ExternalSyntheticLambda4;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mQqsHeightListener = anonymousClass1;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda0 quickSettingsControllerImpl$$ExternalSyntheticLambda0 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda0(2);
        quickSettingsControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mQsCollapseExpandAction = quickSettingsControllerImpl$$ExternalSyntheticLambda0;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda6 quickSettingsControllerImpl$$ExternalSyntheticLambda6 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda6();
        quickSettingsControllerImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mQsScrollListener = quickSettingsControllerImpl$$ExternalSyntheticLambda6;
        this.mPanelClosedOrGoingCloseOnDown = true;
        this.mAnimatingHidden = false;
        this.mPanelViewControllerLazy = lazy;
        this.mPanelView = notificationPanelView;
        this.mQsFrame = (FrameLayout) notificationPanelView.findViewById(R.id.qs_frame);
        this.mKeyguardStatusBar = (KeyguardStatusBarView) notificationPanelView.findViewById(R.id.keyguard_header);
        Resources resources = notificationPanelView.getResources();
        this.mResources = resources;
        this.mSplitShadeEnabled = splitShadeStateController.shouldUseSplitNotificationShade(resources);
        this.mQsFrameTranslateController = qsFrameTranslateController;
        this.mPulseExpansionHandler = pulseExpansionHandler;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda0 quickSettingsControllerImpl$$ExternalSyntheticLambda02 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda0(3);
        quickSettingsControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        pulseExpansionHandler.setPulseExpandAbortListener(quickSettingsControllerImpl$$ExternalSyntheticLambda02);
        this.mRemoteInputManager = notificationRemoteInputManager;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.mLightBarController = lightBarController;
        this.mNotificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.mLockscreenShadeTransitionController = lockscreenShadeTransitionController;
        this.mDepthController = notificationShadeDepthController;
        this.mShadeHeaderController = shadeHeaderController;
        this.mShadeTouchableRegionManager = shadeTouchableRegionManager;
        this.mKeyguardStateController = keyguardStateController;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mScrimController = scrimController;
        this.mMediaDataManager = mediaDataManager;
        this.mMediaHierarchyManager = mediaHierarchyManager;
        this.mAmbientState = ambientState;
        this.mRecordingController = screenRecordUxController;
        this.mFalsingManager = falsingManager;
        this.mAccessibilityManager = accessibilityManager;
        this.mLockscreenGestureLogger = lockscreenGestureLogger;
        this.mMetricsLogger = metricsLogger;
        this.mShadeLog = shadeLogger;
        this.mDeviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.mCastController = castController;
        this.mInteractionJankMonitorLazy = lazy3;
        this.mShadeRepository = shadeRepository;
        this.mShadeInteractor = shadeInteractor;
        this.mActiveNotificationsInteractor = activeNotificationsInteractor;
        this.mCommunalTransitionViewModelLazy = lazy4;
        this.mJavaAdapter = javaAdapter;
        this.mPanelExt = notificationPanelViewControllerEx;
        this.mQsExt = quickSettingsControllerEx;
        this.mStackExt = (NotificationStackScrollLayoutExt) DependencyEx.sDependency.getDependency(NotificationStackScrollLayoutExt.class);
        this.mPanelAnimationEx = panelAnimationEx;
        this.mOverScrollAnimationEx = qSPanelOverScrollAnimationEx;
        LockscreenShadeTransitionCallback lockscreenShadeTransitionCallback = new LockscreenShadeTransitionCallback();
        lockscreenShadeTransitionCallback.this$0 = this;
        VarHandle.storeStoreFence();
        lockscreenShadeTransitionController.addCallback(lockscreenShadeTransitionCallback);
        this.mSeparateNotificationAndQSEx = lazy6;
        this.mOplusLockscreenShadeTransitionControllerLazy = lazy7;
        dumpManager.registerDumpable(this);
        this.mWindowManagerProvider = windowManagerProvider;
    }

    private float getCurrentVelocity() {
        VelocityTracker velocityTracker = this.mQsVelocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000);
        return this.mQsVelocityTracker.getYVelocity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDisplayId() {
        return this.mPanelView.getContext().getDisplayId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOverScrolling(boolean z) {
        this.mStackScrollerOverscrolling = z;
        this.mStackExt.setStackScrollerOverScrolling(z);
        QS qs = this.mQs;
        if (qs != null) {
            qs.setOverscrolling(z);
        }
    }

    private void setQsFullScreen(boolean z) {
        this.mShadeRepository.setLegacyQsFullscreen(z);
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        notificationStackScrollLayoutController.setQsFullScreen(z);
        boolean z2 = true;
        if (this.mBarState == 1 || (z && !this.mExpansionFromOverscroll)) {
            z2 = false;
        }
        notificationStackScrollLayoutController.setScrollingEnabled(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShouldUpdateSquishinessOnMedia(boolean z) {
        QS qs = this.mQs;
        if (qs != null) {
            qs.setShouldUpdateSquishinessOnMedia(z);
        }
    }

    private void setTracking(boolean z) {
        if (z && this.mExpansionFromOverscroll) {
            NotificationStackScrollLayout view = this.mNotificationStackScrollLayoutController.getView();
            ValueAnimator valueAnimator = view.mStateAnimator.mTopOverScrollAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (view.getCurrentOverScrollAmount(true) > 0.0f) {
                view.mDontReportNextOverScroll = true;
                view.setOverScrollAmount(0.0f, true, false, true);
            }
            this.mLastOverscroll = 0.0f;
            this.mExpansionFromOverscroll = false;
            setOverScrolling(false);
        }
        this.mShadeRepository.setLegacyQsTracking(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyClippingImmediately(int r22, int r23, int r24, int r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.QuickSettingsControllerImpl.applyClippingImmediately(int, int, int, int, boolean):void");
    }

    public final void beginJankMonitoring(boolean z) {
        Executor executor = BackgroundThread.getExecutor();
        QuickSettingsControllerImpl$$ExternalSyntheticLambda8 quickSettingsControllerImpl$$ExternalSyntheticLambda8 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda8();
        quickSettingsControllerImpl$$ExternalSyntheticLambda8.f$0 = this;
        quickSettingsControllerImpl$$ExternalSyntheticLambda8.f$1 = z;
        VarHandle.storeStoreFence();
        executor.execute(quickSettingsControllerImpl$$ExternalSyntheticLambda8);
    }

    @VisibleForTesting
    public int calculateBottomCornerRadius(float f) {
        return (int) MathUtils.lerp(f, this.mScrimCornerRadius, Math.min(calculateBottomRadiusProgress(), 1.0f));
    }

    public final int calculateBottomPosition(float f) {
        if (this.mTransitioningToFullShadeProgress > 0.0f) {
            return this.mTransitionToFullShadePosition;
        }
        int qsMinExpansionHeight = this.mQs.getQsMinExpansionHeight();
        int headerTranslation = ((int) getHeaderTranslation()) + qsMinExpansionHeight;
        int desiredHeight = this.mQs.getDesiredHeight() + (this.mUseLargeScreenShadeHeader ? this.mLargeScreenShadeHeaderHeight : 0);
        if (headerTranslation <= desiredHeight || headerTranslation != qsMinExpansionHeight) {
            return (int) MathUtils.lerp(headerTranslation, desiredHeight, f);
        }
        LogUtil.i(LogUtil.TAG_QS, "QuickSettingsController", "qsBottomYFrom > qsBottomYTo, return qsMinExpansionHeight");
        return qsMinExpansionHeight;
    }

    @VisibleForTesting
    public float calculateBottomRadiusProgress() {
        return (1.0f - this.mScrimController.getBackScaling()) * 100.0f;
    }

    public final int calculatePanelHeightExpanded(int i) {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        float height = (notificationStackScrollLayoutController.getHeight() - notificationStackScrollLayoutController.getEmptyBottomMargin()) - notificationStackScrollLayoutController.getTopPadding();
        if (notificationStackScrollLayoutController.getNotGoneChildCount() == 0) {
            StackScrollerDecorView stackScrollerDecorView = notificationStackScrollLayoutController.mView.mEmptyShadeView;
            if (stackScrollerDecorView == null ? false : stackScrollerDecorView.mIsVisible) {
                height = notificationStackScrollLayoutController.getEmptyShadeViewHeight();
            }
        }
        int iIntValue = this.mMaxExpansionHeight;
        ValueAnimator valueAnimator = this.mSizeChangeAnimator;
        if (valueAnimator != null) {
            iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
        if (this.mBarState != 1) {
            i = 0;
        }
        float topPaddingOverflow = notificationStackScrollLayoutController.getTopPaddingOverflow() + Math.max(iIntValue, i) + height;
        if (topPaddingOverflow > notificationStackScrollLayoutController.getHeight()) {
            topPaddingOverflow = Math.max(notificationStackScrollLayoutController.getLayoutMinHeight() + iIntValue, notificationStackScrollLayoutController.getHeight());
        }
        return (int) topPaddingOverflow;
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final void closeQs() {
        boolean z = this.mSplitShadeEnabled;
        ShadeLogger shadeLogger = this.mShadeLog;
        if (z) {
            shadeLogger.d("Closing QS while in split shade");
        }
        ValueAnimator valueAnimator = this.mExpansionAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        setExpansionHeight(getMinExpansionHeight());
        shadeLogger.d("Closing QS, minHeight=" + getMinExpansionHeight());
        if (getExpanded()) {
            setExpanded(false);
            shadeLogger.d("QsExpanded state exception in closeQs, force set to false");
        }
        setExpandImmediate(false);
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final void closeQsCustomizer() {
        QS qs = this.mQs;
        if (qs != null) {
            qs.closeCustomizer();
        }
    }

    @Override // com.android.systemui.shade.OplusQuickSettingsController
    public final float computeExpansionFraction() {
        if (this.mAnimatingHiddenFromCollapsed) {
            return 0.0f;
        }
        return Math.min(1.0f, (this.mExpansionHeight - this.mMinExpansionHeight) / (this.mMaxExpansionHeight - r1));
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("QuickSettingsController:");
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.increaseIndent();
        indentingPrintWriterAsIndenting.print("getExpanded()=");
        indentingPrintWriterAsIndenting.println(getExpanded());
        indentingPrintWriterAsIndenting.print("isExpandImmediate()=");
        indentingPrintWriterAsIndenting.println(isExpandImmediate());
        indentingPrintWriterAsIndenting.print("mAnimateNextNotificationBounds=");
        indentingPrintWriterAsIndenting.println(this.mAnimateNextNotificationBounds);
        indentingPrintWriterAsIndenting.print("mAnimating=");
        indentingPrintWriterAsIndenting.println(this.mAnimating);
        indentingPrintWriterAsIndenting.print("mAnimatingHiddenFromCollapsed=");
        indentingPrintWriterAsIndenting.println(this.mAnimatingHiddenFromCollapsed);
        indentingPrintWriterAsIndenting.print("mAnimatorExpand=");
        indentingPrintWriterAsIndenting.println(this.mAnimatorExpand);
        indentingPrintWriterAsIndenting.print("mBarState=");
        indentingPrintWriterAsIndenting.println(this.mBarState);
        indentingPrintWriterAsIndenting.print("mCachedGestureInsets=");
        indentingPrintWriterAsIndenting.println(this.mCachedGestureInsets);
        indentingPrintWriterAsIndenting.print("mCachedWindowWidth=");
        indentingPrintWriterAsIndenting.println(this.mCachedWindowWidth);
        indentingPrintWriterAsIndenting.print("mClippingAnimationEndBounds=");
        indentingPrintWriterAsIndenting.println(this.mClippingAnimationEndBounds);
        indentingPrintWriterAsIndenting.print("mCollapsedOnDown=");
        indentingPrintWriterAsIndenting.println(this.mCollapsedOnDown);
        indentingPrintWriterAsIndenting.print("mConflictingExpansionGesture=");
        indentingPrintWriterAsIndenting.println(this.mConflictingExpansionGesture);
        indentingPrintWriterAsIndenting.print("mDistanceForFullShadeTransition=");
        indentingPrintWriterAsIndenting.println(this.mDistanceForFullShadeTransition);
        indentingPrintWriterAsIndenting.print("mDisplayLeftInset=");
        indentingPrintWriterAsIndenting.println(this.mDisplayLeftInset);
        indentingPrintWriterAsIndenting.print("mDisplayRightInset=");
        indentingPrintWriterAsIndenting.println(this.mDisplayRightInset);
        indentingPrintWriterAsIndenting.print("mDozing=");
        indentingPrintWriterAsIndenting.println(this.mDozing);
        indentingPrintWriterAsIndenting.print("mEnableClipping=");
        indentingPrintWriterAsIndenting.println(this.mEnableClipping);
        indentingPrintWriterAsIndenting.print("mExpandedWhenExpandingStarted=");
        indentingPrintWriterAsIndenting.println(this.mExpandedWhenExpandingStarted);
        indentingPrintWriterAsIndenting.print("mExpansionEnabledAmbient=");
        indentingPrintWriterAsIndenting.println(this.mExpansionEnabledAmbient);
        indentingPrintWriterAsIndenting.print("mExpansionEnabledPolicy=");
        indentingPrintWriterAsIndenting.println(this.mExpansionEnabledPolicy);
        indentingPrintWriterAsIndenting.print("mExpansionFromOverscroll=");
        indentingPrintWriterAsIndenting.println(this.mExpansionFromOverscroll);
        indentingPrintWriterAsIndenting.print("mExpansionHeight=");
        indentingPrintWriterAsIndenting.println(this.mExpansionHeight);
        indentingPrintWriterAsIndenting.print("mFalsingThreshold=");
        indentingPrintWriterAsIndenting.println(this.mFalsingThreshold);
        indentingPrintWriterAsIndenting.print("mFullyExpanded=");
        indentingPrintWriterAsIndenting.println(this.mFullyExpanded);
        indentingPrintWriterAsIndenting.print("mInitialHeightOnTouch=");
        indentingPrintWriterAsIndenting.println(this.mInitialHeightOnTouch);
        indentingPrintWriterAsIndenting.print("mInitialTouchX=");
        indentingPrintWriterAsIndenting.println(this.mInitialTouchX);
        indentingPrintWriterAsIndenting.print("mInitialTouchY=");
        indentingPrintWriterAsIndenting.println(this.mInitialTouchY);
        indentingPrintWriterAsIndenting.print("mInterceptRegion=");
        indentingPrintWriterAsIndenting.println(this.mInterceptRegion);
        indentingPrintWriterAsIndenting.print("mIsFullWidth=");
        indentingPrintWriterAsIndenting.println(this.mIsFullWidth);
        indentingPrintWriterAsIndenting.print("mIsPulseExpansionResettingAnimator=");
        indentingPrintWriterAsIndenting.println(this.mIsPulseExpansionResettingAnimator);
        indentingPrintWriterAsIndenting.print("mIsTranslationResettingAnimator=");
        indentingPrintWriterAsIndenting.println(this.mIsTranslationResettingAnimator);
        indentingPrintWriterAsIndenting.print("mLargeScreenShadeHeaderHeight=");
        indentingPrintWriterAsIndenting.println(this.mLargeScreenShadeHeaderHeight);
        indentingPrintWriterAsIndenting.print("mLastClipBounds=");
        indentingPrintWriterAsIndenting.println(this.mLastClipBounds);
        indentingPrintWriterAsIndenting.print("mLastOverscroll=");
        indentingPrintWriterAsIndenting.println(this.mLastOverscroll);
        indentingPrintWriterAsIndenting.print("mLastShadeFlingWasExpanding=");
        indentingPrintWriterAsIndenting.println(this.mLastShadeFlingWasExpanding);
        indentingPrintWriterAsIndenting.print("mLockscreenNotificationPadding=");
        indentingPrintWriterAsIndenting.println(this.mLockscreenNotificationPadding);
        indentingPrintWriterAsIndenting.print("mMaxExpansionHeight=");
        indentingPrintWriterAsIndenting.println(this.mMaxExpansionHeight);
        indentingPrintWriterAsIndenting.print("mMinExpansionHeight=");
        indentingPrintWriterAsIndenting.println(this.mMinExpansionHeight);
        indentingPrintWriterAsIndenting.print("mNotificationBoundsAnimationDelay=");
        indentingPrintWriterAsIndenting.println(0L);
        indentingPrintWriterAsIndenting.print("mNotificationBoundsAnimationDuration=");
        indentingPrintWriterAsIndenting.println(this.mNotificationBoundsAnimationDuration);
        indentingPrintWriterAsIndenting.print("mQuickQsHeaderHeight=");
        indentingPrintWriterAsIndenting.println(this.mQuickQsHeaderHeight);
        indentingPrintWriterAsIndenting.print("mScrimCornerRadius=");
        indentingPrintWriterAsIndenting.println(this.mScrimCornerRadius);
        indentingPrintWriterAsIndenting.print("mScrimEnabled=");
        indentingPrintWriterAsIndenting.println(this.mScrimEnabled);
        indentingPrintWriterAsIndenting.print("mScreenCornerRadius=");
        indentingPrintWriterAsIndenting.println(this.mScreenCornerRadius);
        indentingPrintWriterAsIndenting.print("mShadeExpandedFraction=");
        indentingPrintWriterAsIndenting.println(this.mShadeExpandedFraction);
        indentingPrintWriterAsIndenting.print("mShadeExpandedHeight=");
        indentingPrintWriterAsIndenting.println(this.mShadeExpandedHeight);
        indentingPrintWriterAsIndenting.print("mSlopMultiplier=");
        indentingPrintWriterAsIndenting.println(this.mSlopMultiplier);
        indentingPrintWriterAsIndenting.print("mSplitShadeEnabled=");
        indentingPrintWriterAsIndenting.println(this.mSplitShadeEnabled);
        indentingPrintWriterAsIndenting.print("mSplitShadeNotificationsScrimMarginBottom=");
        indentingPrintWriterAsIndenting.println(this.mSplitShadeNotificationsScrimMarginBottom);
        indentingPrintWriterAsIndenting.print("mStackScrollerOverscrolling=");
        indentingPrintWriterAsIndenting.println(this.mStackScrollerOverscrolling);
        indentingPrintWriterAsIndenting.print("mStatusBarMinHeight=");
        indentingPrintWriterAsIndenting.println(this.mStatusBarMinHeight);
        indentingPrintWriterAsIndenting.print("mTouchAboveFalsingThreshold=");
        indentingPrintWriterAsIndenting.println(this.mTouchAboveFalsingThreshold);
        indentingPrintWriterAsIndenting.print("mTouchSlop=");
        indentingPrintWriterAsIndenting.println(this.mTouchSlop);
        indentingPrintWriterAsIndenting.print("mTracking=");
        indentingPrintWriterAsIndenting.println(isTracking());
        indentingPrintWriterAsIndenting.print("mTrackingPointer=");
        indentingPrintWriterAsIndenting.println(this.mTrackingPointer);
        indentingPrintWriterAsIndenting.print("mTransitionToFullShadePosition=");
        indentingPrintWriterAsIndenting.println(this.mTransitionToFullShadePosition);
        indentingPrintWriterAsIndenting.print("mTransitioningToFullShadeProgress=");
        indentingPrintWriterAsIndenting.println(this.mTransitioningToFullShadeProgress);
        indentingPrintWriterAsIndenting.print("mTranslationForFullShadeTransition=");
        indentingPrintWriterAsIndenting.println(this.mTranslationForFullShadeTransition);
        indentingPrintWriterAsIndenting.print("mTwoFingerExpandPossible=");
        indentingPrintWriterAsIndenting.println(this.mTwoFingerExpandPossible);
        indentingPrintWriterAsIndenting.print("mUseLargeScreenShadeHeader=");
        indentingPrintWriterAsIndenting.println(this.mUseLargeScreenShadeHeader);
        indentingPrintWriterAsIndenting.print("mVisible=");
        indentingPrintWriterAsIndenting.println(this.mVisible);
        indentingPrintWriterAsIndenting.print("displayId=");
        indentingPrintWriterAsIndenting.println(this.mPanelView.getContext().getDisplayId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d1  */
    @Override // com.android.systemui.shade.QuickSettingsController, com.android.systemui.shade.OplusQuickSettingsController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void flingQs(float r21, int r22, final java.lang.Runnable r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.QuickSettingsControllerImpl.flingQs(float, int, java.lang.Runnable, boolean):void");
    }

    public AmbientState getAmbientState() {
        return this.mAmbientState;
    }

    public int getBarState() {
        return this.mBarState;
    }

    public float getEdgePosition() {
        float f = this.mQuickQsHeaderHeight;
        AmbientState ambientState = this.mAmbientState;
        return Math.max(ambientState.getExpansionFraction() * f, ((ambientState.getExpansionFraction() * ambientState.getStackTopMargin()) + ambientState.getStackY()) - ambientState.getScrollY());
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public boolean getExpanded() {
        return ((Boolean) this.mShadeRepository.getLegacyIsQsExpanded().getValue()).booleanValue();
    }

    public boolean getExpandedWhenExpandingStarted() {
        return this.mExpandedWhenExpandingStarted;
    }

    public float getExpansionHeight() {
        return this.mExpansionHeight;
    }

    public int getFalsingThreshold() {
        return this.mFalsingThreshold;
    }

    @Override // com.android.systemui.shade.QuickSettingsController, com.android.systemui.shade.OplusQuickSettingsController
    public boolean getFullyExpanded() {
        return this.mFullyExpanded;
    }

    public int getHeaderHeight() {
        if (isQsFragmentCreated()) {
            return this.mQs.getQsMinExpansionHeight();
        }
        return 0;
    }

    public float getHeaderTranslation() {
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mPanelExt;
        notificationPanelViewControllerEx.getClass();
        boolean z = notificationPanelViewControllerEx instanceof NotificationPanelViewControllerExImp;
        if (z || !this.mSplitShadeEnabled) {
            boolean zIsOnLockscreenNtfCenter = ((OplusLockscreenShadeTransitionControllerEx) this.mOplusLockscreenShadeTransitionControllerLazy.get()).isOnLockscreenNtfCenter();
            int i = this.mBarState;
            KeyguardBypassController keyguardBypassController = this.mKeyguardBypassController;
            if ((i == 1 || zIsOnLockscreenNtfCenter) && !keyguardBypassController.getBypassEnabled()) {
                return this.mQs != null ? -r8.getQsMinExpansionHeight() : 0;
            }
            if (!this.mSplitShadeEnabled || !FeatureOption.getUseLayeredPanelAnimation() || !getExpanded()) {
                boolean z2 = this.mSplitShadeEnabled;
                float f = this.mShadeExpandedHeight;
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
                float fCalculateStackAppearFraction = z2 ? notificationStackScrollLayoutController.mView.calculateStackAppearFraction(f) : notificationStackScrollLayoutController.mView.calculateAppearFraction();
                float f2 = -getExpansionHeight();
                if (keyguardBypassController.getBypassEnabled() && this.mBarState == 1) {
                    fCalculateStackAppearFraction = notificationStackScrollLayoutController.mView.calculateAppearFractionBypassInternal();
                    QS qs = this.mQs;
                    f2 = qs != null ? -qs.getQsMinExpansionHeight() : 0;
                }
                if (z && this.mSplitShadeEnabled) {
                    f2 -= this.mLargeScreenShadeHeaderHeight;
                }
                return z ? (this.mSplitShadeEnabled || notificationStackScrollLayoutController.getView().isHeadsUpTransition() || ((NotificationPanelViewController) this.mPanelViewControllerLazy.get()).mExpandingFromHeadsUp) ? MathUtils.lerp(f2, 0.0f, Math.min(1.0f, fCalculateStackAppearFraction)) : NotificationUtils.interpolate(f2, 0.0f, this.mAmbientState.getExpansionFraction()) : MathUtils.lerp(f2, 0.0f, Math.min(1.0f, fCalculateStackAppearFraction));
            }
        }
        return 0.0f;
    }

    public float getInitialTouchY() {
        return this.mInitialTouchY;
    }

    public KeyguardBypassController getKeyguardBypassController() {
        return this.mKeyguardBypassController;
    }

    public int getLargeScreenShadeHeaderHeight() {
        return this.mLargeScreenShadeHeaderHeight;
    }

    public float getLockscreenShadeDragProgress() {
        return this.mTransitioningToFullShadeProgress > 0.0f ? this.mLockscreenShadeTransitionController.getQSDragProgress() : computeExpansionFraction();
    }

    public int getMaxExpansionHeight() {
        return this.mMaxExpansionHeight;
    }

    @Override // com.android.systemui.shade.QuickSettingsController, com.android.systemui.shade.OplusQuickSettingsController
    public int getMinExpansionHeight() {
        return this.mMinExpansionHeight;
    }

    public NotificationStackScrollLayoutController getNotificationStackScrollLayoutController() {
        return this.mNotificationStackScrollLayoutController;
    }

    @Override // com.android.systemui.shade.QuickSettingsController, com.android.systemui.shade.OplusQuickSettingsController
    public QS getQs() {
        return this.mQs;
    }

    public QuickSettingsControllerEx getQsExt() {
        return this.mQsExt;
    }

    public FragmentHostManager.FragmentListener getQsFragmentListener() {
        QsFragmentListener qsFragmentListener = new QsFragmentListener();
        qsFragmentListener.this$0 = this;
        qsFragmentListener.mLastDisplayIdWithMediaVisibilityChange = 0;
        VarHandle.storeStoreFence();
        return qsFragmentListener;
    }

    public float getQuickQsHeaderHeight() {
        return this.mQuickQsHeaderHeight;
    }

    public ScrimController getScrimController() {
        return this.mScrimController;
    }

    @VisibleForTesting
    public int getScrimCornerRadius() {
        return this.mScrimCornerRadius;
    }

    @VisibleForTesting
    public float getShadeExpandedHeight() {
        return this.mShadeExpandedHeight;
    }

    public int getTransitionToFullShadePosition() {
        return this.mTransitionToFullShadePosition;
    }

    public float getTransitioningToFullShadeProgress() {
        return this.mTransitioningToFullShadeProgress;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleTouch(android.view.MotionEvent r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1104
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.QuickSettingsControllerImpl.handleTouch(android.view.MotionEvent, boolean, boolean):boolean");
    }

    @VisibleForTesting
    public boolean isConflictingExpansionGesture() {
        return this.mConflictingExpansionGesture;
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final boolean isCustomizing() {
        return isQsFragmentCreated() && this.mQs.isCustomizing();
    }

    @VisibleForTesting
    public boolean isExpandImmediate() {
        return ((Boolean) this.mShadeRepository.getLegacyExpandImmediate().getValue()).booleanValue();
    }

    public final boolean isExpansionEnabled() {
        if (this.mExpansionEnabledPolicy && this.mExpansionEnabledAmbient) {
            return (this.mRemoteInputManager.isRemoteInputActive() && this.mPanelView.getRootWindowInsets().isVisible(WindowInsets.Type.ime())) ? false : true;
        }
        return false;
    }

    @VisibleForTesting
    public boolean isOpenQsEvent(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int actionMasked = motionEvent.getActionMasked();
        return (actionMasked == 5 && pointerCount == 2) || (actionMasked == 0 && (motionEvent.isButtonPressed(32) || motionEvent.isButtonPressed(64))) || (actionMasked == 0 && (motionEvent.isButtonPressed(2) || motionEvent.isButtonPressed(4)));
    }

    public final boolean isQsFragmentCreated() {
        return this.mQs != null;
    }

    @Override // com.android.systemui.shade.OplusQuickSettingsController
    public final boolean isQsVisible() {
        return this.mVisible;
    }

    public final boolean isSeparateQSEnable() {
        Lazy lazy = this.mSeparateNotificationAndQSEx;
        return lazy != null && ((OplusSeparateNotificationAndQSEx) lazy.get()).enableSeparateNotificationAndQS();
    }

    public final boolean isSplitShadeAndTouchXOutsideQs(float f) {
        if (this.mSplitShadeEnabled) {
            return f < this.mQsFrame.getX() || f > this.mQsFrame.getX() + ((float) this.mQsFrame.getWidth());
        }
        return false;
    }

    @Override // com.android.systemui.shade.OplusQuickSettingsController
    public final boolean isSplitShadeEnabled() {
        return this.mSplitShadeEnabled;
    }

    @VisibleForTesting
    public boolean isTracking() {
        return ((Boolean) this.mShadeRepository.getLegacyQsTracking().getValue()).booleanValue();
    }

    @VisibleForTesting
    public boolean isTwoFingerExpandPossible() {
        return this.mTwoFingerExpandPossible;
    }

    public final void loadDimens() {
        NotificationPanelView notificationPanelView = this.mPanelView;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(notificationPanelView.getContext());
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mSlopMultiplier = viewConfiguration.getScaledAmbiguousGestureMultiplier();
        this.mStatusBarMinHeight = SystemBarUtils.getStatusBarHeight(notificationPanelView.getContext());
        this.mScrimCornerRadius = this.mResources.getDimensionPixelSize(R.dimen.notification_scrim_corner_radius);
        this.mScreenCornerRadius = (int) ScreenDecorationsUtils.getWindowCornerRadius(notificationPanelView.getContext());
        this.mFalsingThreshold = this.mResources.getDimensionPixelSize(R.dimen.qs_falsing_threshold);
        this.mLockscreenNotificationPadding = this.mResources.getDimensionPixelSize(R.dimen.notification_side_paddings_single);
        this.mDistanceForFullShadeTransition = this.mResources.getDimensionPixelSize(R.dimen.lockscreen_shade_qs_transition_distance);
        StringBuilder sb = new StringBuilder("loadDimens in QuickSettingsControllerImpl for display=");
        sb.append(getDisplayId());
        sb.append(" mScrimCornerRadius=");
        Fragment$5$$ExternalSyntheticOutline0.m(this.mScrimCornerRadius, "b/445707756", sb);
    }

    public final void onExpansionStarted() {
        ValueAnimator valueAnimator = this.mExpansionAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ((NotificationPanelViewController) this.mPanelViewControllerLazy.get()).cancelHeightAnimator();
        DejankUtils.notifyRendererOfExpensiveFrame(this.mPanelView, "onExpansionStarted");
        float f = this.mExpansionHeight;
        setExpansionHeight(f);
        this.mNotificationStackScrollLayoutController.checkSnoozeLeavebehind();
        if (f != 0.0f || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mCanDismissLockScreen) {
            return;
        }
        this.mDeviceEntryFaceAuthInteractor.onShadeExpansionStarted();
    }

    @VisibleForTesting
    public void onHeightChanged() {
        this.mMaxExpansionHeight = isQsFragmentCreated() ? this.mQs.getDesiredHeight() : 0;
        if (getExpanded() && this.mFullyExpanded) {
            this.mExpansionHeight = this.mMaxExpansionHeight;
            ExpansionHeightSetToMaxListener expansionHeightSetToMaxListener = this.mExpansionHeightSetToMaxListener;
            if (expansionHeightSetToMaxListener != null) {
                ((NotificationPanelViewController$$ExternalSyntheticLambda3) expansionHeightSetToMaxListener).onExpansionHeightSetToMax(true);
            }
        }
        if (this.mAccessibilityManager.isEnabled()) {
            this.mPanelView.getRootView().setAccessibilityPaneTitle(((NotificationPanelViewController) this.mPanelViewControllerLazy.get()).determineAccessibilityPaneTitle());
        }
        this.mNotificationStackScrollLayoutController.setMaxTopPadding(this.mMaxExpansionHeight);
    }

    public final boolean onIntercept(MotionEvent motionEvent) {
        PanelAnimationEx panelAnimationEx;
        int pointerId;
        if (!this.mQsExt.isCoveringOrCoveredQs() && !((OplusLockscreenShadeTransitionControllerEx) this.mOplusLockscreenShadeTransitionControllerLazy.get()).isOnOrGoingOrLeavingNtfCenter()) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mTrackingPointer);
            if (iFindPointerIndex < 0) {
                this.mTrackingPointer = motionEvent.getPointerId(0);
                iFindPointerIndex = 0;
            }
            float x = motionEvent.getX(iFindPointerIndex);
            float y = motionEvent.getY(iFindPointerIndex);
            int actionMasked = motionEvent.getActionMasked();
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
            ShadeLogger shadeLogger = this.mShadeLog;
            Lazy lazy = this.mPanelViewControllerLazy;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        float f = y - this.mInitialTouchY;
                        trackMovement(motionEvent);
                        if (!this.mExpansionFromOverscroll) {
                            if (isTracking()) {
                                setExpansionHeight(f + this.mInitialHeightOnTouch);
                                trackMovement(motionEvent);
                                return true;
                            }
                            int classification = motionEvent.getClassification();
                            int i = this.mTouchSlop;
                            float f2 = classification == 1 ? i * this.mSlopMultiplier : i;
                            if ((f <= f2 && (f >= (-f2) || !getExpanded())) || Math.abs(f) <= Math.abs(x - this.mInitialTouchX) || (((panelAnimationEx = this.mPanelAnimationEx) != null && panelAnimationEx.getUseLayeredAnimation() && ((NotificationPanelViewController) lazy.get()).isCollapsing()) || !shouldQuickSettingsIntercept(this.mInitialTouchX, this.mInitialTouchY, f, motionEvent))) {
                                this.mShadeLog.logQsTrackingNotStarted(this.mInitialTouchY, y, f, f2, getExpanded(), ((NotificationPanelViewController) lazy.get()).isKeyguardShowing(), isExpansionEnabled(), motionEvent.getDownTime());
                                return false;
                            }
                            shadeLogger.onQsInterceptMoveQsTrackingEnabled(f);
                            setTracking(true);
                            traceQsJank(true, false);
                            onExpansionStarted();
                            ((NotificationPanelViewController) lazy.get()).notifyExpandingFinished();
                            float f3 = this.mExpansionHeight;
                            this.mInitialHeightOnTouch = f3;
                            if (panelAnimationEx != null) {
                                panelAnimationEx.setKeyguardStartValue(f3);
                            }
                            this.mInitialTouchY = y;
                            this.mInitialTouchX = x;
                            notificationStackScrollLayoutController.mView.cancelLongPress();
                            QS qs = this.mQs;
                            if (qs != null) {
                                qs.setExpanded(true);
                                this.mMediaHierarchyManager.setQsExpanded(true);
                            }
                            return true;
                        }
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_NOTIFICATION, "QuickSettingsController", "onQsIntercept: skip MOVE intercept while expansionFromOverscroll h=" + f);
                            return false;
                        }
                    } else if (actionMasked != 3) {
                        if (actionMasked == 6 && this.mTrackingPointer == (pointerId = motionEvent.getPointerId(motionEvent.getActionIndex()))) {
                            int i2 = motionEvent.getPointerId(0) != pointerId ? 0 : 1;
                            this.mTrackingPointer = motionEvent.getPointerId(i2);
                            this.mInitialTouchX = motionEvent.getX(i2);
                            this.mInitialTouchY = motionEvent.getY(i2);
                            return false;
                        }
                    }
                }
                trackMovement(motionEvent);
                shadeLogger.logMotionEvent(motionEvent, "onQsIntercept: up action, QS tracking disabled");
                setTracking(false);
                return false;
            }
            this.mInitialTouchY = y;
            this.mInitialTouchX = x;
            VelocityTracker velocityTracker = this.mQsVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.mQsVelocityTracker = VelocityTracker.obtain();
            trackMovement(motionEvent);
            float fComputeExpansionFraction = computeExpansionFraction();
            this.mPanelClosedOrGoingCloseOnDown = fComputeExpansionFraction == 0.0f || this.mAnimatingHidden;
            if (!this.mSplitShadeEnabled) {
                double d = fComputeExpansionFraction;
                if (d > 0.0d && d < 1.0d) {
                    shadeLogger.logMotionEvent(motionEvent, "onQsIntercept: down action, QS partially expanded/collapsed");
                    return true;
                }
            }
            if (((NotificationPanelViewController) lazy.get()).isKeyguardShowing() && shouldQuickSettingsIntercept(this.mInitialTouchX, this.mInitialTouchY, 0.0f, motionEvent)) {
                this.mPanelView.getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (this.mExpansionAnimator != null) {
                this.mInitialHeightOnTouch = this.mExpansionHeight;
                shadeLogger.logMotionEvent(motionEvent, "onQsIntercept: down action, QS tracking enabled");
                setTracking(true);
                traceQsJank(true, false);
                notificationStackScrollLayoutController.mView.cancelLongPress();
            }
        }
        return false;
    }

    public void setApplyClippingImmediatelyListener(ApplyClippingImmediatelyListener applyClippingImmediatelyListener) {
        this.mApplyClippingImmediatelyListener = applyClippingImmediatelyListener;
    }

    public void setBarState(int i) {
        this.mBarState = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036 A[PHI: r2
  0x0036: PHI (r2v7 float) = (r2v3 float), (r2v3 float), (r2v9 float) binds: [B:15:0x0038, B:17:0x0046, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setClippingBounds() {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.QuickSettingsControllerImpl.setClippingBounds():void");
    }

    public void setCollapsedOnDown(boolean z) {
        this.mCollapsedOnDown = z;
    }

    public void setDozing(boolean z) {
        this.mDozing = z;
    }

    public void setExpandImmediate(boolean z) {
        if (z != isExpandImmediate()) {
            this.mShadeLog.logQsExpandImmediateChanged(z);
            this.mShadeRepository.setLegacyExpandImmediate(z);
        }
    }

    @VisibleForTesting
    public void setExpanded(boolean z) {
        boolean z2 = getExpanded() != z;
        QsStatisticUtil.collectCollapsedQsSecondaryExpandEvent(getExpanded(), this.mPanelView.getContext());
        if (z2) {
            this.mShadeRepository.setLegacyIsQsExpanded(z);
            updateQsState();
            NotificationPanelViewController notificationPanelViewController = (NotificationPanelViewController) this.mPanelViewControllerLazy.get();
            notificationPanelViewController.updateExpandedHeightToMaxHeight();
            notificationPanelViewController.updateSystemUiStateFlags();
            NavigationBarView navigationBarView = ((NavigationBarControllerImpl) notificationPanelViewController.mNavigationBarController).getNavigationBarView(notificationPanelViewController.mDisplayId);
            if (navigationBarView != null) {
                navigationBarView.updateSlippery();
            }
            this.mShadeLog.logQsExpansionChanged("QS Expansion Changed.", z, getMinExpansionHeight(), getMaxExpansionHeight(), this.mStackScrollerOverscrolling, this.mAnimatorExpand, this.mAnimating);
        }
    }

    public void setExpansionEnabledPolicy(boolean z) {
        this.mExpansionEnabledPolicy = z;
        QS qs = this.mQs;
        if (qs != null) {
            qs.setHeaderClickable(isExpansionEnabled());
        }
    }

    public void setExpansionHeight(float f) {
        if (this.mExpansionHeight == f) {
            return;
        }
        if (this.mPanelExt.forbidQsExpansion() && !this.mStatusBarKeyguardViewManager.mStatusBarStateController.isDozing()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "QuickSettingsController", "setQsExpansion forbidQsExpansion");
                return;
            }
            return;
        }
        int maxExpansionHeight = getMaxExpansionHeight();
        float f2 = maxExpansionHeight;
        float fMin = Math.min(Math.max(f, getMinExpansionHeight()), f2);
        this.mFullyExpanded = fMin == f2 && maxExpansionHeight != 0;
        boolean z = !this.mAnimatorExpand && this.mAnimating;
        if (fMin > getMinExpansionHeight() && !getExpanded() && !this.mStackScrollerOverscrolling && !this.mDozing && !z) {
            setExpanded(true);
            this.mShadeLog.d("setExpansionHeight, setExpanded to true, height=" + fMin);
        } else if (fMin <= getMinExpansionHeight() && getExpanded()) {
            setExpanded(false);
        }
        this.mExpansionHeight = fMin;
        updateExpansion();
        ExpansionHeightListener expansionHeightListener = this.mExpansionHeightListener;
        if (expansionHeightListener != null) {
            ((NotificationPanelViewController$$ExternalSyntheticLambda3) expansionHeightListener).f$0.onQsSetExpansionHeightCalled(getFullyExpanded());
        }
    }

    public void setExpansionHeightListener(ExpansionHeightListener expansionHeightListener) {
        this.mExpansionHeightListener = expansionHeightListener;
    }

    public void setExpansionHeightSetToMaxListener(ExpansionHeightSetToMaxListener expansionHeightSetToMaxListener) {
        this.mExpansionHeightSetToMaxListener = expansionHeightSetToMaxListener;
    }

    public void setFlingQsWithoutClickListener(FlingQsWithoutClickListener flingQsWithoutClickListener) {
        this.mFlingQsWithoutClickListener = flingQsWithoutClickListener;
    }

    public void setKeyguardStatusBar(KeyguardStatusBarView keyguardStatusBarView) {
        this.mKeyguardStatusBar = keyguardStatusBarView;
    }

    public void setLastShadeFlingWasExpanding(boolean z) {
        this.mLastShadeFlingWasExpanding = z;
        this.mShadeLog.logLastFlingWasExpanding(z);
    }

    public void setListening(boolean z) {
        QS qs = this.mQs;
        if (qs != null) {
            qs.setListening(z);
        }
    }

    public void setNotificationPanelFullWidth(boolean z) {
        this.mIsFullWidth = z;
        QS qs = this.mQs;
        if (qs != null) {
            qs.setIsNotificationPanelFullWidth(z);
        }
    }

    public void setOverScrollAmount(int i) {
        QS qs = this.mQs;
        if (qs != null) {
            qs.setOverScrollAmount(i);
        }
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public void setPanelExpanded(boolean z) {
        QS qs = this.mQs;
        if (qs != null) {
            qs.setPanelExpanded(z);
        }
    }

    @VisibleForTesting
    public void setQs(QS qs) {
        this.mQs = qs;
    }

    public void setScrimEnabled(boolean z) {
        boolean z2 = this.mScrimEnabled != z;
        this.mScrimEnabled = z;
        if (z2) {
            updateQsState();
        }
    }

    @VisibleForTesting
    public void setStatusBarMinHeight(int i) {
        this.mStatusBarMinHeight = i;
    }

    public void setTwoFingerExpandPossible(boolean z) {
        this.mTwoFingerExpandPossible = z;
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final boolean shouldQuickSettingsIntercept(float f, float f2, float f3, MotionEvent motionEvent) {
        int top;
        int bottom;
        QS qs;
        if (((OplusLockscreenShadeTransitionControllerEx) this.mOplusLockscreenShadeTransitionControllerLazy.get()).isOnOrGoingOrLeavingNtfCenter()) {
            return false;
        }
        if (motionEvent != null && Utilities.isTrackpadThreeFingerSwipe(motionEvent)) {
            return false;
        }
        boolean z = this.mBarState == 1;
        if (!isExpansionEnabled() || this.mCollapsedOnDown || ((z && this.mKeyguardBypassController.getBypassEnabled()) || this.mSplitShadeEnabled)) {
            return false;
        }
        if (z || (qs = this.mQs) == null) {
            top = this.mKeyguardStatusBar.getTop();
            bottom = this.mKeyguardStatusBar.getBottom();
        } else {
            top = qs.getHeaderTop();
            bottom = this.mQs.getHeaderBottom();
        }
        this.mInterceptRegion.set(this.mPanelExt.getQSInterceptRegion((z || this.mQs == null) ? 0 : this.mQsFrame.getTop(), top, bottom, this.mQsFrame, this.mPanelView, this.mQs, this.mBarState == 1, getExpanded()));
        this.mShadeTouchableRegionManager.updateRegionForNotch(this.mInterceptRegion);
        boolean zContains = this.mInterceptRegion.contains((int) f, (int) f2);
        return getExpanded() ? zContains || (f3 < 0.0f && !isSplitShadeAndTouchXOutsideQs(f) && this.mQs != null && (f2 <= this.mNotificationStackScrollLayoutController.getBottomMostNotificationBottom() || f2 <= (this.mQs.getView().getY() + ((float) this.mQs.getView().getHeight())) - ((float) ((NotificationPanelViewController) this.mPanelViewControllerLazy.get()).getNavigationBarBottomHeight()))) : zContains;
    }

    public final void traceQsJank(boolean z, boolean z2) {
        InteractionJankMonitor interactionJankMonitor = (InteractionJankMonitor) this.mInteractionJankMonitorLazy.get();
        if (interactionJankMonitor == null) {
            return;
        }
        if (z) {
            interactionJankMonitor.begin(this.mPanelView, 5);
        } else if (z2) {
            interactionJankMonitor.cancel(5);
        } else {
            interactionJankMonitor.end(5);
        }
    }

    public final void trackMovement(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.mQsVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateExpansion() {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.QuickSettingsControllerImpl.updateExpansion():void");
    }

    public final void updateExpansionEnabledAmbient() {
        AmbientState ambientState = this.mAmbientState;
        this.mExpansionEnabledAmbient = this.mSplitShadeEnabled || ((float) ambientState.getScrollY()) < ((float) ambientState.getTopPadding()) - this.mQuickQsHeaderHeight;
        QS qs = this.mQs;
        if (qs != null) {
            qs.setHeaderClickable(isExpansionEnabled());
        }
    }

    public final int updateHeightsOnShadeLayoutChange() {
        int maxExpansionHeight = getMaxExpansionHeight();
        if (isQsFragmentCreated()) {
            updateMinHeight();
            this.mMaxExpansionHeight = this.mQs.getDesiredHeight();
            this.mNotificationStackScrollLayoutController.setMaxTopPadding(getMaxExpansionHeight());
            this.mMediaHierarchyManager.updateTargetState();
        }
        return maxExpansionHeight;
    }

    public final void updateMinHeight() {
        if (this.mQs == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "QuickSettingsController", "updateMinHeight >> QsFragment not created");
                return;
            }
            return;
        }
        float f = this.mMinExpansionHeight;
        if (this.mBarState == 1) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isTablet()) {
                this.mMinExpansionHeight = 0;
            } else {
                this.mMinExpansionHeight = this.mQs.getQsMinExpansionHeight();
            }
        } else if (((OplusLockscreenShadeTransitionControllerEx) this.mOplusLockscreenShadeTransitionControllerLazy.get()).isOnLockscreenNtfCenter()) {
            this.mMinExpansionHeight = 0;
        } else {
            this.mMinExpansionHeight = this.mQs.getQsMinExpansionHeight();
        }
        if (this.mExpansionHeight == f) {
            this.mExpansionHeight = this.mMinExpansionHeight;
        }
    }

    @Override // com.android.systemui.shade.OplusQuickSettingsController
    public final void updateQsState() {
        QS qs = this.mQs;
        if (qs == null) {
            return;
        }
        qs.setExpanded(getExpanded());
    }

    public final void updateResources() throws Resources.NotFoundException {
        boolean zShouldUseSplitNotificationShade = LargeScreenUtils.shouldUseSplitNotificationShade(this.mResources);
        boolean z = this.mSplitShadeEnabled;
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = this.mPanelExt;
        if (z != zShouldUseSplitNotificationShade) {
            this.mSplitShadeEnabled = zShouldUseSplitNotificationShade;
            notificationPanelViewControllerEx.resetTouchState();
        }
        QS qs = this.mQs;
        if (qs != null) {
            qs.setInSplitShade(this.mSplitShadeEnabled);
        }
        this.mSplitShadeNotificationsScrimMarginBottom = this.mResources.getDimensionPixelSize(R.dimen.split_shade_notifications_scrim_margin_bottom);
        boolean z2 = this.mSplitShadeEnabled;
        this.mUseLargeScreenShadeHeader = z2;
        int splitStatusBarHeight = notificationPanelViewControllerEx.getSplitStatusBarHeight(z2, this.mResources);
        this.mLargeScreenShadeHeaderHeight = splitStatusBarHeight;
        if (!this.mUseLargeScreenShadeHeader) {
            splitStatusBarHeight = this.mResources.getDimensionPixelSize(R.dimen.notification_panel_margin_top);
        }
        this.mShadeHeaderController.setLargeScreenActive(this.mUseLargeScreenShadeHeader);
        this.mAmbientState.setStackTopMargin(splitStatusBarHeight);
        boolean z3 = this.mSplitShadeEnabled;
        NotificationPanelView notificationPanelView = this.mPanelView;
        this.mQuickQsHeaderHeight = z3 ? this.mLargeScreenShadeHeaderHeight : notificationPanelViewControllerEx.getQuickQsOffsetHeight(notificationPanelView.getContext(), this.mResources);
        this.mEnableClipping = this.mResources.getBoolean(R.bool.qs_enable_clipping);
        WindowMetrics currentWindowMetrics = ((WindowManagerProviderImpl) this.mWindowManagerProvider).getWindowManager(notificationPanelView.getContext()).getCurrentWindowMetrics();
        this.mCachedGestureInsets = currentWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.systemGestures());
        this.mCachedWindowWidth = currentWindowMetrics.getBounds().width();
    }
}
