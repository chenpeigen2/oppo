package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.common.ui.compose.windowinsets.CutoutLocation;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CutoutLocation f$0;
    public /* synthetic */ MeasureScope f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ Map f$6;
    public /* synthetic */ Map f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CutoutLocation cutoutLocation = this.f$0;
        MeasureScope measureScope = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        int i3 = this.f$4;
        long j = this.f$5;
        Map map = this.f$6;
        Map map2 = this.f$7;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        if (cutoutLocation != CutoutLocation.RIGHT) {
            Object obj2 = map.get(ShadeHeader$LayoutId.StartContent);
            obj2.getClass();
            Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(j);
            Object obj3 = map2.get(ShadeHeader$LayoutId.EndContent);
            obj3.getClass();
            Placeable placeableMo3825measureBRTryo02 = ((Measurable) obj3).mo3825measureBRTryo0(j);
            if (cutoutLocation == CutoutLocation.NONE) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3825measureBRTryo0, 0, 0, 0.0f, 4, null);
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3825measureBRTryo02, placeableMo3825measureBRTryo0.getWidth(), 0, 0.0f, 4, null);
            } else if (cutoutLocation == CutoutLocation.CENTER) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3825measureBRTryo0, 0, 0, 0.0f, 4, null);
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3825measureBRTryo02, placeableMo3825measureBRTryo0.getWidth() + i2, 0, 0.0f, 4, null);
            } else {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3825measureBRTryo0, i2, 0, 0.0f, 4, null);
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3825measureBRTryo02, placeableMo3825measureBRTryo0.getWidth() + i2, 0, 0.0f, 4, null);
            }
        } else if (measureScope.getLayoutDirection() == LayoutDirection.Rtl) {
            int i4 = i - i2;
            Constraints.Companion.getClass();
            long jM4504fixedJhjzzOo = Constraints.Companion.m4504fixedJhjzzOo(i4, i3);
            Object obj4 = map.get(ShadeHeader$LayoutId.StartContent);
            obj4.getClass();
            Placeable placeableMo3825measureBRTryo03 = ((Measurable) obj4).mo3825measureBRTryo0(jM4504fixedJhjzzOo);
            Object obj5 = map2.get(ShadeHeader$LayoutId.EndContent);
            obj5.getClass();
            Placeable placeableMo3825measureBRTryo04 = ((Measurable) obj5).mo3825measureBRTryo0(jM4504fixedJhjzzOo);
            placementScope.place(placeableMo3825measureBRTryo03, i4 - placeableMo3825measureBRTryo03.getWidth(), 0, 0.0f);
            placementScope.place(placeableMo3825measureBRTryo04, 0, 0, 0.0f);
        } else {
            Object obj6 = map.get(ShadeHeader$LayoutId.StartContent);
            obj6.getClass();
            Placeable placeableMo3825measureBRTryo05 = ((Measurable) obj6).mo3825measureBRTryo0(j);
            Object obj7 = map2.get(ShadeHeader$LayoutId.EndContent);
            obj7.getClass();
            Placeable placeableMo3825measureBRTryo06 = ((Measurable) obj7).mo3825measureBRTryo0(j);
            Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3825measureBRTryo05, 0, 0, 0.0f, 4, null);
            Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo3825measureBRTryo06, placeableMo3825measureBRTryo05.getWidth(), 0, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }
}
