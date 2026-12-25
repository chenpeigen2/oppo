package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda19 implements Function3 {
    public /* synthetic */ TextLayoutState f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(ConstraintsKt.m4507constrainN9IONVI(((Constraints) obj3).value, ConstraintsKt.Constraints(0, Integer.MAX_VALUE, measureScope.mo233roundToPx0680j_4(this.f$0.m872getMinHeightForSingleLineFieldD9Ej5fM()), Integer.MAX_VALUE)));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        BasicTextFieldKt$$ExternalSyntheticLambda12 basicTextFieldKt$$ExternalSyntheticLambda12 = new BasicTextFieldKt$$ExternalSyntheticLambda12(1);
        basicTextFieldKt$$ExternalSyntheticLambda12.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, basicTextFieldKt$$ExternalSyntheticLambda12, 4, null);
    }
}
