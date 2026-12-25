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
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WrapContentNode extends Modifier.Node implements LayoutModifierNode {
    private Function2 alignmentCallback;
    private Direction direction;
    public boolean unbounded;

    public static Unit $r8$lambda$FTLYszfu3H438hjKwQ04r1b4PgU(WrapContentNode wrapContentNode, int i, Placeable placeable, int i2, MeasureScope measureScope, Placeable.PlacementScope placementScope) {
        placementScope.m3854place70tqf50(placeable, ((IntOffset) wrapContentNode.alignmentCallback.invoke(IntSize.m4573boximpl(((i - placeable.getWidth()) << 32) | ((i2 - placeable.getHeight()) & 4294967295L)), measureScope.getLayoutDirection())).packedValue, 0.0f);
        return Unit.INSTANCE;
    }

    public WrapContentNode(Direction direction, boolean z, Function2 function2) {
        this.direction = direction;
        this.unbounded = z;
        this.alignmentCallback = function2;
    }

    public final Function2 getAlignmentCallback() {
        return this.alignmentCallback;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public final boolean getUnbounded() {
        return this.unbounded;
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
        Direction direction = this.direction;
        Direction direction2 = Direction.Vertical;
        int iM4500getMinWidthimpl = direction != direction2 ? 0 : Constraints.m4500getMinWidthimpl(j);
        Direction direction3 = this.direction;
        Direction direction4 = Direction.Horizontal;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(ConstraintsKt.Constraints(iM4500getMinWidthimpl, (this.direction == direction2 || !this.unbounded) ? Constraints.m4498getMaxWidthimpl(j) : Integer.MAX_VALUE, direction3 == direction4 ? Constraints.m4499getMinHeightimpl(j) : 0, (this.direction == direction4 || !this.unbounded) ? Constraints.m4497getMaxHeightimpl(j) : Integer.MAX_VALUE));
        int iCoerceIn = RangesKt___RangesKt.coerceIn(placeableMo3825measureBRTryo0.getWidth(), Constraints.m4500getMinWidthimpl(j), Constraints.m4498getMaxWidthimpl(j));
        int iCoerceIn2 = RangesKt___RangesKt.coerceIn(placeableMo3825measureBRTryo0.getHeight(), Constraints.m4499getMinHeightimpl(j), Constraints.m4497getMaxHeightimpl(j));
        WrapContentNode$$ExternalSyntheticLambda0 wrapContentNode$$ExternalSyntheticLambda0 = new WrapContentNode$$ExternalSyntheticLambda0();
        wrapContentNode$$ExternalSyntheticLambda0.f$0 = this;
        wrapContentNode$$ExternalSyntheticLambda0.f$1 = iCoerceIn;
        wrapContentNode$$ExternalSyntheticLambda0.f$2 = placeableMo3825measureBRTryo0;
        wrapContentNode$$ExternalSyntheticLambda0.f$3 = iCoerceIn2;
        wrapContentNode$$ExternalSyntheticLambda0.f$4 = measureScope;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iCoerceIn, iCoerceIn2, null, wrapContentNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final void setAlignmentCallback(Function2 function2) {
        this.alignmentCallback = function2;
    }

    public final void setDirection(Direction direction) {
        this.direction = direction;
    }

    public final void setUnbounded(boolean z) {
        this.unbounded = z;
    }
}
