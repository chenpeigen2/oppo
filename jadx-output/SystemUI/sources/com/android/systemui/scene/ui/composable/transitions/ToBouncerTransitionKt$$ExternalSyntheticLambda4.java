package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.EasingKt;
import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToBouncerTransitionKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;

    public /* synthetic */ ToBouncerTransitionKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        float f = this.f$0;
        PropertyTransformationScope propertyTransformationScope = (PropertyTransformationScope) obj;
        Float f2 = (Float) obj2;
        switch (i) {
            case 0:
                return Float.valueOf(1.0f != f ? RangesKt___RangesKt.coerceIn((f2.floatValue() - f) / (1.0f - f), 0.0f, 1.0f) : 0.0f);
            default:
                return Offset.m2828boximpl((Float.floatToRawIntBits(propertyTransformationScope.getDensity() * FromBouncerTransitionKt.getBOUNCER_INITIAL_TRANSLATION() * (1.0f - EasingKt.getFastOutSlowInEasing().transform(1.0f == f ? 0.0f : RangesKt___RangesKt.coerceIn((f2.floatValue() - f) / (1.0f - f), 0.0f, 1.0f)))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
        }
    }
}
