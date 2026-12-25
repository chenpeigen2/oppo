package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.ApproachMeasureScopeImpl;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LayoutModifierNodeCoordinator extends NodeCoordinator {
    public static final Companion Companion = new Companion();
    private static final Paint modifierBoundsPaint;
    private ApproachMeasureScopeImpl approachMeasureScope;
    private LayoutModifierNode layoutModifierNode;
    private Constraints lookaheadConstraints;
    private LookaheadDelegate lookaheadDelegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final Paint getModifierBoundsPaint() {
            return LayoutModifierNodeCoordinator.modifierBoundsPaint;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class LookaheadDelegateForLayoutModifierNode extends LookaheadDelegate {
        public LookaheadDelegateForLayoutModifierNode() {
            super(LayoutModifierNodeCoordinator.this);
        }

        @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
        public int calculateAlignmentLine(AlignmentLine alignmentLine) {
            int iAccess$calculateAlignmentAndPlaceChildAsNeeded = LayoutModifierNodeCoordinatorKt.access$calculateAlignmentAndPlaceChildAsNeeded(this, alignmentLine);
            getCachedAlignmentLinesMap().set(iAccess$calculateAlignmentAndPlaceChildAsNeeded, alignmentLine);
            return iAccess$calculateAlignmentAndPlaceChildAsNeeded;
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode, androidx.compose.ui.layout.MeasureScope
        public /* bridge */ /* synthetic */ MeasureResult layout(int i, int i2, Map map, Function1 function1) {
            return super.layout(i, i2, map, function1);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int maxIntrinsicHeight(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.getLayoutModifierNode();
            LookaheadDelegate lookaheadDelegate = layoutModifierNodeCoordinator.getWrappedNonNull().getLookaheadDelegate();
            lookaheadDelegate.getClass();
            return layoutModifierNode.maxIntrinsicHeight(this, lookaheadDelegate, i);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int maxIntrinsicWidth(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.getLayoutModifierNode();
            LookaheadDelegate lookaheadDelegate = layoutModifierNodeCoordinator.getWrappedNonNull().getLookaheadDelegate();
            lookaheadDelegate.getClass();
            return layoutModifierNode.maxIntrinsicWidth(this, lookaheadDelegate, i);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.Measurable
        /* renamed from: measure-BRTryo0 */
        public Placeable mo3825measureBRTryo0(long j) {
            m3848setMeasurementConstraintsBRTryo0(j);
            Constraints constraintsM4489boximpl = Constraints.m4489boximpl(j);
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            layoutModifierNodeCoordinator.m3919setLookaheadConstraints_Sx5XlM$ui(constraintsM4489boximpl);
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.getLayoutModifierNode();
            LookaheadDelegate lookaheadDelegate = layoutModifierNodeCoordinator.getWrappedNonNull().getLookaheadDelegate();
            lookaheadDelegate.getClass();
            set_measureResult(layoutModifierNode.mo50measure3p2s80s(this, lookaheadDelegate, j));
            return this;
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int minIntrinsicHeight(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.getLayoutModifierNode();
            LookaheadDelegate lookaheadDelegate = layoutModifierNodeCoordinator.getWrappedNonNull().getLookaheadDelegate();
            lookaheadDelegate.getClass();
            return layoutModifierNode.minIntrinsicHeight(this, lookaheadDelegate, i);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int minIntrinsicWidth(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.getLayoutModifierNode();
            LookaheadDelegate lookaheadDelegate = layoutModifierNodeCoordinator.getWrappedNonNull().getLookaheadDelegate();
            lookaheadDelegate.getClass();
            return layoutModifierNode.minIntrinsicWidth(this, lookaheadDelegate, i);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
        public /* bridge */ /* synthetic */ Rect toRect(DpRect dpRect) {
            return super.toRect(dpRect);
        }
    }

    static {
        Paint Paint = AndroidPaint_androidKt.Paint();
        Paint.mo2912setColor8_81llA(Color.Companion.m3019getBlue0d7_KjU());
        Paint.setStrokeWidth(1.0f);
        Paint.mo2916setStylek9PVt8s(PaintingStyle.Companion.m3113getStrokeTiuSbCo());
        modifierBoundsPaint = Paint;
    }

    public LayoutModifierNodeCoordinator(LayoutNode layoutNode, LayoutModifierNode layoutModifierNode) {
        super(layoutNode);
        this.layoutModifierNode = layoutModifierNode;
        this.lookaheadDelegate = layoutNode.getLookaheadRoot$ui() != null ? new LookaheadDelegateForLayoutModifierNode() : null;
        this.approachMeasureScope = (layoutModifierNode.getNode().getKindSet$ui() & 512) != 0 ? new ApproachMeasureScopeImpl(this, (ApproachLayoutModifierNode) layoutModifierNode) : null;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public int calculateAlignmentLine(AlignmentLine alignmentLine) {
        LookaheadDelegate lookaheadDelegate = getLookaheadDelegate();
        return lookaheadDelegate != null ? lookaheadDelegate.getCachedAlignmentLine$ui(alignmentLine) : LayoutModifierNodeCoordinatorKt.access$calculateAlignmentAndPlaceChildAsNeeded(this, alignmentLine);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void ensureLookaheadDelegateCreated() {
        if (getLookaheadDelegate() == null) {
            setLookaheadDelegate(new LookaheadDelegateForLayoutModifierNode());
        }
    }

    public final LayoutModifierNode getLayoutModifierNode() {
        return this.layoutModifierNode;
    }

    /* renamed from: getLookaheadConstraints-DWUhwKw$ui, reason: not valid java name */
    public final Constraints m3918getLookaheadConstraintsDWUhwKw$ui() {
        return this.lookaheadConstraints;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public LookaheadDelegate getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public Modifier.Node getTail() {
        return this.layoutModifierNode.getNode();
    }

    public final NodeCoordinator getWrappedNonNull() {
        NodeCoordinator wrapped$ui = getWrapped$ui();
        wrapped$ui.getClass();
        return wrapped$ui;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode, androidx.compose.ui.layout.MeasureScope
    public /* bridge */ /* synthetic */ MeasureResult layout(int i, int i2, Map map, Function1 function1) {
        return super.layout(i, i2, map, function1);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int maxIntrinsicHeight(int i) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        return approachMeasureScopeImpl != null ? approachMeasureScopeImpl.getApproachNode().maxApproachIntrinsicHeight(approachMeasureScopeImpl, getWrappedNonNull(), i) : this.layoutModifierNode.maxIntrinsicHeight(this, getWrappedNonNull(), i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int maxIntrinsicWidth(int i) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        return approachMeasureScopeImpl != null ? approachMeasureScopeImpl.getApproachNode().maxApproachIntrinsicWidth(approachMeasureScopeImpl, getWrappedNonNull(), i) : this.layoutModifierNode.maxIntrinsicWidth(this, getWrappedNonNull(), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Measurable
    /* renamed from: measure-BRTryo0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.ui.layout.Placeable mo3825measureBRTryo0(long r9) {
        /*
            r8 = this;
            boolean r0 = r8.getForceMeasureWithLookaheadConstraints$ui()
            r1 = 0
            if (r0 == 0) goto L14
            androidx.compose.ui.unit.Constraints r9 = r8.lookaheadConstraints
            if (r9 == 0) goto Le
            long r9 = r9.value
            goto L14
        Le:
            java.lang.String r8 = "Lookahead constraints cannot be null in approach pass."
            okio.Path$$ExternalSyntheticBUOutline0.m(r8)
            return r1
        L14:
            r8.m3848setMeasurementConstraintsBRTryo0(r9)
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = r8.approachMeasureScope
            if (r0 == 0) goto Lcd
            androidx.compose.ui.layout.ApproachLayoutModifierNode r2 = r0.getApproachNode()
            long r3 = r0.mo3814getLookaheadSizeYbymL2g()
            boolean r3 = r2.mo68isMeasurementApproachInProgressozmzZPI(r3)
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L3b
            androidx.compose.ui.unit.Constraints r3 = r8.m3918getLookaheadConstraintsDWUhwKw$ui()
            if (r3 != 0) goto L32
            goto L3b
        L32:
            long r6 = r3.value
            int r3 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r3 == 0) goto L39
            goto L3b
        L39:
            r3 = r5
            goto L3c
        L3b:
            r3 = r4
        L3c:
            r0.setApproachMeasureRequired$ui(r3)
            boolean r3 = r0.getApproachMeasureRequired$ui()
            if (r3 != 0) goto L4c
            androidx.compose.ui.node.NodeCoordinator r3 = r8.getWrappedNonNull()
            r3.setForceMeasureWithLookaheadConstraints$ui(r4)
        L4c:
            androidx.compose.ui.node.NodeCoordinator r3 = r8.getWrappedNonNull()
            androidx.compose.ui.layout.MeasureResult r9 = r2.mo67approachMeasure3p2s80s(r0, r3, r9)
            androidx.compose.ui.node.NodeCoordinator r10 = r8.getWrappedNonNull()
            r10.setForceMeasureWithLookaheadConstraints$ui(r5)
            int r10 = r9.getWidth()
            androidx.compose.ui.node.LookaheadDelegate r2 = r8.getLookaheadDelegate()
            r2.getClass()
            int r2 = r2.getWidth()
            if (r10 != r2) goto L7e
            int r10 = r9.getHeight()
            androidx.compose.ui.node.LookaheadDelegate r2 = r8.getLookaheadDelegate()
            r2.getClass()
            int r2 = r2.getHeight()
            if (r10 != r2) goto L7e
            goto L7f
        L7e:
            r4 = r5
        L7f:
            boolean r10 = r0.getApproachMeasureRequired$ui()
            if (r10 != 0) goto Ld9
            androidx.compose.ui.node.NodeCoordinator r10 = r8.getWrappedNonNull()
            long r2 = r10.mo3828getSizeYbymL2g()
            androidx.compose.ui.node.NodeCoordinator r10 = r8.getWrappedNonNull()
            androidx.compose.ui.node.LookaheadDelegate r10 = r10.getLookaheadDelegate()
            if (r10 == 0) goto L9f
            long r0 = r10.m3946getSizeYbymL2g$ui()
            androidx.compose.ui.unit.IntSize r1 = androidx.compose.ui.unit.IntSize.m4573boximpl(r0)
        L9f:
            boolean r10 = androidx.compose.ui.unit.IntSize.m4574equalsimpl(r2, r1)
            if (r10 == 0) goto Ld9
            if (r4 != 0) goto Ld9
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$measure$1$1$1$1 r10 = new androidx.compose.ui.node.LayoutModifierNodeCoordinator$measure$1$1$1$1
            r10.<init>()
            r10.$$delegate_0 = r9
            androidx.compose.ui.node.LookaheadDelegate r9 = r8.getLookaheadDelegate()
            r9.getClass()
            int r9 = r9.getWidth()
            r10.width = r9
            androidx.compose.ui.node.LookaheadDelegate r9 = r8.getLookaheadDelegate()
            r9.getClass()
            int r9 = r9.getHeight()
            r10.height = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r9 = r10
            goto Ld9
        Lcd:
            androidx.compose.ui.node.LayoutModifierNode r0 = r8.getLayoutModifierNode()
            androidx.compose.ui.node.NodeCoordinator r1 = r8.getWrappedNonNull()
            androidx.compose.ui.layout.MeasureResult r9 = r0.mo50measure3p2s80s(r8, r1, r9)
        Ld9:
            r8.setMeasureResult$ui(r9)
            r8.onMeasured()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutModifierNodeCoordinator.mo3825measureBRTryo0(long):androidx.compose.ui.layout.Placeable");
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int minIntrinsicHeight(int i) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        return approachMeasureScopeImpl != null ? approachMeasureScopeImpl.getApproachNode().minApproachIntrinsicHeight(approachMeasureScopeImpl, getWrappedNonNull(), i) : this.layoutModifierNode.minIntrinsicHeight(this, getWrappedNonNull(), i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int minIntrinsicWidth(int i) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        return approachMeasureScopeImpl != null ? approachMeasureScopeImpl.getApproachNode().minApproachIntrinsicWidth(approachMeasureScopeImpl, getWrappedNonNull(), i) : this.layoutModifierNode.minIntrinsicWidth(this, getWrappedNonNull(), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAfterPlaceAt$1() {
        /*
            r8 = this;
            boolean r0 = r8.isShallowPlacing
            if (r0 == 0) goto L5
            return
        L5:
            r8.onPlaced()
            androidx.compose.ui.node.NodeCoordinator r0 = r8.getWrappedNonNull()
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r1 = r8.approachMeasureScope
            r2 = 0
            if (r1 == 0) goto L69
            androidx.compose.ui.layout.ApproachLayoutModifierNode r3 = r1.getApproachNode()
            androidx.compose.ui.layout.Placeable$PlacementScope r4 = r8.getPlacementScope()
            androidx.compose.ui.node.LookaheadDelegate r5 = r8.getLookaheadDelegate()
            r5.getClass()
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r5 = r5.getLookaheadLayoutCoordinates()
            boolean r3 = r3.isPlacementApproachInProgress(r4, r5)
            if (r3 != 0) goto L65
            boolean r1 = r1.getApproachMeasureRequired$ui()
            if (r1 != 0) goto L65
            long r3 = r8.mo3828getSizeYbymL2g()
            androidx.compose.ui.node.LookaheadDelegate r1 = r8.getLookaheadDelegate()
            r5 = 0
            if (r1 == 0) goto L44
            long r6 = r1.m3946getSizeYbymL2g$ui()
            androidx.compose.ui.unit.IntSize r1 = androidx.compose.ui.unit.IntSize.m4573boximpl(r6)
            goto L45
        L44:
            r1 = r5
        L45:
            boolean r1 = androidx.compose.ui.unit.IntSize.m4574equalsimpl(r3, r1)
            if (r1 == 0) goto L65
            long r3 = r0.mo3828getSizeYbymL2g()
            androidx.compose.ui.node.LookaheadDelegate r1 = r0.getLookaheadDelegate()
            if (r1 == 0) goto L5d
            long r5 = r1.m3946getSizeYbymL2g$ui()
            androidx.compose.ui.unit.IntSize r5 = androidx.compose.ui.unit.IntSize.m4573boximpl(r5)
        L5d:
            boolean r1 = androidx.compose.ui.unit.IntSize.m4574equalsimpl(r3, r5)
            if (r1 == 0) goto L65
            r1 = 1
            goto L66
        L65:
            r1 = r2
        L66:
            r0.setForcePlaceWithLookaheadOffset$ui(r1)
        L69:
            boolean r1 = r8.isPlacingForAlignment
            r0.setPlacingForAlignment$ui(r1)
            androidx.compose.ui.layout.MeasureResult r8 = r8.getMeasureResult$ui()
            r8.placeChildren()
            r0.setPlacingForAlignment$ui(r2)
            r0.setForcePlaceWithLookaheadOffset$ui(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutModifierNodeCoordinator.onAfterPlaceAt$1():void");
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public void performDraw(Canvas canvas, GraphicsLayer graphicsLayer) {
        NodeCoordinator wrapped$ui;
        getWrappedNonNull().draw(canvas, graphicsLayer);
        if (!LayoutNodeKt.requireOwner(getLayoutNode()).getShowLayoutBounds() || (wrapped$ui = getWrapped$ui()) == null) {
            return;
        }
        if (IntSize.m4575equalsimpl0(mo3828getSizeYbymL2g(), wrapped$ui.mo3828getSizeYbymL2g()) && IntOffset.m4549equalsimpl0(wrapped$ui.mo3940getPositionnOccac(), IntOffset.Companion.m4554getZeronOccac())) {
            return;
        }
        drawBorder(canvas, modifierBoundsPaint);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno */
    public void mo3846placeAtf8xVGno(long j, float f, GraphicsLayer graphicsLayer) {
        super.mo3846placeAtf8xVGno(j, f, graphicsLayer);
        onAfterPlaceAt$1();
    }

    public final void setLayoutModifierNode$ui(LayoutModifierNode layoutModifierNode) {
        if (!Intrinsics.areEqual(layoutModifierNode, this.layoutModifierNode)) {
            if ((layoutModifierNode.getNode().getKindSet$ui() & 512) != 0) {
                ApproachLayoutModifierNode approachLayoutModifierNode = (ApproachLayoutModifierNode) layoutModifierNode;
                ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
                if (approachMeasureScopeImpl != null) {
                    approachMeasureScopeImpl.setApproachNode(approachLayoutModifierNode);
                } else {
                    approachMeasureScopeImpl = new ApproachMeasureScopeImpl(this, approachLayoutModifierNode);
                }
                this.approachMeasureScope = approachMeasureScopeImpl;
            } else {
                this.approachMeasureScope = null;
            }
        }
        this.layoutModifierNode = layoutModifierNode;
    }

    /* renamed from: setLookaheadConstraints-_Sx5XlM$ui, reason: not valid java name */
    public final void m3919setLookaheadConstraints_Sx5XlM$ui(Constraints constraints) {
        this.lookaheadConstraints = constraints;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public void setLookaheadDelegate(LookaheadDelegate lookaheadDelegate) {
        this.lookaheadDelegate = lookaheadDelegate;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
    public /* bridge */ /* synthetic */ Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno */
    public void mo3826placeAtf8xVGno(long j, float f, Function1 function1) {
        super.mo3826placeAtf8xVGno(j, f, function1);
        onAfterPlaceAt$1();
    }
}
