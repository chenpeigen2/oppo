package androidx.compose.material3;

import androidx.compose.material3.FloatingToolbarVerticalFabPosition;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FloatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1 implements MeasurePolicy {
    public /* synthetic */ float $collapsedShadowElevation;
    public /* synthetic */ State $expandedProgress;
    public /* synthetic */ float $expandedShadowElevation;
    public /* synthetic */ int $fabPosition;
    public /* synthetic */ Shape $toolbarShape;
    public /* synthetic */ float $toolbarToFabGap;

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
        int i = this.$fabPosition;
        Measurable measurable = (Measurable) list.get(0);
        Measurable measurable2 = (Measurable) list.get(1);
        FloatingToolbarDefaults floatingToolbarDefaults = FloatingToolbarDefaults.INSTANCE;
        ClosedRange fabSizeRange$material3 = floatingToolbarDefaults.getFabSizeRange$material3();
        State state = this.$expandedProgress;
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(DpKt.m4524lerpMdfbLM(((Dp) fabSizeRange$material3.getStart()).value, ((Dp) fabSizeRange$material3.getEndInclusive()).value, 1.0f - ((Number) state.getValue()).floatValue()));
        Placeable placeableMo3825measureBRTryo0 = measurable2.mo3825measureBRTryo0(Constraints.m4490copyZbe2FdA(iMo233roundToPx0680j_4, iMo233roundToPx0680j_4, iMo233roundToPx0680j_4, iMo233roundToPx0680j_4));
        int iMaxIntrinsicHeight = measurable.maxIntrinsicHeight(measureScope.mo233roundToPx0680j_4(floatingToolbarDefaults.m1296getContainerSizeD9Ej5fM()));
        float fFloatValue = ((Number) state.getValue()).floatValue() * iMaxIntrinsicHeight;
        if (fFloatValue < 0.0f) {
            fFloatValue = 0.0f;
        }
        Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, RangesKt___RangesKt.coerceIn(measureScope.mo233roundToPx0680j_4(floatingToolbarDefaults.m1296getContainerSizeD9Ej5fM()), 0, Constraints.m4500getMinWidthimpl(j)), 0, 0, RangesKt___RangesKt.coerceIn((int) fFloatValue, 0, Constraints.m4497getMaxHeightimpl(j)), 6, null));
        int iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
        int iMo233roundToPx0680j_42 = measureScope.mo233roundToPx0680j_4(((Dp) floatingToolbarDefaults.getFabSizeRange$material3().getStart()).value) + measureScope.mo233roundToPx0680j_4(this.$toolbarToFabGap) + iMaxIntrinsicHeight;
        int width = (iM4500getMinWidthimpl - placeableMo3825measureBRTryo02.getWidth()) / 2;
        int width2 = (iM4500getMinWidthimpl - placeableMo3825measureBRTryo0.getWidth()) / 2;
        FloatingToolbarVerticalFabPosition.Companion companion = FloatingToolbarVerticalFabPosition.Companion;
        int height = i == companion.m1327getBottomdDJPGzU() ? iMo233roundToPx0680j_42 - placeableMo3825measureBRTryo0.getHeight() : 0;
        int height2 = i == companion.m1327getBottomdDJPGzU() ? iMaxIntrinsicHeight - placeableMo3825measureBRTryo02.getHeight() : iMo233roundToPx0680j_42 - iMaxIntrinsicHeight;
        float f = this.$collapsedShadowElevation;
        float f2 = this.$expandedShadowElevation;
        Shape shape = this.$toolbarShape;
        FloatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0 floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0 = new FloatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0(0);
        floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0.f$0 = f;
        floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0.f$1 = f2;
        floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0.f$2 = state;
        floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0.f$3 = placeableMo3825measureBRTryo02;
        floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0.f$4 = width;
        floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0.f$5 = height2;
        floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0.f$6 = placeableMo3825measureBRTryo0;
        floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0.f$7 = width2;
        floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0.f$8 = height;
        floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0.f$9 = shape;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4500getMinWidthimpl, iMo233roundToPx0680j_42, null, floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0, 4, null);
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
