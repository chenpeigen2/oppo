package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SquishTileKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ Function0 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ApproachMeasureScope approachMeasureScope = (ApproachMeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        float fFloatValue = approachMeasureScope.isLookingAhead() ? 1.0f : ((Number) this.f$0.invoke()).floatValue();
        if (fFloatValue == 1.0f) {
            Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(constraints.value);
            int width = placeableMo3825measureBRTryo0.getWidth();
            int height = placeableMo3825measureBRTryo0.getHeight();
            SquishTileKt$$ExternalSyntheticLambda0 squishTileKt$$ExternalSyntheticLambda0 = new SquishTileKt$$ExternalSyntheticLambda0(1);
            squishTileKt$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(approachMeasureScope, width, height, null, squishTileKt$$ExternalSyntheticLambda0, 4, null);
        }
        int iMo3814getLookaheadSizeYbymL2g = (int) (approachMeasureScope.mo3814getLookaheadSizeYbymL2g() & 4294967295L);
        Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(approachMeasureScope.mo3813getLookaheadConstraintsmsEJaDk());
        int iRoundToInt = MathKt.roundToInt(iMo3814getLookaheadSizeYbymL2g * fFloatValue);
        int width2 = placeableMo3825measureBRTryo02.getWidth();
        SquishTileKt$$ExternalSyntheticLambda3 squishTileKt$$ExternalSyntheticLambda3 = new SquishTileKt$$ExternalSyntheticLambda3();
        squishTileKt$$ExternalSyntheticLambda3.f$0 = placeableMo3825measureBRTryo02;
        squishTileKt$$ExternalSyntheticLambda3.f$1 = (iRoundToInt - iMo3814getLookaheadSizeYbymL2g) / 2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, width2, iRoundToInt, null, squishTileKt$$ExternalSyntheticLambda3, 4, null);
    }
}
