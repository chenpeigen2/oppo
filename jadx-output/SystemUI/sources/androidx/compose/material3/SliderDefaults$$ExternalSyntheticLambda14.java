package androidx.compose.material3;

import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda14 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(((Constraints) obj3).value);
        int height = placeableMo3825measureBRTryo0.getHeight() / 2;
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height2 = placeableMo3825measureBRTryo0.getHeight();
        Map<AlignmentLine, Integer> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(SliderKt.getCornerSizeAlignmentLine(), Integer.valueOf(height)));
        SliderDefaults$$ExternalSyntheticLambda20 sliderDefaults$$ExternalSyntheticLambda20 = new SliderDefaults$$ExternalSyntheticLambda20(1);
        sliderDefaults$$ExternalSyntheticLambda20.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return ((MeasureScope) obj).layout(width, height2, mapMapOf, sliderDefaults$$ExternalSyntheticLambda20);
    }
}
