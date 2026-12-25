package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$$ExternalSyntheticLambda20 implements Function3 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z = this.f$0;
        ApproachMeasureScope approachMeasureScope = (ApproachMeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        if (approachMeasureScope.isLookingAhead()) {
            Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(constraints.value);
            int width = placeableMo3825measureBRTryo0.getWidth();
            int height = placeableMo3825measureBRTryo0.getHeight();
            HeadlineImplKt$$ExternalSyntheticLambda2 headlineImplKt$$ExternalSyntheticLambda2 = new HeadlineImplKt$$ExternalSyntheticLambda2(2);
            headlineImplKt$$ExternalSyntheticLambda2.f$0 = placeableMo3825measureBRTryo0;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(approachMeasureScope, width, height, null, headlineImplKt$$ExternalSyntheticLambda2, 4, null);
        }
        Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(approachMeasureScope.mo3813getLookaheadConstraintsmsEJaDk());
        if (placeableMo3825measureBRTryo02.getWidth() != ((int) (approachMeasureScope.mo3814getLookaheadSizeYbymL2g() >> 32))) {
            Path$$ExternalSyntheticBUOutline0.m$1("HeadlineItemContents.width != lookaheadWidth");
            return null;
        }
        if (placeableMo3825measureBRTryo02.getHeight() != ((int) (approachMeasureScope.mo3814getLookaheadSizeYbymL2g() & 4294967295L))) {
            Path$$ExternalSyntheticBUOutline0.m$1("HeadlineItemContents.height != lookaheadHeight");
            return null;
        }
        long jM4506constrain4WqzIAM = ConstraintsKt.m4506constrain4WqzIAM(constraints.value, approachMeasureScope.mo3814getLookaheadSizeYbymL2g());
        HeadlineImplKt$$ExternalSyntheticLambda22 headlineImplKt$$ExternalSyntheticLambda22 = new HeadlineImplKt$$ExternalSyntheticLambda22();
        headlineImplKt$$ExternalSyntheticLambda22.f$0 = z;
        headlineImplKt$$ExternalSyntheticLambda22.f$1 = placeableMo3825measureBRTryo02;
        headlineImplKt$$ExternalSyntheticLambda22.f$2 = jM4506constrain4WqzIAM;
        headlineImplKt$$ExternalSyntheticLambda22.f$3 = approachMeasureScope;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, (int) (jM4506constrain4WqzIAM >> 32), (int) (jM4506constrain4WqzIAM & 4294967295L), null, headlineImplKt$$ExternalSyntheticLambda22, 4, null);
    }
}
