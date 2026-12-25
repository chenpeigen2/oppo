package androidx.compose.animation.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VectorizedFloatDecaySpec implements VectorizedDecayAnimationSpec {
    public final float absVelocityThreshold;
    private final FloatDecayAnimationSpec floatDecaySpec;
    public AnimationVector targetVector;
    public AnimationVector valueVector;
    public AnimationVector velocityVector;

    public VectorizedFloatDecaySpec(FloatDecayAnimationSpec floatDecayAnimationSpec) {
        this.floatDecaySpec = floatDecayAnimationSpec;
        this.absVelocityThreshold = floatDecayAnimationSpec.getAbsVelocityThreshold();
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public float getAbsVelocityThreshold() {
        return this.absVelocityThreshold;
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2) {
        if (this.velocityVector == null) {
            this.velocityVector = AnimationVectorsKt.newInstance(animationVector);
        }
        AnimationVector animationVector3 = this.velocityVector;
        if (animationVector3 == null) {
            animationVector3 = null;
        }
        int size$animation_core = animationVector3.getSize$animation_core();
        long jMax = 0;
        for (int i = 0; i < size$animation_core; i++) {
            FloatDecayAnimationSpec floatDecayAnimationSpec = this.floatDecaySpec;
            animationVector.getClass();
            jMax = Math.max(jMax, floatDecayAnimationSpec.getDurationNanos(animationVector2.get$animation_core(i)));
        }
        return jMax;
    }

    public final FloatDecayAnimationSpec getFloatDecaySpec() {
        return this.floatDecaySpec;
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public AnimationVector getTargetValue(AnimationVector animationVector, AnimationVector animationVector2) {
        AnimationVector animationVector3;
        if (this.targetVector == null) {
            this.targetVector = AnimationVectorsKt.newInstance(animationVector);
        }
        AnimationVector animationVector4 = this.targetVector;
        if (animationVector4 == null) {
            animationVector4 = null;
        }
        int size$animation_core = animationVector4.getSize$animation_core();
        int i = 0;
        while (true) {
            animationVector3 = this.targetVector;
            if (i >= size$animation_core) {
                break;
            }
            if (animationVector3 == null) {
                animationVector3 = null;
            }
            animationVector3.set$animation_core(this.floatDecaySpec.getTargetValue(animationVector.get$animation_core(i), animationVector2.get$animation_core(i)), i);
            i++;
        }
        if (animationVector3 == null) {
            return null;
        }
        return animationVector3;
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2) {
        AnimationVector animationVector3;
        if (this.valueVector == null) {
            this.valueVector = AnimationVectorsKt.newInstance(animationVector);
        }
        AnimationVector animationVector4 = this.valueVector;
        if (animationVector4 == null) {
            animationVector4 = null;
        }
        int size$animation_core = animationVector4.getSize$animation_core();
        int i = 0;
        while (true) {
            animationVector3 = this.valueVector;
            if (i >= size$animation_core) {
                break;
            }
            if (animationVector3 == null) {
                animationVector3 = null;
            }
            animationVector3.set$animation_core(this.floatDecaySpec.getValueFromNanos(animationVector.get$animation_core(i), animationVector2.get$animation_core(i), j), i);
            i++;
        }
        if (animationVector3 == null) {
            return null;
        }
        return animationVector3;
    }

    @Override // androidx.compose.animation.core.VectorizedDecayAnimationSpec
    public AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2) {
        AnimationVector animationVector3;
        if (this.velocityVector == null) {
            this.velocityVector = AnimationVectorsKt.newInstance(animationVector);
        }
        AnimationVector animationVector4 = this.velocityVector;
        if (animationVector4 == null) {
            animationVector4 = null;
        }
        int size$animation_core = animationVector4.getSize$animation_core();
        int i = 0;
        while (true) {
            animationVector3 = this.velocityVector;
            if (i >= size$animation_core) {
                break;
            }
            if (animationVector3 == null) {
                animationVector3 = null;
            }
            FloatDecayAnimationSpec floatDecayAnimationSpec = this.floatDecaySpec;
            animationVector.getClass();
            animationVector3.set$animation_core(floatDecayAnimationSpec.getVelocityFromNanos(animationVector2.get$animation_core(i), j), i);
            i++;
        }
        if (animationVector3 == null) {
            return null;
        }
        return animationVector3;
    }
}
