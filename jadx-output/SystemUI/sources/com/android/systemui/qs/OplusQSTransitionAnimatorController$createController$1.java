package com.android.systemui.qs;

import android.content.ComponentName;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.util.MathUtils;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewRootImpl;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.window.WindowAnimationState;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.app.animation.Interpolators;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.panelanimation.platformblur.PlatformBlurManager;
import com.android.systemui.qs.OplusQSTransitionAnimatorController;
import com.android.systemui.shade.ShadeControllerImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplus.graphics.OplusBlurManager;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.systemui.qs.anim.OplusQSDialogTransitionAnimatorController;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQSTransitionAnimatorController$createController$1 implements ActivityTransitionAnimator.Controller {
    public final /* synthetic */ View $this_createController;
    public final float CORNER_RADIUS_PX;
    public float animationViewStartLocX;
    public float animationViewStartLocY;
    public final PathInterpolator blurInterpolator;
    public Function1 finishedCallback;
    public boolean isAnimationStarted;
    public boolean isCancelAnimator;
    public final Job launchJob;
    public float middleHeight;
    public float middleWidth;
    public final ViewGroup root;
    public final int[] rootLocation;
    public SurfaceControl shadeSurfaceControl;
    public final OplusQSTransitionAnimatorController.ViewSnapshot snapshot;
    public TransitionAnimator.State startState;
    public final /* synthetic */ OplusQSTransitionAnimatorController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.OplusQSTransitionAnimatorController$createController$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ OplusQSTransitionAnimatorController this$0;
        final /* synthetic */ OplusQSTransitionAnimatorController$createController$1 this$1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.OplusQSTransitionAnimatorController$createController$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C03311 implements FlowCollector {
            public /* synthetic */ OplusQSTransitionAnimatorController$createController$1 this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                OplusQSTransitionAnimatorController$createController$1 oplusQSTransitionAnimatorController$createController$1 = this.this$0;
                if (!zBooleanValue) {
                    oplusQSTransitionAnimatorController$createController$1.onAnimationFinished("collect !isAnyExpanded", oplusQSTransitionAnimatorController$createController$1.finishedCallback);
                    oplusQSTransitionAnimatorController$createController$1.finishedCallback = null;
                    Job job = oplusQSTransitionAnimatorController$createController$1.launchJob;
                    if (job != null) {
                        Job.Key key = Job.Key;
                        job.cancel(null);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OplusQSTransitionAnimatorController oplusQSTransitionAnimatorController, OplusQSTransitionAnimatorController$createController$1 oplusQSTransitionAnimatorController$createController$1, Continuation continuation) {
            super(2, continuation);
            this.this$0 = oplusQSTransitionAnimatorController;
            this.this$1 = oplusQSTransitionAnimatorController$createController$1;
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
                OplusQSTransitionAnimatorController$createController$1 oplusQSTransitionAnimatorController$createController$1 = this.this$1;
                C03311 c03311 = new C03311();
                c03311.this$0 = oplusQSTransitionAnimatorController$createController$1;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsAnyExpanded.collect(c03311, this) == coroutine_suspended) {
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

    public OplusQSTransitionAnimatorController$createController$1(View view, OplusQSTransitionAnimatorController oplusQSTransitionAnimatorController) {
        PlatformBlurManager platformBlurManager;
        this.$this_createController = view;
        this.this$0 = oplusQSTransitionAnimatorController;
        this.root = (ViewGroup) view.getRootView();
        this.rootLocation = view.getRootView().getLocationOnScreen();
        float cornerRadius = OplusQSTileAnimatorUtils.getCornerRadius(view.getContext(), oplusQSTransitionAnimatorController.defaultCornerRadius);
        this.CORNER_RADIUS_PX = cornerRadius;
        this.blurInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        this.snapshot = new OplusQSTransitionAnimatorController.ViewSnapshot(cornerRadius, view.getLayoutParams(), view.getLayoutDirection(), (ViewGroup) view.getParent(), getLabel(), ((ViewGroup) view.getParent()).indexOfChild(view), view.getAlpha(), oplusQSTransitionAnimatorController.getOriginBackground());
        CoroutineScope coroutineScope = oplusQSTransitionAnimatorController.scope;
        this.launchJob = coroutineScope != null ? BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(oplusQSTransitionAnimatorController, this, null), 2) : null;
        ViewRootImpl viewRootImpl = view.getViewRootImpl();
        setShadeSurfaceControl(viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null);
        Lazy lazy = oplusQSTransitionAnimatorController.platformBlurManager;
        if (lazy == null || (platformBlurManager = (PlatformBlurManager) lazy.get()) == null) {
            return;
        }
        platformBlurManager.updatePlatformBlurForLargeScreen(true, "onTransitionAnimationCreatedQs");
    }

    private static /* synthetic */ void getBlurInterpolator$annotations() {
    }

    private final View getLabel() {
        ViewGroup viewGroup = (ViewGroup) this.$this_createController.getParent();
        if (viewGroup.getChildCount() >= 2) {
            return viewGroup.getChildAt(1);
        }
        return null;
    }

    public static /* synthetic */ void getTransitionContainer$annotations() {
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        int[] locationOnScreen = this.$this_createController.getLocationOnScreen();
        int i = locationOnScreen[1];
        int height = this.$this_createController.getHeight() + i;
        int i2 = locationOnScreen[0];
        int width = this.$this_createController.getWidth() + i2;
        OplusQSTransitionAnimatorController.ViewSnapshot viewSnapshot = this.snapshot;
        this.startState = new TransitionAnimator.State(i, height, i2, width, viewSnapshot.getRadius(), viewSnapshot.getRadius(), 0.0f, 64);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sb = new StringBuilder("OplusQSTransitionAnimatorController-->");
            TransitionAnimator.State state = this.startState;
            if (state == null) {
                state = null;
            }
            int top = state.getTop();
            TransitionAnimator.State state2 = this.startState;
            if (state2 == null) {
                state2 = null;
            }
            int bottom = state2.getBottom();
            TransitionAnimator.State state3 = this.startState;
            if (state3 == null) {
                state3 = null;
            }
            int left = state3.getLeft();
            TransitionAnimator.State state4 = this.startState;
            if (state4 == null) {
                state4 = null;
            }
            ExifInterface$$ExternalSyntheticOutline1.m(sb, TimerSpan$$ExternalSyntheticOutline0.m(left, state4.getRight(), " ", "]", FloatList$$ExternalSyntheticOutline0.m("createAnimatorState tblr=[", top, bottom, " ", " ")), "SystemUi--QuickSettings");
        }
        TransitionAnimator.State state5 = this.startState;
        if (state5 == null) {
            state5 = null;
        }
        int top2 = state5.getTop();
        TransitionAnimator.State state6 = this.startState;
        if (state6 == null) {
            state6 = null;
        }
        int bottom2 = state6.getBottom();
        TransitionAnimator.State state7 = this.startState;
        if (state7 == null) {
            state7 = null;
        }
        int left2 = state7.getLeft();
        TransitionAnimator.State state8 = this.startState;
        int right = (state8 != null ? state8 : null).getRight();
        float f = this.CORNER_RADIUS_PX;
        return new LaunchAnimationParameters(f, top2, bottom2, f, left2, right);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
        OplusQSTransitionAnimatorController oplusQSTransitionAnimatorController = this.this$0;
        boolean z = oplusQSTransitionAnimatorController instanceof OplusQSDialogTransitionAnimatorController;
        float f2 = this.CORNER_RADIUS_PX;
        float fLerp = 0.0f;
        if (!z) {
            float topCornerRadius = state.getTopCornerRadius();
            float bottomCornerRadius = state.getBottomCornerRadius();
            RectF rectF = animatedSurface.endState.bounds;
            float f3 = rectF.right - rectF.left;
            float f4 = rectF.bottom - rectF.top;
            if (f >= 0.3f) {
                this.$this_createController.setAlpha(0.0f);
                PointF pointF = oplusQSTransitionAnimatorController.middlePointF;
                pointF.x = 0.3f;
                pointF.y = 1.0f;
                float interpolation = ((LinearInterpolator) Interpolators.LINEAR).getInterpolation(OplusQSTileAnimatorUtils.map(f, oplusQSTransitionAnimatorController.middlePointF, oplusQSTransitionAnimatorController.endPointF));
                PointF pointF2 = oplusQSTransitionAnimatorController.sizeChangePointF;
                pointF2.x = OplusQSTileAnimatorUtils.lerp(this.middleWidth, f3, interpolation);
                pointF2.y = OplusQSTileAnimatorUtils.lerp(this.middleHeight, f4, interpolation);
                state.setLeft(state.getLeft());
                state.setTop(state.getTop());
                state.setRight((int) Math.ceil(state.getLeft() + oplusQSTransitionAnimatorController.sizeChangePointF.x));
                int right = state.getRight();
                int i = oplusQSTransitionAnimatorController.endRight;
                if (right < i) {
                    state.setRight(i);
                }
                state.setBottom((int) Math.ceil(state.getTop() + oplusQSTransitionAnimatorController.sizeChangePointF.y));
                state.setTopCornerRadius(topCornerRadius);
                state.setBottomCornerRadius(bottomCornerRadius);
                state.setAlpha(1.0f);
                return false;
            }
            PointF pointF3 = oplusQSTransitionAnimatorController.startPoint;
            pointF3.x = 0.0f;
            pointF3.y = 0.3f;
            float fLerp2 = OplusQSTileAnimatorUtils.lerp(0.0f, 1.0f, ((LinearInterpolator) Interpolators.LINEAR).getInterpolation(OplusQSTileAnimatorUtils.map(f, oplusQSTransitionAnimatorController.startPoint, oplusQSTransitionAnimatorController.endPointF)));
            TransitionAnimator.State state2 = this.startState;
            if (state2 == null) {
                state2 = null;
            }
            float width = state2.getWidth();
            TransitionAnimator.State state3 = this.startState;
            if (state3 == null) {
                state3 = null;
            }
            float height = state3.getHeight();
            float width2 = state.getWidth() / width;
            float height2 = state.getHeight() / height;
            float fMin = Math.min(width2, height2);
            this.middleWidth = width * width2;
            this.middleHeight = height * height2;
            this.$this_createController.setScaleX(fMin);
            this.$this_createController.setScaleY(fMin);
            OplusQSTileBgScaleDrawable oplusQSTileBgScaleDrawable = oplusQSTransitionAnimatorController.getOplusQSTileBgScaleDrawable();
            if (oplusQSTileBgScaleDrawable != null) {
                oplusQSTileBgScaleDrawable.scaleX = width2;
                oplusQSTileBgScaleDrawable.scaleY = height2;
                oplusQSTileBgScaleDrawable.updateScaledBounds();
                oplusQSTileBgScaleDrawable.invalidateSelf();
            }
            this.$this_createController.setBackground(oplusQSTransitionAnimatorController.getOplusQSTileBgScaleDrawable());
            this.$this_createController.setTranslationX((((((width2 - 1.0f) * width) / 2.0f) + state.getLeft()) - fMin) - this.animationViewStartLocX);
            this.$this_createController.setTranslationY((((((height2 - 1.0f) * height) / 2.0f) + state.getTop()) - fMin) - this.animationViewStartLocY);
            state.setLeft(state.getLeft());
            state.setTop(state.getTop());
            state.setRight((int) Math.ceil(state.getLeft() + this.middleWidth));
            state.setBottom((int) Math.ceil(state.getTop() + this.middleHeight));
            state.setTopCornerRadius(topCornerRadius);
            state.setBottomCornerRadius(bottomCornerRadius);
            state.setAlpha(fLerp2);
            oplusQSTransitionAnimatorController.endRight = state.getRight();
            oplusQSTransitionAnimatorController.cropRect.set(0, (int) ((oplusQSTransitionAnimatorController.view.getMeasuredHeight() - (state.getHeight() / fMin)) / 2.0f), oplusQSTransitionAnimatorController.view.getMeasuredWidth(), (int) (((state.getHeight() / fMin) + oplusQSTransitionAnimatorController.view.getMeasuredHeight()) / 2.0f));
            OplusQSTransitionAnimatorController.SmoothOutlineProvider smoothOutlineProvider = oplusQSTransitionAnimatorController.smoothOutlineProvider;
            if (smoothOutlineProvider != null) {
                smoothOutlineProvider.update(f2 / fMin, oplusQSTransitionAnimatorController.cropRect);
            }
            OplusQSTileAnimatorUtils.setSmoothOutlineRoundCorner(oplusQSTransitionAnimatorController.view, oplusQSTransitionAnimatorController.smoothOutlineProvider);
            return false;
        }
        if (f < 0.3f) {
            float fLerp3 = OplusQSTileAnimatorUtils.lerp(1.0f, 0.0f, ((LinearInterpolator) Interpolators.LINEAR).getInterpolation(RangesKt___RangesKt.coerceIn(f / 0.3f, 0.0f, 1.0f)));
            View view2 = oplusQSTransitionAnimatorController.view;
            ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    viewGroup.getChildAt(i2).setAlpha(fLerp3);
                }
            }
        } else if (f < 0.8f) {
            View view3 = oplusQSTransitionAnimatorController.view;
            ViewGroup viewGroup2 = view3 instanceof ViewGroup ? (ViewGroup) view3 : null;
            if (viewGroup2 != null) {
                int childCount2 = viewGroup2.getChildCount();
                for (int i3 = 0; i3 < childCount2; i3++) {
                    viewGroup2.getChildAt(i3).setAlpha(0.0f);
                }
            }
            fLerp = OplusQSTileAnimatorUtils.lerp(0.0f, 1.0f, ((LinearInterpolator) Interpolators.LINEAR).getInterpolation((f - 0.3f) / RangesKt___RangesKt.coerceIn(0.5f, 0.0f, 1.0f)));
        } else {
            this.$this_createController.setAlpha(0.0f);
            fLerp = 1.0f;
        }
        state.setAlpha(fLerp);
        float topCornerRadius2 = state.getTopCornerRadius();
        float bottomCornerRadius2 = state.getBottomCornerRadius();
        RectF rectF2 = animatedSurface.endState.bounds;
        float f5 = rectF2.right - rectF2.left;
        float f6 = rectF2.bottom - rectF2.top;
        if (f >= 0.8f) {
            PointF pointF4 = oplusQSTransitionAnimatorController.middlePointF;
            pointF4.x = 0.8f;
            pointF4.y = 1.0f;
            float interpolation2 = ((LinearInterpolator) Interpolators.LINEAR).getInterpolation(OplusQSTileAnimatorUtils.map(f, oplusQSTransitionAnimatorController.middlePointF, oplusQSTransitionAnimatorController.endPointF));
            PointF pointF5 = oplusQSTransitionAnimatorController.sizeChangePointF;
            pointF5.x = OplusQSTileAnimatorUtils.lerp(this.middleWidth, f5, interpolation2);
            pointF5.y = OplusQSTileAnimatorUtils.lerp(this.middleHeight, f6, interpolation2);
            state.setLeft(state.getLeft());
            state.setTop(state.getTop());
            state.setRight((int) Math.ceil(state.getLeft() + oplusQSTransitionAnimatorController.sizeChangePointF.x));
            int right2 = state.getRight();
            int i4 = oplusQSTransitionAnimatorController.endRight;
            if (right2 < i4) {
                state.setRight(i4);
            }
            state.setBottom((int) Math.ceil(state.getTop() + oplusQSTransitionAnimatorController.sizeChangePointF.y));
            state.setTopCornerRadius(topCornerRadius2);
            state.setBottomCornerRadius(bottomCornerRadius2);
            return false;
        }
        TransitionAnimator.State state4 = this.startState;
        if (state4 == null) {
            state4 = null;
        }
        float width3 = state4.getWidth();
        TransitionAnimator.State state5 = this.startState;
        float height3 = (state5 == null ? null : state5).getHeight();
        float width4 = state.getWidth() / width3;
        float height4 = state.getHeight() / height3;
        float fMin2 = Math.min(width4, height4);
        this.middleWidth = width3 * width4;
        this.middleHeight = height3 * height4;
        this.$this_createController.setScaleX(width4);
        this.$this_createController.setScaleY(height4);
        this.$this_createController.setTranslationX((((((width4 - 1.0f) * width3) / 2.0f) + state.getLeft()) - fMin2) - this.animationViewStartLocX);
        this.$this_createController.setTranslationY((((((height4 - 1.0f) * height3) / 2.0f) + state.getTop()) - fMin2) - this.animationViewStartLocY);
        state.setLeft(state.getLeft());
        state.setTop(state.getTop());
        state.setRight((int) Math.ceil(state.getLeft() + this.middleWidth));
        state.setBottom((int) Math.ceil(state.getTop() + this.middleHeight));
        state.setTopCornerRadius(topCornerRadius2);
        state.setBottomCornerRadius(bottomCornerRadius2);
        oplusQSTransitionAnimatorController.endRight = state.getRight();
        oplusQSTransitionAnimatorController.cropRect.set(0, (int) ((oplusQSTransitionAnimatorController.view.getMeasuredHeight() - (state.getHeight() / fMin2)) / 2.0f), oplusQSTransitionAnimatorController.view.getMeasuredWidth(), (int) (((state.getHeight() / fMin2) + oplusQSTransitionAnimatorController.view.getMeasuredHeight()) / 2.0f));
        OplusQSTransitionAnimatorController.SmoothOutlineProvider smoothOutlineProvider2 = oplusQSTransitionAnimatorController.smoothOutlineProvider;
        if (smoothOutlineProvider2 != null) {
            smoothOutlineProvider2.update(f2 / fMin2, oplusQSTransitionAnimatorController.cropRect);
        }
        OplusQSTileAnimatorUtils.setSmoothOutlineRoundCorner(oplusQSTransitionAnimatorController.view, oplusQSTransitionAnimatorController.smoothOutlineProvider);
        return false;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void forceSetShadeSurfaceAlpha(float f) {
        ViewRootImpl viewRootImpl = getTransitionContainer().getViewRootImpl();
        SurfaceControl surfaceControl = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            Log.i("OplusQSTransitionAnimatorController", "forceSetShadeSurfaceAlpha setAlpha=" + f);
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
        return this.this$0.getCouiSpringConfig();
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
    public final boolean isMoreSettingAnimator() {
        return this.this$0 instanceof OplusQSDialogTransitionAnimatorController;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isQsLaunchingAnimator() {
        return true;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isValid() {
        return !Intrinsics.areEqual(this.snapshot.getParent(), this.root);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
        if (this.this$0 instanceof OplusQSDialogTransitionAnimatorController) {
            return new SurfaceControl.Transaction();
        }
        float interpolation = this.blurInterpolator.getInterpolation(f) * 200.0f;
        float fLerp = MathUtils.lerp(1.0f, 0.95f, f);
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        OplusBlurParam oplusBlurParam = new OplusBlurParam();
        oplusBlurParam.setMirrorParams(2, fLerp);
        oplusBlurParam.setBlurType(5);
        OplusBlurManager.setBackgroundBlurRadius(transaction, animatedSurface.leash, (int) interpolation, oplusBlurParam);
        return transaction;
    }

    public final void onAnimationFinished(String str, Function1 function1) {
        if (function1 == null) {
            return;
        }
        try {
            LogUtil.i$default(LogUtil.TAG_QS, "OplusQSTransitionAnimatorController", "finishedCallback invoke, reason=".concat(str), null, 8);
            ShadeControllerImpl shadeControllerImpl = this.this$0.shadeControllerImpl;
            if (shadeControllerImpl != null && shadeControllerImpl.isOnKeyguard()) {
                forceSetShadeSurfaceAlpha(0.0f);
            }
            function1.invoke(null);
        } catch (RemoteException e) {
            Log.e("OplusQSTransitionAnimatorController", "onAnimationFinished with e=" + e.getMessage());
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationCancelled(Boolean bool) {
        onAnimationFinished("onTransitionAnimationCancelled", this.finishedCallback);
        this.finishedCallback = null;
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSTransitionAnimatorController", KeyguardLogger$$ExternalSyntheticOutline0.m("resetAnimationState onTransitionAnimationCancelled isAnimationStarted ", this.isAnimationStarted), null, 8);
        if (this.isAnimationStarted) {
            resetState();
        } else {
            LogUtil.w$default(LogUtil.TAG_QS, "OplusQSTransitionAnimatorController", "resetAnimationState happen before AnimationStart", null, 8);
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        PlatformBlurManager platformBlurManager;
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSTransitionAnimatorController", "startActivity animation end", null, 8);
        onAnimationFinished("onTransitionAnimationEnd", this.finishedCallback);
        this.finishedCallback = null;
        if (this.isAnimationStarted) {
            resetState();
            this.isAnimationStarted = false;
        } else {
            LogUtil.w$default(LogUtil.TAG_QS, "OplusQSTransitionAnimatorController", "AnimationEnd happen before AnimationStart", null, 8);
        }
        Lazy lazy = this.this$0.platformBlurManager;
        if (lazy == null || (platformBlurManager = (PlatformBlurManager) lazy.get()) == null) {
            return;
        }
        platformBlurManager.updatePlatformBlurForLargeScreen(false, "onTransitionAnimationEnd");
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
        super.onTransitionAnimationEndStateCustom(state);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        if (f2 > 0.9999f) {
            LogUtil.i$default(LogUtil.TAG_QS, "OplusQSTransitionAnimatorController", "set transitionContainer alpha 0f", null, 8);
            getTransitionContainer().setAlpha(0.0f);
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
        super.onTransitionAnimationStartQs(z, animatedSurface, function1);
        this.isAnimationStarted = true;
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSTransitionAnimatorController", "onTransitionAnimationStartQs startActivity animation isAnimationStarted true, endState bounds=" + animatedSurface.endState.bounds, null, 8);
        OplusQSTransitionAnimatorController oplusQSTransitionAnimatorController = this.this$0;
        if (!oplusQSTransitionAnimatorController.isSeparateQS) {
            View label = this.snapshot.getLabel();
            ViewGroup.LayoutParams layoutParams = label != null ? label.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = this.$this_createController.getHeight();
            }
        }
        int[] iArr = this.rootLocation;
        this.animationViewStartLocX = this.$this_createController.getLeft() + iArr[0];
        this.animationViewStartLocY = this.$this_createController.getTop() + iArr[1];
        View view = this.$this_createController;
        TransitionAnimator.State state = this.startState;
        if (state == null) {
            state = null;
        }
        view.setTranslationX(state.getLeft() - this.animationViewStartLocX);
        View view2 = this.$this_createController;
        TransitionAnimator.State state2 = this.startState;
        if (state2 == null) {
            state2 = null;
        }
        view2.setTranslationY(state2.getTop() - this.animationViewStartLocY);
        this.finishedCallback = function1;
        getTransitionContainer().removeView(this.$this_createController);
        ViewParent parent = this.$this_createController.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            View view3 = this.$this_createController;
            viewGroup.removeView(view3);
            viewGroup.removeTransientView(view3);
        }
        this.root.suppressLayout(true);
        this.$this_createController.setBackground(oplusQSTransitionAnimatorController.createAnimatorBackground());
        ViewGroup viewGroup2 = this.root;
        viewGroup2.addTransientView(this.$this_createController, viewGroup2.getChildCount());
        oplusQSTransitionAnimatorController.smoothOutlineProvider = new OplusQSTransitionAnimatorController.SmoothOutlineProvider(this.CORNER_RADIUS_PX / 1.0f, oplusQSTransitionAnimatorController.defaultWeight, new Rect(0, 0, oplusQSTransitionAnimatorController.view.getWidth(), oplusQSTransitionAnimatorController.view.getHeight()));
        OplusQSTileAnimatorUtils.setSmoothOutlineRoundCorner(this.$this_createController, oplusQSTransitionAnimatorController.smoothOutlineProvider);
        ViewRootImpl viewRootImpl = getTransitionContainer().getViewRootImpl();
        SurfaceControl surfaceControl = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
        if (surfaceControl != null && surfaceControl.isValid()) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                transaction.setRelativeLayer(animatedSurface.leash, surfaceControl, 1);
                transaction.apply();
                CloseableKt.closeFinally(transaction, null);
                setShadeSurfaceControl(surfaceControl);
            } finally {
            }
        }
        setCancelAnimator(false);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
        super.onTransitionAnimationStartWithWindow(z, animatedSurface);
    }

    public final void resetState() {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSTransitionAnimatorController", KeyguardLogger$$ExternalSyntheticOutline0.m("resetState isAnimationStarted ", this.isAnimationStarted), null, 8);
        this.isAnimationStarted = false;
        getTransitionContainer().setAlpha(1.0f);
        View view = this.$this_createController;
        OplusQSTransitionAnimatorController.ViewSnapshot viewSnapshot = this.snapshot;
        view.setAlpha(viewSnapshot.getAlpha());
        this.$this_createController.setTranslationX(0.0f);
        this.$this_createController.setTranslationY(0.0f);
        this.$this_createController.setScaleX(1.0f);
        this.$this_createController.setScaleY(1.0f);
        this.root.removeTransientView(this.$this_createController);
        ViewParent parent = this.$this_createController.getParent();
        if (parent != null) {
            View view2 = this.$this_createController;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view2);
            }
        }
        this.root.suppressLayout(false);
        this.$this_createController.setOutlineProvider(null);
        this.$this_createController.setBackground(viewSnapshot.getBackground());
        this.$this_createController.setLayoutDirection(viewSnapshot.getLd());
        viewSnapshot.getParent().addView(this.$this_createController, viewSnapshot.getIndex(), viewSnapshot.getLp());
        if (this.this$0.isSeparateQS) {
            return;
        }
        View label = viewSnapshot.getLabel();
        Object layoutParams = label != null ? label.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = 0;
        }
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
