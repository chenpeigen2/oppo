package androidx.compose.material3.internal;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldImplKt$$ExternalSyntheticLambda17 implements Function3 {
    public /* synthetic */ Function0 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        float f = ((Dp) this.f$0.invoke()).value;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(constraints.value, 0, 0, ConstraintsKt.m4508constrainHeightK40F9xA(!Dp.m4515equalsimpl0(f, Dp.Companion.m4522getUnspecifiedD9Ej5fM()) ? measureScope.mo233roundToPx0680j_4(f) : 0, constraints.value), 0, 11, null));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        TextFieldImplKt$$ExternalSyntheticLambda18 textFieldImplKt$$ExternalSyntheticLambda18 = new TextFieldImplKt$$ExternalSyntheticLambda18(1);
        textFieldImplKt$$ExternalSyntheticLambda18.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, textFieldImplKt$$ExternalSyntheticLambda18, 4, null);
    }
}
