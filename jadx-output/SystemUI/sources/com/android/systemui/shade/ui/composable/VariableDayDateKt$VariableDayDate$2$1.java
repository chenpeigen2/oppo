package com.android.systemui.shade.ui.composable;

import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VariableDayDateKt$VariableDayDate$2$1 implements MeasurePolicy {
    public static final VariableDayDateKt$VariableDayDate$2$1 INSTANCE = new VariableDayDateKt$VariableDayDate$2$1();

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List list, long j) {
        Placeable placeable = null;
        if (list.size() != 2) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        long jConstraints$default = ConstraintsKt.Constraints$default(0, 0, 0, 0, 15);
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) list.get(0)).mo3825measureBRTryo0(jConstraints$default);
        Placeable placeableMo3825measureBRTryo02 = ((Measurable) list.get(1)).mo3825measureBRTryo0(jConstraints$default);
        if (placeableMo3825measureBRTryo0.getWidth() <= Constraints.m4498getMaxWidthimpl(j)) {
            placeable = placeableMo3825measureBRTryo0;
        } else if (placeableMo3825measureBRTryo02.getWidth() <= Constraints.m4498getMaxWidthimpl(j)) {
            placeable = placeableMo3825measureBRTryo02;
        }
        if (placeable == null) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, new VariableDayDateKt$VariableDayDate$2$1$$ExternalSyntheticLambda0(), 4, null);
        }
        int iCoerceIn = RangesKt___RangesKt.coerceIn(placeable.getWidth(), Constraints.m4500getMinWidthimpl(j), Constraints.m4498getMaxWidthimpl(j));
        int iCoerceIn2 = RangesKt___RangesKt.coerceIn(placeable.getHeight(), Constraints.m4499getMinHeightimpl(j), Constraints.m4497getMaxHeightimpl(j));
        int iM = DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(placeable, iCoerceIn2, 2);
        Map<AlignmentLine, Integer> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(placeable.get(AlignmentLineKt.getFirstBaseline()) + iM)), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(placeable.get(AlignmentLineKt.getLastBaseline()) + iM)));
        VariableDayDateKt$VariableDayDate$2$1$$ExternalSyntheticLambda1 variableDayDateKt$VariableDayDate$2$1$$ExternalSyntheticLambda1 = new VariableDayDateKt$VariableDayDate$2$1$$ExternalSyntheticLambda1();
        variableDayDateKt$VariableDayDate$2$1$$ExternalSyntheticLambda1.f$0 = placeable;
        variableDayDateKt$VariableDayDate$2$1$$ExternalSyntheticLambda1.f$1 = iM;
        VarHandle.storeStoreFence();
        return measureScope.layout(iCoerceIn, iCoerceIn2, mapMapOf, variableDayDateKt$VariableDayDate$2$1$$ExternalSyntheticLambda1);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }
}
