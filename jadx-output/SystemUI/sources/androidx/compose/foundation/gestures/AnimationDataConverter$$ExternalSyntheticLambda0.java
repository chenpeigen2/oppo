package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationVector4D;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnimationDataConverter$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                AnimationData animationData = (AnimationData) obj;
                return new AnimationVector4D(animationData.getZoom(), Float.intBitsToFloat((int) (animationData.m251getOffsetF1C5BW0() >> 32)), Float.intBitsToFloat((int) (4294967295L & animationData.m251getOffsetF1C5BW0())), animationData.getDegrees());
            default:
                AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                float v1 = animationVector4D.getV1();
                float v2 = animationVector4D.getV2();
                float v3 = animationVector4D.getV3();
                return new AnimationData(v1, animationVector4D.getV4(), (4294967295L & Float.floatToRawIntBits(v3)) | (Float.floatToRawIntBits(v2) << 32));
        }
    }
}
