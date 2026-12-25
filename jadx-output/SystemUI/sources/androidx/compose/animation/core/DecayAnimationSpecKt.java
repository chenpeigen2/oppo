package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.FloatCompanionObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DecayAnimationSpecKt {
    public static final <T, V extends AnimationVector> T calculateTargetValue(DecayAnimationSpec decayAnimationSpec, TwoWayConverter twoWayConverter, T t, T t2) {
        return (T) twoWayConverter.getConvertFromVector().invoke(decayAnimationSpec.vectorize(twoWayConverter).getTargetValue((AnimationVector) twoWayConverter.getConvertToVector().invoke(t), (AnimationVector) twoWayConverter.getConvertToVector().invoke(t2)));
    }

    public static final <T> DecayAnimationSpec exponentialDecay(float f, float f2) {
        FloatExponentialDecaySpec floatExponentialDecaySpec = new FloatExponentialDecaySpec();
        floatExponentialDecaySpec.absVelocityThreshold = Math.max(1.0E-7f, Math.abs(f2));
        floatExponentialDecaySpec.friction = Math.max(1.0E-4f, f) * (-4.2f);
        VarHandle.storeStoreFence();
        return generateDecayAnimationSpec(floatExponentialDecaySpec);
    }

    public static final <T> DecayAnimationSpec generateDecayAnimationSpec(FloatDecayAnimationSpec floatDecayAnimationSpec) {
        return new DecayAnimationSpecImpl(floatDecayAnimationSpec);
    }

    public static final float calculateTargetValue(DecayAnimationSpec decayAnimationSpec, float f, float f2) {
        return ((AnimationVector1D) decayAnimationSpec.vectorize(VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE)).getTargetValue(AnimationVectorsKt.AnimationVector(f), AnimationVectorsKt.AnimationVector(f2))).getValue();
    }
}
