package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import androidx.compose.ui.geometry.Offset;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DelegatingAnimationSpec implements AnimationSpec {
    private final AnimationSpec offsetAnimationSpec;
    private final AnimationSpec rotationAnimationSpec;
    private final AnimationSpec zoomAnimationSpec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.DelegatingAnimationSpec$vectorize$1, reason: invalid class name */
    public final class AnonymousClass1 implements VectorizedFiniteAnimationSpec {
        public /* synthetic */ TwoWayConverter $converter;
        public /* synthetic */ VectorizedAnimationSpec $vectorizedOffsetAnimationSpec;
        public /* synthetic */ VectorizedAnimationSpec $vectorizedRotationAnimationSpec;
        public /* synthetic */ VectorizedAnimationSpec $vectorizedZoomAnimationSpec;

        public static AnimationVector1D degreesVector(AnimationData animationData) {
            return (AnimationVector1D) VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE).getConvertToVector().invoke(Float.valueOf(animationData.getDegrees()));
        }

        public static AnimationVector2D offsetVector(AnimationData animationData) {
            Function1 convertToVector = VectorConvertersKt.getVectorConverter(Offset.Companion).getConvertToVector();
            float fIntBitsToFloat = Float.intBitsToFloat((int) (animationData.m251getOffsetF1C5BW0() >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (animationData.m251getOffsetF1C5BW0() & 4294967295L));
            return (AnimationVector2D) convertToVector.invoke(Offset.m2828boximpl((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L)));
        }

        public static AnimationVector1D zoomVector(AnimationData animationData) {
            return (AnimationVector1D) VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE).getConvertToVector().invoke(Float.valueOf(animationData.getZoom()));
        }

        @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
        public final long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
            TwoWayConverter twoWayConverter = this.$converter;
            AnimationData animationData = (AnimationData) twoWayConverter.getConvertFromVector().invoke(animationVector);
            AnimationData animationData2 = (AnimationData) twoWayConverter.getConvertFromVector().invoke(animationVector2);
            AnimationData animationData3 = (AnimationData) twoWayConverter.getConvertFromVector().invoke(animationVector3);
            return Math.max(this.$vectorizedZoomAnimationSpec.getDurationNanos(zoomVector(animationData), zoomVector(animationData2), zoomVector(animationData3)), Math.max(this.$vectorizedOffsetAnimationSpec.getDurationNanos(offsetVector(animationData), offsetVector(animationData2), offsetVector(animationData3)), this.$vectorizedRotationAnimationSpec.getDurationNanos(degreesVector(animationData), degreesVector(animationData2), degreesVector(animationData3))));
        }

        @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
        public /* bridge */ /* synthetic */ AnimationVector getEndVelocity(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
            return super.getEndVelocity(animationVector, animationVector2, animationVector3);
        }

        @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
        public final AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
            TwoWayConverter twoWayConverter = this.$converter;
            AnimationData animationData = (AnimationData) twoWayConverter.getConvertFromVector().invoke(animationVector);
            AnimationData animationData2 = (AnimationData) twoWayConverter.getConvertFromVector().invoke(animationVector2);
            AnimationData animationData3 = (AnimationData) twoWayConverter.getConvertFromVector().invoke(animationVector3);
            return packToAnimationVector((AnimationVector1D) this.$vectorizedZoomAnimationSpec.getValueFromNanos(j, zoomVector(animationData), zoomVector(animationData2), zoomVector(animationData3)), (AnimationVector2D) this.$vectorizedOffsetAnimationSpec.getValueFromNanos(j, offsetVector(animationData), offsetVector(animationData2), offsetVector(animationData3)), (AnimationVector1D) this.$vectorizedRotationAnimationSpec.getValueFromNanos(j, degreesVector(animationData), degreesVector(animationData2), degreesVector(animationData3)));
        }

        @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
        public final AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
            TwoWayConverter twoWayConverter = this.$converter;
            AnimationData animationData = (AnimationData) twoWayConverter.getConvertFromVector().invoke(animationVector);
            AnimationData animationData2 = (AnimationData) twoWayConverter.getConvertFromVector().invoke(animationVector2);
            AnimationData animationData3 = (AnimationData) twoWayConverter.getConvertFromVector().invoke(animationVector3);
            return packToAnimationVector((AnimationVector1D) this.$vectorizedZoomAnimationSpec.getVelocityFromNanos(j, zoomVector(animationData), zoomVector(animationData2), zoomVector(animationData3)), (AnimationVector2D) this.$vectorizedOffsetAnimationSpec.getVelocityFromNanos(j, offsetVector(animationData), offsetVector(animationData2), offsetVector(animationData3)), (AnimationVector1D) this.$vectorizedRotationAnimationSpec.getVelocityFromNanos(j, degreesVector(animationData), degreesVector(animationData2), degreesVector(animationData3)));
        }

        public final AnimationVector packToAnimationVector(AnimationVector1D animationVector1D, AnimationVector2D animationVector2D, AnimationVector1D animationVector1D2) {
            Function1 convertToVector = this.$converter.getConvertToVector();
            float value = animationVector1D.getValue();
            float v1 = animationVector2D.getV1();
            float v2 = animationVector2D.getV2();
            return (AnimationVector) convertToVector.invoke(new AnimationData(value, animationVector1D2.getValue(), (Float.floatToRawIntBits(v1) << 32) | (Float.floatToRawIntBits(v2) & 4294967295L)));
        }
    }

    public DelegatingAnimationSpec(AnimationSpec animationSpec, AnimationSpec animationSpec2, AnimationSpec animationSpec3) {
        this.zoomAnimationSpec = animationSpec;
        this.offsetAnimationSpec = animationSpec2;
        this.rotationAnimationSpec = animationSpec3;
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public <V extends AnimationVector> VectorizedAnimationSpec vectorize(TwoWayConverter twoWayConverter) {
        AnimationSpec animationSpec = this.zoomAnimationSpec;
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        VectorizedAnimationSpec vectorizedAnimationSpecVectorize = animationSpec.vectorize(VectorConvertersKt.getVectorConverter(floatCompanionObject));
        VectorizedAnimationSpec vectorizedAnimationSpecVectorize2 = this.offsetAnimationSpec.vectorize(VectorConvertersKt.getVectorConverter(Offset.Companion));
        VectorizedAnimationSpec vectorizedAnimationSpecVectorize3 = this.rotationAnimationSpec.vectorize(VectorConvertersKt.getVectorConverter(floatCompanionObject));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$converter = twoWayConverter;
        anonymousClass1.$vectorizedZoomAnimationSpec = vectorizedAnimationSpecVectorize;
        anonymousClass1.$vectorizedOffsetAnimationSpec = vectorizedAnimationSpecVectorize2;
        anonymousClass1.$vectorizedRotationAnimationSpec = vectorizedAnimationSpecVectorize3;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
