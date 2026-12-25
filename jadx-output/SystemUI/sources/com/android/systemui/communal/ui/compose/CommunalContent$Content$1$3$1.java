package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntRect;
import com.android.systemui.keyguard.ui.composable.elements.LockIconAlignmentLines;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalContent$Content$1$3$1 implements MeasurePolicy {
    public /* synthetic */ boolean $showLockIconAndChargingStatus;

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
        IntRect intRect;
        Measurable measurable = (Measurable) list.get(0);
        boolean z = this.$showLockIconAndChargingStatus;
        Measurable measurable2 = z ? (Measurable) list.get(1) : null;
        Measurable measurable3 = z ? (Measurable) list.get(2) : null;
        long jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        Placeable placeableMo3825measureBRTryo0 = measurable2 != null ? measurable2.mo3825measureBRTryo0(jM4491copyZbe2FdA$default) : null;
        if (placeableMo3825measureBRTryo0 == null) {
            intRect = null;
        } else {
            LockIconAlignmentLines lockIconAlignmentLines = LockIconAlignmentLines.INSTANCE;
            intRect = new IntRect(placeableMo3825measureBRTryo0.get(lockIconAlignmentLines.getLeft()), placeableMo3825measureBRTryo0.get(lockIconAlignmentLines.getTop()), placeableMo3825measureBRTryo0.get(lockIconAlignmentLines.getRight()), placeableMo3825measureBRTryo0.get(lockIconAlignmentLines.getBottom()));
        }
        Placeable placeableMo3825measureBRTryo02 = measurable3 != null ? measurable3.mo3825measureBRTryo0(jM4491copyZbe2FdA$default) : null;
        int iM4497getMaxHeightimpl = intRect != null ? Constraints.m4497getMaxHeightimpl(j) - intRect.getTop() : 0;
        Placeable placeableMo3825measureBRTryo03 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(jM4491copyZbe2FdA$default, 0, 0, 0, Constraints.m4497getMaxHeightimpl(j) - (iM4497getMaxHeightimpl * 2), 7, null));
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        int iM4497getMaxHeightimpl2 = Constraints.m4497getMaxHeightimpl(j);
        CommunalContent$Content$1$3$1$$ExternalSyntheticLambda0 communalContent$Content$1$3$1$$ExternalSyntheticLambda0 = new CommunalContent$Content$1$3$1$$ExternalSyntheticLambda0();
        communalContent$Content$1$3$1$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo03;
        communalContent$Content$1$3$1$$ExternalSyntheticLambda0.f$1 = iM4497getMaxHeightimpl;
        communalContent$Content$1$3$1$$ExternalSyntheticLambda0.f$2 = intRect;
        communalContent$Content$1$3$1$$ExternalSyntheticLambda0.f$3 = placeableMo3825measureBRTryo0;
        communalContent$Content$1$3$1$$ExternalSyntheticLambda0.f$4 = placeableMo3825measureBRTryo02;
        communalContent$Content$1$3$1$$ExternalSyntheticLambda0.f$5 = j;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iM4497getMaxHeightimpl2, null, communalContent$Content$1$3$1$$ExternalSyntheticLambda0, 4, null);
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
