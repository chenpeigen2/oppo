package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface FlowLineMeasurePolicy extends RowColumnMeasurePolicy {
    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* renamed from: createConstraints-xF2OJ5Q */
    default long mo404createConstraintsxF2OJ5Q(int i, int i2, int i3, int i4, boolean z) {
        if (((FlowMeasurePolicy) this).isHorizontal) {
            int i5 = RowKt.$r8$clinit;
            if (!z) {
                return ConstraintsKt.Constraints(i, i3, i2, i4);
            }
            Constraints.Companion.getClass();
            return Constraints.Companion.m4503fitPrioritizingWidthZbe2FdA(i, i3, i2, i4);
        }
        int i6 = ColumnKt.$r8$clinit;
        if (!z) {
            return ConstraintsKt.Constraints(i2, i4, i, i3);
        }
        Constraints.Companion.getClass();
        return Constraints.Companion.m4502fitPrioritizingHeightZbe2FdA(i2, i4, i, i3);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default int crossAxisSize(Placeable placeable) {
        return ((FlowMeasurePolicy) this).isHorizontal ? placeable.getMeasuredHeight() : placeable.getMeasuredWidth();
    }

    CrossAxisAlignment getCrossAxisAlignment();

    default int getCrossAxisPosition(Placeable placeable, int i, LayoutDirection layoutDirection, int i2) {
        CrossAxisAlignment crossAxisAlignment;
        RowColumnParentData rowColumnParentData = RowColumnImplKt.getRowColumnParentData(placeable);
        if (rowColumnParentData == null || (crossAxisAlignment = rowColumnParentData.getCrossAxisAlignment()) == null) {
            crossAxisAlignment = ((FlowMeasurePolicy) this).getCrossAxisAlignment();
        }
        return crossAxisAlignment.align$foundation_layout(i, ((FlowMeasurePolicy) this).crossAxisSize(placeable), layoutDirection, placeable, i2);
    }

    Arrangement.Horizontal getHorizontalArrangement();

    Arrangement.Vertical getVerticalArrangement();

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default int mainAxisSize(Placeable placeable) {
        return ((FlowMeasurePolicy) this).isHorizontal ? placeable.getMeasuredWidth() : placeable.getMeasuredHeight();
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default MeasureResult placeHelper(Placeable[] placeableArr, MeasureScope measureScope, int i, int[] iArr, int i2, int i3, int[] iArr2, int i4, int i5, int i6) {
        FlowLineMeasurePolicy flowLineMeasurePolicy;
        MeasureScope measureScope2;
        int i7;
        boolean z = ((FlowMeasurePolicy) this).isHorizontal;
        if (z) {
            flowLineMeasurePolicy = this;
            measureScope2 = measureScope;
            i7 = i3;
        } else {
            flowLineMeasurePolicy = this;
            measureScope2 = measureScope;
            i7 = i2;
            i2 = i3;
        }
        LayoutDirection layoutDirection = z ? LayoutDirection.Ltr : measureScope2.getLayoutDirection();
        FlowLineMeasurePolicy$$ExternalSyntheticLambda0 flowLineMeasurePolicy$$ExternalSyntheticLambda0 = new FlowLineMeasurePolicy$$ExternalSyntheticLambda0();
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$0 = iArr2;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$1 = i4;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$2 = i5;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$3 = i6;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$4 = placeableArr;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$5 = flowLineMeasurePolicy;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$6 = i3;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$7 = layoutDirection;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$8 = i;
        flowLineMeasurePolicy$$ExternalSyntheticLambda0.f$9 = iArr;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope2, i2, i7, null, flowLineMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default void populateMainAxisPositions(int i, int[] iArr, int[] iArr2, MeasureScope measureScope) {
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) this;
        if (flowMeasurePolicy.isHorizontal) {
            flowMeasurePolicy.getHorizontalArrangement().arrange(measureScope, i, iArr, measureScope.getLayoutDirection(), iArr2);
        } else {
            flowMeasurePolicy.getVerticalArrangement().arrange(measureScope, i, iArr, iArr2);
        }
    }
}
