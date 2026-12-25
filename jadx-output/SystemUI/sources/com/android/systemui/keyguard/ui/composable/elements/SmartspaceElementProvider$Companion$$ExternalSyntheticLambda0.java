package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmartspaceElementProvider$Companion$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MutableState mutableState = this.f$0;
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        if (measureScope.isLookingAhead()) {
            long j = ((IntOffset) mutableState.getValue()).packedValue;
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(constraints.value);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        SmartspaceElementProvider$Companion$$ExternalSyntheticLambda4 smartspaceElementProvider$Companion$$ExternalSyntheticLambda4 = new SmartspaceElementProvider$Companion$$ExternalSyntheticLambda4(0);
        smartspaceElementProvider$Companion$$ExternalSyntheticLambda4.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, smartspaceElementProvider$Companion$$ExternalSyntheticLambda4, 4, null);
    }
}
