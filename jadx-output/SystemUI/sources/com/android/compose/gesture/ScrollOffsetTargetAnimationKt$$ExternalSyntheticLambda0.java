package com.android.compose.gesture;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorizedDecayAnimationSpec;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TwoWayConverter f$0;
    public /* synthetic */ VectorizedDecayAnimationSpec f$1;
    public /* synthetic */ AnimationVector1D f$2;
    public /* synthetic */ AnimationVector1D f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TwoWayConverter twoWayConverter = this.f$0;
        VectorizedDecayAnimationSpec vectorizedDecayAnimationSpec = this.f$1;
        AnimationVector1D animationVector1D = this.f$2;
        AnimationVector1D animationVector1D2 = this.f$3;
        float f = this.f$4;
        float f2 = this.f$5;
        float fFloatValue = ((Number) twoWayConverter.getConvertFromVector().invoke(vectorizedDecayAnimationSpec.getValueFromNanos(((Long) obj).longValue() * 1000000, animationVector1D, animationVector1D2))).floatValue();
        boolean z = false;
        if (f >= f2 ? fFloatValue <= f2 : fFloatValue >= f2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
