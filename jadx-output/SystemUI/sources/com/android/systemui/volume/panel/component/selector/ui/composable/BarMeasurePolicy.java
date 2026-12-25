package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BarMeasurePolicy implements MeasurePolicy {
    public final int buttonsCount;
    private final Function1 onTargetIndicatorOffsetMeasured;
    public final int selectedIndex;
    public final int spacingPx;

    public BarMeasurePolicy(int i, int i2, int i3, Function1 function1) {
        this.buttonsCount = i;
        this.selectedIndex = i2;
        this.spacingPx = i3;
        this.onTargetIndicatorOffsetMeasured = function1;
    }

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
    public MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        long jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(j, Constraints.m4498getMaxWidthimpl(j), 0, 0, 0, 14, null);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = list.get(i);
            if (LayoutIdKt.getLayoutId(measurable) == RadioButtonBarComponent.Buttons) {
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(jM4491copyZbe2FdA$default);
                List<? extends Measurable> list2 = list;
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Measurable measurable2 = list.get(i2);
                    if (LayoutIdKt.getLayoutId(measurable2) == RadioButtonBarComponent.Labels) {
                        Placeable placeableMo3825measureBRTryo02 = measurable2.mo3825measureBRTryo0(jM4491copyZbe2FdA$default);
                        int size3 = list2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            Measurable measurable3 = list.get(i3);
                            if (LayoutIdKt.getLayoutId(measurable3) == RadioButtonBarComponent.ButtonsBackground) {
                                Placeable placeableMo3825measureBRTryo03 = measurable3.mo3825measureBRTryo0(ConstraintsKt.Constraints(placeableMo3825measureBRTryo0.getWidth(), placeableMo3825measureBRTryo0.getWidth(), placeableMo3825measureBRTryo0.getHeight(), placeableMo3825measureBRTryo0.getHeight()));
                                int i4 = this.buttonsCount;
                                int i5 = this.spacingPx;
                                int width = (placeableMo3825measureBRTryo03.getWidth() - ((i4 - 1) * i5)) / i4;
                                int size4 = list2.size();
                                for (int i6 = 0; i6 < size4; i6++) {
                                    Measurable measurable4 = list.get(i6);
                                    if (LayoutIdKt.getLayoutId(measurable4) == RadioButtonBarComponent.Indicator) {
                                        Placeable placeableMo3825measureBRTryo04 = measurable4.mo3825measureBRTryo0(ConstraintsKt.Constraints(width, width, placeableMo3825measureBRTryo03.getHeight(), placeableMo3825measureBRTryo03.getHeight()));
                                        Function1 function1 = this.onTargetIndicatorOffsetMeasured;
                                        int i7 = this.selectedIndex;
                                        function1.invoke(Integer.valueOf((i5 * i7) + (width * i7)));
                                        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
                                        int height = placeableMo3825measureBRTryo02.getHeight() + placeableMo3825measureBRTryo0.getHeight();
                                        BarMeasurePolicy$$ExternalSyntheticLambda0 barMeasurePolicy$$ExternalSyntheticLambda0 = new BarMeasurePolicy$$ExternalSyntheticLambda0();
                                        barMeasurePolicy$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo03;
                                        barMeasurePolicy$$ExternalSyntheticLambda0.f$1 = placeableMo3825measureBRTryo04;
                                        barMeasurePolicy$$ExternalSyntheticLambda0.f$2 = placeableMo3825measureBRTryo0;
                                        barMeasurePolicy$$ExternalSyntheticLambda0.f$3 = placeableMo3825measureBRTryo02;
                                        VarHandle.storeStoreFence();
                                        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, height, null, barMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
                                    }
                                }
                                throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
                            }
                        }
                        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
                    }
                }
                throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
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
