package androidx.compose.foundation.style;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StyleInnerNode extends Modifier.Node implements LayoutModifierNode {
    private StyleOuterNode outerNode;

    public final StyleOuterNode getOuterNode() {
        return this.outerNode;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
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
        StyleOuterNode styleOuterNode = this.outerNode;
        styleOuterNode.getClass();
        ResolvedStyle resolvedStyleResolveAnimatedStyleFor$foundation = styleOuterNode.resolveAnimatedStyleFor$foundation(1, styleOuterNode._resolved);
        float borderWidth$foundation = resolvedStyleResolveAnimatedStyleFor$foundation.getBorderWidth$foundation() + resolvedStyleResolveAnimatedStyleFor$foundation.getContentPaddingStart$foundation();
        float borderWidth$foundation2 = resolvedStyleResolveAnimatedStyleFor$foundation.getBorderWidth$foundation() + resolvedStyleResolveAnimatedStyleFor$foundation.getContentPaddingEnd$foundation();
        float borderWidth$foundation3 = resolvedStyleResolveAnimatedStyleFor$foundation.getBorderWidth$foundation() + resolvedStyleResolveAnimatedStyleFor$foundation.getContentPaddingTop$foundation();
        float borderWidth$foundation4 = resolvedStyleResolveAnimatedStyleFor$foundation.getBorderWidth$foundation() + resolvedStyleResolveAnimatedStyleFor$foundation.getContentPaddingBottom$foundation();
        int iRound = Math.round(borderWidth$foundation2 + borderWidth$foundation);
        int iRound2 = Math.round(borderWidth$foundation4 + borderWidth$foundation3);
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(-iRound, -iRound2, j));
        int iM4509constrainWidthK40F9xA = ConstraintsKt.m4509constrainWidthK40F9xA(placeableMo3825measureBRTryo0.getWidth() + iRound, j);
        int iM4508constrainHeightK40F9xA = ConstraintsKt.m4508constrainHeightK40F9xA(placeableMo3825measureBRTryo0.getHeight() + iRound2, j);
        StyleInnerNode$$ExternalSyntheticLambda0 styleInnerNode$$ExternalSyntheticLambda0 = new StyleInnerNode$$ExternalSyntheticLambda0();
        styleInnerNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        styleInnerNode$$ExternalSyntheticLambda0.f$1 = borderWidth$foundation;
        styleInnerNode$$ExternalSyntheticLambda0.f$2 = borderWidth$foundation3;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4509constrainWidthK40F9xA, iM4508constrainHeightK40F9xA, null, styleInnerNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        StyleOuterNode styleOuterNode = (StyleOuterNode) TraversableNodeKt.findNearestAncestor(this, StyleModifierKt.OuterNodeKey);
        styleOuterNode.setInnerNode$foundation(this);
        this.outerNode = styleOuterNode;
        styleOuterNode.resolveStyleAndInvalidate(true);
    }

    public final void setOuterNode(StyleOuterNode styleOuterNode) {
        this.outerNode = styleOuterNode;
    }
}
