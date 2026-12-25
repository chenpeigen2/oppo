package androidx.compose.animation.core;

import kotlin.jvm.internal.FloatCompanionObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AnimationStateKt {
    public static final AnimationState AnimationState(float f, float f2, long j, long j2, boolean z) {
        return new AnimationState(VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), Float.valueOf(f), AnimationVectorsKt.AnimationVector(f2), j, j2, z);
    }

    public static /* synthetic */ AnimationState AnimationState$default(float f, float f2, int i) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return AnimationState(f, f2, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final AnimationState copy(AnimationState animationState, float f, float f2, long j, long j2, boolean z) {
        return new AnimationState(animationState.getTypeConverter(), Float.valueOf(f), AnimationVectorsKt.AnimationVector(f2), j, j2, z);
    }

    public static AnimationState copy$default(AnimationState animationState, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = ((Number) animationState.getValue()).floatValue();
        }
        float f3 = f;
        if ((i & 2) != 0) {
            f2 = ((AnimationVector1D) animationState.getVelocityVector()).getValue();
        }
        return copy(animationState, f3, f2, animationState.getLastFrameTimeNanos(), animationState.getFinishedTimeNanos(), animationState.isRunning);
    }

    public static final <T, V extends AnimationVector> V createZeroVectorFrom(TwoWayConverter twoWayConverter, T t) {
        V v = (V) twoWayConverter.getConvertToVector().invoke(t);
        v.reset$animation_core();
        return v;
    }

    public static final boolean isFinished(AnimationState animationState) {
        return animationState.getFinishedTimeNanos() != Long.MIN_VALUE;
    }

    public static final <T, V extends AnimationVector> AnimationState copy(AnimationState animationState, T t, V v, long j, long j2, boolean z) {
        return new AnimationState(animationState.getTypeConverter(), t, v, j, j2, z);
    }

    public static final <T, V extends AnimationVector> AnimationState AnimationState(TwoWayConverter twoWayConverter, T t, T t2, long j, long j2, boolean z) {
        return new AnimationState(twoWayConverter, t, (AnimationVector) twoWayConverter.getConvertToVector().invoke(t2), j, j2, z);
    }
}
