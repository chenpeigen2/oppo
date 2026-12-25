package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FloatingActionButtonKt$$ExternalSyntheticLambda25 implements Function3 {
    public /* synthetic */ float f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float f = this.f$0;
        State state = this.f$1;
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        int iMaxIntrinsicWidth = measurable.maxIntrinsicWidth(Constraints.m4497getMaxHeightimpl(constraints.value));
        int iLerp = MathHelpersKt.lerp(((Number) state.getValue()).floatValue(), measureScope.mo233roundToPx0680j_4(f), iMaxIntrinsicWidth);
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(constraints.value);
        int height = placeableMo3825measureBRTryo0.getHeight();
        FloatingActionButtonKt$$ExternalSyntheticLambda28 floatingActionButtonKt$$ExternalSyntheticLambda28 = new FloatingActionButtonKt$$ExternalSyntheticLambda28(1);
        floatingActionButtonKt$$ExternalSyntheticLambda28.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iLerp, height, null, floatingActionButtonKt$$ExternalSyntheticLambda28, 4, null);
    }
}
