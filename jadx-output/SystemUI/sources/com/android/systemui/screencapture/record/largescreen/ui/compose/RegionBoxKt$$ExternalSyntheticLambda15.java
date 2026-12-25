package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda15 implements Function3 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ RegionBoxState f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Rect rect = this.f$0;
        float f = this.f$1;
        RegionBoxState regionBoxState = this.f$2;
        MeasureScope measureScope = (MeasureScope) obj;
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(ConstraintsKt.Constraints$default(0, 0, 0, 0, 15));
        float right = ((rect.getRight() - rect.getLeft()) - placeableMo3825measureBRTryo0.getWidth()) / 2.0f;
        float bottom = (rect.getBottom() - rect.getTop()) + f;
        float screenHeight = ((regionBoxState.getScreenHeight() - rect.getTop()) - placeableMo3825measureBRTryo0.getHeight()) - f;
        if (bottom > screenHeight) {
            bottom = screenHeight;
        }
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        RegionBoxKt$$ExternalSyntheticLambda16 regionBoxKt$$ExternalSyntheticLambda16 = new RegionBoxKt$$ExternalSyntheticLambda16();
        regionBoxKt$$ExternalSyntheticLambda16.f$0 = placeableMo3825measureBRTryo0;
        regionBoxKt$$ExternalSyntheticLambda16.f$1 = right;
        regionBoxKt$$ExternalSyntheticLambda16.f$2 = bottom;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, regionBoxKt$$ExternalSyntheticLambda16, 4, null);
    }
}
