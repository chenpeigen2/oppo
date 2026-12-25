package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RecalculateWindowInsetsModifierNode extends InsetsConsumingModifierNode implements LayoutModifierNode {
    private final ValueInsets insets = new ValueInsets(new InsetsValues(0, 0, 0, 0), "reset");

    public static Unit $r8$lambda$SYfJaGS12uQWbKCznS1jjGwh9pA(RecalculateWindowInsetsModifierNode recalculateWindowInsetsModifierNode, Measurable measurable, int i, int i2, Placeable.PlacementScope placementScope) {
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        if (coordinates != null) {
            long jPositionInRoot = LayoutCoordinatesKt.positionInRoot(coordinates);
            long jMo3828getSizeYbymL2g = coordinates.mo3828getSizeYbymL2g();
            long jMo3831localToRootMKHz9U = coordinates.mo3831localToRootMKHz9U((Float.floatToRawIntBits((int) (jMo3828getSizeYbymL2g & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (jMo3828getSizeYbymL2g >> 32)) << 32));
            long jMo3828getSizeYbymL2g2 = LayoutCoordinatesKt.findRootCoordinates(coordinates).mo3828getSizeYbymL2g();
            int iRound = Math.round(Float.intBitsToFloat((int) (jPositionInRoot >> 32)));
            int iRound2 = Math.round(Float.intBitsToFloat((int) (jPositionInRoot & 4294967295L)));
            int iRound3 = ((int) (jMo3828getSizeYbymL2g2 >> 32)) - Math.round(Float.intBitsToFloat((int) (jMo3831localToRootMKHz9U >> 32)));
            int iRound4 = ((int) (jMo3828getSizeYbymL2g2 & 4294967295L)) - Math.round(Float.intBitsToFloat((int) (jMo3831localToRootMKHz9U & 4294967295L)));
            InsetsValues value$foundation_layout = recalculateWindowInsetsModifierNode.insets.getValue$foundation_layout();
            if (value$foundation_layout.getLeft() != iRound || value$foundation_layout.getTop() != iRound2 || value$foundation_layout.getRight() != iRound3 || value$foundation_layout.getBottom() != iRound4) {
                recalculateWindowInsetsModifierNode.insets.setValue$foundation_layout(new InsetsValues(iRound, iRound2, iRound3, iRound4));
                recalculateWindowInsetsModifierNode.insetsInvalidated();
            }
        }
        Constraints.Companion.getClass();
        placementScope.place(measurable.mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(i, i2)), 0, 0, 0.0f);
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.layout.InsetsConsumingModifierNode
    public WindowInsets calculateInsets(WindowInsets windowInsets) {
        return this.insets.getValue$foundation_layout().getLeft() == -1 ? windowInsets : this.insets;
    }

    public final ValueInsets getInsets() {
        return this.insets;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        if (Constraints.m4496getHasFixedWidthimpl(j) && Constraints.m4495getHasFixedHeightimpl(j)) {
            int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
            int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
            RecalculateWindowInsetsModifierNode$$ExternalSyntheticLambda1 recalculateWindowInsetsModifierNode$$ExternalSyntheticLambda1 = new RecalculateWindowInsetsModifierNode$$ExternalSyntheticLambda1();
            recalculateWindowInsetsModifierNode$$ExternalSyntheticLambda1.f$0 = this;
            recalculateWindowInsetsModifierNode$$ExternalSyntheticLambda1.f$1 = measurable;
            recalculateWindowInsetsModifierNode$$ExternalSyntheticLambda1.f$2 = iM4498getMaxWidthimpl;
            recalculateWindowInsetsModifierNode$$ExternalSyntheticLambda1.f$3 = iM4497getMaxHeightimpl;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iM4497getMaxHeightimpl, null, recalculateWindowInsetsModifierNode$$ExternalSyntheticLambda1, 4, null);
        }
        if (this.insets.getValue$foundation_layout().getLeft() != -1) {
            this.insets.setValue$foundation_layout(new InsetsValues(-1, -1, -1, -1));
            insetsInvalidated();
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        RecalculateWindowInsetsModifierNode$$ExternalSyntheticLambda0 recalculateWindowInsetsModifierNode$$ExternalSyntheticLambda0 = new RecalculateWindowInsetsModifierNode$$ExternalSyntheticLambda0();
        recalculateWindowInsetsModifierNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, recalculateWindowInsetsModifierNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.minIntrinsicWidth(i);
    }
}
