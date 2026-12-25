package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda17 implements Function3 {
    public /* synthetic */ ResizingState f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        float offset = this.f$0.getAnchoredDraggableState().getOffset();
        Float fValueOf = Float.valueOf(offset);
        if (Float.isNaN(offset)) {
            fValueOf = null;
        }
        int iRoundToInt = fValueOf != null ? MathKt.roundToInt(fValueOf.floatValue()) : Constraints.m4498getMaxWidthimpl(constraints.value);
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(constraints.value, iRoundToInt, iRoundToInt, 0, 0, 12, null));
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(constraints.value);
        int height = placeableMo3825measureBRTryo0.getHeight();
        SelectionKt$$ExternalSyntheticLambda13 selectionKt$$ExternalSyntheticLambda13 = new SelectionKt$$ExternalSyntheticLambda13(1);
        selectionKt$$ExternalSyntheticLambda13.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, height, null, selectionKt$$ExternalSyntheticLambda13, 4, null);
    }
}
