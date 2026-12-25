package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class OrientationIndependentConstraints {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m444constructorimpl(long j, LayoutOrientation layoutOrientation) {
        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
        return ConstraintsKt.Constraints(layoutOrientation == layoutOrientation2 ? Constraints.m4500getMinWidthimpl(j) : Constraints.m4499getMinHeightimpl(j), layoutOrientation == layoutOrientation2 ? Constraints.m4498getMaxWidthimpl(j) : Constraints.m4497getMaxHeightimpl(j), layoutOrientation == layoutOrientation2 ? Constraints.m4499getMinHeightimpl(j) : Constraints.m4500getMinWidthimpl(j), layoutOrientation == layoutOrientation2 ? Constraints.m4497getMaxHeightimpl(j) : Constraints.m4498getMaxWidthimpl(j));
    }

    /* renamed from: maxHeight-impl, reason: not valid java name */
    public static final int m446maxHeightimpl(long j, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? Constraints.m4497getMaxHeightimpl(j) : Constraints.m4498getMaxWidthimpl(j);
    }

    /* renamed from: maxWidth-impl, reason: not valid java name */
    public static final int m447maxWidthimpl(long j, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? Constraints.m4498getMaxWidthimpl(j) : Constraints.m4497getMaxHeightimpl(j);
    }

    /* renamed from: toBoxConstraints-OenEA2s, reason: not valid java name */
    public static final long m448toBoxConstraintsOenEA2s(long j, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? ConstraintsKt.Constraints(Constraints.m4500getMinWidthimpl(j), Constraints.m4498getMaxWidthimpl(j), Constraints.m4499getMinHeightimpl(j), Constraints.m4497getMaxHeightimpl(j)) : ConstraintsKt.Constraints(Constraints.m4499getMinHeightimpl(j), Constraints.m4497getMaxHeightimpl(j), Constraints.m4500getMinWidthimpl(j), Constraints.m4498getMaxWidthimpl(j));
    }
}
