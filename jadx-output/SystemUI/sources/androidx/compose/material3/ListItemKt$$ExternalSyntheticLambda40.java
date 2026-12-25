package androidx.compose.material3;

import androidx.compose.material3.internal.FloatProducer;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda40 implements Function3 {
    public /* synthetic */ FloatProducer f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FloatProducer floatProducer = this.f$0;
        MeasureScope measureScope = (MeasureScope) obj;
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(((Constraints) obj3).value);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        ListItemKt$$ExternalSyntheticLambda42 listItemKt$$ExternalSyntheticLambda42 = new ListItemKt$$ExternalSyntheticLambda42();
        listItemKt$$ExternalSyntheticLambda42.f$0 = placeableMo3825measureBRTryo0;
        listItemKt$$ExternalSyntheticLambda42.f$1 = floatProducer;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, listItemKt$$ExternalSyntheticLambda42, 4, null);
    }
}
