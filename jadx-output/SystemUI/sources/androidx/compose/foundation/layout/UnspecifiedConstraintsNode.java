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
/* loaded from: classes5.dex */
public final class UnspecifiedConstraintsNode extends Modifier.Node implements LayoutModifierNode {
    public float minHeight;
    public float minWidth;

    /* renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m523getMinHeightD9Ej5fM() {
        return this.minHeight;
    }

    /* renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m524getMinWidthD9Ej5fM() {
        return this.minWidth;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iMaxIntrinsicHeight = intrinsicMeasurable.maxIntrinsicHeight(i);
        int iMo233roundToPx0680j_4 = !Float.isNaN(this.minHeight) ? intrinsicMeasureScope.mo233roundToPx0680j_4(this.minHeight) : 0;
        return iMaxIntrinsicHeight < iMo233roundToPx0680j_4 ? iMo233roundToPx0680j_4 : iMaxIntrinsicHeight;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iMaxIntrinsicWidth = intrinsicMeasurable.maxIntrinsicWidth(i);
        int iMo233roundToPx0680j_4 = !Float.isNaN(this.minWidth) ? intrinsicMeasureScope.mo233roundToPx0680j_4(this.minWidth) : 0;
        return iMaxIntrinsicWidth < iMo233roundToPx0680j_4 ? iMo233roundToPx0680j_4 : iMaxIntrinsicWidth;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM4500getMinWidthimpl;
        int iM4499getMinHeightimpl;
        if (Float.isNaN(this.minWidth) || Constraints.m4500getMinWidthimpl(j) != 0) {
            iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
        } else {
            int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(this.minWidth);
            iM4500getMinWidthimpl = Constraints.m4498getMaxWidthimpl(j);
            if (iMo233roundToPx0680j_4 < 0) {
                iMo233roundToPx0680j_4 = 0;
            }
            if (iMo233roundToPx0680j_4 <= iM4500getMinWidthimpl) {
                iM4500getMinWidthimpl = iMo233roundToPx0680j_4;
            }
        }
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        if (Float.isNaN(this.minHeight) || Constraints.m4499getMinHeightimpl(j) != 0) {
            iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
        } else {
            int iMo233roundToPx0680j_42 = measureScope.mo233roundToPx0680j_4(this.minHeight);
            iM4499getMinHeightimpl = Constraints.m4497getMaxHeightimpl(j);
            int i = iMo233roundToPx0680j_42 >= 0 ? iMo233roundToPx0680j_42 : 0;
            if (i <= iM4499getMinHeightimpl) {
                iM4499getMinHeightimpl = i;
            }
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(ConstraintsKt.Constraints(iM4500getMinWidthimpl, iM4498getMaxWidthimpl, iM4499getMinHeightimpl, Constraints.m4497getMaxHeightimpl(j)));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        UnspecifiedConstraintsNode$$ExternalSyntheticLambda0 unspecifiedConstraintsNode$$ExternalSyntheticLambda0 = new UnspecifiedConstraintsNode$$ExternalSyntheticLambda0();
        unspecifiedConstraintsNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, unspecifiedConstraintsNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iMinIntrinsicHeight = intrinsicMeasurable.minIntrinsicHeight(i);
        int iMo233roundToPx0680j_4 = !Float.isNaN(this.minHeight) ? intrinsicMeasureScope.mo233roundToPx0680j_4(this.minHeight) : 0;
        return iMinIntrinsicHeight < iMo233roundToPx0680j_4 ? iMo233roundToPx0680j_4 : iMinIntrinsicHeight;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iMinIntrinsicWidth = intrinsicMeasurable.minIntrinsicWidth(i);
        int iMo233roundToPx0680j_4 = !Float.isNaN(this.minWidth) ? intrinsicMeasureScope.mo233roundToPx0680j_4(this.minWidth) : 0;
        return iMinIntrinsicWidth < iMo233roundToPx0680j_4 ? iMo233roundToPx0680j_4 : iMinIntrinsicWidth;
    }

    /* renamed from: setMinHeight-0680j_4, reason: not valid java name */
    public final void m525setMinHeight0680j_4(float f) {
        this.minHeight = f;
    }

    /* renamed from: setMinWidth-0680j_4, reason: not valid java name */
    public final void m526setMinWidth0680j_4(float f) {
        this.minWidth = f;
    }
}
