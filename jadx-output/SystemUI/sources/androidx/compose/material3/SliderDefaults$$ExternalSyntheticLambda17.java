package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda17 implements Function3 {
    public /* synthetic */ float f$0;
    public /* synthetic */ SliderState f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float f = this.f$0;
        SliderState sliderState = this.f$1;
        MeasureScope measureScope = (MeasureScope) obj;
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(((Constraints) obj3).value);
        int width = Dp.m4515equalsimpl0(f, Dp.Companion.m4522getUnspecifiedD9Ej5fM()) ? sliderState.getOrientation$material3() == Orientation.Vertical ? placeableMo3825measureBRTryo0.getWidth() / 2 : placeableMo3825measureBRTryo0.getHeight() / 2 : measureScope.mo233roundToPx0680j_4(f);
        int width2 = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        Map<AlignmentLine, Integer> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(SliderKt.getCornerSizeAlignmentLine(), Integer.valueOf(width)));
        SliderDefaults$$ExternalSyntheticLambda20 sliderDefaults$$ExternalSyntheticLambda20 = new SliderDefaults$$ExternalSyntheticLambda20(0);
        sliderDefaults$$ExternalSyntheticLambda20.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return measureScope.layout(width2, height, mapMapOf, sliderDefaults$$ExternalSyntheticLambda20);
    }
}
