package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VectorizedSpringSpec implements VectorizedFiniteAnimationSpec {
    public final /* synthetic */ VectorizedFloatAnimationSpec $$delegate_0;
    public final float dampingRatio;
    public final float stiffness;

    public VectorizedSpringSpec(float f, float f2, AnimationVector animationVector) {
        VectorizedAnimationSpecKt$createSpringAnimations$1 vectorizedAnimationSpecKt$createSpringAnimations$1;
        int i = VectorizedAnimationSpecKt.$r8$clinit;
        if (animationVector != null) {
            vectorizedAnimationSpecKt$createSpringAnimations$1 = new VectorizedAnimationSpecKt$createSpringAnimations$1(0);
            int size$animation_core = animationVector.getSize$animation_core();
            FloatSpringSpec[] floatSpringSpecArr = new FloatSpringSpec[size$animation_core];
            for (int i2 = 0; i2 < size$animation_core; i2++) {
                floatSpringSpecArr[i2] = new FloatSpringSpec(f, f2, animationVector.get$animation_core(i2));
            }
            vectorizedAnimationSpecKt$createSpringAnimations$1.anims = floatSpringSpecArr;
            VarHandle.storeStoreFence();
        } else {
            vectorizedAnimationSpecKt$createSpringAnimations$1 = new VectorizedAnimationSpecKt$createSpringAnimations$1(1);
            vectorizedAnimationSpecKt$createSpringAnimations$1.anims = new FloatSpringSpec(f, f2, 0.01f);
            VarHandle.storeStoreFence();
        }
        this.$$delegate_0 = new VectorizedFloatAnimationSpec(vectorizedAnimationSpecKt$createSpringAnimations$1);
        this.dampingRatio = f;
        this.stiffness = f2;
    }

    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return this.$$delegate_0.getDurationNanos(animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getEndVelocity(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return this.$$delegate_0.getEndVelocity(animationVector, animationVector2, animationVector3);
    }

    public final float getStiffness() {
        return this.stiffness;
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return this.$$delegate_0.getValueFromNanos(j, animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return this.$$delegate_0.getVelocityFromNanos(j, animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public final boolean isInfinite() {
        this.$$delegate_0.getClass();
        return false;
    }
}
