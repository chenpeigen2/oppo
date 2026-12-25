package androidx.compose.animation.core;

import kotlin.jvm.internal.FloatCompanionObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AnimationKt {
    public static final DecayAnimation DecayAnimation(FloatDecayAnimationSpec floatDecayAnimationSpec, float f, float f2) {
        return new DecayAnimation(DecayAnimationSpecKt.generateDecayAnimationSpec(floatDecayAnimationSpec), VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), (Object) Float.valueOf(f), (AnimationVector) AnimationVectorsKt.AnimationVector(f2));
    }

    public static final <T, V extends AnimationVector> TargetBasedAnimation TargetBasedAnimation(AnimationSpec animationSpec, TwoWayConverter twoWayConverter, T t, T t2, T t3) {
        return new TargetBasedAnimation(animationSpec, twoWayConverter, t, t2, (AnimationVector) twoWayConverter.getConvertToVector().invoke(t3));
    }

    public static final <V extends AnimationVector> TargetBasedAnimation createAnimation(VectorizedAnimationSpec vectorizedAnimationSpec, V v, V v2, V v3) {
        return new TargetBasedAnimation(vectorizedAnimationSpec, VectorConvertersKt.TwoWayConverter(new AnimationKt$$ExternalSyntheticLambda0(), new AnimationKt$$ExternalSyntheticLambda0()), v, v2, v3);
    }

    public static final long getDurationMillis(Animation animation) {
        return animation.getDurationNanos() / 1000000;
    }

    public static final <T, V extends AnimationVector> T getVelocityFromNanos(Animation animation, long j) {
        return (T) animation.getTypeConverter().getConvertFromVector().invoke(animation.getVelocityVectorFromNanos(j));
    }
}
