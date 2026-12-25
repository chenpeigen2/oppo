package androidx.compose.animation.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface VectorizedDecayAnimationSpec {
    float getAbsVelocityThreshold();

    long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2);

    AnimationVector getTargetValue(AnimationVector animationVector, AnimationVector animationVector2);

    AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2);

    AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2);
}
