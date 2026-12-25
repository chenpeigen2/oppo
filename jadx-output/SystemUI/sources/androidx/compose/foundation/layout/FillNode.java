package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FillNode extends Modifier.Node implements LayoutModifierNode {
    private Direction direction;
    public float fraction;

    public FillNode(Direction direction, float f) {
        this.direction = direction;
        this.fraction = f;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public final float getFraction() {
        return this.fraction;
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
        int iM4500getMinWidthimpl;
        int iM4498getMaxWidthimpl;
        int iM4497getMaxHeightimpl;
        int i;
        if (!Constraints.m4494getHasBoundedWidthimpl(j) || this.direction == Direction.Vertical) {
            iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
            iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        } else {
            int iRound = Math.round(Constraints.m4498getMaxWidthimpl(j) * this.fraction);
            int iM4500getMinWidthimpl2 = Constraints.m4500getMinWidthimpl(j);
            iM4500getMinWidthimpl = Constraints.m4498getMaxWidthimpl(j);
            if (iRound < iM4500getMinWidthimpl2) {
                iRound = iM4500getMinWidthimpl2;
            }
            if (iRound <= iM4500getMinWidthimpl) {
                iM4500getMinWidthimpl = iRound;
            }
            iM4498getMaxWidthimpl = iM4500getMinWidthimpl;
        }
        if (!Constraints.m4493getHasBoundedHeightimpl(j) || this.direction == Direction.Horizontal) {
            int iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
            int iM4497getMaxHeightimpl2 = Constraints.m4497getMaxHeightimpl(j);
            iM4497getMaxHeightimpl = iM4499getMinHeightimpl;
            i = iM4497getMaxHeightimpl2;
        } else {
            int iRound2 = Math.round(Constraints.m4497getMaxHeightimpl(j) * this.fraction);
            int iM4499getMinHeightimpl2 = Constraints.m4499getMinHeightimpl(j);
            iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
            if (iRound2 < iM4499getMinHeightimpl2) {
                iRound2 = iM4499getMinHeightimpl2;
            }
            if (iRound2 <= iM4497getMaxHeightimpl) {
                iM4497getMaxHeightimpl = iRound2;
            }
            i = iM4497getMaxHeightimpl;
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(ConstraintsKt.Constraints(iM4500getMinWidthimpl, iM4498getMaxWidthimpl, iM4497getMaxHeightimpl, i));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        FillNode$$ExternalSyntheticLambda0 fillNode$$ExternalSyntheticLambda0 = new FillNode$$ExternalSyntheticLambda0();
        fillNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, fillNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final void setDirection(Direction direction) {
        this.direction = direction;
    }

    public final void setFraction(float f) {
        this.fraction = f;
    }
}
