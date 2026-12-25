package com.android.compose.animation;

import android.graphics.drawable.GradientDrawable;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.window.WindowAnimationState;
import com.android.compose.animation.TransitionDelegate;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransitionDelegate$dialogController$1$createTransitionController$1 implements TransitionAnimator.Controller {
    public /* synthetic */ TransitionDelegate.C11491 $$delegate_0;
    public /* synthetic */ TransitionDelegate.C11491 $delegate;
    public /* synthetic */ TransitionDelegate this$0;

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        return this.$$delegate_0.createAnimatorState();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public float[] getCouiSpringConfig() {
        return this.$$delegate_0.getCouiSpringConfig();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean getManagesLaunchWindowLayerLocally() {
        return this.$$delegate_0.getManagesLaunchWindowLayerLocally();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public View getOpeningWindowSyncView() {
        return this.$$delegate_0.getOpeningWindowSyncView();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public SurfaceControl getShadeSurfaceControl() {
        return this.$$delegate_0.getShadeSurfaceControl();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public ViewGroup getTransitionContainer() {
        return this.$$delegate_0.getTransitionContainer();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public WindowAnimationState getWindowAnimatorState() {
        return this.$$delegate_0.getWindowAnimatorState();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean getWindowFadeInAfterDrawable() {
        return this.$$delegate_0.getWindowFadeInAfterDrawable();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isCancelAnimator() {
        return false;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return this.$$delegate_0.isLaunching;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isMoreSettingAnimator() {
        return false;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isOplusKgdAnimator() {
        return false;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isQsLaunchingAnimator() {
        return false;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isReparentLayer() {
        return false;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isSpruceOpenAnimator() {
        return false;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isWidgetAnimator() {
        return false;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        return this.$$delegate_0.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        this.$delegate.onTransitionAnimationEnd(z);
        this.this$0.mutableTransitionState.setDialogShowing(true);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        this.$$delegate_0.onTransitionAnimationProgress(state, f, f2);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        this.$$delegate_0.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public void setTransitionContainer(ViewGroup viewGroup) {
        this.$$delegate_0.setTransitionContainer(viewGroup);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.$$delegate_0.onTransitionAnimationEnd(z);
    }
}
