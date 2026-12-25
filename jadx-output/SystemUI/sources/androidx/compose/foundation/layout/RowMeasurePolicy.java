package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RowMeasurePolicy implements MeasurePolicy, RowColumnMeasurePolicy {
    private final Arrangement.Horizontal horizontalArrangement;
    private final Alignment.Vertical verticalAlignment;

    public static Unit $r8$lambda$5cIeHBkIiyb_urmhYnHkpCYtFPs(Placeable[] placeableArr, RowMeasurePolicy rowMeasurePolicy, int i, int i2, int[] iArr, Placeable.PlacementScope placementScope) {
        int i3;
        int i4;
        int iAlign;
        int length = placeableArr.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            Placeable placeable = placeableArr[i5];
            int i7 = i6 + 1;
            placeable.getClass();
            RowColumnParentData rowColumnParentData = RowColumnImplKt.getRowColumnParentData(placeable);
            CrossAxisAlignment crossAxisAlignment = rowColumnParentData != null ? rowColumnParentData.getCrossAxisAlignment() : null;
            if (crossAxisAlignment != null) {
                i3 = i;
                i4 = i2;
                iAlign = crossAxisAlignment.align$foundation_layout(i3, rowMeasurePolicy.crossAxisSize(placeable), LayoutDirection.Ltr, placeable, i4);
            } else {
                i3 = i;
                i4 = i2;
                iAlign = rowMeasurePolicy.verticalAlignment.align(rowMeasurePolicy.crossAxisSize(placeable), i3);
            }
            placementScope.place(placeable, iArr[i6], iAlign, 0.0f);
            i5++;
            i = i3;
            i2 = i4;
            i6 = i7;
        }
        return Unit.INSTANCE;
    }

    public RowMeasurePolicy(Arrangement.Horizontal horizontal, Alignment.Vertical vertical) {
        this.horizontalArrangement = horizontal;
        this.verticalAlignment = vertical;
    }

    public final RowMeasurePolicy copy(Arrangement.Horizontal horizontal, Alignment.Vertical vertical) {
        return new RowMeasurePolicy(horizontal, vertical);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* renamed from: createConstraints-xF2OJ5Q */
    public final long mo404createConstraintsxF2OJ5Q(int i, int i2, int i3, int i4, boolean z) {
        int i5 = RowKt.$r8$clinit;
        if (!z) {
            return ConstraintsKt.Constraints(i, i3, i2, i4);
        }
        Constraints.Companion.getClass();
        return Constraints.Companion.m4503fitPrioritizingWidthZbe2FdA(i, i3, i2, i4);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public int crossAxisSize(Placeable placeable) {
        return placeable.getHeight();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RowMeasurePolicy)) {
            return false;
        }
        RowMeasurePolicy rowMeasurePolicy = (RowMeasurePolicy) obj;
        return Intrinsics.areEqual(this.horizontalArrangement, rowMeasurePolicy.horizontalArrangement) && Intrinsics.areEqual(this.verticalAlignment, rowMeasurePolicy.verticalAlignment);
    }

    public final int hashCode() {
        return this.verticalAlignment.hashCode() + (this.horizontalArrangement.hashCode() * 31);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public int mainAxisSize(Placeable placeable) {
        return placeable.getWidth();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return IntrinsicMeasureBlocks.INSTANCE.HorizontalMaxHeight(list, i, intrinsicMeasureScope.mo233roundToPx0680j_4(this.horizontalArrangement.mo390getSpacingD9Ej5fM()));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return IntrinsicMeasureBlocks.INSTANCE.HorizontalMaxWidth(list, i, intrinsicMeasureScope.mo233roundToPx0680j_4(this.horizontalArrangement.mo390getSpacingD9Ej5fM()));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        return RowColumnMeasurePolicyKt.measure(this, Constraints.m4500getMinWidthimpl(j), Constraints.m4499getMinHeightimpl(j), Constraints.m4498getMaxWidthimpl(j), Constraints.m4497getMaxHeightimpl(j), measureScope.mo233roundToPx0680j_4(this.horizontalArrangement.mo390getSpacingD9Ej5fM()), measureScope, list, new Placeable[list.size()], 0, list.size(), null, 0);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return IntrinsicMeasureBlocks.INSTANCE.HorizontalMinHeight(list, i, intrinsicMeasureScope.mo233roundToPx0680j_4(this.horizontalArrangement.mo390getSpacingD9Ej5fM()));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return IntrinsicMeasureBlocks.INSTANCE.HorizontalMinWidth(list, i, intrinsicMeasureScope.mo233roundToPx0680j_4(this.horizontalArrangement.mo390getSpacingD9Ej5fM()));
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public MeasureResult placeHelper(Placeable[] placeableArr, MeasureScope measureScope, int i, int[] iArr, int i2, int i3, int[] iArr2, int i4, int i5, int i6) {
        RowMeasurePolicy$$ExternalSyntheticLambda0 rowMeasurePolicy$$ExternalSyntheticLambda0 = new RowMeasurePolicy$$ExternalSyntheticLambda0();
        rowMeasurePolicy$$ExternalSyntheticLambda0.f$0 = placeableArr;
        rowMeasurePolicy$$ExternalSyntheticLambda0.f$1 = this;
        rowMeasurePolicy$$ExternalSyntheticLambda0.f$2 = i3;
        rowMeasurePolicy$$ExternalSyntheticLambda0.f$3 = i;
        rowMeasurePolicy$$ExternalSyntheticLambda0.f$4 = iArr;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i2, i3, null, rowMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public void populateMainAxisPositions(int i, int[] iArr, int[] iArr2, MeasureScope measureScope) {
        this.horizontalArrangement.arrange(measureScope, i, iArr, measureScope.getLayoutDirection(), iArr2);
    }

    public String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.horizontalArrangement + ", verticalAlignment=" + this.verticalAlignment + ')';
    }
}
