package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda19 implements Function3 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float f = this.f$0;
        Function0 function0 = this.f$1;
        Function0 function02 = this.f$2;
        MeasureScope measureScope = (MeasureScope) obj;
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(f);
        Constraints.Companion.getClass();
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(iMo233roundToPx0680j_4, iMo233roundToPx0680j_4));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        SelectionKt$$ExternalSyntheticLambda23 selectionKt$$ExternalSyntheticLambda23 = new SelectionKt$$ExternalSyntheticLambda23();
        selectionKt$$ExternalSyntheticLambda23.f$0 = (Constraints) obj3;
        selectionKt$$ExternalSyntheticLambda23.f$1 = function0;
        selectionKt$$ExternalSyntheticLambda23.f$2 = function02;
        selectionKt$$ExternalSyntheticLambda23.f$3 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, selectionKt$$ExternalSyntheticLambda23, 4, null);
    }
}
