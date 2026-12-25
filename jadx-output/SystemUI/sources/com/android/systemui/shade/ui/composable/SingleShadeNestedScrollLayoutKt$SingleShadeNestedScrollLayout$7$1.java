package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1 implements MultiContentMeasurePolicy {
    public /* synthetic */ Function0 $cutoutInsetsProvider;
    public /* synthetic */ MutableIntState $minScrimHeight;
    public /* synthetic */ MutableIntState $overlappableHeaderHeight;
    public /* synthetic */ MutableIntState $scrimHeight$delegate;
    public /* synthetic */ Animatable $scrimOffset;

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
        long jM4510offsetNN6EwU;
        MutableIntState mutableIntState = this.$scrimHeight$delegate;
        if (list.size() != 3) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        if (((List) list.get(0)).size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("headers compose only top-level composable");
            return null;
        }
        if (((List) list.get(1)).size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("headers should compose only top-level composable");
            return null;
        }
        if (((List) list.get(2)).size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("content should compose only top-level composable");
            return null;
        }
        WindowInsets windowInsets = (WindowInsets) this.$cutoutInsetsProvider.invoke();
        long j2 = j & (-8589934589L);
        if (windowInsets == null) {
            jM4510offsetNN6EwU = j2;
        } else {
            jM4510offsetNN6EwU = ConstraintsKt.m4510offsetNN6EwU(-(windowInsets.getLeft(measureScope, measureScope.getLayoutDirection()) + windowInsets.getRight(measureScope, measureScope.getLayoutDirection())), -(windowInsets.getTop(measureScope) + windowInsets.getBottom(measureScope)), j2);
        }
        int left = windowInsets != null ? windowInsets.getLeft(measureScope, measureScope.getLayoutDirection()) : 0;
        int top = windowInsets != null ? windowInsets.getTop(measureScope) : 0;
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) ((List) list.get(0)).get(0)).mo3825measureBRTryo0(jM4510offsetNN6EwU);
        Placeable placeableMo3825measureBRTryo02 = ((Measurable) ((List) list.get(1)).get(0)).mo3825measureBRTryo0(jM4510offsetNN6EwU);
        int iRoundToInt = MathKt.roundToInt(((Number) this.$scrimOffset.getValue()).floatValue()) + placeableMo3825measureBRTryo02.getHeight() + placeableMo3825measureBRTryo0.getHeight() + top;
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j2);
        if (measureScope.isLookingAhead()) {
            ((SnapshotMutableIntStateImpl) mutableIntState).setIntValue(ConstraintsKt.m4508constrainHeightK40F9xA(iM4497getMaxHeightimpl - iRoundToInt, j2));
        }
        Placeable placeableMo3825measureBRTryo03 = ((Measurable) ((List) list.get(2)).get(0)).mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j2, 0, 0, ((SnapshotMutableIntStateImpl) mutableIntState).getIntValue(), ((SnapshotMutableIntStateImpl) mutableIntState).getIntValue(), 3, null));
        ((SnapshotMutableIntStateImpl) this.$overlappableHeaderHeight).setIntValue(placeableMo3825measureBRTryo02.getHeight());
        ((SnapshotMutableIntStateImpl) this.$minScrimHeight).setIntValue(ConstraintsKt.m4508constrainHeightK40F9xA(((iM4497getMaxHeightimpl - top) - placeableMo3825measureBRTryo0.getHeight()) - placeableMo3825measureBRTryo02.getHeight(), j2));
        int iMax = Math.max(placeableMo3825measureBRTryo0.getWidth(), Math.max(placeableMo3825measureBRTryo02.getWidth(), placeableMo3825measureBRTryo03.getWidth()));
        SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0 singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0 = new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0();
        singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0.f$1 = left;
        singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0.f$2 = top;
        singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0.f$3 = placeableMo3825measureBRTryo02;
        singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0.f$4 = placeableMo3825measureBRTryo03;
        singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0.f$5 = iRoundToInt;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iMax, iM4497getMaxHeightimpl, null, singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0, 4, null);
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
