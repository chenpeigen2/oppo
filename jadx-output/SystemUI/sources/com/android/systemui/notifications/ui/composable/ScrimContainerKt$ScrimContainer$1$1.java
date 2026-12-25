package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScrimContainerKt$ScrimContainer$1$1 implements MultiContentMeasurePolicy {
    public /* synthetic */ float $backgroundHeightDp;
    public /* synthetic */ Density $density;
    public /* synthetic */ boolean $shouldBackgroundFillMaxHeight;

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo423measure3p2s80s(MeasureScope measureScope, List list, long j) {
        Placeable placeableMo3825measureBRTryo0;
        Placeable placeableMo3825measureBRTryo02;
        List list2 = (List) list.get(0);
        List list3 = (List) list.get(1);
        if (list2.size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("background slot must have exactly one child");
            return null;
        }
        if (list3.size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("content slot must have exactly one child");
            return null;
        }
        Measurable measurable = (Measurable) list2.get(0);
        Measurable measurable2 = (Measurable) list3.get(0);
        if (this.$shouldBackgroundFillMaxHeight) {
            Constraints.Companion companion = Constraints.Companion;
            int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
            int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
            companion.getClass();
            placeableMo3825measureBRTryo0 = measurable2.mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(iM4498getMaxWidthimpl, iM4497getMaxHeightimpl));
            placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(Constraints.m4498getMaxWidthimpl(j), this.$density.mo233roundToPx0680j_4(this.$backgroundHeightDp)));
        } else {
            placeableMo3825measureBRTryo0 = measurable2.mo3825measureBRTryo0(j);
            Constraints.Companion companion2 = Constraints.Companion;
            int width = placeableMo3825measureBRTryo0.getWidth();
            int height = placeableMo3825measureBRTryo0.getHeight();
            companion2.getClass();
            placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(width, height));
        }
        int width2 = placeableMo3825measureBRTryo0.getWidth();
        int height2 = placeableMo3825measureBRTryo0.getHeight();
        ScrimContainerKt$ScrimContainer$1$1$$ExternalSyntheticLambda0 scrimContainerKt$ScrimContainer$1$1$$ExternalSyntheticLambda0 = new ScrimContainerKt$ScrimContainer$1$1$$ExternalSyntheticLambda0();
        scrimContainerKt$ScrimContainer$1$1$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo02;
        scrimContainerKt$ScrimContainer$1$1$$ExternalSyntheticLambda0.f$1 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width2, height2, null, scrimContainerKt$ScrimContainer$1$1$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }
}
