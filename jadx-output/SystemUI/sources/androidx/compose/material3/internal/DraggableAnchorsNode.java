package androidx.compose.material3.internal;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors;
import androidx.compose.foundation.gestures.DraggableAnchors;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DraggableAnchorsNode extends Modifier.Node implements LayoutModifierNode {
    private Function2 anchors;
    public boolean didInitializeAnchors;
    private Orientation orientation;
    private AnchoredDraggableState state;

    public static Unit $r8$lambda$3v0A39L4MqLesoyeAA3jETtTpyw(MeasureScope measureScope, DraggableAnchorsNode draggableAnchorsNode, Placeable placeable, Placeable.PlacementScope placementScope) throws AnchoredDraggableUninitializedException {
        boolean zIsLookingAhead = measureScope.isLookingAhead();
        AnchoredDraggableState anchoredDraggableState = draggableAnchorsNode.state;
        float fPositionOf = zIsLookingAhead ? ((DefaultDraggableAnchors) anchoredDraggableState.getAnchors()).positionOf(draggableAnchorsNode.state.getTargetValue()) : anchoredDraggableState.getOffset();
        boolean zIsLookingAhead2 = measureScope.isLookingAhead();
        if (Float.isNaN(fPositionOf)) {
            throw new AnchoredDraggableUninitializedException(zIsLookingAhead2, draggableAnchorsNode.didInitializeAnchors, draggableAnchorsNode.state.getAnchors(), draggableAnchorsNode.state.getTargetValue());
        }
        float f = (DelegatableNodeKt.requireLayoutDirection(draggableAnchorsNode) == LayoutDirection.Rtl && draggableAnchorsNode.orientation == Orientation.Horizontal) ? -1.0f : 1.0f;
        Orientation orientation = draggableAnchorsNode.orientation;
        float f2 = orientation == Orientation.Horizontal ? f * fPositionOf : 0.0f;
        if (orientation != Orientation.Vertical) {
            fPositionOf = 0.0f;
        }
        DraggableAnchorsNode$$ExternalSyntheticLambda1 draggableAnchorsNode$$ExternalSyntheticLambda1 = new DraggableAnchorsNode$$ExternalSyntheticLambda1();
        draggableAnchorsNode$$ExternalSyntheticLambda1.f$0 = placeable;
        draggableAnchorsNode$$ExternalSyntheticLambda1.f$1 = f2;
        draggableAnchorsNode$$ExternalSyntheticLambda1.f$2 = fPositionOf;
        VarHandle.storeStoreFence();
        placementScope.withMotionFrameOfReferencePlacement(draggableAnchorsNode$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }

    public DraggableAnchorsNode(AnchoredDraggableState anchoredDraggableState, Function2 function2, Orientation orientation) {
        this.state = anchoredDraggableState;
        this.anchors = function2;
        this.orientation = orientation;
    }

    public final Function2 getAnchors() {
        return this.anchors;
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final AnchoredDraggableState getState() {
        return this.state;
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
        Object objAnchorAt;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        boolean z = true;
        if (!measureScope.isLookingAhead() || !this.didInitializeAnchors) {
            Pair pair = (Pair) this.anchors.invoke(IntSize.m4573boximpl((placeableMo3825measureBRTryo0.getWidth() << 32) | (placeableMo3825measureBRTryo0.getHeight() & 4294967295L)), Constraints.m4489boximpl(j));
            DraggableAnchors draggableAnchors = (DraggableAnchors) pair.component1();
            Object objComponent2 = pair.component2();
            DefaultDraggableAnchors defaultDraggableAnchors = (DefaultDraggableAnchors) draggableAnchors;
            if (!defaultDraggableAnchors.hasPositionFor(objComponent2) && (objAnchorAt = defaultDraggableAnchors.anchorAt(0)) != null) {
                objComponent2 = objAnchorAt;
            }
            this.state.updateAnchors(defaultDraggableAnchors, objComponent2);
            this.didInitializeAnchors = true;
        }
        if (!measureScope.isLookingAhead() && !this.didInitializeAnchors) {
            z = false;
        }
        this.didInitializeAnchors = z;
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        DraggableAnchorsNode$$ExternalSyntheticLambda0 draggableAnchorsNode$$ExternalSyntheticLambda0 = new DraggableAnchorsNode$$ExternalSyntheticLambda0();
        draggableAnchorsNode$$ExternalSyntheticLambda0.f$0 = measureScope;
        draggableAnchorsNode$$ExternalSyntheticLambda0.f$1 = this;
        draggableAnchorsNode$$ExternalSyntheticLambda0.f$2 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, draggableAnchorsNode$$ExternalSyntheticLambda0, 4, null);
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
    public final void onDetach() {
        this.didInitializeAnchors = false;
    }

    public final void setAnchors(Function2 function2) {
        this.anchors = function2;
    }

    public final void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    public final void setState(AnchoredDraggableState anchoredDraggableState) {
        this.state = anchoredDraggableState;
    }

    public final void update(AnchoredDraggableState anchoredDraggableState, Function2 function2, Orientation orientation) {
        boolean zAreEqual = Intrinsics.areEqual(this.state, anchoredDraggableState);
        this.state = anchoredDraggableState;
        this.anchors = function2;
        this.orientation = orientation;
        if (zAreEqual) {
            return;
        }
        this.didInitializeAnchors = false;
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }
}
