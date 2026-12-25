package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.AnimationVector3D;
import androidx.compose.animation.core.AnimationVector4D;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VectorizedReversedSpec implements VectorizedFiniteAnimationSpec {
    private final VectorizedFiniteAnimationSpec animation;
    public final long durationNanos;

    public VectorizedReversedSpec(VectorizedFiniteAnimationSpec vectorizedFiniteAnimationSpec, long j) {
        this.animation = vectorizedFiniteAnimationSpec;
        this.durationNanos = j;
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return this.durationNanos;
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public /* bridge */ /* synthetic */ AnimationVector getEndVelocity(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return super.getEndVelocity(animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return this.animation.getValueFromNanos(this.durationNanos - j, animationVector2, animationVector, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        AnimationVector velocityFromNanos = this.animation.getVelocityFromNanos(this.durationNanos - j, animationVector2, animationVector, animationVector3);
        if (velocityFromNanos instanceof AnimationVector1D) {
            return new AnimationVector1D(((AnimationVector1D) velocityFromNanos).getValue() * (-1.0f));
        }
        if (velocityFromNanos instanceof AnimationVector2D) {
            AnimationVector2D animationVector2D = (AnimationVector2D) velocityFromNanos;
            return new AnimationVector2D(animationVector2D.getV1() * (-1.0f), animationVector2D.getV2() * (-1.0f));
        }
        if (velocityFromNanos instanceof AnimationVector3D) {
            AnimationVector3D animationVector3D = (AnimationVector3D) velocityFromNanos;
            return new AnimationVector3D(animationVector3D.getV1() * (-1.0f), animationVector3D.getV2() * (-1.0f), animationVector3D.getV3() * (-1.0f));
        }
        if (velocityFromNanos instanceof AnimationVector4D) {
            AnimationVector4D animationVector4D = (AnimationVector4D) velocityFromNanos;
            return new AnimationVector4D(animationVector4D.getV1() * (-1.0f), animationVector4D.getV2() * (-1.0f), animationVector4D.getV3() * (-1.0f), animationVector4D.getV4() * (-1.0f));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
