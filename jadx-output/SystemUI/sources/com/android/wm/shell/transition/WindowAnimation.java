package com.android.wm.shell.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemProperties;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class WindowAnimation {
    private static final boolean DEBUG_WINDOW_ANIMATION_STATE;
    private static final float VELOCITY_CALCULATION_BIAS = 0.7f;
    private static final float VELOCITY_CALCULATION_INTERVAL_RELATIVE_SIZE = 0.1f;
    private static final long VELOCITY_CALCULATION_THRESHOLD_MS = 10;

    @Nullable
    private final Animation mAnimation;

    @NonNull
    private final ValueAnimator mAnimator;

    @NonNull
    final TransitionInfo.Change mChange;
    final float mCornerRadius;
    private final WindowAnimationState mWindowAnimationState = new WindowAnimationState();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.transition.WindowAnimation$1, reason: invalid class name */
    class AnonymousClass1 extends AnimatorListenerAdapter {
        final /* synthetic */ Consumer val$finishCallback;
        final /* synthetic */ ShellExecutor val$mainExecutor;

        public AnonymousClass1(ShellExecutor shellExecutor, Consumer consumer) {
            this.val$mainExecutor = shellExecutor;
            this.val$finishCallback = consumer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFinish$0(Consumer consumer) {
            consumer.accept(WindowAnimation.this);
        }

        private void onFinish() {
            ShellExecutor shellExecutor = this.val$mainExecutor;
            Consumer consumer = this.val$finishCallback;
            WindowAnimation$1$$ExternalSyntheticLambda0 windowAnimation$1$$ExternalSyntheticLambda0 = new WindowAnimation$1$$ExternalSyntheticLambda0();
            windowAnimation$1$$ExternalSyntheticLambda0.f$0 = this;
            windowAnimation$1$$ExternalSyntheticLambda0.f$1 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(windowAnimation$1$$ExternalSyntheticLambda0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            onFinish();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onFinish();
        }
    }

    static {
        boolean z = false;
        if (Build.IS_DEBUGGABLE && SystemProperties.getBoolean("persist.wm.debug.window_animation_state", false)) {
            z = true;
        }
        DEBUG_WINDOW_ANIMATION_STATE = z;
    }

    @ShellMainThread
    public WindowAnimation(@NonNull TransitionInfo.Change change, float f, @Nullable Animation animation, @NonNull ValueAnimator valueAnimator) {
        this.mChange = change;
        this.mCornerRadius = f;
        this.mAnimation = animation;
        this.mAnimator = valueAnimator;
    }

    private PointF getPositionOfTransformation(Transformation transformation) {
        float[] fArr = new float[9];
        transformation.getMatrix().getValues(fArr);
        return new PointF(fArr[2], fArr[5]);
    }

    private PointF getScaleOfTransformation(Transformation transformation) {
        transformation.getMatrix().getValues(new float[9]);
        return new PointF((float) Math.hypot(r4[0], r4[1]), (float) Math.hypot(r4[3], r4[4]));
    }

    private PointF getTranslateVelocity(@NonNull ValueAnimator valueAnimator, @NonNull Animation animation, float f) {
        long duration = valueAnimator.getDuration();
        long jClamp = Math.clamp(valueAnimator.getCurrentPlayTime(), 0L, duration);
        if (jClamp <= VELOCITY_CALCULATION_THRESHOLD_MS || jClamp >= duration - VELOCITY_CALCULATION_THRESHOLD_MS) {
            return new PointF(0.0f, 0.0f);
        }
        float f2 = jClamp;
        float f3 = 0.1f * f2;
        long jMax = Math.max(0L, (long) MonoSpline$$ExternalSyntheticOutline0.m(1.0f, f, f3, f2));
        long jMin = Math.min(duration, (long) ((f * f3) + f2));
        Transformation transformation = new Transformation();
        animation.getTransformation(jMin, transformation);
        Transformation transformation2 = new Transformation();
        animation.getTransformation(jMax, transformation2);
        PointF positionOfTransformation = getPositionOfTransformation(transformation);
        PointF positionOfTransformation2 = getPositionOfTransformation(transformation2);
        float f4 = jMin - jMax;
        return new PointF((positionOfTransformation.x - positionOfTransformation2.x) / f4, (positionOfTransformation.y - positionOfTransformation2.y) / f4);
    }

    public static String windowAnimationStateToString(WindowAnimationState windowAnimationState) {
        StringBuilder sb = new StringBuilder(128);
        sb.append("WindowAnimationState { bounds=");
        sb.append(windowAnimationState.bounds);
        sb.append(" scale=");
        sb.append(windowAnimationState.scale);
        sb.append(" topLeftRadius=");
        sb.append(windowAnimationState.topLeftRadius);
        sb.append(" topRightRadius=");
        sb.append(windowAnimationState.topRightRadius);
        sb.append(" bottomRightRadius=");
        sb.append(windowAnimationState.bottomRightRadius);
        sb.append(" bottomLeftRadius=");
        sb.append(windowAnimationState.bottomLeftRadius);
        sb.append(" timestamp=");
        sb.append(windowAnimationState.timestamp);
        sb.append(" velocityPxPerMs=");
        sb.append(windowAnimationState.velocityPxPerMs);
        sb.append('}');
        return sb.toString();
    }

    @ShellMainThread
    public void addFinishCallback(@NonNull Consumer<WindowAnimation> consumer, @NonNull ShellExecutor shellExecutor) {
        this.mAnimator.addListener(new AnonymousClass1(shellExecutor, consumer));
    }

    public void cancelRemoveListeners() {
        this.mAnimator.removeAllUpdateListeners();
        this.mAnimator.cancel();
    }

    public void end() {
        this.mAnimator.end();
    }

    @Nullable
    public Animation getAnimation() {
        return this.mAnimation;
    }

    @NonNull
    public ValueAnimator getAnimator() {
        return this.mAnimator;
    }

    public WindowAnimationState getWindowAnimationState() {
        long jClamp = Math.clamp(this.mAnimator.getCurrentPlayTime(), 0L, this.mAnimator.getDuration());
        Transformation transformation = new Transformation();
        this.mAnimation.getTransformation(jClamp, transformation);
        RectF rectF = new RectF(this.mChange.getStartAbsBounds());
        transformation.getMatrix().mapRect(rectF);
        PointF scaleOfTransformation = getScaleOfTransformation(transformation);
        PointF translateVelocity = getTranslateVelocity(this.mAnimator, this.mAnimation, VELOCITY_CALCULATION_BIAS);
        WindowAnimationState windowAnimationState = this.mWindowAnimationState;
        windowAnimationState.bounds = rectF;
        windowAnimationState.scale = scaleOfTransformation.x;
        float f = this.mCornerRadius;
        windowAnimationState.bottomLeftRadius = f;
        windowAnimationState.topLeftRadius = f;
        windowAnimationState.bottomRightRadius = f;
        windowAnimationState.topRightRadius = f;
        windowAnimationState.timestamp = System.currentTimeMillis();
        WindowAnimationState windowAnimationState2 = this.mWindowAnimationState;
        windowAnimationState2.velocityPxPerMs = translateVelocity;
        if (DEBUG_WINDOW_ANIMATION_STATE && ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7644200365014531670L, 0L, String.valueOf(windowAnimationStateToString(windowAnimationState2)));
        }
        return this.mWindowAnimationState;
    }

    public void start() {
        this.mAnimator.start();
    }
}
