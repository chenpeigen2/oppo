package com.android.systemui.shade;

import android.os.Looper;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewTreeObserver;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DejankUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.brightness.BrightnessMirrorController;
import com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.phone.StatusBarRemoteInputCallback$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeControllerImpl extends BaseShadeControllerImpl {
    public final Lazy mAssistManagerLazy;
    public boolean mBrightnessMirrorVisible;
    public final CommandQueue mCommandQueue;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public boolean mExpandedVisible;
    public final Lazy mGutsManager;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardStateController mKeyguardStateController;
    public boolean mLockscreenOrShadeVisible;
    public final Executor mMainExecutor;
    public BrightnessMirrorController mMirrorController;
    public final Lazy mNotifShadeWindowViewController;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final Lazy mNpvc;
    public final Lazy mSeparateNotificationAndQSEx;
    public final Lazy mShadeDisplaysInteractorLazy;
    public final ShadeRepository mShadeRepository;
    public ShadeController.ShadeVisibilityListener mShadeVisibilityListener;
    public final StatusBarStateController mStatusBarStateController;
    public final StatusBarWindowControllerStore mStatusBarWindowControllerStore;
    public final WindowRootViewVisibilityInteractor mWindowRootViewVisibilityInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeControllerImpl$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        public /* synthetic */ ShadeControllerImpl this$0;
        public /* synthetic */ StatusBarRemoteInputCallback$$ExternalSyntheticLambda0 val$executable;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (this.this$0.getNotificationShadeWindowView().isVisibleToUser()) {
                this.this$0.getNpvc().mView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                NotificationPanelViewController npvc = this.this$0.getNpvc();
                npvc.mView.post(this.val$executable);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeControllerImpl$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements OpenCloseListener {
        public /* synthetic */ ShadeControllerImpl this$0;
    }

    public ShadeControllerImpl(CommandQueue commandQueue, Executor executor, ShadeRepository shadeRepository, JavaAdapter javaAdapter, WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor, KeyguardStateController keyguardStateController, StatusBarStateController statusBarStateController, KeyguardViewController keyguardViewController, StatusBarWindowControllerStore statusBarWindowControllerStore, DeviceProvisionedController deviceProvisionedController, NotificationShadeWindowController notificationShadeWindowController, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6) {
        super(commandQueue, keyguardViewController, notificationShadeWindowController, lazy3);
        this.mShadeDisplaysInteractorLazy = lazy6;
        this.mCommandQueue = commandQueue;
        this.mMainExecutor = executor;
        this.mWindowRootViewVisibilityInteractor = windowRootViewVisibilityInteractor;
        this.mNpvc = lazy2;
        this.mStatusBarStateController = statusBarStateController;
        this.mStatusBarWindowControllerStore = statusBarWindowControllerStore;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mGutsManager = lazy4;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mNotifShadeWindowViewController = lazy;
        this.mKeyguardStateController = keyguardStateController;
        this.mAssistManagerLazy = lazy3;
        this.mSeparateNotificationAndQSEx = lazy5;
        this.mShadeRepository = shadeRepository;
        this.mJavaAdapter = javaAdapter;
    }

    private int getDisplayId() {
        return ((Integer) ((ShadeDisplaysInteractor) this.mShadeDisplaysInteractorLazy.get()).getDisplayId().getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NotificationShadeWindowView getNotificationShadeWindowView() {
        return ((NotificationShadeWindowViewController) this.mNotifShadeWindowViewController.get()).getView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NotificationPanelViewController getNpvc() {
        return (NotificationPanelViewController) this.mNpvc.get();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void animateCollapseShade(float f, int i, boolean z, boolean z2) {
        Lazy lazy = this.mSeparateNotificationAndQSEx;
        if (lazy != null && ((OplusSeparateNotificationAndQSEx) lazy.get()).enableSeparateNotificationAndQS()) {
            ((OplusSeparateNotificationAndQSEx) lazy.get()).collapseQSPanel(true, false, z2 && ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing);
        }
        int state = this.mStatusBarStateController.getState();
        if (!z && state != 0) {
            runPostCollapseActions();
            return;
        }
        if (getNotificationShadeWindowView() != null && getNpvc().canBeCollapsed$1() && (i & 4) == 0) {
            this.mNotificationShadeWindowController.setNotificationShadeFocusable(false);
            NotificationStackScrollLayout notificationStackScrollLayout = ((NotificationShadeWindowViewController) this.mNotifShadeWindowViewController.get()).mStackScrollLayout;
            if (notificationStackScrollLayout != null) {
                ExpandHelper expandHelper = notificationStackScrollLayout.mExpandHelper;
                expandHelper.finishExpanding(0.0f, true, true);
                expandHelper.mResizedView = null;
                expandHelper.mExt.resetExpandTriggerFlag();
                expandHelper.mSGD = new ScaleGestureDetector(expandHelper.mContext, expandHelper.mScaleGestureListener);
            }
            getNpvc().collapse(f, true, z2);
        }
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void cancelExpansionAndCollapseShade() {
        if (getNpvc().isTracking()) {
            ((NotificationShadeWindowViewController) this.mNotifShadeWindowViewController.get()).cancelCurrentTouch();
        }
        if (getNpvc().isPanelExpanded() && this.mStatusBarStateController.getState() == 0) {
            animateCollapseShade(0);
        }
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void closeShadeIfOpen() {
        if (!getNpvc().isFullyCollapsed()) {
            getCommandQueue().animateCollapsePanels(2, true);
            notifyVisibilityChanged(false);
            ((AssistManager) this.mAssistManagerLazy.get()).hideAssist();
        }
        Lazy lazy = this.mSeparateNotificationAndQSEx;
        if (((OplusSeparateNotificationAndQSEx) lazy.get()).enableSeparateNotificationAndQS()) {
            ((OplusSeparateNotificationAndQSEx) lazy.get()).collapseQSPanel(true, true, false);
        }
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void collapseOnMainThread() {
        if (Looper.getMainLooper().isCurrentThread()) {
            collapseShadeInternal();
            return;
        }
        Executor executor = this.mMainExecutor;
        ShadeControllerImpl$$ExternalSyntheticLambda0 shadeControllerImpl$$ExternalSyntheticLambda0 = new ShadeControllerImpl$$ExternalSyntheticLambda0(3);
        shadeControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(shadeControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void collapseShade(boolean z) {
        if (z) {
            if (collapseShadeInternal()) {
                return;
            }
            runPostCollapseActions();
        } else if (((StatusBarNotificationPresenter) getNotifPresenter()).mPanelExpansionInteractor.isFullyCollapsed()) {
            runPostCollapseActions();
        } else {
            instantCollapseShade();
            notifyVisibilityChanged(false);
        }
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void collapseShadeForActivityStart() {
        if (this.mExpandedVisible && !((StatusBarKeyguardViewManager) getKeyguardViewController()).isBouncerShowing()) {
            animateCollapseShadeForcedDelayed();
            return;
        }
        Executor executor = this.mMainExecutor;
        ShadeControllerImpl$$ExternalSyntheticLambda0 shadeControllerImpl$$ExternalSyntheticLambda0 = new ShadeControllerImpl$$ExternalSyntheticLambda0(4);
        shadeControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(shadeControllerImpl$$ExternalSyntheticLambda0);
    }

    public final boolean collapseShadeInternal() {
        if (!getNpvc().isFullyCollapsed()) {
            animateCollapseShadeForcedDelayed();
            notifyVisibilityChanged(false);
            return true;
        }
        Lazy lazy = this.mSeparateNotificationAndQSEx;
        if (lazy != null && ((OplusSeparateNotificationAndQSEx) lazy.get()).enableSeparateNotificationAndQS() && !((OplusSeparateNotificationAndQSEx) lazy.get()).isFullyCollapsed()) {
            ((OplusSeparateNotificationAndQSEx) lazy.get()).collapseQSPanel(false, false, ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing);
        }
        return false;
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void collapseWithDuration(int i) {
        NotificationPanelViewController notificationPanelViewController = (NotificationPanelViewController) this.mNpvc.get();
        notificationPanelViewController.mFixedDuration = i;
        notificationPanelViewController.collapse(false, 1.0f, "collapseWithDuration");
        notificationPanelViewController.mFixedDuration = -1;
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl
    public final void expandToNotifications() {
        Lazy lazy = this.mSeparateNotificationAndQSEx;
        if (((OplusSeparateNotificationAndQSEx) lazy.get()).enableSeparateNotificationAndQS()) {
            ((OplusSeparateNotificationAndQSEx) lazy.get()).collapseQSPanel(false, true, false);
        }
        getNpvc().expandToNotifications();
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl
    public final void expandToQs() {
        Lazy lazy = this.mSeparateNotificationAndQSEx;
        if (!((OplusSeparateNotificationAndQSEx) lazy.get()).enableSeparateNotificationAndQS()) {
            getNpvc().expandToQs();
            return;
        }
        if (this.mStatusBarStateController.getState() == 0) {
            LogUtil.i(LogUtil.TAG_QS, "ShadeControllerImpl", "expandToQs collapseShade");
            collapseShade(false);
        }
        ((OplusSeparateNotificationAndQSEx) lazy.get()).expandQSPanel();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void instantCollapseShade() {
        getNpvc().instantCollapse();
        runPostCollapseActions();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void instantExpandShade() {
        makeExpandedVisible(true);
        getNpvc().expand(false);
        getCommandQueue().recomputeDisableFlags(getDisplayId(), false);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final boolean isExpandedVisible() {
        return this.mExpandedVisible;
    }

    @Override // com.android.systemui.shade.ShadeController
    public final boolean isExpandingOrCollapsing() {
        return getNpvc().isExpandingOrCollapsing();
    }

    public final boolean isOnKeyguard() {
        return getNpvc().isOnKeyguard();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final boolean isShadeEnabled() {
        return this.mCommandQueue.panelsEnabled() && ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isCurrentUserSetup();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final boolean isShadeFullyOpen() {
        return getNpvc().isShadeFullyExpanded();
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void makeExpandedInvisible() {
        BrightnessMirrorController brightnessMirrorController;
        if (!this.mExpandedVisible || getNotificationShadeWindowView() == null) {
            return;
        }
        getNpvc().collapse(1.0f, false, false);
        if (this.mBrightnessMirrorVisible && (brightnessMirrorController = this.mMirrorController) != null) {
            brightnessMirrorController.hideMirrorDirect();
        }
        this.mExpandedVisible = false;
        notifyVisibilityChanged(false);
        this.mNotificationShadeWindowController.setPanelVisible(false);
        StatusBarWindowController statusBarWindowController = (StatusBarWindowController) this.mStatusBarWindowControllerStore.forDisplay(getDisplayId());
        if (statusBarWindowController != null) {
            ((StatusBarWindowControllerImpl) statusBarWindowController).setForceStatusBarVisible(false, "ShadeControllerImpl#makeExpandedInvisible");
        }
        ((NotificationGutsManager) this.mGutsManager.get()).closeAndSaveGuts(true, true, true, true);
        runPostCollapseActions();
        CentralSurfacesImpl centralSurfacesImpl = ((CentralSurfacesImpl.AnonymousClass6) this.mShadeVisibilityListener).this$0;
        UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
        centralSurfacesImpl.onExpandedInvisible();
        getCommandQueue().recomputeDisableFlags(getDisplayId(), getNpvc().isLaunchingActivity$1() ? false : !r4.mShowIconsWhenExpanded);
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
            return;
        }
        ShadeControllerImpl$$ExternalSyntheticLambda5 shadeControllerImpl$$ExternalSyntheticLambda5 = new ShadeControllerImpl$$ExternalSyntheticLambda5();
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx().tryDeferTrimMemoryForOneShot(shadeControllerImpl$$ExternalSyntheticLambda5)) {
            return;
        }
        OplusSysUiSchedMgr.getInstance().getBackgroundHandler().post(shadeControllerImpl$$ExternalSyntheticLambda5);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void makeExpandedVisible(boolean z) {
        if (z || (!this.mExpandedVisible && getCommandQueue().panelsEnabled())) {
            this.mExpandedVisible = true;
            this.mNotificationShadeWindowController.setPanelVisible(true);
            notifyVisibilityChanged(true);
            getCommandQueue().recomputeDisableFlags(getDisplayId(), !z);
            ((CentralSurfacesImpl.AnonymousClass6) this.mShadeVisibilityListener).this$0.setInteracting(1, true);
        }
    }

    public final void notifyVisibilityChanged(boolean z) {
        this.mWindowRootViewVisibilityInteractor.setIsLockscreenOrShadeVisible(z);
        if (this.mLockscreenOrShadeVisible != z) {
            this.mLockscreenOrShadeVisible = z;
            if (z) {
                if (ScrimUtil.isBAnimLevel(false) && this.mKeyguardStateController.getEx().isUnOccludeAnimation()) {
                    return;
                }
                DejankUtils.notifyRendererOfExpensiveFrame(getNotificationShadeWindowView(), "onShadeVisibilityChanged");
            }
        }
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void onStatusBarTouch(MotionEvent motionEvent) {
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void performHapticFeedback(int i) {
        getNpvc().performHapticFeedback(12);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void postAnimateCollapseQs() {
        Executor executor = this.mMainExecutor;
        ShadeControllerImpl$$ExternalSyntheticLambda0 shadeControllerImpl$$ExternalSyntheticLambda0 = new ShadeControllerImpl$$ExternalSyntheticLambda0(1);
        shadeControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(shadeControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void postAnimateCollapseShade() {
        Executor executor = this.mMainExecutor;
        ShadeControllerImpl$$ExternalSyntheticLambda0 shadeControllerImpl$$ExternalSyntheticLambda0 = new ShadeControllerImpl$$ExternalSyntheticLambda0(2);
        shadeControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(shadeControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void postAnimateExpandQs() {
        Executor executor = this.mMainExecutor;
        ShadeControllerImpl$$ExternalSyntheticLambda0 shadeControllerImpl$$ExternalSyntheticLambda0 = new ShadeControllerImpl$$ExternalSyntheticLambda0(5);
        shadeControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(shadeControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void postAnimateForceCollapseShade() {
        Executor executor = this.mMainExecutor;
        ShadeControllerImpl$$ExternalSyntheticLambda0 shadeControllerImpl$$ExternalSyntheticLambda0 = new ShadeControllerImpl$$ExternalSyntheticLambda0(0);
        shadeControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(shadeControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void postOnShadeExpanded(Runnable runnable) {
        NotificationPanelViewController npvc = getNpvc();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$executable = (StatusBarRemoteInputCallback$$ExternalSyntheticLambda0) runnable;
        VarHandle.storeStoreFence();
        npvc.mView.getViewTreeObserver().addOnGlobalLayoutListener(anonymousClass1);
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl, com.android.systemui.shade.ShadeController
    public void setBrightnessMirrorController(BrightnessMirrorController brightnessMirrorController) {
        this.mMirrorController = brightnessMirrorController;
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl, com.android.systemui.shade.ShadeController
    public void setBrightnessMirrorVisible(boolean z) {
        this.mBrightnessMirrorVisible = z;
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl, com.android.systemui.shade.ShadeController
    public void setVisibilityListener(ShadeController.ShadeVisibilityListener shadeVisibilityListener) {
        this.mShadeVisibilityListener = shadeVisibilityListener;
    }

    @Override // com.android.systemui.shade.BaseShadeControllerImpl, com.android.systemui.CoreStartable
    public final void start() {
        NotificationPanelViewController npvc = getNpvc();
        ShadeControllerImpl$$ExternalSyntheticLambda6 shadeControllerImpl$$ExternalSyntheticLambda6 = new ShadeControllerImpl$$ExternalSyntheticLambda6();
        shadeControllerImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        npvc.setTrackingStartedListener(shadeControllerImpl$$ExternalSyntheticLambda6);
        NotificationPanelViewController npvc2 = getNpvc();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        npvc2.setOpenCloseListener(anonymousClass2);
        StateFlow legacyExpandedOrAwaitingInputTransferForQS = this.mShadeRepository.getLegacyExpandedOrAwaitingInputTransferForQS();
        ShadeControllerImpl$$ExternalSyntheticLambda7 shadeControllerImpl$$ExternalSyntheticLambda7 = new ShadeControllerImpl$$ExternalSyntheticLambda7();
        shadeControllerImpl$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.alwaysCollectFlow(legacyExpandedOrAwaitingInputTransferForQS, shadeControllerImpl$$ExternalSyntheticLambda7);
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void collapseShade() {
        collapseShadeInternal();
    }
}
