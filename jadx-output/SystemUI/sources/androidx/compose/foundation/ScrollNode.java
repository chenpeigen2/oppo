package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ScrollNode extends Modifier.Node implements LayoutModifierNode, SemanticsModifierNode {
    public boolean isVertical;
    public boolean reverseScrolling;
    private ScrollState state;

    public static Unit $r8$lambda$878m7pn3tP5JRA4pJd8lrQToJYQ(ScrollNode scrollNode, int i, Placeable placeable, Placeable.PlacementScope placementScope) {
        int value = scrollNode.state.getValue();
        if (value < 0) {
            value = 0;
        }
        if (value > i) {
            value = i;
        }
        int i2 = scrollNode.reverseScrolling ? value - i : -value;
        boolean z = scrollNode.isVertical;
        int i3 = z ? 0 : i2;
        int i4 = z ? i2 : 0;
        ScrollNode$$ExternalSyntheticLambda3 scrollNode$$ExternalSyntheticLambda3 = new ScrollNode$$ExternalSyntheticLambda3();
        scrollNode$$ExternalSyntheticLambda3.f$0 = placeable;
        scrollNode$$ExternalSyntheticLambda3.f$1 = i3;
        scrollNode$$ExternalSyntheticLambda3.f$2 = i4;
        VarHandle.storeStoreFence();
        placementScope.withMotionFrameOfReferencePlacement(scrollNode$$ExternalSyntheticLambda3);
        return Unit.INSTANCE;
    }

    public ScrollNode(ScrollState scrollState, boolean z, boolean z2) {
        this.state = scrollState;
        this.reverseScrolling = z;
        this.isVertical = z2;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.setTraversalGroup(semanticsPropertyReceiver, true);
        ScrollNode$$ExternalSyntheticLambda1 scrollNode$$ExternalSyntheticLambda1 = new ScrollNode$$ExternalSyntheticLambda1(0);
        scrollNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ScrollNode$$ExternalSyntheticLambda1 scrollNode$$ExternalSyntheticLambda12 = new ScrollNode$$ExternalSyntheticLambda1(1);
        scrollNode$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        ScrollAxisRange scrollAxisRange = new ScrollAxisRange(scrollNode$$ExternalSyntheticLambda1, scrollNode$$ExternalSyntheticLambda12, this.reverseScrolling);
        if (this.isVertical) {
            SemanticsPropertiesKt.setVerticalScrollAxisRange(semanticsPropertyReceiver, scrollAxisRange);
        } else {
            SemanticsPropertiesKt.setHorizontalScrollAxisRange(semanticsPropertyReceiver, scrollAxisRange);
        }
    }

    public final boolean getReverseScrolling() {
        return this.reverseScrolling;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldMergeDescendantSemantics() {
        return super.getShouldMergeDescendantSemantics();
    }

    public final ScrollState getState() {
        return this.state;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!this.isVertical) {
            i = Integer.MAX_VALUE;
        }
        return intrinsicMeasurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (this.isVertical) {
            i = Integer.MAX_VALUE;
        }
        return intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        CheckScrollableContainerConstraintsKt.m157checkScrollableContainerConstraintsK40F9xA(j, this.isVertical ? Orientation.Vertical : Orientation.Horizontal);
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, this.isVertical ? Constraints.m4498getMaxWidthimpl(j) : Integer.MAX_VALUE, 0, this.isVertical ? Integer.MAX_VALUE : Constraints.m4497getMaxHeightimpl(j), 5, null));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        int i = width > iM4498getMaxWidthimpl ? iM4498getMaxWidthimpl : width;
        int height = placeableMo3825measureBRTryo0.getHeight();
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        int i2 = height > iM4497getMaxHeightimpl ? iM4497getMaxHeightimpl : height;
        int height2 = placeableMo3825measureBRTryo0.getHeight() - i2;
        int width2 = placeableMo3825measureBRTryo0.getWidth() - i;
        if (!this.isVertical) {
            height2 = width2;
        }
        this.state.setMaxValue$foundation(height2);
        this.state.setViewportSize$foundation(this.isVertical ? i2 : i);
        this.state.setContentSize$foundation(this.isVertical ? placeableMo3825measureBRTryo0.getHeight() : placeableMo3825measureBRTryo0.getWidth());
        ScrollNode$$ExternalSyntheticLambda0 scrollNode$$ExternalSyntheticLambda0 = new ScrollNode$$ExternalSyntheticLambda0();
        scrollNode$$ExternalSyntheticLambda0.f$0 = this;
        scrollNode$$ExternalSyntheticLambda0.f$1 = height2;
        scrollNode$$ExternalSyntheticLambda0.f$2 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, scrollNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!this.isVertical) {
            i = Integer.MAX_VALUE;
        }
        return intrinsicMeasurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (this.isVertical) {
            i = Integer.MAX_VALUE;
        }
        return intrinsicMeasurable.minIntrinsicWidth(i);
    }

    public final void setReverseScrolling(boolean z) {
        this.reverseScrolling = z;
    }

    public final void setState(ScrollState scrollState) {
        this.state = scrollState;
    }

    public final void setVertical(boolean z) {
        this.isVertical = z;
    }
}
