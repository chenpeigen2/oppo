package com.android.systemui.animation;

import android.content.ComponentName;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.GhostView;
import android.view.KeyEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.window.WindowAnimationState;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ViewDialogTransitionAnimatorController implements DialogTransitionAnimator.Controller {
    private final DialogCuj cuj;
    private final Object dialogIdentity;
    private final View source;

    public ViewDialogTransitionAnimatorController(View view, DialogCuj dialogCuj) {
        this.source = view;
        this.cuj = dialogCuj;
        this.dialogIdentity = view;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public TransitionAnimator.Controller createExitController() {
        return new GhostedViewTransitionAnimatorController(this.source, (Integer) null, (ActivityTransitionAnimator.TransitionCookie) null, (ComponentName) null, (Integer) null, false, (InteractionJankMonitor) null, (Float) null, false, (Float) null, 2046);
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public TransitionAnimator.Controller createTransitionController() {
        GhostedViewTransitionAnimatorController ghostedViewTransitionAnimatorController = new GhostedViewTransitionAnimatorController(this.source, (Integer) null, (ActivityTransitionAnimator.TransitionCookie) null, (ComponentName) null, (Integer) null, false, (InteractionJankMonitor) null, (Float) null, false, (Float) null, 2046);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$delegate = ghostedViewTransitionAnimatorController;
        anonymousClass1.this$0 = this;
        anonymousClass1.$$delegate_0 = ghostedViewTransitionAnimatorController;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public DialogCuj getCuj() {
        return this.cuj;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public Object getDialogIdentity() {
        return this.dialogIdentity;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public ViewRootImpl getViewRoot() {
        return this.source.getViewRootImpl();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public InteractionJankMonitor.Configuration.Builder jankConfigurationBuilder() {
        DialogCuj cuj = getCuj();
        if (cuj != null) {
            return InteractionJankMonitor.Configuration.Builder.withView(cuj.getCujType(), this.source);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void onExitAnimationCancelled() {
        View view = this.source;
        if (view instanceof LaunchableView) {
            ((LaunchableView) view).setShouldBlockVisibilityChanges(false);
        } else if (view.getVisibility() == 4) {
            this.source.setVisibility(0);
        }
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final boolean shouldAnimateExit() {
        if (this.source.getVisibility() == 4 && this.source.isAttachedToWindow()) {
            Object parent = this.source.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view != null ? view.isShown() : true) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public void startDrawingInOverlayOf(ViewGroup viewGroup) {
        KeyEvent.Callback callback = this.source;
        LaunchableView launchableView = callback instanceof LaunchableView ? (LaunchableView) callback : null;
        if (launchableView != null) {
            launchableView.setShouldBlockVisibilityChanges(true);
        }
        if (!(this.source.getParent() instanceof ViewGroup)) {
            Log.w("ViewDialogTransitionAnimatorController", "source was detached right before drawing was moved to overlay");
            return;
        }
        try {
            GhostView.addGhost(this.source, viewGroup);
        } catch (Exception e) {
            Log.e("ViewDialogTransitionAnimatorController", "Failed to create ghostView", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void stopDrawingInOverlay() {
        View view = this.source;
        if (view instanceof LaunchableView) {
            ((LaunchableView) view).setShouldBlockVisibilityChanges(false);
        } else {
            view.setVisibility(0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.ViewDialogTransitionAnimatorController$createTransitionController$1, reason: invalid class name */
    public final class AnonymousClass1 implements TransitionAnimator.Controller {
        public /* synthetic */ GhostedViewTransitionAnimatorController $$delegate_0;
        public /* synthetic */ GhostedViewTransitionAnimatorController $delegate;
        public /* synthetic */ ViewDialogTransitionAnimatorController this$0;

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
            ViewDialogTransitionAnimatorController viewDialogTransitionAnimatorController = this.this$0;
            if (!(viewDialogTransitionAnimatorController.source instanceof LaunchableView)) {
                viewDialogTransitionAnimatorController.source.setVisibility(4);
            } else {
                ((LaunchableView) viewDialogTransitionAnimatorController.source).setShouldBlockVisibilityChanges(true);
                viewDialogTransitionAnimatorController.source.setTransitionVisibility(4);
            }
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
            GhostView.removeGhost(this.this$0.source);
            this.$delegate.onTransitionAnimationStart(z);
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
}
