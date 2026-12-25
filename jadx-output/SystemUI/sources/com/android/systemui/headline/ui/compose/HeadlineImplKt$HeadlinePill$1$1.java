package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineImplKt$HeadlinePill$1$1 implements MultiContentMeasurePolicy {
    public static final HeadlineImplKt$HeadlinePill$1$1 INSTANCE = new HeadlineImplKt$HeadlinePill$1$1();

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo423measure3p2s80s(MeasureScope measureScope, List list, long j) {
        if (list.size() != 2) {
            Path$$ExternalSyntheticBUOutline0.m$1("The list passed to Layout.contents should have 2 contents");
            return null;
        }
        if (((List) list.get(0)).size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("HeadlinePill.startContent should emit exactly one node");
            return null;
        }
        if (((List) list.get(1)).size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("HeadlinePill.endContent should emit exactly one node");
            return null;
        }
        if (!Constraints.m4494getHasBoundedWidthimpl(j)) {
            Path$$ExternalSyntheticBUOutline0.m$1("HeadlinePill should have a maxWidth");
            return null;
        }
        if (!Constraints.m4493getHasBoundedHeightimpl(j)) {
            Path$$ExternalSyntheticBUOutline0.m$1("HeadlinePill should have a maxHeight");
            return null;
        }
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl(8.0f));
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        int iM4498getMaxWidthimpl = ((Constraints.m4498getMaxWidthimpl(j) - iM4497getMaxHeightimpl) / 2) - iMo233roundToPx0680j_4;
        if (iM4498getMaxWidthimpl < 0) {
            iM4498getMaxWidthimpl = 0;
        }
        long jConstraints$default = ConstraintsKt.Constraints$default(RangesKt___RangesKt.coerceIn(iM4497getMaxHeightimpl - (measureScope.mo233roundToPx0680j_4(HeadlineImplKt.DotIndicatorSize) / 2), 0, iM4498getMaxWidthimpl), iM4498getMaxWidthimpl, 0, iM4497getMaxHeightimpl, 4);
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) ((List) list.get(0)).get(0)).mo3825measureBRTryo0(jConstraints$default);
        Placeable placeableMo3825measureBRTryo02 = ((Measurable) ((List) list.get(1)).get(0)).mo3825measureBRTryo0(jConstraints$default);
        int iMax = (Math.max(placeableMo3825measureBRTryo0.getWidth(), placeableMo3825measureBRTryo02.getWidth()) * 2) + (iMo233roundToPx0680j_4 * 2) + iM4497getMaxHeightimpl;
        HeadlineImplKt$HeadlinePill$1$1$$ExternalSyntheticLambda0 headlineImplKt$HeadlinePill$1$1$$ExternalSyntheticLambda0 = new HeadlineImplKt$HeadlinePill$1$1$$ExternalSyntheticLambda0();
        headlineImplKt$HeadlinePill$1$1$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        headlineImplKt$HeadlinePill$1$1$$ExternalSyntheticLambda0.f$1 = iMo233roundToPx0680j_4;
        headlineImplKt$HeadlinePill$1$1$$ExternalSyntheticLambda0.f$2 = iM4497getMaxHeightimpl;
        headlineImplKt$HeadlinePill$1$1$$ExternalSyntheticLambda0.f$3 = placeableMo3825measureBRTryo02;
        headlineImplKt$HeadlinePill$1$1$$ExternalSyntheticLambda0.f$4 = iMax;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iMax, iM4497getMaxHeightimpl, null, headlineImplKt$HeadlinePill$1$1$$ExternalSyntheticLambda0, 4, null);
    }
}
