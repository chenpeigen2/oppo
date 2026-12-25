package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda1 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl(4.0f));
        int i = iMo233roundToPx0680j_4 * 2;
        long j = constraints.value;
        boolean zM4494getHasBoundedWidthimpl = Constraints.m4494getHasBoundedWidthimpl(j);
        long jM4491copyZbe2FdA$default = constraints.value;
        if (zM4494getHasBoundedWidthimpl) {
            jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(jM4491copyZbe2FdA$default, 0, Constraints.m4498getMaxWidthimpl(jM4491copyZbe2FdA$default) + i, 0, 0, 13, null);
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(jM4491copyZbe2FdA$default);
        int iM4509constrainWidthK40F9xA = ConstraintsKt.m4509constrainWidthK40F9xA(placeableMo3825measureBRTryo0.getWidth() - i, j);
        int iM4508constrainHeightK40F9xA = ConstraintsKt.m4508constrainHeightK40F9xA(placeableMo3825measureBRTryo0.getHeight(), j);
        FooterActionsKt$$ExternalSyntheticLambda7 footerActionsKt$$ExternalSyntheticLambda7 = new FooterActionsKt$$ExternalSyntheticLambda7();
        footerActionsKt$$ExternalSyntheticLambda7.f$0 = placeableMo3825measureBRTryo0;
        footerActionsKt$$ExternalSyntheticLambda7.f$1 = iMo233roundToPx0680j_4;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4509constrainWidthK40F9xA, iM4508constrainHeightK40F9xA, null, footerActionsKt$$ExternalSyntheticLambda7, 4, null);
    }
}
