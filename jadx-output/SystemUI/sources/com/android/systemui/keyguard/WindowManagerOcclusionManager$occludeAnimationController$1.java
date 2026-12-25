package com.android.systemui.keyguard;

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
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowManagerOcclusionManager$occludeAnimationController$1 implements ActivityTransitionAnimator.Controller {
    public /* synthetic */ WindowManagerOcclusionManager this$0;

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        int width = getTransitionContainer().getWidth();
        int height = getTransitionContainer().getHeight();
        WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$0;
        if (((Boolean) windowManagerOcclusionManager.getKeyguardOcclusionInteractor().getShowWhenLockedActivityLaunchedFromPowerGesture().getValue()).booleanValue()) {
            float f = width;
            float f2 = (height / 3.0f) / 2.0f;
            return new TransitionAnimator.State((int) (windowManagerOcclusionManager.getPowerButtonY() - f2), (int) (windowManagerOcclusionManager.getPowerButtonY() + f2), (int) (f - (f / 3.0f)), width, windowManagerOcclusionManager.getWindowCornerRadius(), windowManagerOcclusionManager.getWindowCornerRadius(), 0.0f, 64);
        }
        float f3 = height;
        float f4 = f3 / 2.0f;
        float f5 = width;
        float f6 = f5 / 2.0f;
        float f7 = f3 - f4;
        float f8 = f5 - f6;
        return new TransitionAnimator.State(((int) f7) / 2, (int) ((f7 / 2.0f) + f4), ((int) f8) / 2, (int) ((f8 / 2.0f) + f6), windowManagerOcclusionManager.getWindowCornerRadius(), windowManagerOcclusionManager.getWindowCornerRadius(), 0.0f, 64);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
        return super.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ ComponentName getComponent() {
        return super.getComponent();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCouiInterpolators() {
        return super.getCouiInterpolators();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ float[] getCouiSpringConfig() {
        return super.getCouiSpringConfig();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCustomInterpolators() {
        return super.getCustomInterpolators();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.SpringParams getCustomSpringParams() {
        return super.getCustomSpringParams();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.SpringTimings getCustomSpringTimings() {
        return super.getCustomSpringTimings();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Timings getCustomTimings() {
        return super.getCustomTimings();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getForceDrawHole() {
        return super.getForceDrawHole();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getForceUseWindowCorner() {
        return super.getForceUseWindowCorner();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getManagesLaunchWindowLayerLocally() {
        return super.getManagesLaunchWindowLayerLocally();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ View getOpeningWindowSyncView() {
        return super.getOpeningWindowSyncView();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ SurfaceControl getShadeSurfaceControl() {
        return super.getShadeSurfaceControl();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getSkipAppWindowFadeIn() {
        return super.getSkipAppWindowFadeIn();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ PointF getStartVelocity() {
        return super.getStartVelocity();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public ViewGroup getTransitionContainer() {
        return (ViewGroup) ((KeyguardViewController) this.this$0.getKeyguardViewController().get()).getViewRootImpl().getView();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
        return super.getTransitionCookie();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ WindowAnimationState getWindowAnimatorState() {
        return super.getWindowAnimatorState();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getWindowFadeInAfterDrawable() {
        return super.getWindowFadeInAfterDrawable();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ Bundle getZoomBundle() {
        return super.getZoomBundle();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ Boolean isFlingToZoomAnimator() {
        return super.isFlingToZoomAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return true;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
        return super.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationCancelled(Boolean bool) {
        super.onTransitionAnimationCancelled(bool);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
        super.onTransitionAnimationEndStateCustom(state);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        super.onTransitionAnimationProgress(state, f, f2);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
        super.onTransitionAnimationStartQs(z, animatedSurface, function1);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
        super.onTransitionAnimationStartWithWindow(z, animatedSurface);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void setFlingToZoomAnimator(Boolean bool) {
        super.setFlingToZoomAnimator(bool);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void setTransitionContainer(ViewGroup viewGroup) {
    }
}
