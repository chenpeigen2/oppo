package com.android.systemui.shade;

import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.AuthKeyguardMessageArea;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.bouncer.ui.binder.BouncerViewBinder;
import com.android.systemui.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.dock.DockManager;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.domain.interactor.DozeTouchInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.ui.view.WindowRootViewKeyEventHandler;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.shared.animation.DisableSubpixelTextTransitionListener;
import com.android.systemui.statusbar.DragDownHelper;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationInsetsController;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.OplusLockscreenNotificationDragHelperEx;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import com.android.systemui.statusbar.phone.DozeScrimController;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.unfold.SysUIUnfoldComponent;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.window.ui.BlurChoreographer;
import com.android.systemui.window.ui.WindowRootViewBinder;
import com.android.systemui.window.ui.viewmodel.WindowRootViewModel;
import com.oplusos.keyguard.OplusLockIconViewController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationShadeWindowViewController implements Dumpable {
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public final AmbientState mAmbientState;
    public final ViewGroup mBouncerParentView;
    public View mBrightnessMirror;
    public final SystemClock mClock;
    public final NotificationShadeDepthController mDepthController;
    public final DisableSubpixelTextTransitionListener mDisableSubpixelTextTransitionListener;
    public MotionEvent mDownEvent;
    public final DozeScrimController mDozeScrimController;
    public final DozeServiceHost mDozeServiceHost;
    public DragDownHelper mDragDownHelper;
    public boolean mExpandAnimationRunning;
    public boolean mExpandingBelowNotch;
    public final NotificationShadeWindowViewControllerEx mExt;
    public final FalsingCollector mFalsingCollector;
    public final GlanceableHubContainerController mGlanceableHubContainerController;
    public boolean mIsOcclusionTransitionRunning;
    public boolean mIsTrackingBarGesture;
    public final KeyguardUnlockAnimationController mKeyguardUnlockAnimationController;
    public long mLaunchAnimationTimeout;
    public final OplusLockscreenNotificationDragHelperEx mLockscreenNotificationDragHelperEx;
    public final LockscreenShadeTransitionController mLockscreenShadeTransitionController;
    public final NotificationShadeWindowViewController$$ExternalSyntheticLambda0 mLockscreenToDreamingTransition;
    public final NotificationInsetsController mNotificationInsetsController;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final NotificationStackScrollLayoutController mNotificationStackScrollLayoutController;
    public final OplusLockIconViewController mOplusLockIconViewController;
    public final PanelExpansionInteractor mPanelExpansionInteractor;
    public final PerDisplayRepository mPerDisplaySubcomponentRepository;
    public final PrimaryBouncerInteractor mPrimaryBouncerInteractor;
    public final PulsingGestureListener mPulsingGestureListener;
    public GestureDetector mPulsingWakeupGestureHandler;
    public final QuickSettingsController mQuickSettingsController;
    public final OplusSeparateNotificationAndQSEx mSeparateNotificationAndQSEx;
    public final CentralSurfaces mService;
    public final ShadeExpansionStateManager mShadeExpansionStateManager;
    public final ShadeLogger mShadeLogger;
    public final ShadeStatusBarComponentsInteractor mShadeStatusBarComponentsInteractor;
    public NotificationStackScrollLayout mStackScrollLayout;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public boolean mTouchActive;
    public boolean mTouchCancelled;
    public final NotificationShadeWindowView mView;
    public final WindowRootViewKeyEventHandler mWindowRootViewKeyEventHandler;
    public boolean mExternalTouchIntercepted = false;
    public boolean mHandlingExternalTouch = false;
    public boolean mUseDragDownHelperForTouch = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationShadeWindowViewController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements NotificationShadeWindowView.InteractionEventHandler {
        public boolean mLastInterceptWasDragDownHelper;
        public /* synthetic */ NotificationShadeWindowViewController this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationShadeWindowViewController$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements ViewGroup.OnHierarchyChangeListener {
        public /* synthetic */ NotificationShadeWindowViewController this$0;

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            if (view2.getId() == R.id.brightness_mirror_container) {
                this.this$0.mBrightnessMirror = view2;
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
        }
    }

    /* renamed from: -$$Nest$mlogDownOrFalseResultDispatch, reason: not valid java name */
    public static void m6660$$Nest$mlogDownOrFalseResultDispatch(NotificationShadeWindowViewController notificationShadeWindowViewController, MotionEvent motionEvent, String str, Boolean bool) {
        notificationShadeWindowViewController.getClass();
        if (motionEvent.getAction() == 0 || Boolean.FALSE.equals(bool)) {
            notificationShadeWindowViewController.mShadeLogger.logShadeWindowDispatch(motionEvent, str, bool);
        }
    }

    public NotificationShadeWindowViewController(BlurChoreographer blurChoreographer, WindowRootViewModel.Factory factory, LockscreenShadeTransitionController lockscreenShadeTransitionController, FalsingCollector falsingCollector, SysuiStatusBarStateController sysuiStatusBarStateController, DockManager dockManager, NotificationShadeDepthController notificationShadeDepthController, NotificationShadeWindowView notificationShadeWindowView, ShadeViewController shadeViewController, ShadeAnimationInteractor shadeAnimationInteractor, PanelExpansionInteractor panelExpansionInteractor, ShadeExpansionStateManager shadeExpansionStateManager, NotificationStackScrollLayoutController notificationStackScrollLayoutController, PerDisplayRepository perDisplayRepository, CentralSurfaces centralSurfaces, DozeServiceHost dozeServiceHost, DozeScrimController dozeScrimController, NotificationShadeWindowController notificationShadeWindowController, Optional<UnfoldTransitionProgressProvider> optional, Optional<SysUIUnfoldComponent> optional2, KeyguardUnlockAnimationController keyguardUnlockAnimationController, NotificationInsetsController notificationInsetsController, AmbientState ambientState, ShadeLogger shadeLogger, DumpManager dumpManager, PulsingGestureListener pulsingGestureListener, KeyguardTransitionInteractor keyguardTransitionInteractor, GlanceableHubContainerController glanceableHubContainerController, NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor, FeatureFlagsClassic featureFlagsClassic, SystemClock systemClock, WindowRootViewKeyEventHandler windowRootViewKeyEventHandler, QuickSettingsController quickSettingsController, PrimaryBouncerInteractor primaryBouncerInteractor, AlternateBouncerInteractor alternateBouncerInteractor, BouncerViewBinder bouncerViewBinder, Provider provider, BrightnessMirrorShowingInteractor brightnessMirrorShowingInteractor, CoroutineDispatcher coroutineDispatcher, OplusLockscreenNotificationDragHelperEx oplusLockscreenNotificationDragHelperEx, OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx, NotificationShadeWindowViewControllerEx notificationShadeWindowViewControllerEx, OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx, OplusLockIconViewController oplusLockIconViewController, ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor, DozeTouchInteractor dozeTouchInteractor, JavaAdapter javaAdapter) {
        int i = 0;
        Boolean bool = Boolean.FALSE;
        StateFlowKt.MutableStateFlow(bool);
        this.mIsTrackingBarGesture = false;
        this.mIsOcclusionTransitionRunning = false;
        NotificationShadeWindowViewController$$ExternalSyntheticLambda0 notificationShadeWindowViewController$$ExternalSyntheticLambda0 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda0(i);
        notificationShadeWindowViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLockscreenToDreamingTransition = notificationShadeWindowViewController$$ExternalSyntheticLambda0;
        this.mLockscreenShadeTransitionController = lockscreenShadeTransitionController;
        this.mOplusLockIconViewController = oplusLockIconViewController;
        this.mFalsingCollector = falsingCollector;
        this.mStatusBarStateController = sysuiStatusBarStateController;
        this.mView = notificationShadeWindowView;
        this.mPanelExpansionInteractor = panelExpansionInteractor;
        this.mLockscreenNotificationDragHelperEx = oplusLockscreenNotificationDragHelperEx;
        this.mExt = notificationShadeWindowViewControllerEx;
        notificationShadeWindowViewControllerEx.bind(this);
        this.mSeparateNotificationAndQSEx = oplusSeparateNotificationAndQSEx;
        oplusSeparateNotificationAndQSEx.initPanelViewPagerController();
        this.mShadeExpansionStateManager = shadeExpansionStateManager;
        this.mDepthController = notificationShadeDepthController;
        this.mNotificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.mPerDisplaySubcomponentRepository = perDisplayRepository;
        this.mShadeLogger = shadeLogger;
        this.mService = centralSurfaces;
        this.mDozeServiceHost = dozeServiceHost;
        this.mDozeScrimController = dozeScrimController;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mKeyguardUnlockAnimationController = keyguardUnlockAnimationController;
        this.mAmbientState = ambientState;
        this.mPulsingGestureListener = pulsingGestureListener;
        this.mNotificationInsetsController = notificationInsetsController;
        this.mGlanceableHubContainerController = glanceableHubContainerController;
        this.mWindowRootViewKeyEventHandler = windowRootViewKeyEventHandler;
        this.mPrimaryBouncerInteractor = primaryBouncerInteractor;
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        this.mQuickSettingsController = quickSettingsController;
        this.mShadeStatusBarComponentsInteractor = shadeStatusBarComponentsInteractor;
        this.mBrightnessMirror = notificationShadeWindowView.findViewById(R.id.brightness_mirror_container);
        this.mDisableSubpixelTextTransitionListener = new DisableSubpixelTextTransitionListener(notificationShadeWindowView);
        ViewGroup viewGroup = (ViewGroup) notificationShadeWindowView.findViewById(R.id.keyguard_bouncer_container);
        this.mBouncerParentView = viewGroup;
        bouncerViewBinder.bind(viewGroup);
        JavaAdapterKt.collectFlow(notificationShadeWindowView, keyguardTransitionInteractor.transition(Edge.create(KeyguardState.LOCKSCREEN, KeyguardState.DREAMING)), notificationShadeWindowViewController$$ExternalSyntheticLambda0);
        Flow flowCombineFlows = JavaAdapterKt.combineFlows(notificationLaunchAnimationInteractor.isLaunchAnimationRunning(), shadeAnimationInteractor.isLaunchingActivity(), shadeAnimationInteractor.isLaunchingFromZoom(), new NotificationShadeWindowViewController$$ExternalSyntheticLambda1());
        NotificationShadeWindowViewController$$ExternalSyntheticLambda0 notificationShadeWindowViewController$$ExternalSyntheticLambda02 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda0(1);
        notificationShadeWindowViewController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationShadeWindowView, flowCombineFlows, notificationShadeWindowViewController$$ExternalSyntheticLambda02);
        StateFlow stateFlowIsShowing = brightnessMirrorShowingInteractor.isShowing();
        NotificationShadeWindowViewController$$ExternalSyntheticLambda0 notificationShadeWindowViewController$$ExternalSyntheticLambda03 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda0(2);
        notificationShadeWindowViewController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationShadeWindowView, stateFlowIsShowing, notificationShadeWindowViewController$$ExternalSyntheticLambda03);
        Optional<U> map = optional2.map(new NotificationPanelViewController$$ExternalSyntheticLambda19(i));
        Optional<U> map2 = optional2.map(new NotificationShadeWindowViewController$$ExternalSyntheticLambda4());
        map.ifPresent(new NotificationShadeWindowViewController$$ExternalSyntheticLambda5());
        NotificationShadeWindowViewController$$ExternalSyntheticLambda0 notificationShadeWindowViewController$$ExternalSyntheticLambda04 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda0(3);
        notificationShadeWindowViewController$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        map2.ifPresent(notificationShadeWindowViewController$$ExternalSyntheticLambda04);
        this.mClock = systemClock;
        if (featureFlagsClassic.isEnabled(Flags.SPLIT_SHADE_SUBPIXEL_OPTIMIZATION)) {
            NotificationShadeWindowViewController$$ExternalSyntheticLambda0 notificationShadeWindowViewController$$ExternalSyntheticLambda05 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda0(4);
            notificationShadeWindowViewController$$ExternalSyntheticLambda05.f$0 = this;
            VarHandle.storeStoreFence();
            optional.ifPresent(notificationShadeWindowViewController$$ExternalSyntheticLambda05);
        }
        notificationShadeWindowView.setConfigurationForwarder((ConfigurationForwarder) provider.get());
        WindowRootViewBinder.INSTANCE.bind(notificationShadeWindowView, factory, blurChoreographer, coroutineDispatcher);
        notificationShadeWindowViewControllerEx.setLockIconView(notificationShadeWindowView);
        javaAdapter.stateInApp(dozeTouchInteractor.getShouldInterceptTouches(), bool);
        dumpManager.registerDumpable(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightnessMirrorShowingForDepth(boolean z) {
        this.mDepthController.setBrightnessMirrorVisible(z);
    }

    public final void cancelCurrentTouch() {
        this.mShadeLogger.d("NSWVC: cancelling current touch");
        if (this.mTouchActive) {
            ((SystemClockImpl) this.mClock).getClass();
            long jUptimeMillis = android.os.SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(this.mDownEvent);
            motionEventObtain.setDownTime(jUptimeMillis);
            motionEventObtain.setAction(3);
            motionEventObtain.setLocation(0.0f, 0.0f);
            Log.w("NotifShadeWindowVC", "Canceling current touch event (should be very rare)");
            this.mView.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.mTouchCancelled = true;
        }
        this.mAmbientState.setSwipingUp(false);
        this.mDragDownHelper.stopDragging();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("  mExpandingBelowNotch=");
        printWriter.println(this.mExpandingBelowNotch);
        printWriter.print("  mExpandAnimationRunning=");
        printWriter.println(this.mExpandAnimationRunning);
        printWriter.print("  mExternalTouchIntercepted=");
        printWriter.println(this.mExternalTouchIntercepted);
        printWriter.print("  mIsOcclusionTransitionRunning=");
        printWriter.println(this.mIsOcclusionTransitionRunning);
        printWriter.print("  mIsTrackingBarGesture=");
        printWriter.println(this.mIsTrackingBarGesture);
        printWriter.print("  mLaunchAnimationTimeout=");
        printWriter.println(this.mLaunchAnimationTimeout);
        printWriter.print("  mTouchActive=");
        printWriter.println(this.mTouchActive);
        printWriter.print("  mTouchCancelled=");
        printWriter.println(this.mTouchCancelled);
    }

    public NotificationShadeWindowViewControllerEx getExt() {
        return this.mExt;
    }

    public AuthKeyguardMessageArea getKeyguardMessageArea() {
        return (AuthKeyguardMessageArea) this.mView.findViewById(R.id.keyguard_message_area);
    }

    public OplusLockIconViewController getOplusLockIconViewController() {
        return this.mOplusLockIconViewController;
    }

    public ViewGroup getSimpleQsFrame() {
        View viewFindViewById = this.mView.findViewById(R.id.qs_frame);
        if (viewFindViewById instanceof ViewGroup) {
            return (ViewGroup) viewFindViewById;
        }
        return null;
    }

    public NotificationShadeWindowView getView() {
        return this.mView;
    }

    public final boolean isSeparaOrMergeQsVisible() {
        OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx = this.mSeparateNotificationAndQSEx;
        if (oplusSeparateNotificationAndQSEx.enableSeparateNotificationAndQS() && oplusSeparateNotificationAndQSEx.getQSPanelView() != null && oplusSeparateNotificationAndQSEx.getQSPanelView().getVisibility() == 0) {
            return true;
        }
        return this.mQuickSettingsController.isQsVisible();
    }

    @VisibleForTesting
    public void setDragDownHelper(DragDownHelper dragDownHelper) {
        this.mDragDownHelper = dragDownHelper;
        dragDownHelper.setOplusLockIconViewController(this.mOplusLockIconViewController);
    }

    @VisibleForTesting
    public void setExpandAnimationRunning(boolean z) {
        NotificationStackScrollLayout notificationStackScrollLayout;
        if (this.mExpandAnimationRunning != z) {
            if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("Setting mExpandAnimationRunning=", "NotifShadeWindowVC", z);
            }
            if (z) {
                ((SystemClockImpl) this.mClock).getClass();
                this.mLaunchAnimationTimeout = android.os.SystemClock.uptimeMillis() + 5000;
            }
            this.mView.setAnimatingContentLaunch(z);
            this.mExpandAnimationRunning = z;
            this.mNotificationShadeWindowController.setLaunchingActivity(z);
            if (!z || (notificationStackScrollLayout = this.mStackScrollLayout) == null) {
                return;
            }
            notificationStackScrollLayout.cancelLongPress();
        }
    }
}
