package com.android.systemui.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.FloatProperty;
import android.util.Log;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import android.view.animation.Interpolator;
import android.window.WindowAnimationState;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.android.systemui.animation.OplusTransitionAnimatorExImpl;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TransitionAnimator {
    private static final SpringTimings SPRING_TIMINGS;
    private final float[] cornerRadii;
    private final Interpolators interpolators;
    private final Executor mainExecutor;
    private OplusTransitionAnimatorEx oplusTransitionAnimatorEx;
    private final Interpolators springInterpolators;
    private final SpringTimings springTimings;
    private final Timings timings;
    private final int[] transitionContainerLocation;
    private OplusTransitionAnimatorExImpl.ZoomTimings zoomTimings;
    public static final Companion Companion = new Companion();
    private static final PorterDuffXfermode SRC_MODE = new PorterDuffXfermode(PorterDuff.Mode.SRC);
    private static final SpringParams DEFAULT_SPRING_PARAMS = new SpringParams(340.0f, 1.1f, 340.0f, 0.9f, 340.0f, 1.0f);
    private static final Interpolators SPRING_INTERPOLATORS = Interpolators.copy$default(ActivityTransitionAnimator.Companion.getINTERPOLATORS(), null, com.android.app.animation.Interpolators.DECELERATE_1_5, com.android.app.animation.Interpolators.SLOW_OUT_LINEAR_IN, 3);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Animation {
        void cancel();

        void end();

        default boolean isPause() {
            return false;
        }

        boolean isRunning();

        default void pause() {
        }

        default void resume() {
        }

        void start();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class AnimationPivot {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimationPivot[] $VALUES;
        public static final AnimationPivot BOTTOM;
        public static final AnimationPivot BOTTOM_LEFT;
        public static final AnimationPivot BOTTOM_RIGHT;
        public static final AnimationPivot CENTER;
        public static final AnimationPivot LEFT;
        public static final AnimationPivot RIGHT;
        public static final AnimationPivot TOP;
        public static final AnimationPivot TOP_LEFT;
        public static final AnimationPivot TOP_RIGHT;

        static {
            AnimationPivot animationPivot = new AnimationPivot("CENTER", 0);
            CENTER = animationPivot;
            AnimationPivot animationPivot2 = new AnimationPivot("LEFT", 1);
            LEFT = animationPivot2;
            AnimationPivot animationPivot3 = new AnimationPivot("TOP_LEFT", 2);
            TOP_LEFT = animationPivot3;
            AnimationPivot animationPivot4 = new AnimationPivot("TOP", 3);
            TOP = animationPivot4;
            AnimationPivot animationPivot5 = new AnimationPivot("TOP_RIGHT", 4);
            TOP_RIGHT = animationPivot5;
            AnimationPivot animationPivot6 = new AnimationPivot("RIGHT", 5);
            RIGHT = animationPivot6;
            AnimationPivot animationPivot7 = new AnimationPivot("BOTTOM_RIGHT", 6);
            BOTTOM_RIGHT = animationPivot7;
            AnimationPivot animationPivot8 = new AnimationPivot("BOTTOM", 7);
            BOTTOM = animationPivot8;
            AnimationPivot animationPivot9 = new AnimationPivot("BOTTOM_LEFT", 8);
            BOTTOM_LEFT = animationPivot9;
            AnimationPivot[] animationPivotArr = {animationPivot, animationPivot2, animationPivot3, animationPivot4, animationPivot5, animationPivot6, animationPivot7, animationPivot8, animationPivot9};
            $VALUES = animationPivotArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animationPivotArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AnimationPivot valueOf(String str) {
            return (AnimationPivot) Enum.valueOf(AnimationPivot.class, str);
        }

        public static AnimationPivot[] values() {
            return (AnimationPivot[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public static float getProgressInternal(float f, float f2, float f3, float f4) {
            if (f == 0.0f || f4 == 0.0f) {
                return 1.0f;
            }
            return MathUtils.constrain(((f2 * f) - f3) / f4, 0.0f, 1.0f);
        }

        public final float getProgress(Timings timings, float f, long j, long j2) {
            return getProgressInternal(timings.getTotalDuration(), f, j, j2);
        }

        public final Interpolators getSPRING_INTERPOLATORS() {
            return TransitionAnimator.SPRING_INTERPOLATORS;
        }

        public final SpringTimings getSPRING_TIMINGS() {
            return TransitionAnimator.SPRING_TIMINGS;
        }

        public final State toTransitionState$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(WindowAnimationState windowAnimationState) {
            State state = new State(0, 0, 0, 0, 0.0f, 0.0f, 0.0f, 127);
            RectF rectF = windowAnimationState.bounds;
            if (rectF != null) {
                state.setTop(MathKt.roundToInt(rectF.top));
                state.setLeft(MathKt.roundToInt(rectF.left));
                state.setBottom(MathKt.roundToInt(rectF.bottom));
                state.setRight(MathKt.roundToInt(rectF.right));
            }
            state.setBottomCornerRadius((windowAnimationState.bottomLeftRadius + windowAnimationState.bottomRightRadius) / 2.0f);
            state.setTopCornerRadius((windowAnimationState.topLeftRadius + windowAnimationState.topRightRadius) / 2.0f);
            return state;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes3.dex */
    public final class InterpolatedAnimation implements Animation {
        private final Animator animator;

        public InterpolatedAnimation(Animator animator) {
            this.animator = animator;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void cancel() {
            this.animator.cancel();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void end() {
            this.animator.end();
        }

        @VisibleForTesting
        public final Animator getAnimator() {
            return this.animator;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final boolean isPause() {
            return this.animator.isPaused();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final boolean isRunning() {
            return this.animator.isRunning();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void pause() {
            this.animator.pause();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void resume() {
            this.animator.resume();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void start() {
            this.animator.start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Interpolators {
        private final Interpolator contentAfterFadeInInterpolator;
        private final Interpolator contentBeforeFadeOutInterpolator;
        private final Interpolator positionInterpolator;
        private final Interpolator positionXInterpolator;

        public Interpolators(Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, Interpolator interpolator4) {
            this.positionInterpolator = interpolator;
            this.positionXInterpolator = interpolator2;
            this.contentBeforeFadeOutInterpolator = interpolator3;
            this.contentAfterFadeInInterpolator = interpolator4;
        }

        public static /* synthetic */ Interpolators copy$default(Interpolators interpolators, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, int i) {
            Interpolator interpolator4 = interpolators.positionInterpolator;
            if ((i & 2) != 0) {
                interpolator = interpolators.positionXInterpolator;
            }
            if ((i & 4) != 0) {
                interpolator2 = interpolators.contentBeforeFadeOutInterpolator;
            }
            if ((i & 8) != 0) {
                interpolator3 = interpolators.contentAfterFadeInInterpolator;
            }
            return interpolators.copy(interpolator4, interpolator, interpolator2, interpolator3);
        }

        public final Interpolator component1() {
            return this.positionInterpolator;
        }

        public final Interpolator component2() {
            return this.positionXInterpolator;
        }

        public final Interpolator component3() {
            return this.contentBeforeFadeOutInterpolator;
        }

        public final Interpolator component4() {
            return this.contentAfterFadeInInterpolator;
        }

        public final Interpolators copy(Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, Interpolator interpolator4) {
            return new Interpolators(interpolator, interpolator2, interpolator3, interpolator4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Interpolators)) {
                return false;
            }
            Interpolators interpolators = (Interpolators) obj;
            return Intrinsics.areEqual(this.positionInterpolator, interpolators.positionInterpolator) && Intrinsics.areEqual(this.positionXInterpolator, interpolators.positionXInterpolator) && Intrinsics.areEqual(this.contentBeforeFadeOutInterpolator, interpolators.contentBeforeFadeOutInterpolator) && Intrinsics.areEqual(this.contentAfterFadeInInterpolator, interpolators.contentAfterFadeInInterpolator);
        }

        public final Interpolator getContentAfterFadeInInterpolator() {
            return this.contentAfterFadeInInterpolator;
        }

        public final Interpolator getContentBeforeFadeOutInterpolator() {
            return this.contentBeforeFadeOutInterpolator;
        }

        public final Interpolator getPositionInterpolator() {
            return this.positionInterpolator;
        }

        public final Interpolator getPositionXInterpolator() {
            return this.positionXInterpolator;
        }

        public final int hashCode() {
            return this.contentAfterFadeInInterpolator.hashCode() + ((this.contentBeforeFadeOutInterpolator.hashCode() + ((this.positionXInterpolator.hashCode() + (this.positionInterpolator.hashCode() * 31)) * 31)) * 31);
        }

        public String toString() {
            return "Interpolators(positionInterpolator=" + this.positionInterpolator + ", positionXInterpolator=" + this.positionXInterpolator + ", contentBeforeFadeOutInterpolator=" + this.contentBeforeFadeOutInterpolator + ", contentAfterFadeInInterpolator=" + this.contentAfterFadeInInterpolator + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    public final class MultiSpringAnimation implements Animation {
        private final Runnable onAnimationStart;
        private final SpringAnimation springScale;
        private final SpringState springState;
        private final SpringAnimation springX;
        private final SpringAnimation springY;
        public final long startFrameTime;

        public MultiSpringAnimation(SpringAnimation springAnimation, SpringAnimation springAnimation2, SpringAnimation springAnimation3, SpringState springState, long j, Runnable runnable) {
            this.springX = springAnimation;
            this.springY = springAnimation2;
            this.springScale = springAnimation3;
            this.springState = springState;
            this.startFrameTime = j;
            this.onAnimationStart = runnable;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void cancel() {
            this.springX.cancel();
            this.springY.cancel();
            this.springScale.cancel();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void end() {
            this.springX.skipToEnd();
            this.springY.skipToEnd();
            this.springScale.skipToEnd();
        }

        @VisibleForTesting
        public final SpringAnimation getSpringScale() {
            return this.springScale;
        }

        @VisibleForTesting
        public final SpringAnimation getSpringX() {
            return this.springX;
        }

        @VisibleForTesting
        public final SpringAnimation getSpringY() {
            return this.springY;
        }

        public final void initAndStartSprings(long j) {
            SpringAnimation springAnimation = this.springX;
            long j2 = this.startFrameTime;
            springAnimation.doAnimationFrame(j2);
            this.springY.doAnimationFrame(j2);
            this.springScale.doAnimationFrame(j2);
            this.springX.doAnimationFrame(j);
            this.springY.doAnimationFrame(j);
            this.springScale.doAnimationFrame(j);
            this.springX.start();
            this.springY.start();
            this.springScale.start();
        }

        @VisibleForTesting
        public final boolean isDone() {
            SpringState springState = this.springState;
            return springState.isXDone && springState.isYDone && springState.isScaleDone;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final boolean isRunning() {
            return this.springX.isRunning() || this.springY.isRunning() || this.springScale.isRunning();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Animation
        public final void start() {
            this.onAnimationStart.run();
            if (this.startFrameTime < 0) {
                this.springX.start();
                this.springY.start();
                this.springScale.start();
                return;
            }
            try {
                initAndStartSprings(Choreographer.getInstance().getFrameTime());
            } catch (IllegalStateException unused) {
                Choreographer choreographer = Choreographer.getInstance();
                TransitionAnimator$MultiSpringAnimation$start$2 transitionAnimator$MultiSpringAnimation$start$2 = new TransitionAnimator$MultiSpringAnimation$start$2();
                transitionAnimator$MultiSpringAnimation$start$2.this$0 = this;
                VarHandle.storeStoreFence();
                choreographer.postFrameCallback(transitionAnimator$MultiSpringAnimation$start$2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SpringParams {
        public final float centerXDampingRatio;
        public final float centerXStiffness;
        public final float centerYDampingRatio;
        public final float centerYStiffness;
        public final float scaleDampingRatio;
        public final float scaleStiffness;

        public SpringParams(float f, float f2, float f3, float f4, float f5, float f6) {
            this.centerXStiffness = f;
            this.centerXDampingRatio = f2;
            this.centerYStiffness = f3;
            this.centerYDampingRatio = f4;
            this.scaleStiffness = f5;
            this.scaleDampingRatio = f6;
        }

        public final SpringParams copy(float f, float f2, float f3, float f4, float f5, float f6) {
            return new SpringParams(f, f2, f3, f4, f5, f6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpringParams)) {
                return false;
            }
            SpringParams springParams = (SpringParams) obj;
            return Float.compare(this.centerXStiffness, springParams.centerXStiffness) == 0 && Float.compare(this.centerXDampingRatio, springParams.centerXDampingRatio) == 0 && Float.compare(this.centerYStiffness, springParams.centerYStiffness) == 0 && Float.compare(this.centerYDampingRatio, springParams.centerYDampingRatio) == 0 && Float.compare(this.scaleStiffness, springParams.scaleStiffness) == 0 && Float.compare(this.scaleDampingRatio, springParams.scaleDampingRatio) == 0;
        }

        public final float getCenterXDampingRatio() {
            return this.centerXDampingRatio;
        }

        public final float getCenterXStiffness() {
            return this.centerXStiffness;
        }

        public final float getCenterYDampingRatio() {
            return this.centerYDampingRatio;
        }

        public final float getCenterYStiffness() {
            return this.centerYStiffness;
        }

        public final float getScaleDampingRatio() {
            return this.scaleDampingRatio;
        }

        public final float getScaleStiffness() {
            return this.scaleStiffness;
        }

        public final int hashCode() {
            return Float.hashCode(this.scaleDampingRatio) + ChangeSize$$ExternalSyntheticOutline0.m(this.scaleStiffness, ChangeSize$$ExternalSyntheticOutline0.m(this.centerYDampingRatio, ChangeSize$$ExternalSyntheticOutline0.m(this.centerYStiffness, ChangeSize$$ExternalSyntheticOutline0.m(this.centerXDampingRatio, Float.hashCode(this.centerXStiffness) * 31, 31), 31), 31), 31);
        }

        public String toString() {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("SpringParams(centerXStiffness=", this.centerXStiffness, ", centerXDampingRatio=", this.centerXDampingRatio, ", centerYStiffness=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.centerYStiffness, ", centerYDampingRatio=", this.centerYDampingRatio, ", scaleStiffness=");
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(sbM, this.scaleStiffness, ", scaleDampingRatio=", this.scaleDampingRatio, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    abstract class SpringProperty {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SpringProperty[] $VALUES;
        public static final SCALE SCALE;
        public static final X X;
        public static final Y Y;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class SCALE extends SpringProperty {
            public SCALE() {
                super("SCALE", 2);
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public float get(SpringState springState) {
                return springState.getScale();
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public void setValue(SpringState springState, float f) {
                springState.setScale(f);
                springState.setScaleUpdated(true);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class X extends SpringProperty {
            public X() {
                super("X", 0);
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public float get(SpringState springState) {
                return springState.getX();
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public void setValue(SpringState springState, float f) {
                springState.setX(f);
                springState.setXUpdated(true);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Y extends SpringProperty {
            public Y() {
                super("Y", 1);
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public float get(SpringState springState) {
                return springState.getY();
            }

            @Override // com.android.systemui.animation.TransitionAnimator.SpringProperty
            public void setValue(SpringState springState, float f) {
                springState.setY(f);
                springState.setYUpdated(true);
            }
        }

        static {
            X x = new X();
            X = x;
            Y y = new Y();
            Y = y;
            SCALE scale = new SCALE();
            SCALE = scale;
            SpringProperty[] springPropertyArr = {x, y, scale};
            $VALUES = springPropertyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(springPropertyArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SpringProperty valueOf(String str) {
            return (SpringProperty) Enum.valueOf(SpringProperty.class, str);
        }

        public static SpringProperty[] values() {
            return (SpringProperty[]) $VALUES.clone();
        }

        public abstract float get(SpringState springState);

        public abstract void setValue(SpringState springState, float f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SpringState {
        public boolean isScaleDone;
        public boolean isScaleUpdated;
        public boolean isXDone;
        public boolean isXUpdated;
        public boolean isYDone;
        public boolean isYUpdated;
        public float scale;
        public float x;
        public float y;

        public final float getScale() {
            return this.scale;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        public final void setScale(float f) {
            this.scale = f;
        }

        public final void setScaleDone(boolean z) {
            this.isScaleDone = z;
        }

        public final void setScaleUpdated(boolean z) {
            this.isScaleUpdated = z;
        }

        public final void setX(float f) {
            this.x = f;
        }

        public final void setXDone(boolean z) {
            this.isXDone = z;
        }

        public final void setXUpdated(boolean z) {
            this.isXUpdated = z;
        }

        public final void setY(float f) {
            this.y = f;
        }

        public final void setYDone(boolean z) {
            this.isYDone = z;
        }

        public final void setYUpdated(boolean z) {
            this.isYUpdated = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class SpringTimings {
        public final float getContentAfterFadeInDelay() {
            return 0.85f;
        }

        public final float getContentAfterFadeInDuration() {
            return 0.135f;
        }

        public final float getContentBeforeFadeOutDelay() {
            return 0.0f;
        }

        public final float getContentBeforeFadeOutDuration() {
            return 0.8f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Timings {
        public final long contentAfterFadeInDelay;
        public final long contentAfterFadeInDuration;
        public final long contentBeforeFadeOutDelay;
        public final long contentBeforeFadeOutDuration;
        public final long totalDuration;

        public Timings(long j, long j2, long j3, long j4, long j5) {
            this.totalDuration = j;
            this.contentBeforeFadeOutDelay = j2;
            this.contentBeforeFadeOutDuration = j3;
            this.contentAfterFadeInDelay = j4;
            this.contentAfterFadeInDuration = j5;
        }

        public final Timings copy(long j, long j2, long j3, long j4, long j5) {
            return new Timings(j, j2, j3, j4, j5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Timings)) {
                return false;
            }
            Timings timings = (Timings) obj;
            return this.totalDuration == timings.totalDuration && this.contentBeforeFadeOutDelay == timings.contentBeforeFadeOutDelay && this.contentBeforeFadeOutDuration == timings.contentBeforeFadeOutDuration && this.contentAfterFadeInDelay == timings.contentAfterFadeInDelay && this.contentAfterFadeInDuration == timings.contentAfterFadeInDuration;
        }

        public final long getContentAfterFadeInDelay() {
            return this.contentAfterFadeInDelay;
        }

        public final long getContentAfterFadeInDuration() {
            return this.contentAfterFadeInDuration;
        }

        public final long getContentBeforeFadeOutDelay() {
            return this.contentBeforeFadeOutDelay;
        }

        public final long getContentBeforeFadeOutDuration() {
            return this.contentBeforeFadeOutDuration;
        }

        public final long getTotalDuration() {
            return this.totalDuration;
        }

        public final int hashCode() {
            return Long.hashCode(this.contentAfterFadeInDuration) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.totalDuration) * 31, 31, this.contentBeforeFadeOutDelay), 31, this.contentBeforeFadeOutDuration), 31, this.contentAfterFadeInDelay);
        }

        public String toString() {
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(this.totalDuration, "Timings(totalDuration=", ", contentBeforeFadeOutDelay=");
            sbM.append(this.contentBeforeFadeOutDelay);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ", contentBeforeFadeOutDuration=", this.contentBeforeFadeOutDuration, ", contentAfterFadeInDelay=");
            sbM.append(this.contentAfterFadeInDelay);
            sbM.append(", contentAfterFadeInDuration=");
            sbM.append(this.contentAfterFadeInDuration);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.TransitionAnimator$createAnimation$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function6 {
        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            boolean zBooleanValue = ((Boolean) obj6).booleanValue();
            TransitionAnimator transitionAnimator = (TransitionAnimator) this.receiver;
            Companion companion = TransitionAnimator.Companion;
            transitionAnimator.onAnimationEnd((Controller) obj, ((Boolean) obj2).booleanValue(), (GradientDrawable) obj3, (ViewGroupOverlay) obj4, (ViewOverlay) obj5, zBooleanValue);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.TransitionAnimator$createAnimation$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            float fFloatValue = ((Number) obj).floatValue();
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            TransitionAnimator transitionAnimator = (TransitionAnimator) this.receiver;
            Companion companion = TransitionAnimator.Companion;
            return Boolean.valueOf(transitionAnimator.checkVisibility(fFloatValue, zBooleanValue, zBooleanValue2));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.TransitionAnimator$createAnimation$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function8 {
        @Override // kotlin.jvm.functions.Function8
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
            boolean zBooleanValue = ((Boolean) obj8).booleanValue();
            TransitionAnimator transitionAnimator = (TransitionAnimator) this.receiver;
            Companion companion = TransitionAnimator.Companion;
            return Boolean.valueOf(transitionAnimator.maybeMoveBackgroundLayer((Controller) obj, (State) obj2, (GradientDrawable) obj3, (View) obj4, (ViewGroupOverlay) obj5, (View) obj6, (ViewOverlay) obj7, zBooleanValue));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.TransitionAnimator$createAnimation$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass6 extends AdaptedFunctionReference implements Function8 {
        @Override // kotlin.jvm.functions.Function8
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
            boolean zBooleanValue = ((Boolean) obj6).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj7).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
            TransitionAnimator transitionAnimator = (TransitionAnimator) this.receiver;
            Companion companion = TransitionAnimator.Companion;
            transitionAnimator.applyStateToWindowBackgroundLayer((GradientDrawable) obj, (State) obj2, ((Number) obj3).floatValue(), (View) obj4, (Function0) obj5, zBooleanValue, zBooleanValue2, zBooleanValue3, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.TransitionAnimator$createAnimation$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function5 {
        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            TransitionAnimator.access$onAnimationStart((TransitionAnimator) this.receiver, (Controller) obj, ((Boolean) obj2).booleanValue(), (GradientDrawable) obj3, (ViewGroupOverlay) obj4, (ViewOverlay) obj5);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.TransitionAnimator$onAnimationEnd$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ TransitionAnimator$$ExternalSyntheticLambda4 $onEnd;

        @Override // java.lang.Runnable
        public final void run() {
            this.$onEnd.invoke();
        }
    }

    /* renamed from: $r8$lambda$3q7tKK0p7dWEd1ne8-kpa30sHKg, reason: not valid java name */
    public static Unit m5471$r8$lambda$3q7tKK0p7dWEd1ne8kpa30sHKg(GradientDrawable gradientDrawable, ViewGroupOverlay viewGroupOverlay, ViewOverlay viewOverlay, Controller controller, TransitionAnimator transitionAnimator, boolean z, boolean z2) {
        controller.onTransitionAnimationEnd(z);
        if (transitionAnimator.zoomTimings == null && gradientDrawable != null) {
            viewGroupOverlay.remove(gradientDrawable);
            if (z2 && controller.isLaunching() && viewOverlay != null) {
                viewOverlay.remove(gradientDrawable);
            }
        }
        return Unit.INSTANCE;
    }

    static {
        SpringTimings springTimings = new SpringTimings();
        VarHandle.storeStoreFence();
        SPRING_TIMINGS = springTimings;
    }

    public TransitionAnimator(Executor executor, Timings timings, Interpolators interpolators, SpringTimings springTimings, Interpolators interpolators2, OplusTransitionAnimatorExImpl.ZoomTimings zoomTimings) {
        this.mainExecutor = executor;
        this.timings = timings;
        this.interpolators = interpolators;
        this.springTimings = springTimings;
        this.springInterpolators = interpolators2;
        this.zoomTimings = zoomTimings;
        this.transitionContainerLocation = new int[2];
        this.cornerRadii = new float[8];
        if (this.oplusTransitionAnimatorEx == null) {
            OplusTransitionAnimatorExImpl oplusTransitionAnimatorExImpl = new OplusTransitionAnimatorExImpl();
            this.oplusTransitionAnimatorEx = oplusTransitionAnimatorExImpl;
            oplusTransitionAnimatorExImpl.setBase(this);
        }
        this.oplusTransitionAnimatorEx = this.oplusTransitionAnimatorEx;
        if ((springTimings == null) == (interpolators2 == null)) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        throw null;
    }

    public static final void access$onAnimationStart(TransitionAnimator transitionAnimator, Controller controller, boolean z, GradientDrawable gradientDrawable, ViewGroupOverlay viewGroupOverlay, ViewOverlay viewOverlay) {
        transitionAnimator.getClass();
        Log.d("TransitionAnimator", "Animation started");
        controller.onTransitionAnimationStart(z);
        if (transitionAnimator.zoomTimings != null || gradientDrawable == null) {
            return;
        }
        if (controller.isLaunching() || viewOverlay == null) {
            viewGroupOverlay.add(gradientDrawable);
        } else {
            viewOverlay.add(gradientDrawable);
        }
    }

    public static final Pair createSpringAnimation$extractPivotAttributes(State state, AnimationPivot animationPivot) {
        switch (animationPivot.ordinal()) {
            case 0:
                return new Pair(Float.valueOf(state.getCenterX()), Float.valueOf(state.getCenterY()));
            case 1:
                return new Pair(Float.valueOf(state.getLeft()), Float.valueOf(state.getCenterY()));
            case 2:
                return new Pair(Float.valueOf(state.getLeft()), Float.valueOf(state.getTop()));
            case 3:
                return new Pair(Float.valueOf(state.getCenterX()), Float.valueOf(state.getTop()));
            case 4:
                return new Pair(Float.valueOf(state.getRight()), Float.valueOf(state.getTop()));
            case 5:
                return new Pair(Float.valueOf(state.getRight()), Float.valueOf(state.getCenterY()));
            case 6:
                return new Pair(Float.valueOf(state.getRight()), Float.valueOf(state.getBottom()));
            case 7:
                return new Pair(Float.valueOf(state.getCenterX()), Float.valueOf(state.getBottom()));
            case 8:
                return new Pair(Float.valueOf(state.getLeft()), Float.valueOf(state.getBottom()));
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [T, com.android.systemui.animation.TransitionAnimator$AnimationPivot] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.Object] */
    public static final void createSpringAnimation$updateEndStateAndPivot(Ref$ObjectRef ref$ObjectRef, Function0 function0, boolean z, Ref$ObjectRef ref$ObjectRef2, State state) {
        ?? Invoke = function0.invoke();
        ref$ObjectRef.element = Invoke;
        if (!z) {
            ref$ObjectRef2.element = AnimationPivot.CENTER;
            return;
        }
        boolean z2 = false;
        boolean z3 = ((State) Invoke).getHeight() < state.getHeight() && ((State) ref$ObjectRef.element).getTop() > state.getTop() && ((State) ref$ObjectRef.element).getBottom() > state.getBottom();
        boolean z4 = ((State) ref$ObjectRef.element).getHeight() < state.getHeight() && ((State) ref$ObjectRef.element).getTop() < state.getTop() && ((State) ref$ObjectRef.element).getBottom() < state.getBottom();
        boolean z5 = ((State) ref$ObjectRef.element).getWidth() < state.getWidth() && ((State) ref$ObjectRef.element).getLeft() > state.getLeft() && ((State) ref$ObjectRef.element).getRight() > state.getRight();
        if (((State) ref$ObjectRef.element).getWidth() < state.getWidth() && ((State) ref$ObjectRef.element).getLeft() < state.getLeft() && ((State) ref$ObjectRef.element).getRight() < state.getRight()) {
            z2 = true;
        }
        ref$ObjectRef2.element = (z5 && z3) ? AnimationPivot.TOP_LEFT : (z3 && z2) ? AnimationPivot.TOP_RIGHT : (z2 && z4) ? AnimationPivot.BOTTOM_RIGHT : (z4 && z5) ? AnimationPivot.BOTTOM_LEFT : z5 ? AnimationPivot.LEFT : z3 ? AnimationPivot.TOP : z2 ? AnimationPivot.RIGHT : z4 ? AnimationPivot.BOTTOM : AnimationPivot.CENTER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void createSpringAnimation$updateProgress(com.android.systemui.animation.TransitionAnimator.State r32, kotlin.jvm.internal.Ref$ObjectRef r33, kotlin.jvm.internal.Ref$ObjectRef r34, kotlin.jvm.internal.Ref$BooleanRef r35, com.android.systemui.animation.TransitionAnimator r36, com.android.systemui.animation.TransitionAnimator.Controller r37, android.graphics.drawable.GradientDrawable r38, android.view.View r39, android.view.ViewGroupOverlay r40, android.view.View r41, android.view.ViewOverlay r42, boolean r43, kotlin.jvm.functions.Function0 r44, boolean r45, kotlin.jvm.internal.Ref$FloatRef r46, kotlin.jvm.internal.Ref$ObjectRef r47, kotlin.jvm.internal.Ref$FloatRef r48, kotlin.jvm.internal.Ref$ObjectRef r49, kotlin.jvm.functions.Function0 r50, boolean r51, com.android.systemui.animation.TransitionAnimator.SpringState r52) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.TransitionAnimator.createSpringAnimation$updateProgress(com.android.systemui.animation.TransitionAnimator$State, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$BooleanRef, com.android.systemui.animation.TransitionAnimator, com.android.systemui.animation.TransitionAnimator$Controller, android.graphics.drawable.GradientDrawable, android.view.View, android.view.ViewGroupOverlay, android.view.View, android.view.ViewOverlay, boolean, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.internal.Ref$FloatRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$FloatRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.functions.Function0, boolean, com.android.systemui.animation.TransitionAnimator$SpringState):void");
    }

    public static final float getProgress(Timings timings, float f, long j, long j2) {
        return Companion.getProgress(timings, f, j, j2);
    }

    public final void applyStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3, Controller controller) {
        float progress;
        Interpolators interpolators;
        float progressInternal;
        view.getLocationOnScreen(this.transitionContainerLocation);
        gradientDrawable.setBounds(state.getLeft() - this.transitionContainerLocation[0], state.getTop() - this.transitionContainerLocation[1], state.getRight() - this.transitionContainerLocation[0], state.getBottom() - this.transitionContainerLocation[1]);
        this.cornerRadii[0] = state.getTopCornerRadius();
        this.cornerRadii[1] = state.getTopCornerRadius();
        this.cornerRadii[2] = state.getTopCornerRadius();
        this.cornerRadii[3] = state.getTopCornerRadius();
        this.cornerRadii[4] = state.getBottomCornerRadius();
        this.cornerRadii[5] = state.getBottomCornerRadius();
        this.cornerRadii[6] = state.getBottomCornerRadius();
        this.cornerRadii[7] = state.getBottomCornerRadius();
        float[] fArr = this.cornerRadii;
        if (controller != null && controller.isOplusKgdAnimator() && controller.isReparentLayer() && controller.isLaunching() && z && f > 0.9f) {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
        }
        gradientDrawable.setCornerRadii(this.cornerRadii);
        if (z3) {
            interpolators = this.springInterpolators;
            interpolators.getClass();
            SpringTimings springTimings = this.springTimings;
            springTimings.getClass();
            Companion companion = Companion;
            float contentBeforeFadeOutDelay = springTimings.getContentBeforeFadeOutDelay();
            float contentBeforeFadeOutDuration = springTimings.getContentBeforeFadeOutDuration();
            companion.getClass();
            progressInternal = Companion.getProgressInternal(1.0f, f, contentBeforeFadeOutDelay, contentBeforeFadeOutDuration);
            progress = Companion.getProgressInternal(1.0f, f, springTimings.getContentAfterFadeInDelay(), springTimings.getContentAfterFadeInDuration());
        } else {
            Interpolators interpolators2 = this.interpolators;
            Companion companion2 = Companion;
            Timings timings = this.timings;
            float progress2 = companion2.getProgress(timings, f, timings.getContentBeforeFadeOutDelay(), this.timings.getContentBeforeFadeOutDuration());
            Timings timings2 = this.timings;
            progress = companion2.getProgress(timings2, f, timings2.getContentAfterFadeInDelay(), this.timings.getContentAfterFadeInDuration());
            interpolators = interpolators2;
            progressInternal = progress2;
        }
        if (z2) {
            if (progressInternal < 1.0f) {
                gradientDrawable.setAlpha(MathKt.roundToInt(interpolators.getContentBeforeFadeOutInterpolator().getInterpolation(progressInternal) * 255.0f));
                return;
            }
            if (((Boolean) function0.invoke()).booleanValue()) {
                gradientDrawable.setAlpha(MathKt.roundToInt((1.0f - interpolators.getContentAfterFadeInInterpolator().getInterpolation(progress)) * 255.0f));
                if (z) {
                    gradientDrawable.setXfermode(SRC_MODE);
                    return;
                }
                return;
            }
            if (progress < 1.0f || !z) {
                gradientDrawable.setAlpha(255);
                return;
            } else {
                gradientDrawable.setAlpha(0);
                gradientDrawable.setXfermode(SRC_MODE);
                return;
            }
        }
        if (progressInternal < 1.0f && ((Boolean) function0.invoke()).booleanValue()) {
            gradientDrawable.setAlpha(MathKt.roundToInt((z3 ? 0.0f : interpolators.getContentBeforeFadeOutInterpolator().getInterpolation(progressInternal)) * 255.0f));
            if (z) {
                gradientDrawable.setXfermode(SRC_MODE);
                return;
            }
            return;
        }
        float interpolation = 1.0f - interpolators.getContentAfterFadeInInterpolator().getInterpolation(progress);
        if (!z) {
            gradientDrawable.setAlpha(MathKt.roundToInt(interpolation * 255.0f));
            gradientDrawable.setXfermode(null);
            return;
        }
        gradientDrawable.setAlpha(0);
        if (progress > 0.0f) {
            gradientDrawable.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST));
        } else {
            gradientDrawable.setXfermode(SRC_MODE);
        }
    }

    public final boolean checkVisibility(float f, boolean z, boolean z2) {
        Pair pair;
        Pair pair2;
        if (this.zoomTimings != null) {
            return false;
        }
        float totalDuration = z2 ? 1.0f : this.timings.getTotalDuration();
        if (z) {
            if (z2) {
                SpringTimings springTimings = this.springTimings;
                springTimings.getClass();
                pair2 = new Pair(Float.valueOf(springTimings.getContentBeforeFadeOutDelay()), Float.valueOf(this.springTimings.getContentBeforeFadeOutDuration()));
            } else {
                pair2 = new Pair(Float.valueOf(this.timings.getContentBeforeFadeOutDelay()), Float.valueOf(this.timings.getContentBeforeFadeOutDuration()));
            }
            float fFloatValue = ((Number) pair2.component1()).floatValue();
            float fFloatValue2 = ((Number) pair2.component2()).floatValue();
            Companion.getClass();
            return Companion.getProgressInternal(totalDuration, f, fFloatValue, fFloatValue2) < 1.0f;
        }
        if (z2) {
            SpringTimings springTimings2 = this.springTimings;
            springTimings2.getClass();
            pair = new Pair(Float.valueOf(springTimings2.getContentAfterFadeInDelay()), Float.valueOf(this.springTimings.getContentAfterFadeInDuration()));
        } else {
            pair = new Pair(Float.valueOf(this.timings.getContentAfterFadeInDelay()), Float.valueOf(this.timings.getContentAfterFadeInDuration()));
        }
        float fFloatValue3 = ((Number) pair.component1()).floatValue();
        float fFloatValue4 = ((Number) pair.component2()).floatValue();
        Companion.getClass();
        return Companion.getProgressInternal(totalDuration, f, fFloatValue3, fFloatValue4) > 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, com.android.internal.dynamicanimation.animation.SpringAnimation] */
    /* JADX WARN: Type inference failed for: r12v3, types: [T, com.android.systemui.animation.TransitionAnimator$AnimationPivot] */
    /* JADX WARN: Type inference failed for: r1v34, types: [T, com.android.internal.dynamicanimation.animation.SpringAnimation] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Object] */
    @VisibleForTesting
    public final Animation createAnimation(final Controller controller, State state, Function0 function0, final GradientDrawable gradientDrawable, Function0 function02, boolean z, PointF pointF, long j, SpringParams springParams, boolean z2, OplusTransitionAnimatorEx oplusTransitionAnimatorEx) {
        ViewGroup transitionContainer = controller.getTransitionContainer();
        final ViewGroupOverlay overlay = transitionContainer.getOverlay();
        View openingWindowSyncView = controller.getOpeningWindowSyncView();
        ViewOverlay overlay2 = openingWindowSyncView != null ? openingWindowSyncView.getOverlay() : null;
        boolean z3 = (openingWindowSyncView == null || Intrinsics.areEqual(openingWindowSyncView.getViewRootImpl(), controller.getTransitionContainer().getViewRootImpl())) ? false : true;
        if (pointF == null || this.springTimings == null || this.springInterpolators == null) {
            if ((controller.isWidgetAnimator() || controller.isQsLaunchingAnimator()) && oplusTransitionAnimatorEx != null) {
                overlay.getClass();
                TransitionAnimator$$ExternalSyntheticLambda0 transitionAnimator$$ExternalSyntheticLambda0 = new TransitionAnimator$$ExternalSyntheticLambda0();
                transitionAnimator$$ExternalSyntheticLambda0.f$0 = this;
                transitionAnimator$$ExternalSyntheticLambda0.f$1 = transitionContainer;
                VarHandle.storeStoreFence();
                return ((OplusTransitionAnimatorExImpl) oplusTransitionAnimatorEx).createCouiSpringAnimation(controller, state, function0, gradientDrawable, transitionContainer, overlay, openingWindowSyncView, overlay2, function02, z, z3, transitionAnimator$$ExternalSyntheticLambda0, this.interpolators, this.timings, new AnonymousClass3(6, this, TransitionAnimator.class, "onAnimationEnd", "onAnimationEnd(Lcom/android/systemui/animation/TransitionAnimator$Controller;ZLandroid/graphics/drawable/GradientDrawable;Landroid/view/ViewGroupOverlay;Landroid/view/ViewOverlay;Z)V", 0), new AnonymousClass4(3, this, TransitionAnimator.class, "checkVisibility", "checkVisibility(FZZ)Z", 0), new AnonymousClass5(8, this, TransitionAnimator.class, "maybeMoveBackgroundLayer", "maybeMoveBackgroundLayer(Lcom/android/systemui/animation/TransitionAnimator$Controller;Lcom/android/systemui/animation/TransitionAnimator$State;Landroid/graphics/drawable/GradientDrawable;Landroid/view/View;Landroid/view/ViewGroupOverlay;Landroid/view/View;Landroid/view/ViewOverlay;Z)Z", 0), new AnonymousClass6(8, this, TransitionAnimator.class, "applyStateToWindowBackgroundLayer", "applyStateToWindowBackgroundLayer(Landroid/graphics/drawable/GradientDrawable;Lcom/android/systemui/animation/TransitionAnimator$State;FLandroid/view/View;Lkotlin/jvm/functions/Function0;ZZZLcom/android/systemui/animation/TransitionAnimator$Controller;)V", 0), new AnonymousClass7(5, this, TransitionAnimator.class, "onAnimationStart", "onAnimationStart(Lcom/android/systemui/animation/TransitionAnimator$Controller;ZLandroid/graphics/drawable/GradientDrawable;Landroid/view/ViewGroupOverlay;Landroid/view/ViewOverlay;)V", 0));
            }
            final ViewOverlay viewOverlay = overlay2;
            final boolean z4 = z3;
            overlay.getClass();
            int top = state.getTop();
            int bottom = state.getBottom();
            int left = state.getLeft();
            float f = (left + r4) / 2.0f;
            int right = state.getRight() - left;
            float topCornerRadius = state.getTopCornerRadius();
            float bottomCornerRadius = state.getBottomCornerRadius();
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = function0.invoke();
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.element = ((State) ref$ObjectRef.element).getTop();
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            ref$IntRef2.element = ((State) ref$ObjectRef.element).getBottom();
            Ref$IntRef ref$IntRef3 = new Ref$IntRef();
            ref$IntRef3.element = ((State) ref$ObjectRef.element).getLeft();
            Ref$IntRef ref$IntRef4 = new Ref$IntRef();
            ref$IntRef4.element = ((State) ref$ObjectRef.element).getRight();
            Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            ref$FloatRef.element = (ref$IntRef3.element + ref$IntRef4.element) / 2.0f;
            Ref$IntRef ref$IntRef5 = new Ref$IntRef();
            ref$IntRef5.element = ref$IntRef4.element - ref$IntRef3.element;
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            ref$FloatRef2.element = ((State) ref$ObjectRef.element).getTopCornerRadius();
            Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
            ref$FloatRef3.element = ((State) ref$ObjectRef.element).getBottomCornerRadius();
            State stateCopy = state.copy();
            final boolean zIsExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib = isExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(transitionContainer, (State) ref$ObjectRef.element);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(this.timings.getTotalDuration());
            valueAnimatorOfFloat.setInterpolator(com.android.app.animation.Interpolators.LINEAR);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.animation.TransitionAnimator$createInterpolatedAnimation$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    TransitionAnimator transitionAnimator = this;
                    TransitionAnimator.Controller controller2 = controller;
                    boolean z5 = zIsExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib;
                    GradientDrawable gradientDrawable2 = gradientDrawable;
                    ViewGroupOverlay viewGroupOverlay = overlay;
                    ViewOverlay viewOverlay2 = viewOverlay;
                    boolean z6 = z4;
                    TransitionAnimator.Companion companion = TransitionAnimator.Companion;
                    transitionAnimator.onAnimationEnd(controller2, z5, gradientDrawable2, viewGroupOverlay, viewOverlay2, z6);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator, boolean z5) {
                    TransitionAnimator.access$onAnimationStart(this, controller, zIsExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib, gradientDrawable, overlay, viewOverlay);
                }
            });
            TransitionAnimator$createInterpolatedAnimation$3 transitionAnimator$createInterpolatedAnimation$3 = new TransitionAnimator$createInterpolatedAnimation$3();
            transitionAnimator$createInterpolatedAnimation$3.this$0 = this;
            transitionAnimator$createInterpolatedAnimation$3.$oplusTransitionAnimatorEx = oplusTransitionAnimatorEx;
            transitionAnimator$createInterpolatedAnimation$3.$state = state;
            transitionAnimator$createInterpolatedAnimation$3.$startCenterX = f;
            transitionAnimator$createInterpolatedAnimation$3.$endCenterX = ref$FloatRef;
            transitionAnimator$createInterpolatedAnimation$3.$startWidth = right;
            transitionAnimator$createInterpolatedAnimation$3.$endWidth = ref$IntRef5;
            transitionAnimator$createInterpolatedAnimation$3.$startTop = top;
            transitionAnimator$createInterpolatedAnimation$3.$endTop = ref$IntRef;
            transitionAnimator$createInterpolatedAnimation$3.$startBottom = bottom;
            transitionAnimator$createInterpolatedAnimation$3.$endBottom = ref$IntRef2;
            transitionAnimator$createInterpolatedAnimation$3.$startTopCornerRadius = topCornerRadius;
            transitionAnimator$createInterpolatedAnimation$3.$endTopCornerRadius = ref$FloatRef2;
            transitionAnimator$createInterpolatedAnimation$3.$startBottomCornerRadius = bottomCornerRadius;
            transitionAnimator$createInterpolatedAnimation$3.$endBottomCornerRadius = ref$FloatRef3;
            transitionAnimator$createInterpolatedAnimation$3.$controller = controller;
            transitionAnimator$createInterpolatedAnimation$3.$startStateCopy = stateCopy;
            transitionAnimator$createInterpolatedAnimation$3.$endState = ref$ObjectRef;
            transitionAnimator$createInterpolatedAnimation$3.$movedBackgroundLayer = ref$BooleanRef;
            transitionAnimator$createInterpolatedAnimation$3.$windowBackgroundLayer = gradientDrawable;
            transitionAnimator$createInterpolatedAnimation$3.$transitionContainer = transitionContainer;
            transitionAnimator$createInterpolatedAnimation$3.$transitionContainerOverlay = overlay;
            transitionAnimator$createInterpolatedAnimation$3.$openingWindowSyncView = openingWindowSyncView;
            transitionAnimator$createInterpolatedAnimation$3.$openingWindowSyncViewOverlay = viewOverlay;
            transitionAnimator$createInterpolatedAnimation$3.$moveBackgroundLayerWhenAppVisibilityChanges = z4;
            transitionAnimator$createInterpolatedAnimation$3.$shouldFadeWindowBackgroundLayer = function02;
            transitionAnimator$createInterpolatedAnimation$3.$drawHole = z;
            transitionAnimator$createInterpolatedAnimation$3.$calculateEndState = function0;
            transitionAnimator$createInterpolatedAnimation$3.$endLeft = ref$IntRef3;
            transitionAnimator$createInterpolatedAnimation$3.$endRight = ref$IntRef4;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(transitionAnimator$createInterpolatedAnimation$3);
            return new InterpolatedAnimation(valueAnimatorOfFloat);
        }
        overlay.getClass();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = state;
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        ref$ObjectRef3.element = AnimationPivot.CENTER;
        Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        createSpringAnimation$updateEndStateAndPivot(ref$ObjectRef2, function0, z2, ref$ObjectRef3, state);
        Pair pairCreateSpringAnimation$extractPivotAttributes = createSpringAnimation$extractPivotAttributes((State) ref$ObjectRef2.element, (AnimationPivot) ref$ObjectRef3.element);
        Ref$FloatRef ref$FloatRef4 = new Ref$FloatRef();
        ref$FloatRef4.element = ((Number) pairCreateSpringAnimation$extractPivotAttributes.component1()).floatValue();
        Ref$FloatRef ref$FloatRef5 = new Ref$FloatRef();
        ref$FloatRef5.element = ((Number) pairCreateSpringAnimation$extractPivotAttributes.component2()).floatValue();
        Pair pairCreateSpringAnimation$extractPivotAttributes2 = createSpringAnimation$extractPivotAttributes(state, (AnimationPivot) ref$ObjectRef3.element);
        float fFloatValue = ((Number) pairCreateSpringAnimation$extractPivotAttributes2.component1()).floatValue();
        float fFloatValue2 = ((Number) pairCreateSpringAnimation$extractPivotAttributes2.component2()).floatValue();
        SpringState springState = new SpringState();
        springState.x = fFloatValue;
        springState.y = fFloatValue2;
        springState.scale = 0.0f;
        springState.isXUpdated = false;
        springState.isYUpdated = false;
        springState.isScaleUpdated = false;
        springState.isXDone = false;
        springState.isYDone = false;
        springState.isScaleDone = false;
        boolean zIsExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib2 = isExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(transitionContainer, (State) ref$ObjectRef2.element);
        float f2 = pointF.x;
        float fAbs = Math.abs(f2);
        float f3 = f2 / fAbs;
        if (fAbs > 4000.0f) {
            f2 = (fAbs / (fAbs + 1800.0f)) * 6500.0f * f3;
        }
        float f4 = pointF.y;
        float fAbs2 = Math.abs(f4);
        float f5 = f4 / fAbs2;
        if (fAbs2 > 4000.0f) {
            f4 = (fAbs2 / (fAbs2 + 1800.0f)) * 6500.0f * f5;
        }
        PointF pointF2 = new PointF(f2, f4);
        Companion companion = Companion;
        final SpringProperty.X x = SpringProperty.X;
        final TransitionAnimator$$ExternalSyntheticLambda1 transitionAnimator$$ExternalSyntheticLambda1 = new TransitionAnimator$$ExternalSyntheticLambda1(0);
        transitionAnimator$$ExternalSyntheticLambda1.f$0 = state;
        transitionAnimator$$ExternalSyntheticLambda1.f$1 = ref$ObjectRef2;
        transitionAnimator$$ExternalSyntheticLambda1.f$2 = ref$ObjectRef3;
        transitionAnimator$$ExternalSyntheticLambda1.f$3 = ref$BooleanRef2;
        transitionAnimator$$ExternalSyntheticLambda1.f$4 = this;
        transitionAnimator$$ExternalSyntheticLambda1.f$5 = controller;
        transitionAnimator$$ExternalSyntheticLambda1.f$6 = gradientDrawable;
        transitionAnimator$$ExternalSyntheticLambda1.f$7 = transitionContainer;
        transitionAnimator$$ExternalSyntheticLambda1.f$8 = overlay;
        transitionAnimator$$ExternalSyntheticLambda1.f$9 = openingWindowSyncView;
        transitionAnimator$$ExternalSyntheticLambda1.f$10 = overlay2;
        transitionAnimator$$ExternalSyntheticLambda1.f$11 = z3;
        transitionAnimator$$ExternalSyntheticLambda1.f$12 = function02;
        transitionAnimator$$ExternalSyntheticLambda1.f$13 = z;
        transitionAnimator$$ExternalSyntheticLambda1.f$14 = ref$FloatRef4;
        transitionAnimator$$ExternalSyntheticLambda1.f$15 = ref$ObjectRef4;
        transitionAnimator$$ExternalSyntheticLambda1.f$16 = ref$FloatRef5;
        transitionAnimator$$ExternalSyntheticLambda1.f$17 = ref$ObjectRef5;
        transitionAnimator$$ExternalSyntheticLambda1.f$18 = function0;
        transitionAnimator$$ExternalSyntheticLambda1.f$19 = z2;
        VarHandle.storeStoreFence();
        companion.getClass();
        final String str = "X";
        ?? springAnimation = new SpringAnimation(springState, new FloatProperty(str) { // from class: com.android.systemui.animation.TransitionAnimator$Companion$buildProperty$1
            @Override // android.util.Property
            public final Float get(Object obj) {
                return Float.valueOf(x.get((TransitionAnimator.SpringState) obj));
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f6) {
                TransitionAnimator.SpringState springState2 = (TransitionAnimator.SpringState) obj;
                x.setValue(springState2, f6);
                transitionAnimator$$ExternalSyntheticLambda1.invoke(springState2);
            }
        });
        SpringForce springForce = new SpringForce(ref$FloatRef4.element);
        springForce.setStiffness(springParams.getCenterXStiffness());
        springForce.setDampingRatio(springParams.getCenterXDampingRatio());
        springAnimation.setSpring(springForce);
        springAnimation.setStartValue(fFloatValue);
        springAnimation.setStartVelocity(pointF2.x);
        TransitionAnimator$createSpringAnimation$3$2 transitionAnimator$createSpringAnimation$3$2 = new TransitionAnimator$createSpringAnimation$3$2(0);
        transitionAnimator$createSpringAnimation$3$2.$springState = springState;
        transitionAnimator$createSpringAnimation$3$2.this$0 = this;
        transitionAnimator$createSpringAnimation$3$2.$controller = controller;
        transitionAnimator$createSpringAnimation$3$2.$isExpandingFullyAbove = zIsExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib2;
        transitionAnimator$createSpringAnimation$3$2.$windowBackgroundLayer = gradientDrawable;
        transitionAnimator$createSpringAnimation$3$2.$transitionContainerOverlay = overlay;
        transitionAnimator$createSpringAnimation$3$2.$openingWindowSyncViewOverlay = overlay2;
        transitionAnimator$createSpringAnimation$3$2.$moveBackgroundLayerWhenAppVisibilityChanges = z3;
        VarHandle.storeStoreFence();
        springAnimation.addEndListener(transitionAnimator$createSpringAnimation$3$2);
        ref$ObjectRef4.element = springAnimation;
        final SpringProperty.Y y = SpringProperty.Y;
        final TransitionAnimator$$ExternalSyntheticLambda1 transitionAnimator$$ExternalSyntheticLambda12 = new TransitionAnimator$$ExternalSyntheticLambda1(1);
        transitionAnimator$$ExternalSyntheticLambda12.f$0 = state;
        transitionAnimator$$ExternalSyntheticLambda12.f$1 = ref$ObjectRef2;
        transitionAnimator$$ExternalSyntheticLambda12.f$2 = ref$ObjectRef3;
        transitionAnimator$$ExternalSyntheticLambda12.f$3 = ref$BooleanRef2;
        transitionAnimator$$ExternalSyntheticLambda12.f$4 = this;
        transitionAnimator$$ExternalSyntheticLambda12.f$5 = controller;
        transitionAnimator$$ExternalSyntheticLambda12.f$6 = gradientDrawable;
        transitionAnimator$$ExternalSyntheticLambda12.f$7 = transitionContainer;
        transitionAnimator$$ExternalSyntheticLambda12.f$8 = overlay;
        transitionAnimator$$ExternalSyntheticLambda12.f$9 = openingWindowSyncView;
        transitionAnimator$$ExternalSyntheticLambda12.f$10 = overlay2;
        transitionAnimator$$ExternalSyntheticLambda12.f$11 = z3;
        transitionAnimator$$ExternalSyntheticLambda12.f$12 = function02;
        transitionAnimator$$ExternalSyntheticLambda12.f$13 = z;
        transitionAnimator$$ExternalSyntheticLambda12.f$14 = ref$FloatRef4;
        transitionAnimator$$ExternalSyntheticLambda12.f$15 = ref$ObjectRef4;
        transitionAnimator$$ExternalSyntheticLambda12.f$16 = ref$FloatRef5;
        transitionAnimator$$ExternalSyntheticLambda12.f$17 = ref$ObjectRef5;
        transitionAnimator$$ExternalSyntheticLambda12.f$18 = function0;
        transitionAnimator$$ExternalSyntheticLambda12.f$19 = z2;
        VarHandle.storeStoreFence();
        final String str2 = "Y";
        ?? springAnimation2 = new SpringAnimation(springState, new FloatProperty(str2) { // from class: com.android.systemui.animation.TransitionAnimator$Companion$buildProperty$1
            @Override // android.util.Property
            public final Float get(Object obj) {
                return Float.valueOf(y.get((TransitionAnimator.SpringState) obj));
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f6) {
                TransitionAnimator.SpringState springState2 = (TransitionAnimator.SpringState) obj;
                y.setValue(springState2, f6);
                transitionAnimator$$ExternalSyntheticLambda12.invoke(springState2);
            }
        });
        SpringForce springForce2 = new SpringForce(ref$FloatRef5.element);
        springForce2.setStiffness(springParams.getCenterYStiffness());
        springForce2.setDampingRatio(springParams.getCenterYDampingRatio());
        springAnimation2.setSpring(springForce2);
        springAnimation2.setStartValue(fFloatValue2);
        springAnimation2.setStartVelocity(pointF2.y);
        TransitionAnimator$createSpringAnimation$3$2 transitionAnimator$createSpringAnimation$3$22 = new TransitionAnimator$createSpringAnimation$3$2(1);
        transitionAnimator$createSpringAnimation$3$22.$springState = springState;
        transitionAnimator$createSpringAnimation$3$22.this$0 = this;
        transitionAnimator$createSpringAnimation$3$22.$controller = controller;
        transitionAnimator$createSpringAnimation$3$22.$isExpandingFullyAbove = zIsExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib2;
        transitionAnimator$createSpringAnimation$3$22.$windowBackgroundLayer = gradientDrawable;
        transitionAnimator$createSpringAnimation$3$22.$transitionContainerOverlay = overlay;
        transitionAnimator$createSpringAnimation$3$22.$openingWindowSyncViewOverlay = overlay2;
        transitionAnimator$createSpringAnimation$3$22.$moveBackgroundLayerWhenAppVisibilityChanges = z3;
        VarHandle.storeStoreFence();
        springAnimation2.addEndListener(transitionAnimator$createSpringAnimation$3$22);
        ref$ObjectRef5.element = springAnimation2;
        final SpringProperty.SCALE scale = SpringProperty.SCALE;
        final TransitionAnimator$$ExternalSyntheticLambda1 transitionAnimator$$ExternalSyntheticLambda13 = new TransitionAnimator$$ExternalSyntheticLambda1(2);
        transitionAnimator$$ExternalSyntheticLambda13.f$0 = state;
        transitionAnimator$$ExternalSyntheticLambda13.f$1 = ref$ObjectRef2;
        transitionAnimator$$ExternalSyntheticLambda13.f$2 = ref$ObjectRef3;
        transitionAnimator$$ExternalSyntheticLambda13.f$3 = ref$BooleanRef2;
        transitionAnimator$$ExternalSyntheticLambda13.f$4 = this;
        transitionAnimator$$ExternalSyntheticLambda13.f$5 = controller;
        transitionAnimator$$ExternalSyntheticLambda13.f$6 = gradientDrawable;
        transitionAnimator$$ExternalSyntheticLambda13.f$7 = transitionContainer;
        transitionAnimator$$ExternalSyntheticLambda13.f$8 = overlay;
        transitionAnimator$$ExternalSyntheticLambda13.f$9 = openingWindowSyncView;
        transitionAnimator$$ExternalSyntheticLambda13.f$10 = overlay2;
        transitionAnimator$$ExternalSyntheticLambda13.f$11 = z3;
        transitionAnimator$$ExternalSyntheticLambda13.f$12 = function02;
        transitionAnimator$$ExternalSyntheticLambda13.f$13 = z;
        transitionAnimator$$ExternalSyntheticLambda13.f$14 = ref$FloatRef4;
        transitionAnimator$$ExternalSyntheticLambda13.f$15 = ref$ObjectRef4;
        transitionAnimator$$ExternalSyntheticLambda13.f$16 = ref$FloatRef5;
        transitionAnimator$$ExternalSyntheticLambda13.f$17 = ref$ObjectRef5;
        transitionAnimator$$ExternalSyntheticLambda13.f$18 = function0;
        transitionAnimator$$ExternalSyntheticLambda13.f$19 = z2;
        VarHandle.storeStoreFence();
        final String str3 = "SCALE";
        SpringAnimation springAnimation3 = new SpringAnimation(springState, new FloatProperty(str3) { // from class: com.android.systemui.animation.TransitionAnimator$Companion$buildProperty$1
            @Override // android.util.Property
            public final Float get(Object obj) {
                return Float.valueOf(scale.get((TransitionAnimator.SpringState) obj));
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f6) {
                TransitionAnimator.SpringState springState2 = (TransitionAnimator.SpringState) obj;
                scale.setValue(springState2, f6);
                transitionAnimator$$ExternalSyntheticLambda13.invoke(springState2);
            }
        });
        SpringForce springForce3 = new SpringForce(1.0f);
        springForce3.setStiffness(springParams.getScaleStiffness());
        springForce3.setDampingRatio(springParams.getScaleDampingRatio());
        springAnimation3.setSpring(springForce3);
        springAnimation3.setStartValue(0.0f);
        springAnimation3.setMinimumVisibleChange(Math.abs(1.0f / state.getHeight()));
        TransitionAnimator$createSpringAnimation$3$2 transitionAnimator$createSpringAnimation$3$23 = new TransitionAnimator$createSpringAnimation$3$2(2);
        transitionAnimator$createSpringAnimation$3$23.$springState = springState;
        transitionAnimator$createSpringAnimation$3$23.this$0 = this;
        transitionAnimator$createSpringAnimation$3$23.$controller = controller;
        transitionAnimator$createSpringAnimation$3$23.$isExpandingFullyAbove = zIsExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib2;
        transitionAnimator$createSpringAnimation$3$23.$windowBackgroundLayer = gradientDrawable;
        transitionAnimator$createSpringAnimation$3$23.$transitionContainerOverlay = overlay;
        transitionAnimator$createSpringAnimation$3$23.$openingWindowSyncViewOverlay = overlay2;
        transitionAnimator$createSpringAnimation$3$23.$moveBackgroundLayerWhenAppVisibilityChanges = z3;
        VarHandle.storeStoreFence();
        springAnimation3.addEndListener(transitionAnimator$createSpringAnimation$3$23);
        SpringAnimation springAnimation4 = (SpringAnimation) ref$ObjectRef4.element;
        SpringAnimation springAnimation5 = (SpringAnimation) ref$ObjectRef5.element;
        TransitionAnimator$createSpringAnimation$6 transitionAnimator$createSpringAnimation$6 = new TransitionAnimator$createSpringAnimation$6();
        transitionAnimator$createSpringAnimation$6.this$0 = this;
        transitionAnimator$createSpringAnimation$6.$controller = controller;
        transitionAnimator$createSpringAnimation$6.$isExpandingFullyAbove = zIsExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib2;
        transitionAnimator$createSpringAnimation$6.$windowBackgroundLayer = gradientDrawable;
        transitionAnimator$createSpringAnimation$6.$transitionContainerOverlay = overlay;
        transitionAnimator$createSpringAnimation$6.$openingWindowSyncViewOverlay = overlay2;
        VarHandle.storeStoreFence();
        return new MultiSpringAnimation(springAnimation4, springAnimation5, springAnimation3, springState, j, transitionAnimator$createSpringAnimation$6);
    }

    public final boolean isExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(View view, State state) {
        view.getLocationOnScreen(this.transitionContainerLocation);
        if (state.getTop() <= this.transitionContainerLocation[1]) {
            if (state.getBottom() >= view.getHeight() + this.transitionContainerLocation[1] && state.getLeft() <= this.transitionContainerLocation[0]) {
                if (state.getRight() >= view.getWidth() + this.transitionContainerLocation[0]) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean maybeMoveBackgroundLayer(Controller controller, State state, GradientDrawable gradientDrawable, View view, ViewGroupOverlay viewGroupOverlay, View view2, ViewOverlay viewOverlay, boolean z) {
        int i = 0;
        int i2 = 1;
        if (controller.isLaunching() && z && !state.getVisible()) {
            if (gradientDrawable != null && this.zoomTimings == null) {
                viewGroupOverlay.remove(gradientDrawable);
                viewOverlay.getClass();
                viewOverlay.add(gradientDrawable);
            }
            if (view2 != null) {
                ViewRootSync.INSTANCE.synchronizeNextDraw(view, view2, new TransitionAnimator$$ExternalSyntheticLambda5(i));
                return true;
            }
        } else {
            if (controller.isLaunching() || !z || !state.getVisible()) {
                return false;
            }
            if (gradientDrawable != null && this.zoomTimings == null) {
                viewGroupOverlay.remove(gradientDrawable);
                viewOverlay.getClass();
                viewOverlay.add(gradientDrawable);
            }
            if (view2 != null) {
                ViewRootSync.INSTANCE.synchronizeNextDraw(view, view2, new TransitionAnimator$$ExternalSyntheticLambda5(i2));
            }
        }
        return true;
    }

    public final void onAnimationEnd(Controller controller, boolean z, GradientDrawable gradientDrawable, ViewGroupOverlay viewGroupOverlay, ViewOverlay viewOverlay, boolean z2) {
        Log.d("TransitionAnimator", "Animation ended");
        TransitionAnimator$$ExternalSyntheticLambda4 transitionAnimator$$ExternalSyntheticLambda4 = new TransitionAnimator$$ExternalSyntheticLambda4();
        transitionAnimator$$ExternalSyntheticLambda4.f$0 = controller;
        transitionAnimator$$ExternalSyntheticLambda4.f$1 = z;
        transitionAnimator$$ExternalSyntheticLambda4.f$2 = this;
        transitionAnimator$$ExternalSyntheticLambda4.f$3 = gradientDrawable;
        transitionAnimator$$ExternalSyntheticLambda4.f$4 = viewGroupOverlay;
        transitionAnimator$$ExternalSyntheticLambda4.f$5 = z2;
        transitionAnimator$$ExternalSyntheticLambda4.f$6 = viewOverlay;
        VarHandle.storeStoreFence();
        if (controller.isLaunching()) {
            transitionAnimator$$ExternalSyntheticLambda4.invoke();
            return;
        }
        Executor executor = this.mainExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onEnd = transitionAnimator$$ExternalSyntheticLambda4;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final Animation startAnimation(Controller controller, Function0 function0, Integer num, Function0 function02, boolean z, PointF pointF, long j, SpringParams springParams, boolean z2) {
        GradientDrawable gradientDrawable;
        if (this.zoomTimings != null || num == null || controller.isQsLaunchingAnimator()) {
            gradientDrawable = null;
        } else {
            gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(num.intValue());
            gradientDrawable.setAlpha(0);
        }
        Animation animationCreateAnimation = createAnimation(controller, controller.createAnimatorState(), function0, gradientDrawable, function02, z, pointF, j, springParams, z2, this.oplusTransitionAnimatorEx);
        animationCreateAnimation.start();
        return animationCreateAnimation;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Controller {
        State createAnimatorState();

        default float[] getCouiSpringConfig() {
            return new float[0];
        }

        default boolean getManagesLaunchWindowLayerLocally() {
            return false;
        }

        default View getOpeningWindowSyncView() {
            return null;
        }

        default SurfaceControl getShadeSurfaceControl() {
            return null;
        }

        ViewGroup getTransitionContainer();

        default WindowAnimationState getWindowAnimatorState() {
            return null;
        }

        default boolean getWindowFadeInAfterDrawable() {
            return false;
        }

        default boolean isCancelAnimator() {
            return false;
        }

        boolean isLaunching();

        default boolean isMoreSettingAnimator() {
            return false;
        }

        default boolean isOplusKgdAnimator() {
            return false;
        }

        default boolean isQsLaunchingAnimator() {
            return false;
        }

        default boolean isReparentLayer() {
            return false;
        }

        default boolean isSpruceOpenAnimator() {
            return false;
        }

        default boolean isWidgetAnimator() {
            return false;
        }

        default boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            return false;
        }

        default void onTransitionAnimationEnd(boolean z, boolean z2) {
            onTransitionAnimationEnd(z);
        }

        default void onTransitionAnimationProgress(State state, float f, float f2) {
        }

        default void onTransitionAnimationProgressStateCustomOverlay(float f, Interpolators interpolators, State state, State state2, State state3) {
        }

        default void onTransitionAnimationStart(boolean z) {
        }

        void setTransitionContainer(ViewGroup viewGroup);

        default void onTransitionAnimationEnd(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class State {
        public float alpha;
        public int bottom;
        public float bottomCornerRadius;
        public float contentAlpha;
        public float cornerWeight;
        public float iconScale;
        public float iconalpha;
        public int left;
        public float panelAlpha;
        public int right;
        public final int startTop;
        public int top;
        public float topCornerRadius;
        public boolean visible;
        public float zoomFadeOutProgress;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ State(int i, int i2, int i3, int i4, float f, float f2, float f3, int i5) {
            int i6;
            float f4;
            int i7;
            float f5;
            int i8;
            float f6;
            int i9;
            i = (i5 & 1) != 0 ? 0 : i;
            i2 = (i5 & 2) != 0 ? 0 : i2;
            i3 = (i5 & 4) != 0 ? 0 : i3;
            i4 = (i5 & 8) != 0 ? 0 : i4;
            f = (i5 & 16) != 0 ? 0.0f : f;
            f2 = (i5 & 32) != 0 ? 0.0f : f2;
            if ((i5 & 64) != 0) {
                i9 = i4;
                i6 = i;
                f4 = f;
                i7 = i2;
                f5 = f2;
                i8 = i3;
                f6 = 0.0f;
            } else {
                int i10 = i4;
                i6 = i;
                f4 = f;
                i7 = i2;
                f5 = f2;
                i8 = i3;
                f6 = f3;
                i9 = i10;
            }
            this(f4, f5, f6, i6, i7, i8, i9);
        }

        public State copy() {
            State state = new State(this.topCornerRadius, this.bottomCornerRadius, this.cornerWeight, this.top, this.bottom, this.left, this.right);
            state.visible = this.visible;
            state.alpha = this.alpha;
            state.panelAlpha = this.panelAlpha;
            state.contentAlpha = this.contentAlpha;
            state.iconalpha = this.iconalpha;
            state.iconScale = this.iconScale;
            return state;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final float getBottomCornerRadius() {
            return this.bottomCornerRadius;
        }

        public final float getCenterX() {
            return (getWidth() / 2.0f) + this.left;
        }

        public final float getCenterY() {
            return (getHeight() / 2.0f) + this.top;
        }

        public final float getContentAlpha() {
            return this.contentAlpha;
        }

        public final float getCornerWeight() {
            return this.cornerWeight;
        }

        public final int getHeight() {
            return this.bottom - this.top;
        }

        public final float getIconScale() {
            return this.iconScale;
        }

        public final float getIconalpha() {
            return this.iconalpha;
        }

        public final int getLeft() {
            return this.left;
        }

        public final float getPanelAlpha() {
            return this.panelAlpha;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getTop() {
            return this.top;
        }

        public int getTopChange() {
            return this.top - this.startTop;
        }

        public final float getTopCornerRadius() {
            return this.topCornerRadius;
        }

        public final boolean getVisible() {
            return this.visible;
        }

        public final int getWidth() {
            return this.right - this.left;
        }

        public final float getZoomFadeOutProgress() {
            return this.zoomFadeOutProgress;
        }

        public final void setAlpha(float f) {
            this.alpha = f;
        }

        public final void setBottom(int i) {
            this.bottom = i;
        }

        public final void setBottomCornerRadius(float f) {
            this.bottomCornerRadius = f;
        }

        public final void setContentAlpha(float f) {
            this.contentAlpha = f;
        }

        public final void setCornerWeight(float f) {
            this.cornerWeight = f;
        }

        public final void setIconScale(float f) {
            this.iconScale = f;
        }

        public final void setIconalpha(float f) {
            this.iconalpha = f;
        }

        public final void setLeft(int i) {
            this.left = i;
        }

        public final void setPanelAlpha(float f) {
            this.panelAlpha = f;
        }

        public final void setRight(int i) {
            this.right = i;
        }

        public final void setTop(int i) {
            this.top = i;
        }

        public final void setTopCornerRadius(float f) {
            this.topCornerRadius = f;
        }

        public final void setVisible(boolean z) {
            this.visible = z;
        }

        public final void setZoomFadeOutProgress(float f) {
            this.zoomFadeOutProgress = f;
        }

        public State(float f, float f2, float f3, int i, int i2, int i3, int i4) {
            this.top = i;
            this.bottom = i2;
            this.left = i3;
            this.right = i4;
            this.topCornerRadius = f;
            this.bottomCornerRadius = f2;
            this.cornerWeight = f3;
            this.startTop = i;
            this.visible = true;
            this.alpha = 1.0f;
            this.panelAlpha = 1.0f;
            this.contentAlpha = 1.0f;
            this.iconScale = 1.0f;
        }
    }

    public /* synthetic */ TransitionAnimator(Executor executor, Timings timings, Interpolators interpolators, SpringTimings springTimings, Interpolators interpolators2, OplusTransitionAnimatorExImpl.ZoomTimings zoomTimings, int i) {
        this(executor, timings, interpolators, (i & 8) != 0 ? SPRING_TIMINGS : springTimings, (i & 16) != 0 ? SPRING_INTERPOLATORS : interpolators2, (i & 32) != 0 ? null : zoomTimings);
    }
}
