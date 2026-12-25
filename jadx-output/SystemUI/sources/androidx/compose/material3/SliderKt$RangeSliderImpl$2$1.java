package androidx.compose.material3;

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
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderKt$RangeSliderImpl$2$1 implements MeasurePolicy {
    public /* synthetic */ RangeSliderState $state;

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
        RangeSliderState rangeSliderState = this.$state;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = (Measurable) list.get(i);
            if (LayoutIdKt.getLayoutId(measurable) == RangeSliderComponents.STARTTHUMB) {
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
                List list2 = list;
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Measurable measurable2 = (Measurable) list.get(i2);
                    if (LayoutIdKt.getLayoutId(measurable2) == RangeSliderComponents.ENDTHUMB) {
                        Placeable placeableMo3825measureBRTryo02 = measurable2.mo3825measureBRTryo0(j);
                        int size3 = list2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            Measurable measurable3 = (Measurable) list.get(i3);
                            if (LayoutIdKt.getLayoutId(measurable3) == RangeSliderComponents.TRACK) {
                                Placeable placeableMo3825measureBRTryo03 = measurable3.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(ConstraintsKt.m4511offsetNN6EwU$default((-(placeableMo3825measureBRTryo02.getWidth() + placeableMo3825measureBRTryo0.getWidth())) / 2, 0, 2, j), 0, 0, 0, 0, 11, null));
                                int width = ((placeableMo3825measureBRTryo02.getWidth() + placeableMo3825measureBRTryo0.getWidth()) / 2) + placeableMo3825measureBRTryo03.getWidth();
                                int iMax = Math.max(placeableMo3825measureBRTryo03.getHeight(), Math.max(placeableMo3825measureBRTryo0.getHeight(), placeableMo3825measureBRTryo02.getHeight()));
                                rangeSliderState.setTotalWidth$material3(width);
                                rangeSliderState.updateMinMaxPx$material3();
                                float coercedActiveRangeStartAsFraction$material3 = rangeSliderState.getCoercedActiveRangeStartAsFraction$material3();
                                boolean z = true;
                                boolean z2 = Intrinsics.areEqual(coercedActiveRangeStartAsFraction$material3, ArraysKt___ArraysKt.firstOrNull(rangeSliderState.getTickFractions$material3())) || Intrinsics.areEqual(coercedActiveRangeStartAsFraction$material3, ArraysKt___ArraysKt.lastOrNull(rangeSliderState.getTickFractions$material3()));
                                float coercedActiveRangeEndAsFraction$material3 = rangeSliderState.getCoercedActiveRangeEndAsFraction$material3();
                                if (!Intrinsics.areEqual(coercedActiveRangeEndAsFraction$material3, ArraysKt___ArraysKt.firstOrNull(rangeSliderState.getTickFractions$material3())) && !Intrinsics.areEqual(coercedActiveRangeEndAsFraction$material3, ArraysKt___ArraysKt.lastOrNull(rangeSliderState.getTickFractions$material3()))) {
                                    z = false;
                                }
                                int width2 = placeableMo3825measureBRTryo0.getWidth() / 2;
                                int i4 = placeableMo3825measureBRTryo03.get(SliderKt.getCornerSizeAlignmentLine());
                                int i5 = i4 != Integer.MIN_VALUE ? i4 : 0;
                                int iRoundToInt = (rangeSliderState.getSteps() <= 0 || z2) ? MathKt.roundToInt(placeableMo3825measureBRTryo03.getWidth() * coercedActiveRangeStartAsFraction$material3) : MathKt.roundToInt((placeableMo3825measureBRTryo03.getWidth() - (i5 * 2)) * coercedActiveRangeStartAsFraction$material3) + i5;
                                int width3 = (placeableMo3825measureBRTryo0.getWidth() - placeableMo3825measureBRTryo02.getWidth()) / 2;
                                int iRoundToInt2 = (rangeSliderState.getSteps() <= 0 || z) ? MathKt.roundToInt((placeableMo3825measureBRTryo03.getWidth() * coercedActiveRangeEndAsFraction$material3) + width3) : MathKt.roundToInt(((placeableMo3825measureBRTryo03.getWidth() - (i5 * 2)) * coercedActiveRangeEndAsFraction$material3) + width3) + i5;
                                int iM = DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(placeableMo3825measureBRTryo03, iMax, 2);
                                int iM2 = DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(placeableMo3825measureBRTryo0, iMax, 2);
                                int iM3 = DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(placeableMo3825measureBRTryo02, iMax, 2);
                                SliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0 sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0 = new SliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0();
                                sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo03;
                                sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0.f$1 = width2;
                                sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0.f$2 = iM;
                                sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0.f$3 = placeableMo3825measureBRTryo0;
                                sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0.f$4 = iRoundToInt;
                                sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0.f$5 = iM2;
                                sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0.f$6 = placeableMo3825measureBRTryo02;
                                sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0.f$7 = iRoundToInt2;
                                sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0.f$8 = iM3;
                                VarHandle.storeStoreFence();
                                return MeasureScope.layout$default(measureScope, width, iMax, null, sliderKt$RangeSliderImpl$2$1$$ExternalSyntheticLambda0, 4, null);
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
