package com.android.systemui.haptics.msdl.qs;

import android.content.ComponentName;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.window.WindowAnimationState;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.TransitionSource;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StateAwareExpandableKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.msdl.qs.StateAwareExpandableKt$withStateAwareness$2, reason: invalid class name */
    public final class AnonymousClass2 implements DialogTransitionAnimator.Controller {
        public /* synthetic */ DialogTransitionAnimator.Controller $$delegate_0;
        public /* synthetic */ DialogTransitionAnimator.Controller $delegate;
        public /* synthetic */ Function0 $onDialogDrawingEnd;
        public /* synthetic */ Function0 $onDialogDrawingStart;

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final TransitionAnimator.Controller createExitController() {
            return this.$$delegate_0.createExitController();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final TransitionAnimator.Controller createTransitionController() {
            return this.$$delegate_0.createTransitionController();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public DialogCuj getCuj() {
            return this.$$delegate_0.getCuj();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public Object getDialogIdentity() {
            return this.$$delegate_0.getDialogIdentity();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public ViewRootImpl getViewRoot() {
            return this.$$delegate_0.getViewRoot();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final InteractionJankMonitor.Configuration.Builder jankConfigurationBuilder() {
            return this.$$delegate_0.jankConfigurationBuilder();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final void onExitAnimationCancelled() {
            this.$$delegate_0.onExitAnimationCancelled();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final boolean shouldAnimateExit() {
            return this.$$delegate_0.shouldAnimateExit();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final void startDrawingInOverlayOf(ViewGroup viewGroup) {
            this.$onDialogDrawingStart.invoke();
            this.$delegate.startDrawingInOverlayOf(viewGroup);
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final void stopDrawingInOverlay() {
            this.$onDialogDrawingEnd.invoke();
            this.$delegate.stopDrawingInOverlay();
        }
    }

    public static final Expandable withStateAwareness(Expandable expandable, Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        TransitionAnimator.Companion.getClass();
        Set<TransitionSource> transitionSources = expandable.getTransitionSources();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (TransitionSource transitionSource : transitionSources) {
            StateAwareExpandableKt$stateAwareTransitionSource$1 stateAwareExpandableKt$stateAwareTransitionSource$1 = new StateAwareExpandableKt$stateAwareTransitionSource$1();
            stateAwareExpandableKt$stateAwareTransitionSource$1.$source = transitionSource;
            stateAwareExpandableKt$stateAwareTransitionSource$1.$onDialogDrawingStart = function0;
            stateAwareExpandableKt$stateAwareTransitionSource$1.$onDialogDrawingEnd = function02;
            stateAwareExpandableKt$stateAwareTransitionSource$1.$onActivityLaunchTransitionStart = function03;
            stateAwareExpandableKt$stateAwareTransitionSource$1.$onActivityLaunchTransitionEnd = function04;
            stateAwareExpandableKt$stateAwareTransitionSource$1.isSourceVisible = transitionSource.isSourceVisible();
            stateAwareExpandableKt$stateAwareTransitionSource$1.onSourceVisibilityChanged = transitionSource.getOnSourceVisibilityChanged();
            VarHandle.storeStoreFence();
            linkedHashSet.add(stateAwareExpandableKt$stateAwareTransitionSource$1);
        }
        return new Expandable(linkedHashSet);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.msdl.qs.StateAwareExpandableKt$withStateAwareness$1, reason: invalid class name */
    public final class AnonymousClass1 implements ActivityTransitionAnimator.Controller {
        public /* synthetic */ ActivityTransitionAnimator.Controller $$delegate_0;
        public /* synthetic */ ActivityTransitionAnimator.Controller $delegate;
        public /* synthetic */ Function0 $onActivityLaunchTransitionEnd;
        public /* synthetic */ Function0 $onActivityLaunchTransitionStart;

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final TransitionAnimator.State createAnimatorState() {
            return this.$$delegate_0.createAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
            return this.$$delegate_0.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void forceSetShadeSurfaceAlpha(float f) {
            this.$$delegate_0.forceSetShadeSurfaceAlpha(f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public ComponentName getComponent() {
            return this.$$delegate_0.getComponent();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Interpolators getCouiInterpolators() {
            return this.$$delegate_0.getCouiInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public float[] getCouiSpringConfig() {
            return this.$$delegate_0.getCouiSpringConfig();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Interpolators getCustomInterpolators() {
            return this.$$delegate_0.getCustomInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.SpringParams getCustomSpringParams() {
            return this.$$delegate_0.getCustomSpringParams();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.SpringTimings getCustomSpringTimings() {
            return this.$$delegate_0.getCustomSpringTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Timings getCustomTimings() {
            return this.$$delegate_0.getCustomTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getForceDrawHole() {
            return this.$$delegate_0.getForceDrawHole();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getForceUseWindowCorner() {
            return this.$$delegate_0.getForceUseWindowCorner();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean getManagesLaunchWindowLayerLocally() {
            return this.$$delegate_0.getManagesLaunchWindowLayerLocally();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public View getOpeningWindowSyncView() {
            return this.$$delegate_0.getOpeningWindowSyncView();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public SurfaceControl getShadeSurfaceControl() {
            return this.$$delegate_0.getShadeSurfaceControl();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getSkipAppWindowFadeIn() {
            return this.$$delegate_0.getSkipAppWindowFadeIn();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public PointF getStartVelocity() {
            return this.$$delegate_0.getStartVelocity();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public ViewGroup getTransitionContainer() {
            return this.$$delegate_0.getTransitionContainer();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
            return this.$$delegate_0.getTransitionCookie();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public WindowAnimationState getWindowAnimatorState() {
            return this.$$delegate_0.getWindowAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean getWindowFadeInAfterDrawable() {
            return this.$$delegate_0.getWindowFadeInAfterDrawable();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public Bundle getZoomBundle() {
            return this.$$delegate_0.getZoomBundle();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isBelowAnimatingWindow() {
            return this.$$delegate_0.isBelowAnimatingWindow();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isCancelAnimator() {
            return this.$$delegate_0.isCancelAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isCanceledReplaceByEnded() {
            return this.$$delegate_0.isCanceledReplaceByEnded();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isDelayFinishCallbackCall() {
            return this.$$delegate_0.isDelayFinishCallbackCall();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isDialogLaunch() {
            return this.$$delegate_0.isDialogLaunch();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final Boolean isFlingToZoomAnimator() {
            return this.$$delegate_0.isFlingToZoomAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return this.$$delegate_0.isLaunching();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isMoreSettingAnimator() {
            return this.$$delegate_0.isMoreSettingAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isNotificationAnimator() {
            return this.$$delegate_0.isNotificationAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isOplusKgdAnimator() {
            return this.$$delegate_0.isOplusKgdAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isQsLaunchingAnimator() {
            return this.$$delegate_0.isQsLaunchingAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isReparentLayer() {
            return this.$$delegate_0.isReparentLayer();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isSeedlingAnimator() {
            return this.$$delegate_0.isSeedlingAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isSeedlingCardAnimator() {
            return this.$$delegate_0.isSeedlingCardAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isSpruceOpenAnimator() {
            return this.$$delegate_0.isSpruceOpenAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isValid() {
            return this.$$delegate_0.isValid();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isWidgetAnimator() {
            return this.$$delegate_0.isWidgetAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
            return this.$$delegate_0.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            return this.$$delegate_0.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onDispose() {
            this.$$delegate_0.onDispose();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onIntentStarted(boolean z) {
            this.$$delegate_0.onIntentStarted(z);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationCancelled(Boolean bool) {
            this.$onActivityLaunchTransitionEnd.invoke();
            this.$delegate.onTransitionAnimationCancelled(bool);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            this.$onActivityLaunchTransitionEnd.invoke();
            this.$delegate.onTransitionAnimationEnd(z);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
            this.$$delegate_0.onTransitionAnimationEndStateCustom(state);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            this.$$delegate_0.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
            this.$$delegate_0.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationStart(boolean z) {
            this.$onActivityLaunchTransitionStart.invoke();
            this.$delegate.onTransitionAnimationStart(z);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
            this.$$delegate_0.onTransitionAnimationStartQs(z, animatedSurface, function1);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
            this.$$delegate_0.onTransitionAnimationStartWithWindow(z, animatedSurface);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationTakeover() {
            this.$$delegate_0.onTransitionAnimationTakeover();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void setFlingToZoomAnimator(Boolean bool) {
            this.$$delegate_0.setFlingToZoomAnimator(bool);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void setTransitionContainer(ViewGroup viewGroup) {
            this.$$delegate_0.setTransitionContainer(viewGroup);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z, boolean z2) {
            this.$$delegate_0.onTransitionAnimationEnd(z, z2);
        }
    }
}
