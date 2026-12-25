package com.oplus.systemui.qs.anim;

import android.content.ComponentName;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.window.WindowAnimationState;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.shade.ShadeControllerImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSSimpleViewTransitionAnimatorController$createController$1 implements ActivityTransitionAnimator.Controller {
    public /* synthetic */ View $this_createController;
    public float cornerRadiusPx;
    public Function1 finishedCallback;
    public boolean isCancelAnimator;
    public Job launchJob;
    public SurfaceControl shadeSurfaceControl;
    public /* synthetic */ OplusQSSimpleViewTransitionAnimatorController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.anim.OplusQSSimpleViewTransitionAnimatorController$createController$1$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ OplusQSSimpleViewTransitionAnimatorController this$0;
        final /* synthetic */ OplusQSSimpleViewTransitionAnimatorController$createController$1 this$1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.anim.OplusQSSimpleViewTransitionAnimatorController$createController$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C08281 implements FlowCollector {
            public /* synthetic */ OplusQSSimpleViewTransitionAnimatorController$createController$1 this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                OplusQSSimpleViewTransitionAnimatorController$createController$1 oplusQSSimpleViewTransitionAnimatorController$createController$1 = this.this$0;
                if (!zBooleanValue) {
                    oplusQSSimpleViewTransitionAnimatorController$createController$1.onAnimationFinished$1("collect !isAnyExpanded", oplusQSSimpleViewTransitionAnimatorController$createController$1.finishedCallback);
                    oplusQSSimpleViewTransitionAnimatorController$createController$1.finishedCallback = null;
                    Job job = oplusQSSimpleViewTransitionAnimatorController$createController$1.launchJob;
                    if (job != null) {
                        Job.Key key = Job.Key;
                        job.cancel(null);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OplusQSSimpleViewTransitionAnimatorController oplusQSSimpleViewTransitionAnimatorController, OplusQSSimpleViewTransitionAnimatorController$createController$1 oplusQSSimpleViewTransitionAnimatorController$createController$1, Continuation continuation) {
            super(2, continuation);
            this.this$0 = oplusQSSimpleViewTransitionAnimatorController;
            this.this$1 = oplusQSSimpleViewTransitionAnimatorController$createController$1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.this$1, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow stateFlowIsAnyExpanded;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShadeInteractor shadeInteractor = this.this$0.shadeInteractor;
                if (shadeInteractor == null || (stateFlowIsAnyExpanded = shadeInteractor.isAnyExpanded()) == null) {
                    return Unit.INSTANCE;
                }
                OplusQSSimpleViewTransitionAnimatorController$createController$1 oplusQSSimpleViewTransitionAnimatorController$createController$1 = this.this$1;
                C08281 c08281 = new C08281();
                c08281.this$0 = oplusQSSimpleViewTransitionAnimatorController$createController$1;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsAnyExpanded.collect(c08281, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        int[] locationOnScreen = this.$this_createController.getLocationOnScreen();
        int i = locationOnScreen[1];
        int height = this.$this_createController.getHeight() + i;
        int i2 = locationOnScreen[0];
        int width = this.$this_createController.getWidth() + i2;
        float f = this.cornerRadiusPx;
        LaunchAnimationParameters launchAnimationParameters = new LaunchAnimationParameters(f, i, height, f, i2, width);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSSimpleViewTransitionAnimatorController-->".concat(TimerSpan$$ExternalSyntheticOutline0.m(launchAnimationParameters.getLeft(), launchAnimationParameters.getRight(), " ", "]", FloatList$$ExternalSyntheticOutline0.m("createAnimatorState tblr=[", launchAnimationParameters.getTop(), launchAnimationParameters.getBottom(), " ", " "))));
        }
        return launchAnimationParameters;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
        return super.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void forceSetShadeSurfaceAlpha(float f) {
        ViewRootImpl viewRootImpl = this.$this_createController.getViewRootImpl();
        SurfaceControl surfaceControl = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            LogUtil.i$default(LogUtil.TAG_QS, "OplusQSSimpleViewTransitionAnimatorController", "forceSetShadeSurfaceAlpha alpha=" + f, null, 8);
            transaction.setAlpha(surfaceControl, f);
            transaction.apply();
            CloseableKt.closeFinally(transaction, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(transaction, th);
                throw th2;
            }
        }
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
    public float[] getCouiSpringConfig() {
        ShadeControllerImpl shadeControllerImpl = this.this$0.shadeControllerImpl;
        return new float[]{1.12f, -0.12f, 0.3142f, (shadeControllerImpl == null || !shadeControllerImpl.isOnKeyguard()) ? 0.002f : 1.0E-4f};
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public TransitionAnimator.Interpolators getCustomInterpolators() {
        Interpolator interpolator = Interpolators.LINEAR;
        return new TransitionAnimator.Interpolators(interpolator, interpolator, Interpolators.LINEAR_OUT_SLOW_IN, new PathInterpolator(0.0f, 0.0f, 0.6f, 1.0f));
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
    public TransitionAnimator.Timings getCustomTimings() {
        return new TransitionAnimator.Timings(300L, 0L, 300L, 0L, 200L);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public boolean getForceDrawHole() {
        return true;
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
    public SurfaceControl getShadeSurfaceControl() {
        return this.shadeSurfaceControl;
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
        return (ViewGroup) this.$this_createController.getParent();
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

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isCancelAnimator() {
        return this.isCancelAnimator;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ Boolean isFlingToZoomAnimator() {
        return super.isFlingToZoomAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return true;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isQsLaunchingAnimator() {
        return true;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
        return super.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
    }

    public final void onAnimationFinished$1(String str, Function1 function1) {
        if (function1 == null) {
            return;
        }
        try {
            LogUtil.i$default(LogUtil.TAG_QS, "OplusQSSimpleViewTransitionAnimatorController", "finishedCallback invoke, reason=".concat(str), null, 8);
            ShadeControllerImpl shadeControllerImpl = this.this$0.shadeControllerImpl;
            if (shadeControllerImpl != null && shadeControllerImpl.isOnKeyguard()) {
                forceSetShadeSurfaceAlpha(0.0f);
            }
            function1.invoke(null);
        } catch (RemoteException e) {
            Log.e("OplusQSSimpleViewTransitionAnimatorController", "onAnimationFinished failed, e=" + e.getMessage());
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onDispose() {
        Job job = this.launchJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.launchJob = null;
        this.finishedCallback = null;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationCancelled(Boolean bool) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSSimpleViewTransitionAnimatorController", "onTransitionAnimationCancelled", null, 8);
        onAnimationFinished$1("onTransitionAnimationCancelled", this.finishedCallback);
        this.finishedCallback = null;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSSimpleViewTransitionAnimatorController", KeyguardLogger$$ExternalSyntheticOutline0.m("onTransitionAnimationEnd isExpandingFullyAbove=", z), null, 8);
        onAnimationFinished$1("onTransitionAnimationEnd", this.finishedCallback);
        this.finishedCallback = null;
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
    public final void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
        this.finishedCallback = function1;
        ViewRootImpl viewRootImpl = this.$this_createController.getViewRootImpl();
        SurfaceControl surfaceControl = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
        SurfaceControl surfaceControl2 = animatedSurface.leash;
        if (surfaceControl2 == null || !surfaceControl2.isValid() || surfaceControl == null || !surfaceControl.isValid()) {
            LogUtil.w$default(LogUtil.TAG_QS, "OplusQSSimpleViewTransitionAnimatorController", "onTransitionAnimationStartQs skip setRelativeLayer, appLeashValid=" + (surfaceControl2 != null ? Boolean.valueOf(surfaceControl2.isValid()) : null) + ", shadeScValid=" + (surfaceControl != null ? Boolean.valueOf(surfaceControl.isValid()) : null), null, 8);
        } else {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                transaction.setRelativeLayer(surfaceControl2, surfaceControl, 1);
                transaction.apply();
                CloseableKt.closeFinally(transaction, null);
                setShadeSurfaceControl(surfaceControl);
            } finally {
            }
        }
        setCancelAnimator(false);
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSSimpleViewTransitionAnimatorController", "onTransitionAnimationStartQs isExpandingFullyAbove=" + z + ", bounds=" + animatedSurface.endState.bounds, null, 8);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
        super.onTransitionAnimationStartWithWindow(z, animatedSurface);
    }

    public void setCancelAnimator(boolean z) {
        this.isCancelAnimator = z;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void setFlingToZoomAnimator(Boolean bool) {
        super.setFlingToZoomAnimator(bool);
    }

    public void setShadeSurfaceControl(SurfaceControl surfaceControl) {
        this.shadeSurfaceControl = surfaceControl;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void setTransitionContainer(ViewGroup viewGroup) {
    }
}
