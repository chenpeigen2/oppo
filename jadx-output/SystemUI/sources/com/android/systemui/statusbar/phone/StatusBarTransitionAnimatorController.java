package com.android.systemui.statusbar.phone;

import android.content.ComponentName;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.window.WindowAnimationState;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.aod.OplusAodControllerEx;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplus.systemui.notification.headsup.OplusHeadsUp;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarTransitionAnimatorController implements ActivityTransitionAnimator.Controller {
    public boolean cancelled;
    private final CommandQueue commandQueue;
    private TransitionAnimator.Interpolators couiInterpolators;
    private final ActivityTransitionAnimator.Controller delegate;
    public final int displayId;
    private final Bundle flingZoombundle;
    public boolean hideIconsDuringLaunchAnimation;
    private Boolean isFlingToZoomAnimator;
    public final boolean isLaunchForActivity;
    public boolean isNotificationAnimator;
    private final Boolean isZoom;
    private final NotificationShadeWindowController notificationShadeWindowController;
    private final OplusAodControllerEx oplusAodControllerEx;
    private final OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx;
    private final ShadeAnimationInteractor shadeAnimationInteractor;
    private final ShadeController shadeController;
    public boolean skipAppWindowFadeIn;
    private final View windowRootViewForZoom;
    public static final Companion Companion = new Companion();
    public static final long ANIMATION_DELAY_ICON_FADE_IN = ActivityTransitionAnimator.TIMINGS.getTotalDuration() - 418;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
        public final long getANIMATION_DELAY_ICON_FADE_IN() {
            return StatusBarTransitionAnimatorController.ANIMATION_DELAY_ICON_FADE_IN;
        }
    }

    public StatusBarTransitionAnimatorController(ActivityTransitionAnimator.Controller controller, ShadeAnimationInteractor shadeAnimationInteractor, ShadeController shadeController, NotificationShadeWindowController notificationShadeWindowController, CommandQueue commandQueue, int i, boolean z, Boolean bool, Bundle bundle, View view, boolean z2) {
        this.delegate = controller;
        this.shadeAnimationInteractor = shadeAnimationInteractor;
        this.shadeController = shadeController;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.commandQueue = commandQueue;
        this.displayId = i;
        this.isLaunchForActivity = z;
        this.isZoom = bool;
        this.flingZoombundle = bundle;
        this.windowRootViewForZoom = view;
        this.hideIconsDuringLaunchAnimation = true;
        this.oplusAodControllerEx = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController();
        this.oplusKeyguardViewMediatorEx = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx();
        this.isFlingToZoomAnimator = Boolean.FALSE;
        setNotificationAnimator(z2);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public TransitionAnimator.State createAnimatorState() {
        return this.delegate.createAnimatorState();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
        return this.delegate.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void forceSetShadeSurfaceAlpha(float f) {
        this.delegate.forceSetShadeSurfaceAlpha(f);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public ComponentName getComponent() {
        return this.delegate.getComponent();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public TransitionAnimator.Interpolators getCouiInterpolators() {
        return this.couiInterpolators;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public float[] getCouiSpringConfig() {
        return this.delegate.getCouiSpringConfig();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public TransitionAnimator.Interpolators getCustomInterpolators() {
        return this.delegate.getCustomInterpolators();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public TransitionAnimator.SpringParams getCustomSpringParams() {
        return this.delegate.getCustomSpringParams();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public TransitionAnimator.SpringTimings getCustomSpringTimings() {
        return this.delegate.getCustomSpringTimings();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public TransitionAnimator.Timings getCustomTimings() {
        return this.delegate.getCustomTimings();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean getForceDrawHole() {
        return this.delegate.getForceDrawHole();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean getForceUseWindowCorner() {
        return this.delegate.getForceUseWindowCorner();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public boolean getManagesLaunchWindowLayerLocally() {
        return !Intrinsics.areEqual(this.isZoom, Boolean.TRUE) && Intrinsics.areEqual(this.delegate.getTransitionContainer(), ((OplusHeadsUp) DependencyEx.sDependency.getDependency(OplusHeadsUp.class)).getWindowRootView());
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public View getOpeningWindowSyncView() {
        if (!Intrinsics.areEqual(this.isZoom, Boolean.TRUE)) {
            return this.notificationShadeWindowController.getWindowRootView();
        }
        View view = this.windowRootViewForZoom;
        if (view != null) {
            return view;
        }
        ViewGroup windowRootView = ((OplusHeadsUp) DependencyEx.sDependency.getDependency(OplusHeadsUp.class)).getWindowRootView();
        return windowRootView != null ? windowRootView : this.notificationShadeWindowController.getWindowRootView();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public SurfaceControl getShadeSurfaceControl() {
        return this.delegate.getShadeSurfaceControl();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean getSkipAppWindowFadeIn() {
        return this.skipAppWindowFadeIn;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public PointF getStartVelocity() {
        return this.delegate.getStartVelocity();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public ViewGroup getTransitionContainer() {
        return this.delegate.getTransitionContainer();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
        return this.delegate.getTransitionCookie();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public WindowAnimationState getWindowAnimatorState() {
        return this.delegate.getWindowAnimatorState();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public boolean getWindowFadeInAfterDrawable() {
        return this.delegate.getWindowFadeInAfterDrawable();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public Bundle getZoomBundle() {
        return this.flingZoombundle;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isBelowAnimatingWindow() {
        return this.delegate.isBelowAnimatingWindow();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isCancelAnimator() {
        return this.delegate.isCancelAnimator();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isCanceledReplaceByEnded() {
        return this.delegate.isCanceledReplaceByEnded();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isDelayFinishCallbackCall() {
        return this.delegate.isDelayFinishCallbackCall();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isDialogLaunch() {
        return this.delegate.isDialogLaunch();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public Boolean isFlingToZoomAnimator() {
        return this.isZoom;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return this.delegate.isLaunching();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isMoreSettingAnimator() {
        return this.delegate.isMoreSettingAnimator();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isNotificationAnimator() {
        return this.isNotificationAnimator;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isOplusKgdAnimator() {
        return this.delegate.isOplusKgdAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isQsLaunchingAnimator() {
        return this.delegate.isQsLaunchingAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isReparentLayer() {
        return this.delegate.isReparentLayer();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isSeedlingAnimator() {
        return this.delegate.isSeedlingAnimator();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isSeedlingCardAnimator() {
        return this.delegate.isSeedlingCardAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isSpruceOpenAnimator() {
        return this.delegate.isSpruceOpenAnimator();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isValid() {
        return this.delegate.isValid();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isWidgetAnimator() {
        return this.delegate.isWidgetAnimator();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
        return this.delegate.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        return this.delegate.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onDispose() {
        this.delegate.onDispose();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onIntentStarted(boolean z) {
        this.delegate.setFlingToZoomAnimator(isFlingToZoomAnimator());
        this.delegate.onIntentStarted(z);
        if (!z || this.cancelled) {
            this.shadeController.collapseOnMainThread();
        } else {
            this.shadeAnimationInteractor.setIsLaunchingActivity(true, "StatusBarTransitionAnimatorController.onIntentStarted", Intrinsics.areEqual(this.isZoom, Boolean.TRUE));
            this.shadeAnimationInteractor.setIsQsLaunchingActivity(this.delegate.isQsLaunchingAnimator());
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void onTransitionAnimationCancelled(Boolean bool) {
        KeyguardViewMediator keyguardViewMediator;
        KeyguardViewMediator keyguardViewMediator2;
        this.delegate.onTransitionAnimationCancelled(null);
        this.cancelled = true;
        this.shadeAnimationInteractor.setIsLaunchingActivity(false, "StatusBarTransitionAnimatorController.onTransitionAnimationCancelled", false);
        this.shadeAnimationInteractor.setIsQsLaunchingActivity(false);
        if (this.isNotificationAnimator && (keyguardViewMediator = this.oplusKeyguardViewMediatorEx.getKeyguardViewMediator()) != null && keyguardViewMediator.isShowingAndNotOccluded() && (keyguardViewMediator2 = this.oplusKeyguardViewMediatorEx.getKeyguardViewMediator()) != null && !keyguardViewMediator2.mDeviceInteractive && this.oplusKeyguardViewMediatorEx.getHasStartedGoingToSleepAfterKeyguardExitAnim() && this.oplusAodControllerEx.isAodOn() && this.oplusAodControllerEx.isAodTypePanoramic()) {
            Log.d("StatusBarTransitionAnimatorController", "onTransitionAnimationCancelled(), special scene for keyguard");
            this.shadeController.instantExpandShade();
            return;
        }
        OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx = (OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class);
        if (oplusSeparateNotificationAndQSEx != null && oplusSeparateNotificationAndQSEx.enableSeparateNotificationAndQS() && !oplusSeparateNotificationAndQSEx.isFullyCollapsed() && this.delegate.isQsLaunchingAnimator()) {
            oplusSeparateNotificationAndQSEx.collapseQSPanel(true, true, false);
            return;
        }
        ShadeController shadeController = this.shadeController;
        boolean z = this.isLaunchForActivity;
        BaseShadeControllerImpl baseShadeControllerImpl = (BaseShadeControllerImpl) shadeController;
        if (((StatusBarNotificationPresenter) baseShadeControllerImpl.getNotifPresenter()).mPanelExpansionInteractor.isFullyCollapsed() && !((StatusBarNotificationPresenter) baseShadeControllerImpl.getNotifPresenter()).isCollapsing() && z) {
            baseShadeControllerImpl.onClosingFinished();
        } else {
            baseShadeControllerImpl.collapseShade(true);
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        KeyguardViewMediator keyguardViewMediator;
        this.delegate.onTransitionAnimationEnd(z);
        this.shadeAnimationInteractor.setIsLaunchingActivity(false, "StatusBarTransitionAnimatorController.onTransitionAnimationEnd", false);
        OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx = (OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class);
        if (oplusSeparateNotificationAndQSEx != null && oplusSeparateNotificationAndQSEx.enableSeparateNotificationAndQS() && !oplusSeparateNotificationAndQSEx.isFullyCollapsed()) {
            oplusSeparateNotificationAndQSEx.collapseQSPanel(false, true, false);
        }
        boolean z2 = this.isNotificationAnimator && (keyguardViewMediator = this.oplusKeyguardViewMediatorEx.getKeyguardViewMediator()) != null && keyguardViewMediator.isShowingAndNotOccluded() && this.oplusKeyguardViewMediatorEx.getHasStartedGoingToSleepAfterKeyguardExitAnim() && this.oplusAodControllerEx.isAodOn() && this.oplusAodControllerEx.isAodTypePanoramic();
        if (z2) {
            Log.d("StatusBarTransitionAnimatorController", "onTransitionAnimationEnd(" + z + "), special scene for keyguard");
        }
        ((BaseShadeControllerImpl) this.shadeController).onLaunchAnimationEnd(z && !z2);
        this.shadeAnimationInteractor.setIsQsLaunchingActivity(false);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
        this.delegate.onTransitionAnimationEndStateCustom(state);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        this.delegate.onTransitionAnimationProgress(state, f, f2);
        boolean z = TransitionAnimator.Companion.getProgress(ActivityTransitionAnimator.TIMINGS, f2, ANIMATION_DELAY_ICON_FADE_IN, 100L) == 0.0f;
        if (z == this.hideIconsDuringLaunchAnimation || this.delegate.isQsLaunchingAnimator()) {
            return;
        }
        this.hideIconsDuringLaunchAnimation = z;
        if (z) {
            return;
        }
        this.shadeAnimationInteractor.setShowIconsWhenLaunchingActivity();
        this.commandQueue.recomputeDisableFlags(this.displayId, true);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        this.delegate.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        this.shadeAnimationInteractor.setIsLaunchingActivity(true, "StatusBarTransitionAnimatorController.onTransitionAnimationStart", Intrinsics.areEqual(this.isZoom, Boolean.TRUE));
        this.shadeAnimationInteractor.setIsQsLaunchingActivity(this.delegate.isQsLaunchingAnimator());
        this.delegate.onTransitionAnimationStart(z);
        if (z) {
            return;
        }
        this.shadeController.collapseWithDuration((int) ActivityTransitionAnimator.TIMINGS.getTotalDuration());
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
        this.delegate.onTransitionAnimationStartQs(z, animatedSurface, function1);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
        this.delegate.onTransitionAnimationStartWithWindow(z, animatedSurface);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationTakeover() {
        this.delegate.onTransitionAnimationCancelled(null);
        this.cancelled = true;
        this.shadeAnimationInteractor.setIsLaunchingActivity(false, "StatusBarTransitionAnimatorController.onTransitionAnimationTakeover", false);
        this.shadeAnimationInteractor.setIsQsLaunchingActivity(false);
    }

    public void setCouiInterpolators(TransitionAnimator.Interpolators interpolators) {
        this.couiInterpolators = interpolators;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void setFlingToZoomAnimator(Boolean bool) {
        this.isFlingToZoomAnimator = bool;
    }

    public void setNotificationAnimator(boolean z) {
        this.isNotificationAnimator = z;
    }

    public void setSkipAppWindowFadeIn(boolean z) {
        this.skipAppWindowFadeIn = z;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void setTransitionContainer(ViewGroup viewGroup) {
        this.delegate.setTransitionContainer(viewGroup);
    }

    public StatusBarTransitionAnimatorController(ActivityTransitionAnimator.Controller controller, ShadeAnimationInteractor shadeAnimationInteractor, ShadeController shadeController, NotificationShadeWindowController notificationShadeWindowController, CommandQueue commandQueue, int i, boolean z) {
        this(controller, shadeAnimationInteractor, shadeController, notificationShadeWindowController, commandQueue, i, z, (Boolean) null, (Bundle) null, (View) null, 1920);
    }

    public StatusBarTransitionAnimatorController(ActivityTransitionAnimator.Controller controller, ShadeAnimationInteractor shadeAnimationInteractor, ShadeController shadeController, NotificationShadeWindowController notificationShadeWindowController, CommandQueue commandQueue, int i, boolean z, Boolean bool) {
        this(controller, shadeAnimationInteractor, shadeController, notificationShadeWindowController, commandQueue, i, z, bool, (Bundle) null, (View) null, 1792);
    }

    public StatusBarTransitionAnimatorController(ActivityTransitionAnimator.Controller controller, ShadeAnimationInteractor shadeAnimationInteractor, ShadeController shadeController, NotificationShadeWindowController notificationShadeWindowController, CommandQueue commandQueue, int i, boolean z, Boolean bool, Bundle bundle) {
        this(controller, shadeAnimationInteractor, shadeController, notificationShadeWindowController, commandQueue, i, z, bool, bundle, (View) null, 1536);
    }

    public StatusBarTransitionAnimatorController(ActivityTransitionAnimator.Controller controller, ShadeAnimationInteractor shadeAnimationInteractor, ShadeController shadeController, NotificationShadeWindowController notificationShadeWindowController, CommandQueue commandQueue, int i, boolean z, Boolean bool, Bundle bundle, View view) {
        this(controller, shadeAnimationInteractor, shadeController, notificationShadeWindowController, commandQueue, i, z, bool, bundle, view, 1024);
    }

    public StatusBarTransitionAnimatorController(ActivityTransitionAnimator.Controller controller, ShadeAnimationInteractor shadeAnimationInteractor, ShadeController shadeController, NotificationShadeWindowController notificationShadeWindowController, CommandQueue commandQueue, int i) {
        this(controller, shadeAnimationInteractor, shadeController, notificationShadeWindowController, commandQueue, i, false, (Boolean) null, (Bundle) null, (View) null, 1984);
    }

    public /* synthetic */ StatusBarTransitionAnimatorController(ActivityTransitionAnimator.Controller controller, ShadeAnimationInteractor shadeAnimationInteractor, ShadeController shadeController, NotificationShadeWindowController notificationShadeWindowController, CommandQueue commandQueue, int i, boolean z, Boolean bool, Bundle bundle, View view, int i2) {
        this(controller, shadeAnimationInteractor, shadeController, notificationShadeWindowController, commandQueue, i, (i2 & 64) != 0 ? true : z, (i2 & 128) != 0 ? Boolean.FALSE : bool, (i2 & 256) != 0 ? null : bundle, (i2 & 512) != 0 ? null : view, false);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.delegate.onTransitionAnimationEnd(z, z2);
    }
}
