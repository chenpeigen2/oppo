package com.android.systemui.animation;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransitionAnimator$createInterpolatedAnimation$3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Function0 $calculateEndState;
    public /* synthetic */ TransitionAnimator.Controller $controller;
    public /* synthetic */ boolean $drawHole;
    public /* synthetic */ Ref$IntRef $endBottom;
    public /* synthetic */ Ref$FloatRef $endBottomCornerRadius;
    public /* synthetic */ Ref$FloatRef $endCenterX;
    public /* synthetic */ Ref$IntRef $endLeft;
    public /* synthetic */ Ref$IntRef $endRight;
    public /* synthetic */ Ref$ObjectRef $endState;
    public /* synthetic */ Ref$IntRef $endTop;
    public /* synthetic */ Ref$FloatRef $endTopCornerRadius;
    public /* synthetic */ Ref$IntRef $endWidth;
    public /* synthetic */ boolean $moveBackgroundLayerWhenAppVisibilityChanges;
    public /* synthetic */ Ref$BooleanRef $movedBackgroundLayer;
    public /* synthetic */ View $openingWindowSyncView;
    public /* synthetic */ ViewOverlay $openingWindowSyncViewOverlay;
    public /* synthetic */ OplusTransitionAnimatorEx $oplusTransitionAnimatorEx;
    public /* synthetic */ Function0 $shouldFadeWindowBackgroundLayer;
    public /* synthetic */ int $startBottom;
    public /* synthetic */ float $startBottomCornerRadius;
    public /* synthetic */ float $startCenterX;
    public /* synthetic */ TransitionAnimator.State $startStateCopy;
    public /* synthetic */ int $startTop;
    public /* synthetic */ float $startTopCornerRadius;
    public /* synthetic */ int $startWidth;
    public /* synthetic */ TransitionAnimator.State $state;
    public /* synthetic */ View $transitionContainer;
    public /* synthetic */ ViewGroupOverlay $transitionContainerOverlay;
    public /* synthetic */ GradientDrawable $windowBackgroundLayer;
    public /* synthetic */ TransitionAnimator this$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View transitionContainer;
        GradientDrawable gradientDrawable;
        OplusTransitionAnimatorEx oplusTransitionAnimatorEx;
        Ref$ObjectRef ref$ObjectRef = this.$endState;
        Function0 function0 = this.$calculateEndState;
        Ref$IntRef ref$IntRef = this.$endTop;
        Ref$IntRef ref$IntRef2 = this.$endBottom;
        Ref$IntRef ref$IntRef3 = this.$endLeft;
        Ref$IntRef ref$IntRef4 = this.$endRight;
        Ref$FloatRef ref$FloatRef = this.$endTopCornerRadius;
        Ref$FloatRef ref$FloatRef2 = this.$endBottomCornerRadius;
        Ref$FloatRef ref$FloatRef3 = this.$endCenterX;
        Ref$IntRef ref$IntRef5 = this.$endWidth;
        TransitionAnimator.Companion companion = TransitionAnimator.Companion;
        ?? Invoke = function0.invoke();
        ref$ObjectRef.element = Invoke;
        if (ref$IntRef.element != ((TransitionAnimator.State) Invoke).getTop() || ref$IntRef2.element != ((TransitionAnimator.State) ref$ObjectRef.element).getBottom() || ref$IntRef3.element != ((TransitionAnimator.State) ref$ObjectRef.element).getLeft() || ref$IntRef4.element != ((TransitionAnimator.State) ref$ObjectRef.element).getRight() || ref$FloatRef.element != ((TransitionAnimator.State) ref$ObjectRef.element).getTopCornerRadius() || ref$FloatRef2.element != ((TransitionAnimator.State) ref$ObjectRef.element).getBottomCornerRadius()) {
            ref$IntRef.element = ((TransitionAnimator.State) ref$ObjectRef.element).getTop();
            ref$IntRef2.element = ((TransitionAnimator.State) ref$ObjectRef.element).getBottom();
            ref$IntRef3.element = ((TransitionAnimator.State) ref$ObjectRef.element).getLeft();
            int right = ((TransitionAnimator.State) ref$ObjectRef.element).getRight();
            ref$IntRef4.element = right;
            int i = ref$IntRef3.element;
            ref$FloatRef3.element = (i + right) / 2.0f;
            ref$IntRef5.element = right - i;
            ref$FloatRef.element = ((TransitionAnimator.State) ref$ObjectRef.element).getTopCornerRadius();
            ref$FloatRef2.element = ((TransitionAnimator.State) ref$ObjectRef.element).getBottomCornerRadius();
        }
        float animatedFraction = (this.this$0.zoomTimings == null || (oplusTransitionAnimatorEx = this.$oplusTransitionAnimatorEx) == null) ? valueAnimator.getAnimatedFraction() : ((OplusTransitionAnimatorExImpl) oplusTransitionAnimatorEx).getZoomFraction(valueAnimator, this.this$0.zoomTimings);
        float f = animatedFraction;
        OplusTransitionAnimatorEx oplusTransitionAnimatorEx2 = this.$oplusTransitionAnimatorEx;
        if (oplusTransitionAnimatorEx2 != null) {
            ((OplusTransitionAnimatorExImpl) oplusTransitionAnimatorEx2).setZoomProgressValue(valueAnimator, this.$state, f, this.this$0.zoomTimings, this.this$0.interpolators);
        }
        float interpolation = this.this$0.interpolators.getPositionInterpolator().getInterpolation(f);
        float fLerp = MathUtils.lerp(this.$startCenterX, this.$endCenterX.element, this.this$0.interpolators.getPositionXInterpolator().getInterpolation(f));
        float fLerp2 = MathUtils.lerp(this.$startWidth, this.$endWidth.element, interpolation) / 2.0f;
        this.$state.setTop(MathKt.roundToInt(MathUtils.lerp(this.$startTop, this.$endTop.element, interpolation)));
        this.$state.setBottom(MathKt.roundToInt(MathUtils.lerp(this.$startBottom, this.$endBottom.element, interpolation)));
        this.$state.setLeft(MathKt.roundToInt(fLerp - fLerp2));
        this.$state.setRight(MathKt.roundToInt(fLerp + fLerp2));
        this.$state.setTopCornerRadius(MathUtils.lerp(this.$startTopCornerRadius, this.$endTopCornerRadius.element, interpolation));
        this.$state.setBottomCornerRadius(MathUtils.lerp(this.$startBottomCornerRadius, this.$endBottomCornerRadius.element, interpolation));
        this.$state.setVisible(this.this$0.checkVisibility(f, this.$controller.isLaunching(), false));
        this.$controller.onTransitionAnimationProgressStateCustomOverlay(f, this.this$0.interpolators, this.$state, this.$startStateCopy, (TransitionAnimator.State) this.$endState.element);
        Ref$BooleanRef ref$BooleanRef = this.$movedBackgroundLayer;
        if (!ref$BooleanRef.element) {
            ref$BooleanRef.element = this.this$0.maybeMoveBackgroundLayer(this.$controller, this.$state, this.$windowBackgroundLayer, this.$transitionContainer, this.$transitionContainerOverlay, this.$openingWindowSyncView, this.$openingWindowSyncViewOverlay, this.$moveBackgroundLayerWhenAppVisibilityChanges);
        }
        if (this.$movedBackgroundLayer.element) {
            transitionContainer = this.$openingWindowSyncView;
            transitionContainer.getClass();
        } else {
            transitionContainer = this.$controller.getTransitionContainer();
        }
        View view = transitionContainer;
        if (this.this$0.zoomTimings == null && (gradientDrawable = this.$windowBackgroundLayer) != null) {
            TransitionAnimator.Controller controller = this.$controller;
            if (!controller.onCustomStateToWindowBackgroundLayer(gradientDrawable, this.$state, f, view, this.$shouldFadeWindowBackgroundLayer, this.$drawHole, controller.isLaunching(), false)) {
                this.this$0.applyStateToWindowBackgroundLayer(this.$windowBackgroundLayer, this.$state, f, view, this.$shouldFadeWindowBackgroundLayer, this.$drawHole, this.$controller.isLaunching(), false, this.$controller);
            }
        }
        this.$controller.onTransitionAnimationProgress(this.$state, interpolation, f);
    }
}
