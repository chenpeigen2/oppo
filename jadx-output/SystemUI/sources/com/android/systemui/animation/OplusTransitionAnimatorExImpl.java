package com.android.systemui.animation;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.internal.annotations.VisibleForTesting;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.animation.TransitionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusTransitionAnimatorExImpl implements OplusTransitionAnimatorEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusTransitionAnimatorExImpl";
    private Object base;
    public boolean isAlphaThreshold;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class CouiSpringAnimation implements TransitionAnimator.Animation {
        private final COUISpringAnimation couiAnimator;
        public final boolean isQsLaunchingAnimator;
        private final Runnable onAnimationStart;

        public CouiSpringAnimation(COUISpringAnimation cOUISpringAnimation, boolean z, Runnable runnable) {
            this.couiAnimator = cOUISpringAnimation;
            this.isQsLaunchingAnimator = z;
            this.onAnimationStart = runnable;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void cancel() {
            COUISpringAnimation cOUISpringAnimation = this.couiAnimator;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.cancel();
            }
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void end() {
            COUISpringAnimation cOUISpringAnimation = this.couiAnimator;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.skipToEnd();
            }
        }

        @VisibleForTesting
        public final COUISpringAnimation getCouiAnimator() {
            return this.couiAnimator;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final boolean isRunning() {
            COUISpringAnimation cOUISpringAnimation = this.couiAnimator;
            if (cOUISpringAnimation != null) {
                return cOUISpringAnimation.mRunning;
            }
            return false;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void start() {
            this.onAnimationStart.run();
            COUISpringAnimation cOUISpringAnimation = this.couiAnimator;
            if (cOUISpringAnimation != null) {
            }
            COUISpringAnimation cOUISpringAnimation2 = this.couiAnimator;
            if (cOUISpringAnimation2 != null) {
                cOUISpringAnimation2.animateToFinalPosition(this.isQsLaunchingAnimator ? 1.0f + (cOUISpringAnimation2.getMinimumVisibleChange() * 0.75f) : 1.0f);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class ZoomTimings {
        public final float appIconAlphaShowTimeRatioDiv;
        public final float appIconAlphaShowTimeRatioEnd;
        public final float appIconAlphaShowTimeRatioStart;
        public final float notificationContentAlphaTimeRatio;
        public final float zoomPositionTimeRatio;
        public final float zoomWindowTimeRatioDiv;
        public final float zoomWindowTimeRatioStart;

        public ZoomTimings(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.zoomPositionTimeRatio = f;
            this.notificationContentAlphaTimeRatio = f2;
            this.appIconAlphaShowTimeRatioStart = f3;
            this.appIconAlphaShowTimeRatioEnd = f4;
            this.appIconAlphaShowTimeRatioDiv = f5;
            this.zoomWindowTimeRatioStart = f6;
            this.zoomWindowTimeRatioDiv = f7;
        }

        public final ZoomTimings copy(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            return new ZoomTimings(f, f2, f3, f4, f5, f6, f7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ZoomTimings)) {
                return false;
            }
            ZoomTimings zoomTimings = (ZoomTimings) obj;
            return Float.compare(this.zoomPositionTimeRatio, zoomTimings.zoomPositionTimeRatio) == 0 && Float.compare(this.notificationContentAlphaTimeRatio, zoomTimings.notificationContentAlphaTimeRatio) == 0 && Float.compare(this.appIconAlphaShowTimeRatioStart, zoomTimings.appIconAlphaShowTimeRatioStart) == 0 && Float.compare(this.appIconAlphaShowTimeRatioEnd, zoomTimings.appIconAlphaShowTimeRatioEnd) == 0 && Float.compare(this.appIconAlphaShowTimeRatioDiv, zoomTimings.appIconAlphaShowTimeRatioDiv) == 0 && Float.compare(this.zoomWindowTimeRatioStart, zoomTimings.zoomWindowTimeRatioStart) == 0 && Float.compare(this.zoomWindowTimeRatioDiv, zoomTimings.zoomWindowTimeRatioDiv) == 0;
        }

        public final float getAppIconAlphaShowTimeRatioDiv() {
            return this.appIconAlphaShowTimeRatioDiv;
        }

        public final float getAppIconAlphaShowTimeRatioEnd() {
            return this.appIconAlphaShowTimeRatioEnd;
        }

        public final float getAppIconAlphaShowTimeRatioStart() {
            return this.appIconAlphaShowTimeRatioStart;
        }

        public final float getNotificationContentAlphaTimeRatio() {
            return this.notificationContentAlphaTimeRatio;
        }

        public final float getZoomPositionTimeRatio() {
            return this.zoomPositionTimeRatio;
        }

        public final float getZoomWindowTimeRatioDiv() {
            return this.zoomWindowTimeRatioDiv;
        }

        public final float getZoomWindowTimeRatioStart() {
            return this.zoomWindowTimeRatioStart;
        }

        public final int hashCode() {
            return Float.hashCode(this.zoomWindowTimeRatioDiv) + ChangeSize$$ExternalSyntheticOutline0.m(this.zoomWindowTimeRatioStart, ChangeSize$$ExternalSyntheticOutline0.m(this.appIconAlphaShowTimeRatioDiv, ChangeSize$$ExternalSyntheticOutline0.m(this.appIconAlphaShowTimeRatioEnd, ChangeSize$$ExternalSyntheticOutline0.m(this.appIconAlphaShowTimeRatioStart, ChangeSize$$ExternalSyntheticOutline0.m(this.notificationContentAlphaTimeRatio, Float.hashCode(this.zoomPositionTimeRatio) * 31, 31), 31), 31), 31), 31);
        }

        public String toString() {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("ZoomTimings(zoomPositionTimeRatio=", this.zoomPositionTimeRatio, ", notificationContentAlphaTimeRatio=", this.notificationContentAlphaTimeRatio, ", appIconAlphaShowTimeRatioStart=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.appIconAlphaShowTimeRatioStart, ", appIconAlphaShowTimeRatioEnd=", this.appIconAlphaShowTimeRatioEnd, ", appIconAlphaShowTimeRatioDiv=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.appIconAlphaShowTimeRatioDiv, ", zoomWindowTimeRatioStart=", this.zoomWindowTimeRatioStart, ", zoomWindowTimeRatioDiv=");
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.zoomWindowTimeRatioDiv, ")", sbM);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.OplusTransitionAnimatorExImpl$createCouiSpringAnimation$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements COUIDynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ TransitionAnimator.Controller $controller;
        public /* synthetic */ boolean $isExpandingFullyAbove;
        public /* synthetic */ boolean $moveBackgroundLayerWhenAppVisibilityChanges;
        public /* synthetic */ Function6 $onAnimationEnd;
        public /* synthetic */ ViewOverlay $openingWindowSyncViewOverlay;
        public /* synthetic */ ViewGroupOverlay $transitionContainerOverlay;
        public /* synthetic */ GradientDrawable $windowBackgroundLayer;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            this.$onAnimationEnd.invoke(this.$controller, Boolean.valueOf(this.$isExpandingFullyAbove), this.$windowBackgroundLayer, this.$transitionContainerOverlay, this.$openingWindowSyncViewOverlay, Boolean.valueOf(this.$moveBackgroundLayerWhenAppVisibilityChanges));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.OplusTransitionAnimatorExImpl$createCouiSpringAnimation$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements COUIDynamicAnimation.OnAnimationUpdateListener {
        public /* synthetic */ Function8 $applyStateToWindowBackgroundLayer;
        public /* synthetic */ Function3 $checkVisibility;
        public /* synthetic */ TransitionAnimator.Controller $controller;
        public /* synthetic */ boolean $drawHole;
        public /* synthetic */ Ref$IntRef $endBottom;
        public /* synthetic */ float $endBottomCornerRadius;
        public /* synthetic */ Ref$FloatRef $endCenterX;
        public /* synthetic */ Ref$IntRef $endLeft;
        public /* synthetic */ Ref$IntRef $endRight;
        public /* synthetic */ Ref$ObjectRef $endState;
        public /* synthetic */ Ref$IntRef $endTop;
        public /* synthetic */ float $endTopCornerRadius;
        public /* synthetic */ Ref$IntRef $endWidth;
        public /* synthetic */ TransitionAnimator.Interpolators $interpolators;
        public /* synthetic */ Function8 $maybeMoveBackgroundLayer;
        public /* synthetic */ boolean $moveBackgroundLayerWhenAppVisibilityChanges;
        public /* synthetic */ Ref$BooleanRef $movedBackgroundLayer;
        public /* synthetic */ View $openingWindowSyncView;
        public /* synthetic */ ViewOverlay $openingWindowSyncViewOverlay;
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

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
        public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
            Object transitionContainer;
            Ref$BooleanRef ref$BooleanRef = this.$movedBackgroundLayer;
            TransitionAnimator.Interpolators interpolators = this.$interpolators;
            TransitionAnimator.Controller controller = this.$controller;
            TransitionAnimator.State state = this.$state;
            Ref$IntRef ref$IntRef = this.$endTop;
            Ref$ObjectRef ref$ObjectRef = this.$endState;
            Ref$IntRef ref$IntRef2 = this.$endBottom;
            Ref$IntRef ref$IntRef3 = this.$endLeft;
            Ref$IntRef ref$IntRef4 = this.$endRight;
            Ref$FloatRef ref$FloatRef = this.$endCenterX;
            Ref$IntRef ref$IntRef5 = this.$endWidth;
            if (ref$IntRef.element != ((TransitionAnimator.State) ref$ObjectRef.element).getTop() || ref$IntRef2.element != ((TransitionAnimator.State) ref$ObjectRef.element).getBottom() || ref$IntRef3.element != ((TransitionAnimator.State) ref$ObjectRef.element).getLeft() || ref$IntRef4.element != ((TransitionAnimator.State) ref$ObjectRef.element).getRight()) {
                ref$IntRef.element = ((TransitionAnimator.State) ref$ObjectRef.element).getTop();
                ref$IntRef2.element = ((TransitionAnimator.State) ref$ObjectRef.element).getBottom();
                ref$IntRef3.element = ((TransitionAnimator.State) ref$ObjectRef.element).getLeft();
                int right = ((TransitionAnimator.State) ref$ObjectRef.element).getRight();
                ref$IntRef4.element = right;
                int i = ref$IntRef3.element;
                ref$FloatRef.element = (i + right) / 2.0f;
                ref$IntRef5.element = right - i;
            }
            if (f > 1.0f) {
                f = 1.0f;
            }
            float interpolation = interpolators.getPositionInterpolator().getInterpolation(f);
            float fLerp = MathUtils.lerp(this.$startCenterX, ref$FloatRef.element, interpolators.getPositionXInterpolator().getInterpolation(f));
            float fLerp2 = MathUtils.lerp(this.$startWidth, ref$IntRef5.element, interpolation) / 2.0f;
            state.setTop(MathKt.roundToInt(MathUtils.lerp(this.$startTop, ref$IntRef.element, interpolation)));
            state.setBottom(MathKt.roundToInt(MathUtils.lerp(this.$startBottom, ref$IntRef2.element, interpolation)));
            state.setLeft(MathKt.roundToInt(fLerp - fLerp2));
            state.setRight(MathKt.roundToInt(fLerp + fLerp2));
            state.setTopCornerRadius(MathUtils.lerp(this.$startTopCornerRadius, this.$endTopCornerRadius, interpolation));
            state.setBottomCornerRadius(MathUtils.lerp(this.$startBottomCornerRadius, this.$endBottomCornerRadius, interpolation));
            Function3 function3 = this.$checkVisibility;
            Float fValueOf = Float.valueOf(f);
            Boolean boolValueOf = Boolean.valueOf(controller.isLaunching());
            Boolean bool = Boolean.FALSE;
            state.setVisible(((Boolean) function3.invoke(fValueOf, boolValueOf, bool)).booleanValue());
            controller.onTransitionAnimationProgressStateCustomOverlay(f, this.$interpolators, state, this.$startStateCopy, (TransitionAnimator.State) ref$ObjectRef.element);
            if (!ref$BooleanRef.element) {
                Object objInvoke = this.$maybeMoveBackgroundLayer.invoke(controller, state, this.$windowBackgroundLayer, this.$transitionContainer, this.$transitionContainerOverlay, this.$openingWindowSyncView, this.$openingWindowSyncViewOverlay, Boolean.valueOf(this.$moveBackgroundLayerWhenAppVisibilityChanges));
                controller = controller;
                state = state;
                ref$BooleanRef.element = ((Boolean) objInvoke).booleanValue();
            }
            if (ref$BooleanRef.element) {
                transitionContainer = this.$openingWindowSyncView;
                transitionContainer.getClass();
            } else {
                transitionContainer = controller.getTransitionContainer();
            }
            Object obj = transitionContainer;
            GradientDrawable gradientDrawable = this.$windowBackgroundLayer;
            if (gradientDrawable != null) {
                this.$applyStateToWindowBackgroundLayer.invoke(gradientDrawable, state, Float.valueOf(f), obj, this.$shouldFadeWindowBackgroundLayer, Boolean.valueOf(this.$drawHole), Boolean.valueOf(controller.isLaunching()), bool);
            }
            controller.onTransitionAnimationProgress(state, interpolation, f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.OplusTransitionAnimatorExImpl$createCouiSpringAnimation$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ TransitionAnimator.Controller $controller;
        public /* synthetic */ boolean $isExpandingFullyAbove;
        public /* synthetic */ Function5 $onAnimationStart;
        public /* synthetic */ ViewOverlay $openingWindowSyncViewOverlay;
        public /* synthetic */ ViewGroupOverlay $transitionContainerOverlay;
        public /* synthetic */ GradientDrawable $windowBackgroundLayer;

        @Override // java.lang.Runnable
        public final void run() {
            this.$onAnimationStart.invoke(this.$controller, Boolean.valueOf(this.$isExpandingFullyAbove), this.$windowBackgroundLayer, this.$transitionContainerOverlay, this.$openingWindowSyncViewOverlay);
        }
    }

    public static final COUISpringAnimation createCouiSpringAnimation$createSpringInner(float f, float f2, float f3, float f4) {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        cOUISpringAnimation.setSpring(new COUISpringForce().setDampingRatio(f).setBounce(f2).setResponse(f3));
        cOUISpringAnimation.setMinimumVisibleChange(f4);
        return cOUISpringAnimation;
    }

    public static /* synthetic */ COUISpringAnimation createCouiSpringAnimation$createSpringInner$default() {
        return createCouiSpringAnimation$createSpringInner(1.0f, -0.12f, 0.3142f, 0.001f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [T, java.lang.Object] */
    @Override // com.android.systemui.animation.OplusTransitionAnimatorEx
    public TransitionAnimator.Animation createCouiSpringAnimation(TransitionAnimator.Controller controller, TransitionAnimator.State state, Function0 function0, GradientDrawable gradientDrawable, View view, ViewGroupOverlay viewGroupOverlay, View view2, ViewOverlay viewOverlay, Function0 function02, boolean z, boolean z2, Function1 function1, TransitionAnimator.Interpolators interpolators, TransitionAnimator.Timings timings, Function6 function6, Function3 function3, Function8 function8, Function8 function82, Function5 function5) {
        Ref$BooleanRef ref$BooleanRef;
        float f;
        float f2;
        int i;
        int i2;
        Ref$IntRef ref$IntRef;
        int i3;
        Ref$FloatRef ref$FloatRef;
        Ref$IntRef ref$IntRef2;
        COUISpringAnimation cOUISpringAnimationCreateCouiSpringAnimation$createSpringInner$default;
        int top = state.getTop();
        int bottom = state.getBottom();
        int left = state.getLeft();
        float f3 = (left + r8) / 2.0f;
        int right = state.getRight() - left;
        float topCornerRadius = state.getTopCornerRadius();
        float bottomCornerRadius = state.getBottomCornerRadius();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = function0.invoke();
        Ref$IntRef ref$IntRef3 = new Ref$IntRef();
        ref$IntRef3.element = ((TransitionAnimator.State) ref$ObjectRef.element).getTop();
        Ref$IntRef ref$IntRef4 = new Ref$IntRef();
        ref$IntRef4.element = ((TransitionAnimator.State) ref$ObjectRef.element).getBottom();
        Ref$IntRef ref$IntRef5 = new Ref$IntRef();
        ref$IntRef5.element = ((TransitionAnimator.State) ref$ObjectRef.element).getLeft();
        Ref$IntRef ref$IntRef6 = new Ref$IntRef();
        ref$IntRef6.element = ((TransitionAnimator.State) ref$ObjectRef.element).getRight();
        Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
        ref$FloatRef2.element = (ref$IntRef5.element + ref$IntRef6.element) / 2.0f;
        Ref$IntRef ref$IntRef7 = new Ref$IntRef();
        ref$IntRef7.element = ref$IntRef6.element - ref$IntRef5.element;
        float topCornerRadius2 = ((TransitionAnimator.State) ref$ObjectRef.element).getTopCornerRadius();
        float bottomCornerRadius2 = ((TransitionAnimator.State) ref$ObjectRef.element).getBottomCornerRadius();
        TransitionAnimator.State stateCopy = state.copy();
        boolean zBooleanValue = ((Boolean) function1.invoke(ref$ObjectRef.element)).booleanValue();
        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        if (controller.isWidgetAnimator()) {
            i = top;
            i2 = bottom;
            ref$IntRef = ref$IntRef7;
            i3 = right;
            ref$FloatRef = ref$FloatRef2;
            ref$IntRef2 = ref$IntRef3;
            f2 = topCornerRadius2;
            ref$BooleanRef = ref$BooleanRef2;
            cOUISpringAnimationCreateCouiSpringAnimation$createSpringInner$default = createCouiSpringAnimation$createSpringInner$default();
            f = bottomCornerRadius2;
        } else {
            ref$BooleanRef = ref$BooleanRef2;
            float[] couiSpringConfig = controller.getCouiSpringConfig();
            f = bottomCornerRadius2;
            f2 = topCornerRadius2;
            float[] fArr = couiSpringConfig.length >= 4 ? couiSpringConfig : null;
            if (fArr != null) {
                float f4 = fArr[0];
                float f5 = fArr[1];
                float[] fArr2 = fArr;
                float f6 = fArr2[2];
                i2 = bottom;
                float f7 = fArr2[3];
                ref$IntRef2 = ref$IntRef3;
                i = top;
                ref$IntRef = ref$IntRef7;
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("couiSpringAnimator qsDampingRatio: ", f4, ", qsBounce: ", f5, ", qsResponse: ");
                sbM.append(f6);
                sbM.append(", qsMinValue: ");
                sbM.append(f7);
                i3 = right;
                ref$FloatRef = ref$FloatRef2;
                LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
                cOUISpringAnimationCreateCouiSpringAnimation$createSpringInner$default = createCouiSpringAnimation$createSpringInner(f4, f5, f6, f7);
            } else {
                i = top;
                i2 = bottom;
                ref$IntRef = ref$IntRef7;
                i3 = right;
                ref$FloatRef = ref$FloatRef2;
                ref$IntRef2 = ref$IntRef3;
                cOUISpringAnimationCreateCouiSpringAnimation$createSpringInner$default = createCouiSpringAnimation$createSpringInner$default();
            }
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onAnimationEnd = function6;
        anonymousClass1.$controller = controller;
        anonymousClass1.$isExpandingFullyAbove = zBooleanValue;
        anonymousClass1.$windowBackgroundLayer = gradientDrawable;
        anonymousClass1.$transitionContainerOverlay = viewGroupOverlay;
        anonymousClass1.$openingWindowSyncViewOverlay = viewOverlay;
        anonymousClass1.$moveBackgroundLayerWhenAppVisibilityChanges = z2;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateCouiSpringAnimation$createSpringInner$default.addEndListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$interpolators = interpolators;
        anonymousClass2.$startCenterX = f3;
        anonymousClass2.$endCenterX = ref$FloatRef;
        anonymousClass2.$startWidth = i3;
        anonymousClass2.$endWidth = ref$IntRef;
        anonymousClass2.$state = state;
        anonymousClass2.$startTop = i;
        anonymousClass2.$endTop = ref$IntRef2;
        anonymousClass2.$startBottom = i2;
        anonymousClass2.$endBottom = ref$IntRef4;
        anonymousClass2.$startTopCornerRadius = topCornerRadius;
        anonymousClass2.$endTopCornerRadius = f2;
        anonymousClass2.$startBottomCornerRadius = bottomCornerRadius;
        anonymousClass2.$endBottomCornerRadius = f;
        anonymousClass2.$checkVisibility = function3;
        anonymousClass2.$controller = controller;
        anonymousClass2.$startStateCopy = stateCopy;
        anonymousClass2.$endState = ref$ObjectRef;
        anonymousClass2.$movedBackgroundLayer = ref$BooleanRef;
        anonymousClass2.$maybeMoveBackgroundLayer = function8;
        anonymousClass2.$windowBackgroundLayer = gradientDrawable;
        anonymousClass2.$transitionContainer = view;
        anonymousClass2.$transitionContainerOverlay = viewGroupOverlay;
        anonymousClass2.$openingWindowSyncView = view2;
        anonymousClass2.$openingWindowSyncViewOverlay = viewOverlay;
        anonymousClass2.$moveBackgroundLayerWhenAppVisibilityChanges = z2;
        anonymousClass2.$endLeft = ref$IntRef5;
        anonymousClass2.$endRight = ref$IntRef6;
        anonymousClass2.$applyStateToWindowBackgroundLayer = function82;
        anonymousClass2.$shouldFadeWindowBackgroundLayer = function02;
        anonymousClass2.$drawHole = z;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateCouiSpringAnimation$createSpringInner$default.addUpdateListener(anonymousClass2);
        boolean zIsQsLaunchingAnimator = controller.isQsLaunchingAnimator();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$onAnimationStart = function5;
        anonymousClass3.$controller = controller;
        anonymousClass3.$isExpandingFullyAbove = zBooleanValue;
        anonymousClass3.$windowBackgroundLayer = gradientDrawable;
        anonymousClass3.$transitionContainerOverlay = viewGroupOverlay;
        anonymousClass3.$openingWindowSyncViewOverlay = viewOverlay;
        VarHandle.storeStoreFence();
        return new CouiSpringAnimation(cOUISpringAnimationCreateCouiSpringAnimation$createSpringInner$default, zIsQsLaunchingAnimator, anonymousClass3);
    }

    @Override // com.android.systemui.animation.OplusTransitionAnimatorEx
    public Object getBase() {
        return this.base;
    }

    @Override // com.android.systemui.animation.OplusTransitionAnimatorEx
    public float getZoomFraction(ValueAnimator valueAnimator, ZoomTimings zoomTimings) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        if (zoomTimings == null || zoomTimings.getZoomPositionTimeRatio() == 0.0f) {
            return animatedFraction;
        }
        float zoomPositionTimeRatio = animatedFraction / zoomTimings.getZoomPositionTimeRatio();
        if (1.0f > zoomPositionTimeRatio) {
            return zoomPositionTimeRatio;
        }
        return 1.0f;
    }

    @Override // com.android.systemui.animation.OplusTransitionAnimatorEx
    public void setBase(Object obj) {
        this.base = obj;
    }

    @Override // com.android.systemui.animation.OplusTransitionAnimatorEx
    public void setZoomProgressValue(ValueAnimator valueAnimator, TransitionAnimator.State state, float f, ZoomTimings zoomTimings, TransitionAnimator.Interpolators interpolators) {
        if (zoomTimings != null) {
            float f2 = 0.0f;
            if (zoomTimings.getAppIconAlphaShowTimeRatioDiv() == 0.0f || zoomTimings.getNotificationContentAlphaTimeRatio() == 0.0f || zoomTimings.getZoomWindowTimeRatioDiv() == 0.0f) {
                return;
            }
            float animatedFraction = valueAnimator.getAnimatedFraction();
            if (f >= 1.0f) {
                state.setContentAlpha(0.0f);
                float interpolation = interpolators.getPositionXInterpolator().getInterpolation((animatedFraction - zoomTimings.getZoomWindowTimeRatioStart()) / zoomTimings.getZoomWindowTimeRatioDiv());
                if (interpolation >= 1.0f) {
                    interpolation = 1.0f;
                }
                if (this.isAlphaThreshold) {
                    this.isAlphaThreshold = false;
                } else {
                    f2 = interpolation;
                }
                float f3 = 1.0f - f2;
                state.setIconalpha(f3);
                state.setAlpha(f3);
                state.setZoomFadeOutProgress(f2);
                return;
            }
            state.setAlpha(1.0f);
            this.isAlphaThreshold = true;
            if (animatedFraction < zoomTimings.getAppIconAlphaShowTimeRatioStart()) {
                state.setIconalpha(0.0f);
            } else if (animatedFraction < zoomTimings.getAppIconAlphaShowTimeRatioStart() || animatedFraction > zoomTimings.getAppIconAlphaShowTimeRatioEnd()) {
                state.setIconalpha(1.0f);
            } else {
                float interpolation2 = interpolators.getPositionXInterpolator().getInterpolation((animatedFraction - zoomTimings.getAppIconAlphaShowTimeRatioStart()) / zoomTimings.getAppIconAlphaShowTimeRatioDiv());
                if (interpolation2 >= 1.0f) {
                    interpolation2 = 1.0f;
                }
                state.setIconalpha(interpolation2);
            }
            if (animatedFraction < zoomTimings.getNotificationContentAlphaTimeRatio()) {
                float interpolation3 = interpolators.getPositionXInterpolator().getInterpolation(animatedFraction / zoomTimings.getNotificationContentAlphaTimeRatio());
                if (interpolation3 > 1.0f) {
                    interpolation3 = 1.0f;
                }
                state.setContentAlpha(1.0f - interpolation3);
            } else {
                state.setContentAlpha(0.0f);
            }
            state.setZoomFadeOutProgress(0.0f);
        }
    }
}
