package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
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
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderKt$SliderImpl$3$1 implements MeasurePolicy {
    public /* synthetic */ SliderState $state;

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
        int width;
        int iMax;
        int width2;
        int iM;
        int iRoundToInt;
        SliderState sliderState = this.$state;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = (Measurable) list.get(i);
            if (LayoutIdKt.getLayoutId(measurable) == SliderComponents.THUMB) {
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Measurable measurable2 = (Measurable) list.get(i2);
                    if (LayoutIdKt.getLayoutId(measurable2) == SliderComponents.TRACK) {
                        Orientation orientation$material3 = sliderState.getOrientation$material3();
                        Orientation orientation = Orientation.Vertical;
                        boolean z = true;
                        Placeable placeableMo3825measureBRTryo02 = orientation$material3 == orientation ? measurable2.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(ConstraintsKt.m4511offsetNN6EwU$default(0, -placeableMo3825measureBRTryo0.getHeight(), 1, j), 0, 0, 0, 0, 14, null)) : measurable2.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(ConstraintsKt.m4511offsetNN6EwU$default(-placeableMo3825measureBRTryo0.getWidth(), 0, 2, j), 0, 0, 0, 0, 11, null));
                        Ref$IntRef ref$IntRef = new Ref$IntRef();
                        float coercedValueAsFraction = sliderState.getCoercedValueAsFraction();
                        if (!Intrinsics.areEqual(coercedValueAsFraction, ArraysKt___ArraysKt.firstOrNull(sliderState.getTickFractions$material3())) && !Intrinsics.areEqual(coercedValueAsFraction, ArraysKt___ArraysKt.lastOrNull(sliderState.getTickFractions$material3()))) {
                            z = false;
                        }
                        int i3 = placeableMo3825measureBRTryo02.get(SliderKt.getCornerSizeAlignmentLine());
                        int i4 = i3 != Integer.MIN_VALUE ? i3 : 0;
                        if (sliderState.getOrientation$material3() == orientation) {
                            width = Math.max(placeableMo3825measureBRTryo02.getWidth(), placeableMo3825measureBRTryo0.getWidth());
                            iMax = placeableMo3825measureBRTryo02.getHeight() + placeableMo3825measureBRTryo0.getHeight();
                            width2 = (width - placeableMo3825measureBRTryo02.getWidth()) / 2;
                            iM = placeableMo3825measureBRTryo0.getHeight() / 2;
                            iRoundToInt = (width - placeableMo3825measureBRTryo0.getWidth()) / 2;
                            ref$IntRef.element = (sliderState.getSteps() <= 0 || z) ? MathKt.roundToInt(placeableMo3825measureBRTryo02.getHeight() * coercedValueAsFraction) : MathKt.roundToInt((placeableMo3825measureBRTryo02.getHeight() - (i4 * 2)) * coercedValueAsFraction) + i4;
                            if (sliderState.getReverseVerticalDirection$material3()) {
                                ref$IntRef.element = placeableMo3825measureBRTryo02.getHeight() - ref$IntRef.element;
                            }
                        } else {
                            width = placeableMo3825measureBRTryo0.getWidth() + placeableMo3825measureBRTryo02.getWidth();
                            iMax = Math.max(placeableMo3825measureBRTryo02.getHeight(), placeableMo3825measureBRTryo0.getHeight());
                            width2 = placeableMo3825measureBRTryo0.getWidth() / 2;
                            iM = DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(placeableMo3825measureBRTryo02, iMax, 2);
                            iRoundToInt = (sliderState.getSteps() <= 0 || z) ? MathKt.roundToInt(placeableMo3825measureBRTryo02.getWidth() * coercedValueAsFraction) : MathKt.roundToInt((placeableMo3825measureBRTryo02.getWidth() - (i4 * 2)) * coercedValueAsFraction) + i4;
                            ref$IntRef.element = DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(placeableMo3825measureBRTryo0, iMax, 2);
                        }
                        int i5 = width;
                        int i6 = iMax;
                        sliderState.updateDimensions$material3(i5, i6);
                        SliderKt$SliderImpl$3$1$$ExternalSyntheticLambda0 sliderKt$SliderImpl$3$1$$ExternalSyntheticLambda0 = new SliderKt$SliderImpl$3$1$$ExternalSyntheticLambda0();
                        sliderKt$SliderImpl$3$1$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo02;
                        sliderKt$SliderImpl$3$1$$ExternalSyntheticLambda0.f$1 = width2;
                        sliderKt$SliderImpl$3$1$$ExternalSyntheticLambda0.f$2 = iM;
                        sliderKt$SliderImpl$3$1$$ExternalSyntheticLambda0.f$3 = placeableMo3825measureBRTryo0;
                        sliderKt$SliderImpl$3$1$$ExternalSyntheticLambda0.f$4 = iRoundToInt;
                        sliderKt$SliderImpl$3$1$$ExternalSyntheticLambda0.f$5 = ref$IntRef;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope, i5, i6, null, sliderKt$SliderImpl$3$1$$ExternalSyntheticLambda0, 4, null);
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
