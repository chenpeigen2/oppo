package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.android.compose.animation.scene.ContentScope;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OverlayShadeKt$$ExternalSyntheticLambda6 implements Function3 {
    public /* synthetic */ ContentScope f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ApproachMeasureScope approachMeasureScope = (ApproachMeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        if (this.f$0.getLayoutState().getCurrentTransition() == null) {
            Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(constraints.value);
            int width = placeableMo3825measureBRTryo0.getWidth();
            int height = placeableMo3825measureBRTryo0.getHeight();
            OverlayShadeKt$$ExternalSyntheticLambda7 overlayShadeKt$$ExternalSyntheticLambda7 = new OverlayShadeKt$$ExternalSyntheticLambda7(0);
            overlayShadeKt$$ExternalSyntheticLambda7.f$0 = placeableMo3825measureBRTryo0;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(approachMeasureScope, width, height, null, overlayShadeKt$$ExternalSyntheticLambda7, 4, null);
        }
        int iMo3814getLookaheadSizeYbymL2g = (int) (approachMeasureScope.mo3814getLookaheadSizeYbymL2g() >> 32);
        Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(constraints.value, iMo3814getLookaheadSizeYbymL2g, iMo3814getLookaheadSizeYbymL2g, 0, 0, 12, null));
        int width2 = placeableMo3825measureBRTryo02.getWidth();
        int height2 = placeableMo3825measureBRTryo02.getHeight();
        OverlayShadeKt$$ExternalSyntheticLambda7 overlayShadeKt$$ExternalSyntheticLambda72 = new OverlayShadeKt$$ExternalSyntheticLambda7(1);
        overlayShadeKt$$ExternalSyntheticLambda72.f$0 = placeableMo3825measureBRTryo02;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, width2, height2, null, overlayShadeKt$$ExternalSyntheticLambda72, 4, null);
    }
}
