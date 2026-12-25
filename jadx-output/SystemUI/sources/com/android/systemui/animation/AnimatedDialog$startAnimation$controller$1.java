package com.android.systemui.animation;

import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.window.WindowAnimationState;
import com.android.systemui.animation.AnimatedDialog;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AnimatedDialog$startAnimation$controller$1 implements TransitionAnimator.Controller {
    public /* synthetic */ TransitionAnimator.Controller $endController;
    public /* synthetic */ TransitionAnimator.State $endState;
    public /* synthetic */ Function0 $onLaunchAnimationEnd;
    public /* synthetic */ Function0 $onLaunchAnimationStart;
    public /* synthetic */ TransitionAnimator.Controller $startController;
    public /* synthetic */ AnimatedDialog this$0;

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        return this.$startController.createAnimatorState();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ float[] getCouiSpringConfig() {
        return super.getCouiSpringConfig();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getManagesLaunchWindowLayerLocally() {
        return super.getManagesLaunchWindowLayerLocally();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ View getOpeningWindowSyncView() {
        return super.getOpeningWindowSyncView();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ SurfaceControl getShadeSurfaceControl() {
        return super.getShadeSurfaceControl();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public ViewGroup getTransitionContainer() {
        return this.$startController.getTransitionContainer();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ WindowAnimationState getWindowAnimatorState() {
        return super.getWindowAnimatorState();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getWindowFadeInAfterDrawable() {
        return super.getWindowFadeInAfterDrawable();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return true;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        TransitionAnimator.Controller controller = this.$startController;
        TransitionAnimator.Controller controller2 = this.$endController;
        Function0 function0 = this.$onLaunchAnimationEnd;
        AnimatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0 animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0 = new AnimatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0();
        animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0.f$0 = controller;
        animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0.f$1 = z;
        animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0.f$2 = controller2;
        animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0.f$3 = function0;
        VarHandle.storeStoreFence();
        Executor mainExecutor = this.this$0.getDialog().getContext().getMainExecutor();
        AnimatedDialog.AnonymousClass3 anonymousClass3 = new AnimatedDialog.AnonymousClass3(2);
        anonymousClass3.$tmp0 = animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        mainExecutor.execute(anonymousClass3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        this.$startController.onTransitionAnimationProgress(state, f, f2);
        state.setVisible(!state.getVisible());
        TransitionAnimator.Controller controller = this.$endController;
        controller.onTransitionAnimationProgress(state, f, f2);
        AnimatedDialog.access$updateTouchInterceptorViewConstraints(this.this$0, state);
        if (controller instanceof GhostedViewTransitionAnimatorController) {
            ((GhostedViewTransitionAnimatorController) controller).fillGhostedViewState(this.$endState);
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        Log.i("DialogTransitionAnimator", "onLaunchAnimationStart: " + this.this$0.isDismissing);
        this.$onLaunchAnimationStart.invoke();
        this.$startController.onTransitionAnimationStart(z);
        this.$endController.onTransitionAnimationStart(z);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public void setTransitionContainer(ViewGroup viewGroup) {
        this.$startController.setTransitionContainer(viewGroup);
        this.$endController.setTransitionContainer(viewGroup);
    }
}
