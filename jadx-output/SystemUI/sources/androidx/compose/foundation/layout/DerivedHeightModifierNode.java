package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DerivedHeightModifierNode extends InsetsConsumingModifierNode implements LayoutModifierNode {
    private WindowInsetsHeightCalculator heightCalc;
    private WindowInsets heightInsets = WindowInsetsKt.WindowInsets();
    private WindowInsets insets;

    public DerivedHeightModifierNode(WindowInsets windowInsets, WindowInsetsHeightCalculator windowInsetsHeightCalculator) {
        this.insets = windowInsets;
        this.heightCalc = windowInsetsHeightCalculator;
    }

    @Override // androidx.compose.foundation.layout.InsetsConsumingModifierNode
    public WindowInsets calculateInsets(WindowInsets windowInsets) {
        return windowInsets;
    }

    @Override // androidx.compose.foundation.layout.InsetsConsumingModifierNode
    public final void insetsInvalidated() {
        this.heightInsets = WindowInsetsKt.exclude(this.insets, getAncestorConsumedInsets());
        super.insetsInvalidated();
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iCalculate = this.heightCalc.calculate(this.heightInsets, measureScope);
        if (iCalculate == 0) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, new DerivedHeightModifierNode$$ExternalSyntheticLambda0(), 4, null);
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, iCalculate, iCalculate, 3, null));
        int width = placeableMo3825measureBRTryo0.getWidth();
        DerivedHeightModifierNode$$ExternalSyntheticLambda1 derivedHeightModifierNode$$ExternalSyntheticLambda1 = new DerivedHeightModifierNode$$ExternalSyntheticLambda1();
        derivedHeightModifierNode$$ExternalSyntheticLambda1.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, iCalculate, null, derivedHeightModifierNode$$ExternalSyntheticLambda1, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final void update(WindowInsets windowInsets, WindowInsetsHeightCalculator windowInsetsHeightCalculator) {
        if (Intrinsics.areEqual(this.insets, windowInsets) && windowInsetsHeightCalculator == this.heightCalc) {
            return;
        }
        this.insets = windowInsets;
        this.heightCalc = windowInsetsHeightCalculator;
        this.heightInsets = WindowInsetsKt.exclude(windowInsets, getAncestorConsumedInsets());
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }
}
