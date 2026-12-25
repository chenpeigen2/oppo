package com.android.systemui.volume.ui.compose.slider;

import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda9 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ ClosedFloatingPointRange f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        float f2 = this.f$1;
        ClosedFloatingPointRange closedFloatingPointRange = this.f$2;
        Function1 function1 = this.f$3;
        float fFloatValue = ((Float) obj).floatValue();
        function1.invoke(Float.valueOf(RangesKt___RangesKt.coerceIn(f + (f2 > 0.0f ? (fFloatValue > f ? 1.0f : fFloatValue < f ? -1.0f : 0.0f) * f2 : fFloatValue - f), ((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue())));
        return Boolean.TRUE;
    }
}
