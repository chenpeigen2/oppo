package com.android.systemui.animation;

import android.content.ComponentName;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.window.WindowAnimationState;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import java.lang.invoke.VarHandle;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActivityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1 implements ActivityTransitionAnimator.Controller {
    public /* synthetic */ ActivityTransitionAnimator.Controller $$delegate_0;
    public /* synthetic */ ActivityTransitionAnimator.Controller $delegate;
    public /* synthetic */ TransitionAnimator.State $endState;
    public /* synthetic */ boolean $isExpandingFullyAbove;
    public /* synthetic */ Function1 $onAnimationFinished;
    public /* synthetic */ SurfaceControl.Transaction $startTransaction;
    public /* synthetic */ boolean $useSpring;
    public /* synthetic */ AnimatedSurface $window;
    public /* synthetic */ RectF $windowBounds;
    public /* synthetic */ WindowAnimationState $windowState;
    public /* synthetic */ ActivityTransitionAnimator.AnimationDelegateInternal this$0;

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        float windowRadius;
        WindowAnimationState windowAnimationState = this.$windowState;
        if (this.$$delegate_0.isLaunching()) {
            return this.$delegate.createAnimatorState();
        }
        RectF rectF = windowAnimationState != null ? windowAnimationState.bounds : null;
        float f = rectF != null ? rectF.left : this.$windowBounds.left;
        float f2 = rectF != null ? rectF.top : this.$windowBounds.top;
        float f3 = rectF != null ? rectF.right : this.$windowBounds.right;
        if (rectF == null) {
            rectF = this.$windowBounds;
        }
        float f4 = rectF.bottom;
        RectF rectF2 = this.$windowBounds;
        float fMax = Math.max((f3 - f) / (rectF2.right - rectF2.left), (f4 - f2) / (rectF2.bottom - rectF2.top));
        Float fValueOf = windowAnimationState != null ? Float.valueOf(windowAnimationState.topLeftRadius) : null;
        if (fValueOf != null) {
            windowRadius = fValueOf.floatValue() * fMax;
        } else {
            ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = this.this$0;
            windowRadius = animationDelegateInternal.getWindowRadius(this.$isExpandingFullyAbove || animationDelegateInternal.controller.getForceUseWindowCorner());
        }
        float f5 = windowRadius;
        return new TransitionAnimator.State(MathKt.roundToInt(f2), MathKt.roundToInt(f4), MathKt.roundToInt(f), MathKt.roundToInt(f3), f5, f5, 0.0f, 64);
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
        this.$$delegate_0.onTransitionAnimationCancelled(bool);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        ActivityTransitionAnimator.Controller controller = this.$delegate;
        Function1 function1 = this.$onAnimationFinished;
        ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = this.this$0;
        boolean z2 = animationDelegateInternal.controller.isQsLaunchingAnimator() && !animationDelegateInternal.callback.isOnKeyguard();
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        ActivityTransitionAnimator.Listener listener = animationDelegateInternal.listener;
        if (listener != null) {
            listener.onTransitionAnimationEnd(transaction);
        }
        if (animationDelegateInternal.getReparent()) {
            AnimatedSurface animatedSurface = this.$window;
            ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1 activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1(2);
            activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1.f$0 = animatedSurface;
            VarHandle.storeStoreFence();
            Handler handler = new Handler(Looper.getMainLooper());
            ActivityTransitionAnimatorKt$sam$java_lang_Runnable$0 activityTransitionAnimatorKt$sam$java_lang_Runnable$0 = new ActivityTransitionAnimatorKt$sam$java_lang_Runnable$0();
            activityTransitionAnimatorKt$sam$java_lang_Runnable$0.function = activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1;
            VarHandle.storeStoreFence();
            handler.postDelayed(activityTransitionAnimatorKt$sam$java_lang_Runnable$0, 500L);
        }
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("Calling controller.onTransitionAnimationEnd(isExpandingFullyAbove=", ") isOnKeyguard=", ",isQsLaunchingAnimatorOnNonKeyguard=", z, animationDelegateInternal.callback.isOnKeyguard());
            sbM.append(z2);
            sbM.append("[controller=");
            sbM.append(controller);
            sbM.append("]");
            Log.d("ActivityTransitionAnimator", sbM.toString());
        }
        controller.onTransitionAnimationEnd(z);
        if (Intrinsics.areEqual(animationDelegateInternal.controller.isFlingToZoomAnimator(), Boolean.TRUE)) {
            OplusActivityTransitionAnimatorEx oplusActivityTransitionAnimatorEx = animationDelegateInternal.activityTransitionAnimatorEx;
            if (oplusActivityTransitionAnimatorEx != null) {
                ((OplusActivityTransitionAnimatorExImpl) oplusActivityTransitionAnimatorEx).onAnimationFinished(function1, animationDelegateInternal.mICallback, animationDelegateInternal.controller);
            }
        } else if (!animationDelegateInternal.controller.isDelayFinishCallbackCall() && !animationDelegateInternal.controller.isQsLaunchingAnimator()) {
            function1.invoke(transaction);
        }
        animationDelegateInternal.mWindow = null;
        if (!animationDelegateInternal.controller.isDelayFinishCallbackCall() || animationDelegateInternal.controller.isQsLaunchingAnimator()) {
            return;
        }
        function1.invoke(transaction);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
        this.$$delegate_0.onTransitionAnimationEndStateCustom(state);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTransitionAnimationProgress(com.android.systemui.animation.TransitionAnimator.State r13, float r14, float r15) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.ActivityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.onTransitionAnimationProgress(com.android.systemui.animation.TransitionAnimator$State, float, float):void");
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        this.$$delegate_0.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        SurfaceControl surfaceControl;
        ActivityTransitionAnimator.Controller controller = this.$delegate;
        AnimatedSurface animatedSurface = this.$window;
        ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = this.this$0;
        ActivityTransitionAnimator.Listener listener = animationDelegateInternal.listener;
        if (listener != null) {
            listener.onTransitionAnimationStart();
        }
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationStart(isExpandingFullyAbove=" + z + ") [controller=" + controller + "]");
        }
        boolean zIsLaunching = animationDelegateInternal.controller.isLaunching();
        ViewRootImpl viewRootImpl = animationDelegateInternal.controller.getTransitionContainer().getViewRootImpl();
        boolean z2 = animationDelegateInternal.skipReparentTransaction || (surfaceControl = animatedSurface.leash) == null || !surfaceControl.isValid() || viewRootImpl == null;
        if (!animationDelegateInternal.controller.isQsLaunchingAnimator() && !animationDelegateInternal.controller.getManagesLaunchWindowLayerLocally() && zIsLaunching && !z2) {
            try {
                SurfaceControl.Transaction transaction = this.$startTransaction;
                if (transaction != null) {
                    transaction.reparent(animatedSurface.leash, viewRootImpl.getSurfaceControl()).getClass();
                } else {
                    SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
                    try {
                        transaction2.reparent(animatedSurface.leash, viewRootImpl.getSurfaceControl()).apply();
                        CloseableKt.closeFinally(transaction2, null);
                    } finally {
                    }
                }
                animationDelegateInternal.setReparent(true);
            } catch (Exception unused) {
                Log.e("ActivityTransitionAnimator", "Failed to reparent transition leash: already released");
                animationDelegateInternal.setReparent(false);
            }
        }
        SurfaceControl.Transaction transaction3 = this.$startTransaction;
        if (transaction3 != null) {
            ActivityTransitionAnimator.AnimationDelegateInternal.applyStateToWindow$default(animationDelegateInternal, animatedSurface, createAnimatorState(), 0.0f, this.$useSpring, transaction3, 32);
        }
        controller.onTransitionAnimationStart(z);
        controller.onTransitionAnimationStartWithWindow(z, animatedSurface);
        controller.onTransitionAnimationStartQs(z, animatedSurface, this.$onAnimationFinished);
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
