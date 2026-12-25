package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeMeasuringIntrinsics;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ApproachLayoutModifierNode extends LayoutModifierNode {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.layout.ApproachLayoutModifierNode$maxApproachIntrinsicWidth$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements NodeMeasuringIntrinsics.ApproachMeasureBlock {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ApproachLayoutModifierNode this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock
        /* renamed from: measure-3p2s80s, reason: not valid java name */
        public final MeasureResult mo3815measure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j) {
            switch (this.$r8$classId) {
            }
            return this.this$0.mo67approachMeasure3p2s80s(approachMeasureScope, measurable, j);
        }
    }

    /* renamed from: approachMeasure-3p2s80s */
    MeasureResult mo67approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j);

    @Override // androidx.compose.ui.node.LayoutModifierNode, androidx.compose.ui.node.DelegatableNode
    /* synthetic */ Modifier.Node getNode();

    /* renamed from: isMeasurementApproachInProgress-ozmzZPI */
    boolean mo68isMeasurementApproachInProgressozmzZPI(long j);

    default boolean isPlacementApproachInProgress(Placeable.PlacementScope placementScope, LayoutCoordinates layoutCoordinates) {
        return false;
    }

    default int maxApproachIntrinsicHeight(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        NodeCoordinator coordinator$ui = getNode().getCoordinator$ui();
        coordinator$ui.getClass();
        LookaheadDelegate lookaheadDelegate = coordinator$ui.getLookaheadDelegate();
        lookaheadDelegate.getClass();
        if (!lookaheadDelegate.getHasMeasureResult()) {
            return intrinsicMeasurable.maxIntrinsicHeight(i);
        }
        NodeMeasuringIntrinsics nodeMeasuringIntrinsics = NodeMeasuringIntrinsics.INSTANCE;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return nodeMeasuringIntrinsics.maxHeight$ui(anonymousClass1, approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    default int maxApproachIntrinsicWidth(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        NodeCoordinator coordinator$ui = getNode().getCoordinator$ui();
        coordinator$ui.getClass();
        LookaheadDelegate lookaheadDelegate = coordinator$ui.getLookaheadDelegate();
        lookaheadDelegate.getClass();
        if (!lookaheadDelegate.getHasMeasureResult()) {
            return intrinsicMeasurable.maxIntrinsicWidth(i);
        }
        NodeMeasuringIntrinsics nodeMeasuringIntrinsics = NodeMeasuringIntrinsics.INSTANCE;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return nodeMeasuringIntrinsics.maxWidth$ui(anonymousClass1, approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* bridge */ /* synthetic */ default int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* bridge */ /* synthetic */ default int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    default MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        return MeasureScope.layout$default(measureScope, placeableMo3825measureBRTryo0.getWidth(), placeableMo3825measureBRTryo0.getHeight(), null, new Function1() { // from class: androidx.compose.ui.layout.ApproachLayoutModifierNode$measure$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((Placeable.PlacementScope) obj).place(placeableMo3825measureBRTryo0, 0, 0, 0.0f);
                return Unit.INSTANCE;
            }
        }, 4, null);
    }

    default int minApproachIntrinsicHeight(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        NodeCoordinator coordinator$ui = getNode().getCoordinator$ui();
        coordinator$ui.getClass();
        LookaheadDelegate lookaheadDelegate = coordinator$ui.getLookaheadDelegate();
        lookaheadDelegate.getClass();
        if (!lookaheadDelegate.getHasMeasureResult()) {
            return intrinsicMeasurable.minIntrinsicHeight(i);
        }
        NodeMeasuringIntrinsics nodeMeasuringIntrinsics = NodeMeasuringIntrinsics.INSTANCE;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return nodeMeasuringIntrinsics.minHeight$ui(anonymousClass1, approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    default int minApproachIntrinsicWidth(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        NodeCoordinator coordinator$ui = getNode().getCoordinator$ui();
        coordinator$ui.getClass();
        LookaheadDelegate lookaheadDelegate = coordinator$ui.getLookaheadDelegate();
        lookaheadDelegate.getClass();
        if (!lookaheadDelegate.getHasMeasureResult()) {
            return intrinsicMeasurable.minIntrinsicWidth(i);
        }
        NodeMeasuringIntrinsics nodeMeasuringIntrinsics = NodeMeasuringIntrinsics.INSTANCE;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return nodeMeasuringIntrinsics.minWidth$ui(anonymousClass1, approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* bridge */ /* synthetic */ default int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* bridge */ /* synthetic */ default int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }
}
