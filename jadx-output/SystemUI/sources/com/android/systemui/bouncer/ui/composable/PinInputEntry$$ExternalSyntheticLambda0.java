package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.State;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinInputEntry$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ float f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float f = this.f$0;
        State state = this.f$1;
        State state2 = this.f$2;
        MeasureScope measureScope = (MeasureScope) obj;
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(((Dp) state.getValue()).value);
        Constraints.Companion.getClass();
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(iMo233roundToPx0680j_4, iMo233roundToPx0680j_4));
        int iMo233roundToPx0680j_42 = measureScope.mo233roundToPx0680j_4(((Dp) state2.getValue()).value);
        int iMo233roundToPx0680j_43 = measureScope.mo233roundToPx0680j_4(f);
        PinInputEntry$$ExternalSyntheticLambda2 pinInputEntry$$ExternalSyntheticLambda2 = new PinInputEntry$$ExternalSyntheticLambda2();
        pinInputEntry$$ExternalSyntheticLambda2.f$0 = placeableMo3825measureBRTryo0;
        pinInputEntry$$ExternalSyntheticLambda2.f$1 = f;
        pinInputEntry$$ExternalSyntheticLambda2.f$2 = state2;
        pinInputEntry$$ExternalSyntheticLambda2.f$3 = state;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iMo233roundToPx0680j_42, iMo233roundToPx0680j_43, null, pinInputEntry$$ExternalSyntheticLambda2, 4, null);
    }
}
