package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VectorizedFloatAnimationSpec implements VectorizedFiniteAnimationSpec {
    private final Animations anims;
    public AnimationVector endVelocityVector;
    public AnimationVector valueVector;
    public AnimationVector velocityVector;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.animation.core.VectorizedFloatAnimationSpec$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements Animations {
        public /* synthetic */ FloatAnimationSpec $anim;

        @Override // androidx.compose.animation.core.Animations
        public final FloatAnimationSpec get(int i) {
            return this.$anim;
        }
    }

    public VectorizedFloatAnimationSpec(FloatAnimationSpec floatAnimationSpec) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$anim = floatAnimationSpec;
        VarHandle.storeStoreFence();
        this(anonymousClass1);
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        int size$animation_core = animationVector.getSize$animation_core();
        long jMax = 0;
        for (int i = 0; i < size$animation_core; i++) {
            jMax = Math.max(jMax, this.anims.get(i).getDurationNanos(animationVector.get$animation_core(i), animationVector2.get$animation_core(i), animationVector3.get$animation_core(i)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getEndVelocity(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        AnimationVector animationVector4;
        if (this.endVelocityVector == null) {
            this.endVelocityVector = AnimationVectorsKt.newInstance(animationVector3);
        }
        AnimationVector animationVector5 = this.endVelocityVector;
        if (animationVector5 == null) {
            animationVector5 = null;
        }
        int size$animation_core = animationVector5.getSize$animation_core();
        int i = 0;
        while (true) {
            animationVector4 = this.endVelocityVector;
            if (i >= size$animation_core) {
                break;
            }
            if (animationVector4 == null) {
                animationVector4 = null;
            }
            animationVector4.set$animation_core(this.anims.get(i).getEndVelocity(animationVector.get$animation_core(i), animationVector2.get$animation_core(i), animationVector3.get$animation_core(i)), i);
            i++;
        }
        if (animationVector4 == null) {
            return null;
        }
        return animationVector4;
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        AnimationVector animationVector4;
        if (this.valueVector == null) {
            this.valueVector = AnimationVectorsKt.newInstance(animationVector);
        }
        AnimationVector animationVector5 = this.valueVector;
        if (animationVector5 == null) {
            animationVector5 = null;
        }
        int size$animation_core = animationVector5.getSize$animation_core();
        int i = 0;
        while (true) {
            animationVector4 = this.valueVector;
            if (i >= size$animation_core) {
                break;
            }
            if (animationVector4 == null) {
                animationVector4 = null;
            }
            animationVector4.set$animation_core(this.anims.get(i).getValueFromNanos(animationVector.get$animation_core(i), animationVector2.get$animation_core(i), animationVector3.get$animation_core(i), j), i);
            i++;
        }
        if (animationVector4 == null) {
            return null;
        }
        return animationVector4;
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        AnimationVector animationVector4;
        if (this.velocityVector == null) {
            this.velocityVector = AnimationVectorsKt.newInstance(animationVector3);
        }
        AnimationVector animationVector5 = this.velocityVector;
        if (animationVector5 == null) {
            animationVector5 = null;
        }
        int size$animation_core = animationVector5.getSize$animation_core();
        int i = 0;
        while (true) {
            animationVector4 = this.velocityVector;
            if (i >= size$animation_core) {
                break;
            }
            if (animationVector4 == null) {
                animationVector4 = null;
            }
            animationVector4.set$animation_core(this.anims.get(i).getVelocityFromNanos(animationVector.get$animation_core(i), animationVector2.get$animation_core(i), animationVector3.get$animation_core(i), j), i);
            i++;
        }
        if (animationVector4 == null) {
            return null;
        }
        return animationVector4;
    }

    public VectorizedFloatAnimationSpec(Animations animations) {
        this.anims = animations;
    }
}
