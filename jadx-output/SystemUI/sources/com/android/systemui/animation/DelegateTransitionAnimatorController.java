package com.android.systemui.animation;

import android.content.ComponentName;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.window.WindowAnimationState;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DelegateTransitionAnimatorController implements ActivityTransitionAnimator.Controller {
    private final ActivityTransitionAnimator.Controller delegate;

    public DelegateTransitionAnimatorController(ActivityTransitionAnimator.Controller controller) {
        this.delegate = controller;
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
    public void forceSetShadeSurfaceAlpha(float f) {
        this.delegate.forceSetShadeSurfaceAlpha(f);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public ComponentName getComponent() {
        return this.delegate.getComponent();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public TransitionAnimator.Interpolators getCouiInterpolators() {
        return this.delegate.getCouiInterpolators();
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

    public final ActivityTransitionAnimator.Controller getDelegate() {
        return this.delegate;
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
        return this.delegate.getManagesLaunchWindowLayerLocally();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public View getOpeningWindowSyncView() {
        return this.delegate.getOpeningWindowSyncView();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public SurfaceControl getShadeSurfaceControl() {
        return this.delegate.getShadeSurfaceControl();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean getSkipAppWindowFadeIn() {
        return this.delegate.getSkipAppWindowFadeIn();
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
        return this.delegate.getZoomBundle();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean isBelowAnimatingWindow() {
        return this.delegate.isBelowAnimatingWindow();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean isCancelAnimator() {
        return this.delegate.isCancelAnimator();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean isCanceledReplaceByEnded() {
        return this.delegate.isCanceledReplaceByEnded();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean isDelayFinishCallbackCall() {
        return this.delegate.isDelayFinishCallbackCall();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean isDialogLaunch() {
        return this.delegate.isDialogLaunch();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public Boolean isFlingToZoomAnimator() {
        return this.delegate.isFlingToZoomAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean isLaunching() {
        return this.delegate.isLaunching();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean isMoreSettingAnimator() {
        return this.delegate.isMoreSettingAnimator();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean isNotificationAnimator() {
        return this.delegate.isNotificationAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean isOplusKgdAnimator() {
        return this.delegate.isOplusKgdAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean isQsLaunchingAnimator() {
        return this.delegate.isQsLaunchingAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean isReparentLayer() {
        return this.delegate.isReparentLayer();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean isSeedlingAnimator() {
        return this.delegate.isSeedlingAnimator();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean isSeedlingCardAnimator() {
        return this.delegate.isSeedlingCardAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean isSpruceOpenAnimator() {
        return this.delegate.isSpruceOpenAnimator();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean isValid() {
        return this.delegate.isValid();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean isWidgetAnimator() {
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
    public void onDispose() {
        this.delegate.onDispose();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void onIntentStarted(boolean z) {
        this.delegate.onIntentStarted(z);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void onTransitionAnimationCancelled(Boolean bool) {
        this.delegate.onTransitionAnimationCancelled(bool);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationEnd(boolean z) {
        this.delegate.onTransitionAnimationEnd(z);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
        this.delegate.onTransitionAnimationEndStateCustom(state);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        this.delegate.onTransitionAnimationProgress(state, f, f2);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        this.delegate.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationStart(boolean z) {
        this.delegate.onTransitionAnimationStart(z);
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
    public void onTransitionAnimationTakeover() {
        this.delegate.onTransitionAnimationTakeover();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void setFlingToZoomAnimator(Boolean bool) {
        this.delegate.setFlingToZoomAnimator(bool);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void setTransitionContainer(ViewGroup viewGroup) {
        this.delegate.setTransitionContainer(viewGroup);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.delegate.onTransitionAnimationEnd(z, z2);
    }
}
