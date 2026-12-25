package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToBouncerTransitionKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ToBouncerTransitionKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return new AnimationVector1D(Float.intBitsToFloat((int) (((Offset) obj).packedValue & 4294967295L)));
            case 1:
                float value = ((AnimationVector1D) obj).getValue();
                return Offset.m2828boximpl((Float.floatToRawIntBits(value) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
            case 2:
                int i = ToBouncerTransitionKt.$r8$clinit;
                return Float.valueOf(0.0f);
            case 3:
                int i2 = ToBouncerTransitionKt.$r8$clinit;
                return Float.valueOf(1.0f);
            case 4:
                float density = ((PropertyTransformationScope) obj).getDensity() * FromBouncerTransitionKt.getBOUNCER_INITIAL_TRANSLATION();
                return Offset.m2828boximpl((Float.floatToRawIntBits(density) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
            default:
                return Offset.m2828boximpl((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
        }
    }
}
