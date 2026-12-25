package androidx.compose.ui.node;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.FrameRateCategory;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.autofill.AndroidAutofill$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.MutableRectKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.MatrixKt;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.input.pointer.MatrixPositionCalculator;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.oplus.transition.ShellContinuousTransitionController;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NodeCoordinator extends LookaheadCapablePlaceable implements Measurable, LayoutCoordinates, OwnerScope {
    public static final String ExpectAttachedLayoutCoordinates = "LayoutCoordinate operations are only valid when isAttached is true";
    public static final String UnmeasuredError = "Asking for measurement result of unmeasured layout modifier";
    private Function2 _drawBlock;
    private MeasureResult _measureResult;
    private MutableRect _rectCache;
    private Canvas drawBlockCanvas;
    private GraphicsLayer drawBlockParentLayer;
    private GraphicsLayer explicitLayer;
    public boolean forceMeasureWithLookaheadConstraints;
    public boolean forcePlaceWithLookaheadOffset;
    public boolean isClipping;
    public boolean lastClip;
    public boolean lastLayerDrawingWasSkipped;
    private OwnedLayer layer;
    private Function1 layerBlock;
    private LayerPositionalProperties layerPositionalProperties;
    private final LayoutNode layoutNode;
    private MutableObjectIntMap oldAlignmentLines;
    public boolean released;
    public boolean wasLayerBlockInvoked;
    private NodeCoordinator wrapped;
    private NodeCoordinator wrappedBy;
    public float zIndex;
    public static final Companion Companion = new Companion();
    private static final Function1 onCommitAffectingLayerParams = new Function1() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayerParams$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) throws Throwable {
            NodeCoordinator nodeCoordinator = (NodeCoordinator) obj;
            LayoutNode layoutNode = nodeCoordinator.getLayoutNode();
            try {
                if (nodeCoordinator.isValidOwnerScope()) {
                    nodeCoordinator.updateLayerParameters(true);
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                layoutNode.rethrowWithComposeStackTrace(th);
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }
    };
    private static final Function1 onCommitAffectingLayer = new Function1() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayer$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            OwnedLayer layer = ((NodeCoordinator) obj).getLayer();
            if (layer != null) {
                layer.invalidate();
            }
            return Unit.INSTANCE;
        }
    };
    private static final ReusableGraphicsLayerScope graphicsLayerScope = new ReusableGraphicsLayerScope();
    private static final LayerPositionalProperties tmpLayerPositionalProperties = new LayerPositionalProperties();
    private static final float[] tmpMatrix = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
    private static final HitTestSource PointerInputSource = new NodeCoordinator$Companion$PointerInputSource$1();
    private static final HitTestSource SemanticsSource = new NodeCoordinator$Companion$SemanticsSource$1();
    private Density layerDensity = getLayoutNode().getDensity();
    private LayoutDirection layerLayoutDirection = getLayoutNode().getLayoutDirection();
    public float lastLayerAlpha = 0.8f;
    public long position = IntOffset.Companion.m4554getZeronOccac();
    private Shape lastShape = RectangleShapeKt.getRectangleShape();
    private final Function0 invalidateParentLayer = new Function0() { // from class: androidx.compose.ui.node.NodeCoordinator$invalidateParentLayer$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            NodeCoordinator wrappedBy$ui = this.this$0.getWrappedBy$ui();
            if (wrappedBy$ui != null) {
                wrappedBy$ui.invalidateLayer();
            }
            return Unit.INSTANCE;
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final HitTestSource getPointerInputSource() {
            return NodeCoordinator.PointerInputSource;
        }

        public final HitTestSource getSemanticsSource() {
            return NodeCoordinator.SemanticsSource;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface HitTestSource {
        /* renamed from: childHitTest-qzLsGqo */
        void mo3986childHitTestqzLsGqo(LayoutNode layoutNode, long j, HitTestResult hitTestResult, int i, boolean z);

        /* renamed from: entityType-OLwlOKw */
        int mo3987entityTypeOLwlOKw();

        boolean interceptOutOfBoundsChildEvents(Modifier.Node node);

        boolean shareWithSiblings(HitTestResult hitTestResult, LayoutNode layoutNode);

        default boolean shouldHitTest(Modifier.Node node) {
            return true;
        }

        boolean shouldHitTestChildren(LayoutNode layoutNode);
    }

    public NodeCoordinator(LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
    }

    private final Function2 getDrawBlock() {
        Function2 function2 = this._drawBlock;
        if (function2 != null) {
            return function2;
        }
        final Function0 function0 = new Function0() { // from class: androidx.compose.ui.node.NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                NodeCoordinator nodeCoordinator = this.this$0;
                Canvas canvas = nodeCoordinator.drawBlockCanvas;
                canvas.getClass();
                GraphicsLayer graphicsLayer = this.this$0.drawBlockParentLayer;
                Modifier.Node nodeM3973headH91voCI = nodeCoordinator.m3973headH91voCI(4);
                if (nodeM3973headH91voCI == null) {
                    nodeCoordinator.performDraw(canvas, graphicsLayer);
                } else {
                    nodeCoordinator.getLayoutNode().getMDrawScope$ui().m3934draweZhPAX0$ui(canvas, IntSizeKt.m4581toSizeozmzZPI(nodeCoordinator.mo3828getSizeYbymL2g()), nodeCoordinator, nodeM3973headH91voCI, graphicsLayer);
                }
                return Unit.INSTANCE;
            }
        };
        Function2 function22 = new Function2() { // from class: androidx.compose.ui.node.NodeCoordinator$drawBlock$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Canvas canvas = (Canvas) obj;
                GraphicsLayer graphicsLayer = (GraphicsLayer) obj2;
                boolean z = this.this$0.getLayoutNode().getMeasurePassDelegate$ui().isPlaced;
                NodeCoordinator nodeCoordinator = this.this$0;
                if (z) {
                    nodeCoordinator.drawBlockCanvas = canvas;
                    this.this$0.drawBlockParentLayer = graphicsLayer;
                    OwnerSnapshotObserver snapshotObserver = this.this$0.getSnapshotObserver();
                    snapshotObserver.observer.observeReads(this.this$0, NodeCoordinator.onCommitAffectingLayer, function0);
                    this.this$0.lastLayerDrawingWasSkipped = false;
                } else {
                    nodeCoordinator.lastLayerDrawingWasSkipped = true;
                }
                return Unit.INSTANCE;
            }
        };
        this._drawBlock = function22;
        return function22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OwnerSnapshotObserver getSnapshotObserver() {
        return LayoutNodeKt.requireOwner(getLayoutNode()).getSnapshotObserver();
    }

    public static NodeCoordinator toCoordinator(LayoutCoordinates layoutCoordinates) {
        NodeCoordinator coordinator;
        LookaheadLayoutCoordinates lookaheadLayoutCoordinates = layoutCoordinates instanceof LookaheadLayoutCoordinates ? (LookaheadLayoutCoordinates) layoutCoordinates : null;
        return (lookaheadLayoutCoordinates == null || (coordinator = lookaheadLayoutCoordinates.getCoordinator()) == null) ? (NodeCoordinator) layoutCoordinates : coordinator;
    }

    /* renamed from: toParentPosition-8S9VItk$default, reason: not valid java name */
    public static long m3965toParentPosition8S9VItk$default(NodeCoordinator nodeCoordinator, long j) {
        OwnedLayer ownedLayer = nodeCoordinator.layer;
        if (ownedLayer != null) {
            j = ownedLayer.mo3993mapOffset8S9VItk(j, false);
        }
        return IntOffsetKt.m4555plusNvtHpc(j, nodeCoordinator.mo3940getPositionnOccac());
    }

    public final void ancestorToLocal(NodeCoordinator nodeCoordinator, MutableRect mutableRect, boolean z) {
        if (nodeCoordinator == this) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        if (nodeCoordinator2 != null) {
            nodeCoordinator2.ancestorToLocal(nodeCoordinator, mutableRect, z);
        }
        float fMo3940getPositionnOccac = (int) (mo3940getPositionnOccac() >> 32);
        mutableRect.setLeft(mutableRect.getLeft() - fMo3940getPositionnOccac);
        mutableRect.setRight(mutableRect.getRight() - fMo3940getPositionnOccac);
        float fMo3940getPositionnOccac2 = (int) (mo3940getPositionnOccac() & 4294967295L);
        mutableRect.setTop(mutableRect.getTop() - fMo3940getPositionnOccac2);
        mutableRect.setBottom(mutableRect.getBottom() - fMo3940getPositionnOccac2);
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.mapBounds(mutableRect, true);
            if (this.isClipping && z) {
                mutableRect.intersect(0.0f, 0.0f, (int) (mo3828getSizeYbymL2g() >> 32), (int) (mo3828getSizeYbymL2g() & 4294967295L));
            }
        }
    }

    /* renamed from: ancestorToLocal-S_NoaFU, reason: not valid java name */
    public final long m3966ancestorToLocalS_NoaFU(NodeCoordinator nodeCoordinator, long j, boolean z) {
        if (nodeCoordinator == this) {
            return j;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        return (nodeCoordinator2 == null || Intrinsics.areEqual(nodeCoordinator, nodeCoordinator2)) ? m3970fromParentPosition8S9VItk(j, z) : m3970fromParentPosition8S9VItk(nodeCoordinator2.m3966ancestorToLocalS_NoaFU(nodeCoordinator, j, z), z);
    }

    /* renamed from: calculateMinimumTouchTargetOffset-C6jSQ5I, reason: not valid java name */
    public final long m3967calculateMinimumTouchTargetOffsetC6jSQ5I(MutableRect mutableRect, long j) {
        float left = mutableRect.getLeft();
        float top = mutableRect.getTop();
        if (mutableRect.getRight() < 0.0f || left > ((int) (mo3828getSizeYbymL2g() >> 32)) || mutableRect.getBottom() < 0.0f || top > ((int) (mo3828getSizeYbymL2g() & 4294967295L))) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float right = (fIntBitsToFloat - (mutableRect.getRight() - mutableRect.getLeft())) / 2.0f;
        if (right > 0.0f) {
            left -= right;
        } else {
            float f = (-fIntBitsToFloat) / 2.0f;
            if (left < f) {
                left = f;
            }
        }
        float bottom = (fIntBitsToFloat2 - (mutableRect.getBottom() - mutableRect.getTop())) / 2.0f;
        if (bottom > 0.0f) {
            top -= bottom;
        } else {
            float f2 = (-fIntBitsToFloat2) / 2.0f;
            if (top < f2) {
                top = f2;
            }
        }
        return (Float.floatToRawIntBits(left) << 32) | (Float.floatToRawIntBits(top) & 4294967295L);
    }

    /* renamed from: calculateMinimumTouchTargetPadding-E7KxVPU, reason: not valid java name */
    public final long m3968calculateMinimumTouchTargetPaddingE7KxVPU(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - getMeasuredWidth();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - getMeasuredHeight();
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        float fMax2 = Math.max(0.0f, fIntBitsToFloat2 / 2.0f);
        return (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax2) & 4294967295L);
    }

    /* renamed from: distanceInMinimumTouchTarget-tz77jQw, reason: not valid java name */
    public final float m3969distanceInMinimumTouchTargettz77jQw(long j, long j2) {
        if (getMeasuredWidth() >= Float.intBitsToFloat((int) (j2 >> 32)) && getMeasuredHeight() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jM3968calculateMinimumTouchTargetPaddingE7KxVPU = m3968calculateMinimumTouchTargetPaddingE7KxVPU(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM3968calculateMinimumTouchTargetPaddingE7KxVPU >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM3968calculateMinimumTouchTargetPaddingE7KxVPU & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - getMeasuredWidth());
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) < 0.0f ? -r9 : r9 - getMeasuredHeight())) & 4294967295L);
        if ((fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) && Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) <= fIntBitsToFloat && Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) <= fIntBitsToFloat2) {
            return Offset.m2833getDistanceSquaredimpl(jFloatToRawIntBits);
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void draw(Canvas canvas, GraphicsLayer graphicsLayer) {
        Canvas canvas2;
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.drawLayer(canvas, graphicsLayer);
            return;
        }
        float fMo3940getPositionnOccac = (int) (mo3940getPositionnOccac() >> 32);
        float fMo3940getPositionnOccac2 = (int) (mo3940getPositionnOccac() & 4294967295L);
        canvas.translate(fMo3940getPositionnOccac, fMo3940getPositionnOccac2);
        Modifier.Node nodeM3973headH91voCI = m3973headH91voCI(4);
        if (nodeM3973headH91voCI == null) {
            performDraw(canvas, graphicsLayer);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            getLayoutNode().getMDrawScope$ui().m3934draweZhPAX0$ui(canvas2, IntSizeKt.m4581toSizeozmzZPI(mo3828getSizeYbymL2g()), this, nodeM3973headH91voCI, graphicsLayer);
        }
        canvas2.translate(-fMo3940getPositionnOccac, -fMo3940getPositionnOccac2);
    }

    public final void drawBorder(Canvas canvas, Paint paint) {
        canvas.drawRect(0.5f, 0.5f, ((int) (m3844getMeasuredSizeYbymL2g() >> 32)) - 0.5f, ((int) (m3844getMeasuredSizeYbymL2g() & 4294967295L)) - 0.5f, paint);
    }

    public abstract void ensureLookaheadDelegateCreated();

    public final NodeCoordinator findCommonAncestor$ui(NodeCoordinator nodeCoordinator) {
        LayoutNode layoutNode = nodeCoordinator.getLayoutNode();
        LayoutNode layoutNode2 = getLayoutNode();
        if (layoutNode == layoutNode2) {
            Modifier.Node tail = nodeCoordinator.getTail();
            Modifier.Node tail2 = getTail();
            if (!tail2.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitLocalAncestors called on an unattached node");
            }
            for (Modifier.Node parent$ui = tail2.getNode().getParent$ui(); parent$ui != null; parent$ui = parent$ui.getParent$ui()) {
                if ((parent$ui.getKindSet$ui() & 2) != 0 && parent$ui == tail) {
                    return nodeCoordinator;
                }
            }
            return this;
        }
        while (layoutNode.getDepth$ui() > layoutNode2.getDepth$ui()) {
            layoutNode = layoutNode.getParent$ui();
            layoutNode.getClass();
        }
        while (layoutNode2.getDepth$ui() > layoutNode.getDepth$ui()) {
            layoutNode2 = layoutNode2.getParent$ui();
            layoutNode2.getClass();
        }
        while (layoutNode != layoutNode2) {
            layoutNode = layoutNode.getParent$ui();
            layoutNode2 = layoutNode2.getParent$ui();
            if (layoutNode == null || layoutNode2 == null) {
                Path$$ExternalSyntheticBUOutline0.m("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (layoutNode2 != getLayoutNode()) {
            if (layoutNode != nodeCoordinator.getLayoutNode()) {
                return layoutNode.getInnerCoordinator$ui();
            }
            return nodeCoordinator;
        }
        return this;
    }

    /* renamed from: fromParentPosition-8S9VItk, reason: not valid java name */
    public final long m3970fromParentPosition8S9VItk(long j, boolean z) {
        if (z || !this.isPlacedUnderMotionFrameOfReference) {
            long jMo3940getPositionnOccac = mo3940getPositionnOccac();
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (jMo3940getPositionnOccac >> 32));
            j = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (jMo3940getPositionnOccac & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        }
        OwnedLayer ownedLayer = this.layer;
        return ownedLayer != null ? ownedLayer.mo3993mapOffset8S9VItk(j, true) : j;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public AlignmentLinesOwner getAlignmentLinesOwner() {
        return getLayoutNode().getLayoutDelegate$ui().getAlignmentLinesOwner$ui();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public LookaheadCapablePlaceable getChild() {
        return this.wrapped;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public LayoutCoordinates getCoordinates() {
        return this;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
    public float getDensity() {
        return getLayoutNode().getDensity().getDensity();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return getLayoutNode().getDensity().getFontScale();
    }

    public final boolean getForceMeasureWithLookaheadConstraints$ui() {
        return this.forceMeasureWithLookaheadConstraints;
    }

    public final boolean getForcePlaceWithLookaheadOffset$ui() {
        return this.forcePlaceWithLookaheadOffset;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public boolean getHasMeasureResult() {
        return this._measureResult != null;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public boolean getIntroducesMotionFrameOfReference() {
        return this.isPlacedUnderMotionFrameOfReference;
    }

    public final boolean getLastClip$ui() {
        return this.lastClip;
    }

    public final boolean getLastLayerDrawingWasSkipped$ui() {
        return this.lastLayerDrawingWasSkipped;
    }

    /* renamed from: getLastMeasurementConstraints-msEJaDk$ui, reason: not valid java name */
    public final long m3971getLastMeasurementConstraintsmsEJaDk$ui() {
        return m3845getMeasurementConstraintsmsEJaDk();
    }

    public final Shape getLastShape$ui() {
        return this.lastShape;
    }

    public final OwnedLayer getLayer() {
        return this.layer;
    }

    public final Function1 getLayerBlock() {
        return this.layerBlock;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope
    public LayoutDirection getLayoutDirection() {
        return getLayoutNode().getLayoutDirection();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode
    public LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    public abstract LookaheadDelegate getLookaheadDelegate();

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public MeasureResult getMeasureResult$ui() {
        MeasureResult measureResult = this._measureResult;
        if (measureResult != null) {
            return measureResult;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(UnmeasuredError);
        return null;
    }

    /* renamed from: getMinimumTouchTargetSize-NH-jbRc, reason: not valid java name */
    public final long m3972getMinimumTouchTargetSizeNHjbRc() {
        return this.layerDensity.mo240toSizeXkaWNTQ(getLayoutNode().getViewConfiguration().mo3929getMinimumTouchTargetSizeMYxV2XQ());
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public LookaheadCapablePlaceable getParent() {
        return this.wrappedBy;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates getParentCoordinates() {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException(ExpectAttachedLayoutCoordinates);
        }
        onCoordinatesUsed$ui();
        return this.wrappedBy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.Measured
    public Object getParentData() {
        if (!getLayoutNode().getNodes$ui().m3964hasH91voCI$ui(64)) {
            return null;
        }
        getTail();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        for (Modifier.Node tail$ui = getLayoutNode().getNodes$ui().getTail$ui(); tail$ui != null; tail$ui = tail$ui.getParent$ui()) {
            if ((tail$ui.getKindSet$ui() & 64) != 0) {
                ?? mutableVector = 0;
                DelegatingNode delegatingNodeAccess$pop = tail$ui;
                while (delegatingNodeAccess$pop != 0) {
                    if (delegatingNodeAccess$pop instanceof ParentDataModifierNode) {
                        ref$ObjectRef.element = ((ParentDataModifierNode) delegatingNodeAccess$pop).modifyParentData(getLayoutNode().getDensity(), ref$ObjectRef.element);
                    } else if ((delegatingNodeAccess$pop.getKindSet$ui() & 64) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                        Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                        int i = 0;
                        delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                        mutableVector = mutableVector;
                        while (delegate$ui != null) {
                            if ((delegate$ui.getKindSet$ui() & 64) != 0) {
                                i++;
                                mutableVector = mutableVector;
                                if (i == 1) {
                                    delegatingNodeAccess$pop = delegate$ui;
                                } else {
                                    if (mutableVector == 0) {
                                        mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                    }
                                    if (delegatingNodeAccess$pop != 0) {
                                        mutableVector.add(delegatingNodeAccess$pop);
                                        delegatingNodeAccess$pop = 0;
                                    }
                                    mutableVector.add(delegate$ui);
                                }
                            }
                            delegate$ui = delegate$ui.getChild$ui();
                            delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                            mutableVector = mutableVector;
                        }
                        if (i == 1) {
                        }
                    }
                    delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                }
            }
        }
        return ref$ObjectRef.element;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates getParentLayoutCoordinates() {
        if (!getTail().isAttached) {
            StringBuilder sb = new StringBuilder(ExpectAttachedLayoutCoordinates);
            for (LayoutNode layoutNode = getLayoutNode(); layoutNode != null; layoutNode = layoutNode.getParent$ui()) {
                sb.append("\n|");
                sb.append(layoutNode);
                sb.append(" isAttached=");
                sb.append(layoutNode.isAttached$1());
                sb.append(" modifier=");
                sb.append(layoutNode.getModifier());
                sb.append(" tail=");
                sb.append(getTail());
            }
            InlineClassHelperKt.throwIllegalStateException(sb.toString());
        }
        onCoordinatesUsed$ui();
        return getLayoutNode().getOuterCoordinator$ui().wrappedBy;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    /* renamed from: getPosition-nOcc-ac */
    public long mo3940getPositionnOccac() {
        return this.position;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public Set<AlignmentLine> getProvidedAlignmentLines() {
        Set setAsSet;
        MutableScatterSet mutableScatterSetMutableScatterSetOf = null;
        while (this != null) {
            MeasureResult measureResult = this._measureResult;
            Map<AlignmentLine, Integer> alignmentLines = measureResult != null ? measureResult.getAlignmentLines() : null;
            if (alignmentLines != null && (!alignmentLines.isEmpty())) {
                if (mutableScatterSetMutableScatterSetOf == null) {
                    mutableScatterSetMutableScatterSetOf = ScatterSetKt.mutableScatterSetOf();
                }
                mutableScatterSetMutableScatterSetOf.addAll(alignmentLines.keySet());
            }
            this = this.wrapped;
        }
        return (mutableScatterSetMutableScatterSetOf == null || (setAsSet = mutableScatterSetMutableScatterSetOf.asSet()) == null) ? SetsKt__SetsKt.emptySet() : setAsSet;
    }

    public final MutableRect getRectCache() {
        MutableRect mutableRect = this._rectCache;
        if (mutableRect != null) {
            return mutableRect;
        }
        MutableRect mutableRect2 = new MutableRect(0.0f, 0.0f, 0.0f, 0.0f);
        this._rectCache = mutableRect2;
        return mutableRect2;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: getSize-YbymL2g */
    public final long mo3828getSizeYbymL2g() {
        return m3844getMeasuredSizeYbymL2g();
    }

    public abstract Modifier.Node getTail();

    public final boolean getWasLayerBlockInvoked$ui() {
        return this.wasLayerBlockInvoked;
    }

    public final NodeCoordinator getWrapped$ui() {
        return this.wrapped;
    }

    public final NodeCoordinator getWrappedBy$ui() {
        return this.wrappedBy;
    }

    public final float getZIndex() {
        return this.zIndex;
    }

    /* renamed from: head-H91voCI, reason: not valid java name */
    public final Modifier.Node m3973headH91voCI(int i) {
        boolean zM3989getIncludeSelfInTraversalH91voCI = NodeKindKt.m3989getIncludeSelfInTraversalH91voCI(i);
        Modifier.Node tail = getTail();
        if (!zM3989getIncludeSelfInTraversalH91voCI && (tail = tail.getParent$ui()) == null) {
            return null;
        }
        for (Modifier.Node nodeHeadNode = headNode(zM3989getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.getAggregateChildKindSet$ui() & i) != 0; nodeHeadNode = nodeHeadNode.getChild$ui()) {
            if ((nodeHeadNode.getKindSet$ui() & i) != 0) {
                return nodeHeadNode;
            }
            if (nodeHeadNode == tail) {
                return null;
            }
        }
        return null;
    }

    public final Modifier.Node headNode(boolean z) {
        Modifier.Node tail;
        if (getLayoutNode().getOuterCoordinator$ui() == this) {
            return getLayoutNode().getNodes$ui().getHead$ui();
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (!z) {
            if (nodeCoordinator != null) {
                return nodeCoordinator.getTail();
            }
            return null;
        }
        if (nodeCoordinator == null || (tail = nodeCoordinator.getTail()) == null) {
            return null;
        }
        return tail.getChild$ui();
    }

    /* renamed from: hit-5ShdDok, reason: not valid java name */
    public final void m3974hit5ShdDok(Modifier.Node node, HitTestSource hitTestSource, long j, HitTestResult hitTestResult, int i, boolean z) {
        if (node == null) {
            mo3916hitTestChildqzLsGqo(hitTestSource, j, hitTestResult, i, z);
            return;
        }
        if (!hitTestSource.shouldHitTest(node)) {
            m3974hit5ShdDok(NodeCoordinatorKt.m3988access$nextUntilhw7D004(node, hitTestSource.mo3987entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, i, z);
            return;
        }
        int i2 = hitTestResult.hitDepth;
        hitTestResult.removeNodesInRange(i2 + 1, hitTestResult.getSize());
        hitTestResult.hitDepth++;
        hitTestResult.values.add(node);
        hitTestResult.distanceFromEdgeAndFlags.add(HitTestResultKt.DistanceAndFlags(-1.0f, z, false));
        m3974hit5ShdDok(NodeCoordinatorKt.m3988access$nextUntilhw7D004(node, hitTestSource.mo3987entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, i, z);
        hitTestResult.hitDepth = i2;
    }

    /* renamed from: hitNear-Fh5PU_I, reason: not valid java name */
    public final void m3975hitNearFh5PU_I(Modifier.Node node, HitTestSource hitTestSource, long j, HitTestResult hitTestResult, int i, boolean z, float f) {
        if (node == null) {
            mo3916hitTestChildqzLsGqo(hitTestSource, j, hitTestResult, i, z);
            return;
        }
        if (!hitTestSource.shouldHitTest(node)) {
            m3975hitNearFh5PU_I(NodeCoordinatorKt.m3988access$nextUntilhw7D004(node, hitTestSource.mo3987entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, i, z, f);
            return;
        }
        int i2 = hitTestResult.hitDepth;
        hitTestResult.removeNodesInRange(i2 + 1, hitTestResult.getSize());
        hitTestResult.hitDepth++;
        hitTestResult.values.add(node);
        hitTestResult.distanceFromEdgeAndFlags.add(HitTestResultKt.DistanceAndFlags(f, z, false));
        m3977outOfBoundsHit8NAm7pk(NodeCoordinatorKt.m3988access$nextUntilhw7D004(node, hitTestSource.mo3987entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, i, z, f, true);
        hitTestResult.hitDepth = i2;
    }

    /* renamed from: hitTest-qzLsGqo, reason: not valid java name */
    public final void m3976hitTestqzLsGqo(HitTestSource hitTestSource, long j, HitTestResult hitTestResult, int i, boolean z) {
        boolean z2;
        Modifier.Node nodeM3973headH91voCI = m3973headH91voCI(hitTestSource.mo3987entityTypeOLwlOKw());
        boolean z3 = false;
        if (!m3985withinLayerBoundsk4lQ0M(j)) {
            if (i == PointerType.Companion.m3801getTouchT8wyACA()) {
                float fM3969distanceInMinimumTouchTargettz77jQw = m3969distanceInMinimumTouchTargettz77jQw(j, m3972getMinimumTouchTargetSizeNHjbRc());
                if ((Float.floatToRawIntBits(fM3969distanceInMinimumTouchTargettz77jQw) & Integer.MAX_VALUE) < 2139095040) {
                    if (hitTestResult.hitDepth != CollectionsKt__CollectionsKt.getLastIndex(hitTestResult)) {
                        if (DistanceAndFlags.m3904compareTo9YPOF3E(hitTestResult.m3915findBestHitDistancefn2tFes(), HitTestResultKt.DistanceAndFlags(fM3969distanceInMinimumTouchTargettz77jQw, false, false)) <= 0) {
                            return;
                        }
                    }
                    m3975hitNearFh5PU_I(nodeM3973headH91voCI, hitTestSource, j, hitTestResult, i, false, fM3969distanceInMinimumTouchTargettz77jQw);
                    return;
                }
                return;
            }
            return;
        }
        if (nodeM3973headH91voCI == null) {
            mo3916hitTestChildqzLsGqo(hitTestSource, j, hitTestResult, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & j));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < getMeasuredWidth() && fIntBitsToFloat2 < getMeasuredHeight()) {
            m3974hit5ShdDok(nodeM3973headH91voCI, hitTestSource, j, hitTestResult, i, z);
            return;
        }
        float fM3969distanceInMinimumTouchTargettz77jQw2 = i == PointerType.Companion.m3801getTouchT8wyACA() ? m3969distanceInMinimumTouchTargettz77jQw(j, m3972getMinimumTouchTargetSizeNHjbRc()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fM3969distanceInMinimumTouchTargettz77jQw2) & Integer.MAX_VALUE) < 2139095040) {
            if (hitTestResult.hitDepth == CollectionsKt__CollectionsKt.getLastIndex(hitTestResult)) {
                z2 = z;
            } else {
                z2 = z;
                if (DistanceAndFlags.m3904compareTo9YPOF3E(hitTestResult.m3915findBestHitDistancefn2tFes(), HitTestResultKt.DistanceAndFlags(fM3969distanceInMinimumTouchTargettz77jQw2, z2, false)) > 0) {
                }
            }
            z3 = true;
        } else {
            z2 = z;
        }
        m3977outOfBoundsHit8NAm7pk(nodeM3973headH91voCI, hitTestSource, j, hitTestResult, i, z2, fM3969distanceInMinimumTouchTargettz77jQw2, z3);
    }

    /* renamed from: hitTestChild-qzLsGqo */
    public void mo3916hitTestChildqzLsGqo(HitTestSource hitTestSource, long j, HitTestResult hitTestResult, int i, boolean z) {
        NodeCoordinator nodeCoordinator = this.wrapped;
        if (nodeCoordinator != null) {
            nodeCoordinator.m3976hitTestqzLsGqo(hitTestSource, nodeCoordinator.m3970fromParentPosition8S9VItk(j, true), hitTestResult, i, z);
        }
    }

    public final void invalidateLayer() {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
            return;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            nodeCoordinator.invalidateLayer();
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final boolean isAttached$1() {
        return getTail().isAttached;
    }

    public final boolean isTransparent() {
        if (this.layer != null && this.lastLayerAlpha <= 0.0f) {
            return true;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            return nodeCoordinator.isTransparent();
        }
        return false;
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean isValidOwnerScope() {
        return (this.layer == null || this.released || !getLayoutNode().isAttached$1()) ? false : true;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode, androidx.compose.ui.layout.MeasureScope
    public /* bridge */ /* synthetic */ MeasureResult layout(int i, int i2, Map map, Function1 function1) {
        return super.layout(i, i2, map, function1);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public Rect localBoundingBoxOf(LayoutCoordinates layoutCoordinates, boolean z) {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException(ExpectAttachedLayoutCoordinates);
        }
        if (!layoutCoordinates.isAttached$1()) {
            InlineClassHelperKt.throwIllegalStateException("LayoutCoordinates " + layoutCoordinates + " is not attached!");
        }
        NodeCoordinator coordinator = toCoordinator(layoutCoordinates);
        coordinator.onCoordinatesUsed$ui();
        NodeCoordinator nodeCoordinatorFindCommonAncestor$ui = findCommonAncestor$ui(coordinator);
        MutableRect rectCache = getRectCache();
        rectCache.setLeft(0.0f);
        rectCache.setTop(0.0f);
        rectCache.setRight((int) (layoutCoordinates.mo3828getSizeYbymL2g() >> 32));
        rectCache.setBottom((int) (layoutCoordinates.mo3828getSizeYbymL2g() & 4294967295L));
        while (coordinator != nodeCoordinatorFindCommonAncestor$ui) {
            coordinator.rectInParent$ui(rectCache, z, false);
            if (rectCache.isEmpty()) {
                return Rect.Companion.getZero();
            }
            coordinator = coordinator.wrappedBy;
            coordinator.getClass();
        }
        ancestorToLocal(nodeCoordinatorFindCommonAncestor$ui, rectCache, z);
        return MutableRectKt.toRect(rectCache);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localPositionOf-R5De75A */
    public long mo3829localPositionOfR5De75A(LayoutCoordinates layoutCoordinates, long j) {
        return mo3830localPositionOfS_NoaFU(layoutCoordinates, j, true);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localPositionOf-S_NoaFU */
    public long mo3830localPositionOfS_NoaFU(LayoutCoordinates layoutCoordinates, long j, boolean z) {
        if (layoutCoordinates instanceof LookaheadLayoutCoordinates) {
            LookaheadLayoutCoordinates lookaheadLayoutCoordinates = (LookaheadLayoutCoordinates) layoutCoordinates;
            lookaheadLayoutCoordinates.getCoordinator().onCoordinatesUsed$ui();
            return lookaheadLayoutCoordinates.mo3830localPositionOfS_NoaFU(this, j ^ (-9223372034707292160L), z) ^ (-9223372034707292160L);
        }
        NodeCoordinator coordinator = toCoordinator(layoutCoordinates);
        coordinator.onCoordinatesUsed$ui();
        NodeCoordinator nodeCoordinatorFindCommonAncestor$ui = findCommonAncestor$ui(coordinator);
        while (coordinator != nodeCoordinatorFindCommonAncestor$ui) {
            OwnedLayer ownedLayer = coordinator.layer;
            if (ownedLayer != null) {
                j = ownedLayer.mo3993mapOffset8S9VItk(j, false);
            }
            if (z || !coordinator.isPlacedUnderMotionFrameOfReference) {
                j = IntOffsetKt.m4555plusNvtHpc(j, coordinator.mo3940getPositionnOccac());
            }
            coordinator = coordinator.wrappedBy;
            coordinator.getClass();
        }
        return m3966ancestorToLocalS_NoaFU(nodeCoordinatorFindCommonAncestor$ui, j, z);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToRoot-MK-Hz9U */
    public final long mo3831localToRootMKHz9U(long j) {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException(ExpectAttachedLayoutCoordinates);
        }
        onCoordinatesUsed$ui();
        while (this != null) {
            LayoutNode layoutNode = this.getLayoutNode();
            if (this == layoutNode.getOuterCoordinator$ui() && !layoutNode.getHasPositionalLayerTransformationsInOffsetFromRoot$ui()) {
                long jM4095getOffsetFromRectListForBjo55l4 = LayoutNodeKt.requireOwner(layoutNode).getRectManager().m4095getOffsetFromRectListForBjo55l4(layoutNode);
                if (!IntOffset.m4549equalsimpl0(jM4095getOffsetFromRectListForBjo55l4, IntOffset.Companion.m4553getMaxnOccac())) {
                    return IntOffsetKt.m4555plusNvtHpc(j, jM4095getOffsetFromRectListForBjo55l4);
                }
            }
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                j = ownedLayer.mo3993mapOffset8S9VItk(j, false);
            }
            j = IntOffsetKt.m4555plusNvtHpc(j, this.mo3940getPositionnOccac());
            this = this.wrappedBy;
        }
        return j;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToScreen-MK-Hz9U */
    public final long mo3832localToScreenMKHz9U(long j) {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException(ExpectAttachedLayoutCoordinates);
        }
        return ((AndroidComposeView) LayoutNodeKt.requireOwner(getLayoutNode())).m4016localToScreenMKHz9U(mo3831localToRootMKHz9U(j));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToWindow-MK-Hz9U */
    public final long mo3833localToWindowMKHz9U(long j) {
        return ((AndroidComposeView) LayoutNodeKt.requireOwner(getLayoutNode())).m4013calculatePositionInWindowMKHz9U(mo3831localToRootMKHz9U(j));
    }

    /* renamed from: measure-BRTryo0 */
    public abstract /* synthetic */ Placeable mo3825measureBRTryo0(long j);

    public final void onCoordinatesUsed$ui() {
        getLayoutNode().getLayoutDelegate$ui().onCoordinatesUsed();
    }

    public final void onLayoutModifierNodeChanged() {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    public final void onMeasured() {
        Modifier.Node parent$ui;
        boolean zM3989getIncludeSelfInTraversalH91voCI = NodeKindKt.m3989getIncludeSelfInTraversalH91voCI(128);
        Modifier.Node nodeHeadNode = headNode(zM3989getIncludeSelfInTraversalH91voCI);
        if (nodeHeadNode == null || !DelegatableNodeKt.m3902has64DMado(nodeHeadNode, 128)) {
            return;
        }
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            if (!zM3989getIncludeSelfInTraversalH91voCI) {
                parent$ui = getTail().getParent$ui();
                if (parent$ui == null) {
                }
            }
            parent$ui = getTail();
            for (Modifier.Node nodeHeadNode2 = headNode(zM3989getIncludeSelfInTraversalH91voCI); nodeHeadNode2 != null; nodeHeadNode2 = nodeHeadNode2.getChild$ui()) {
                if ((nodeHeadNode2.getAggregateChildKindSet$ui() & 128) == 0) {
                    break;
                }
                if ((nodeHeadNode2.getKindSet$ui() & 128) != 0) {
                    DelegatingNode delegatingNodeAccess$pop = nodeHeadNode2;
                    ?? mutableVector = 0;
                    while (delegatingNodeAccess$pop != 0) {
                        if (delegatingNodeAccess$pop instanceof MeasuredSizeAwareModifierNode) {
                            ((MeasuredSizeAwareModifierNode) delegatingNodeAccess$pop).mo231onRemeasuredozmzZPI(m3844getMeasuredSizeYbymL2g());
                        } else if ((delegatingNodeAccess$pop.getKindSet$ui() & 128) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                            Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                            int i = 0;
                            delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                            mutableVector = mutableVector;
                            while (delegate$ui != null) {
                                if ((delegate$ui.getKindSet$ui() & 128) != 0) {
                                    i++;
                                    mutableVector = mutableVector;
                                    if (i == 1) {
                                        delegatingNodeAccess$pop = delegate$ui;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                        }
                                        if (delegatingNodeAccess$pop != 0) {
                                            mutableVector.add(delegatingNodeAccess$pop);
                                            delegatingNodeAccess$pop = 0;
                                        }
                                        mutableVector.add(delegate$ui);
                                    }
                                }
                                delegate$ui = delegate$ui.getChild$ui();
                                delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                mutableVector = mutableVector;
                            }
                            if (i == 1) {
                            }
                        }
                        delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                    }
                }
                if (nodeHeadNode2 == parent$ui) {
                    break;
                }
            }
        } finally {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void onPlaced() {
        boolean zM3989getIncludeSelfInTraversalH91voCI = NodeKindKt.m3989getIncludeSelfInTraversalH91voCI(4194304);
        Modifier.Node tail = getTail();
        if (!zM3989getIncludeSelfInTraversalH91voCI && (tail = tail.getParent$ui()) == null) {
            return;
        }
        for (Modifier.Node nodeHeadNode = headNode(zM3989getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.getAggregateChildKindSet$ui() & 4194304) != 0; nodeHeadNode = nodeHeadNode.getChild$ui()) {
            if ((nodeHeadNode.getKindSet$ui() & 4194304) != 0) {
                DelegatingNode delegatingNodeAccess$pop = nodeHeadNode;
                ?? mutableVector = 0;
                while (delegatingNodeAccess$pop != 0) {
                    if (delegatingNodeAccess$pop instanceof LayoutAwareModifierNode) {
                        ((LayoutAwareModifierNode) delegatingNodeAccess$pop).onPlaced(this);
                    } else if ((delegatingNodeAccess$pop.getKindSet$ui() & 4194304) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                        Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                        int i = 0;
                        delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                        mutableVector = mutableVector;
                        while (delegate$ui != null) {
                            if ((delegate$ui.getKindSet$ui() & 4194304) != 0) {
                                i++;
                                mutableVector = mutableVector;
                                if (i == 1) {
                                    delegatingNodeAccess$pop = delegate$ui;
                                } else {
                                    if (mutableVector == 0) {
                                        mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                    }
                                    if (delegatingNodeAccess$pop != 0) {
                                        mutableVector.add(delegatingNodeAccess$pop);
                                        delegatingNodeAccess$pop = 0;
                                    }
                                    mutableVector.add(delegate$ui);
                                }
                            }
                            delegate$ui = delegate$ui.getChild$ui();
                            delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                            mutableVector = mutableVector;
                        }
                        if (i == 1) {
                        }
                    }
                    delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                }
            }
            if (nodeHeadNode == tail) {
                return;
            }
        }
    }

    public final void onRelease() {
        this.released = true;
        this.invalidateParentLayer.invoke();
        releaseLayer();
        if (IntOffset.m4549equalsimpl0(mo3940getPositionnOccac(), IntOffset.Companion.m4554getZeronOccac())) {
            return;
        }
        getLayoutNode().onCoordinatorRectChanged$ui(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void onUnplaced() {
        boolean zM3989getIncludeSelfInTraversalH91voCI = NodeKindKt.m3989getIncludeSelfInTraversalH91voCI(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
        Modifier.Node nodeHeadNode = headNode(zM3989getIncludeSelfInTraversalH91voCI);
        if (nodeHeadNode == null || !DelegatableNodeKt.m3902has64DMado(nodeHeadNode, ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE)) {
            return;
        }
        Modifier.Node tail = getTail();
        if (!zM3989getIncludeSelfInTraversalH91voCI && (tail = tail.getParent$ui()) == null) {
            return;
        }
        for (Modifier.Node nodeHeadNode2 = headNode(zM3989getIncludeSelfInTraversalH91voCI); nodeHeadNode2 != null && (nodeHeadNode2.getAggregateChildKindSet$ui() & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0; nodeHeadNode2 = nodeHeadNode2.getChild$ui()) {
            if ((nodeHeadNode2.getKindSet$ui() & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0) {
                DelegatingNode delegatingNodeAccess$pop = nodeHeadNode2;
                ?? mutableVector = 0;
                while (delegatingNodeAccess$pop != 0) {
                    if (delegatingNodeAccess$pop instanceof UnplacedAwareModifierNode) {
                        ((UnplacedAwareModifierNode) delegatingNodeAccess$pop).onUnplaced();
                    } else if ((delegatingNodeAccess$pop.getKindSet$ui() & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                        Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                        int i = 0;
                        delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                        mutableVector = mutableVector;
                        while (delegate$ui != null) {
                            if ((delegate$ui.getKindSet$ui() & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0) {
                                i++;
                                mutableVector = mutableVector;
                                if (i == 1) {
                                    delegatingNodeAccess$pop = delegate$ui;
                                } else {
                                    if (mutableVector == 0) {
                                        mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                    }
                                    if (delegatingNodeAccess$pop != 0) {
                                        mutableVector.add(delegatingNodeAccess$pop);
                                        delegatingNodeAccess$pop = 0;
                                    }
                                    mutableVector.add(delegate$ui);
                                }
                            }
                            delegate$ui = delegate$ui.getChild$ui();
                            delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                            mutableVector = mutableVector;
                        }
                        if (i == 1) {
                        }
                    }
                    delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                }
            }
            if (nodeHeadNode2 == tail) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0104 A[PHI: r2
  0x0104: PHI (r2v12 androidx.compose.runtime.collection.MutableVector) = 
  (r2v1 androidx.compose.runtime.collection.MutableVector)
  (r2v1 androidx.compose.runtime.collection.MutableVector)
  (r2v14 androidx.compose.runtime.collection.MutableVector)
 binds: [B:29:0x00c9, B:31:0x00cd, B:45:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.ui.Modifier$Node] */
    /* renamed from: outOfBoundsHit-8NAm7pk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m3977outOfBoundsHit8NAm7pk(final androidx.compose.ui.Modifier.Node r13, final androidx.compose.ui.node.NodeCoordinator.HitTestSource r14, final long r15, final androidx.compose.ui.node.HitTestResult r17, int r18, final boolean r19, final float r20, final boolean r21) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.m3977outOfBoundsHit8NAm7pk(androidx.compose.ui.Modifier$Node, androidx.compose.ui.node.NodeCoordinator$HitTestSource, long, androidx.compose.ui.node.HitTestResult, int, boolean, float, boolean):void");
    }

    public void performDraw(Canvas canvas, GraphicsLayer graphicsLayer) {
        NodeCoordinator nodeCoordinator = this.wrapped;
        if (nodeCoordinator != null) {
            nodeCoordinator.draw(canvas, graphicsLayer);
        }
    }

    /* renamed from: performingMeasure-K40F9xA, reason: not valid java name */
    public final Placeable m3978performingMeasureK40F9xA(long j, Function0 function0) {
        m3848setMeasurementConstraintsBRTryo0(j);
        return (Placeable) function0.invoke();
    }

    @Override // androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno */
    public void mo3846placeAtf8xVGno(long j, float f, GraphicsLayer graphicsLayer) {
        if (!this.forcePlaceWithLookaheadOffset) {
            m3979placeSelfMLgxB_4(j, f, null, graphicsLayer);
            return;
        }
        LookaheadDelegate lookaheadDelegate = getLookaheadDelegate();
        lookaheadDelegate.getClass();
        m3979placeSelfMLgxB_4(lookaheadDelegate.mo3940getPositionnOccac(), f, null, graphicsLayer);
    }

    /* renamed from: placeSelf-MLgxB_4, reason: not valid java name */
    public final void m3979placeSelfMLgxB_4(long j, float f, Function1 function1, GraphicsLayer graphicsLayer) {
        if (graphicsLayer != null) {
            if (function1 != null) {
                InlineClassHelperKt.throwIllegalArgumentException("both ways to create layers shouldn't be used together");
            }
            if (this.explicitLayer != graphicsLayer) {
                this.explicitLayer = null;
                updateLayerBlock(null, false);
                this.explicitLayer = graphicsLayer;
            }
            if (this.layer == null) {
                OwnedLayer ownedLayerCreateLayer = LayoutNodeKt.requireOwner(getLayoutNode()).createLayer(getDrawBlock(), this.invalidateParentLayer, graphicsLayer);
                ownedLayerCreateLayer.mo3995resizeozmzZPI(m3844getMeasuredSizeYbymL2g());
                ownedLayerCreateLayer.mo3994movegyyYBs(j);
                this.layer = ownedLayerCreateLayer;
                getLayoutNode().setInnerLayerCoordinatorIsDirty$ui(true);
                this.invalidateParentLayer.invoke();
            }
        } else {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
                updateLayerBlock(null, false);
            }
            updateLayerBlock(function1, false);
        }
        if (!IntOffset.m4549equalsimpl0(mo3940getPositionnOccac(), j)) {
            ((AndroidComposeView) LayoutNodeKt.requireOwner(getLayoutNode())).voteFrameRate(FrameRateCategory.Companion.m2717getHighNSsRyOo());
            m3981setPositiongyyYBs(j);
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                ownedLayer.mo3994movegyyYBs(j);
            } else {
                NodeCoordinator nodeCoordinator = this.wrappedBy;
                if (nodeCoordinator != null) {
                    nodeCoordinator.invalidateLayer();
                }
            }
            getLayoutNode().onCoordinatorRectChanged$ui(this);
            invalidateAlignmentLinesFromPositionChange(this);
            Owner owner$ui = getLayoutNode().getOwner$ui();
            if (owner$ui != null) {
                owner$ui.onLayoutChange(getLayoutNode());
            }
        }
        this.zIndex = f;
        if (this == getLayoutNode().getOuterCoordinator$ui()) {
            LayoutNodeKt.requireOwner(getLayoutNode()).getRectManager().recalculateRectIfDirty(getLayoutNode());
        }
        if (this.isPlacingForAlignment) {
            return;
        }
        captureRulersIfNeeded$ui(getMeasureResult$ui());
    }

    /* renamed from: placeSelfApparentToRealOffset-MLgxB_4, reason: not valid java name */
    public final void m3980placeSelfApparentToRealOffsetMLgxB_4(long j, float f, Function1 function1, GraphicsLayer graphicsLayer) {
        m3979placeSelfMLgxB_4(IntOffset.m4551plusqkQi6aY(j, m3843getApparentToRealOffsetnOccac()), f, function1, graphicsLayer);
    }

    public final void rectInParent$ui(MutableRect mutableRect, boolean z, boolean z2) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            if (this.isClipping) {
                if (z2) {
                    long jM3972getMinimumTouchTargetSizeNHjbRc = m3972getMinimumTouchTargetSizeNHjbRc();
                    long jM3967calculateMinimumTouchTargetOffsetC6jSQ5I = m3967calculateMinimumTouchTargetOffsetC6jSQ5I(mutableRect, jM3972getMinimumTouchTargetSizeNHjbRc);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jM3967calculateMinimumTouchTargetOffsetC6jSQ5I >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM3967calculateMinimumTouchTargetOffsetC6jSQ5I & 4294967295L));
                    long jMo3828getSizeYbymL2g = mo3828getSizeYbymL2g();
                    float f = (int) (jMo3828getSizeYbymL2g >> 32);
                    int i = (int) (jM3972getMinimumTouchTargetSizeNHjbRc >> 32);
                    float f2 = (int) (jMo3828getSizeYbymL2g & 4294967295L);
                    int i2 = (int) (jM3972getMinimumTouchTargetSizeNHjbRc & 4294967295L);
                    mutableRect.intersect(fIntBitsToFloat, fIntBitsToFloat2, Math.min(Float.intBitsToFloat(i) + f, Math.max(f, Float.intBitsToFloat(i) + fIntBitsToFloat)), Math.min(Float.intBitsToFloat(i2) + f2, Math.max(f2, Float.intBitsToFloat(i2) + fIntBitsToFloat2)));
                } else if (z) {
                    mutableRect.intersect(0.0f, 0.0f, (int) (mo3828getSizeYbymL2g() >> 32), (int) (mo3828getSizeYbymL2g() & 4294967295L));
                }
                if (mutableRect.isEmpty()) {
                    return;
                }
            }
            ownedLayer.mapBounds(mutableRect, false);
        }
        float fMo3940getPositionnOccac = (int) (mo3940getPositionnOccac() >> 32);
        mutableRect.setLeft(mutableRect.getLeft() + fMo3940getPositionnOccac);
        mutableRect.setRight(mutableRect.getRight() + fMo3940getPositionnOccac);
        float fMo3940getPositionnOccac2 = (int) (mo3940getPositionnOccac() & 4294967295L);
        mutableRect.setTop(mutableRect.getTop() + fMo3940getPositionnOccac2);
        mutableRect.setBottom(mutableRect.getBottom() + fMo3940getPositionnOccac2);
    }

    public final void releaseLayer() {
        if (this.layer != null) {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
            }
            updateLayerBlock(null, false);
            LayoutNode layoutNode = getLayoutNode();
            LayoutNode.Companion companion = LayoutNode.Companion;
            layoutNode.requestRelayout$ui(false);
        }
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final void replace$ui() {
        GraphicsLayer graphicsLayer = this.explicitLayer;
        if (graphicsLayer != null) {
            mo3846placeAtf8xVGno(mo3940getPositionnOccac(), this.zIndex, graphicsLayer);
        } else {
            mo3826placeAtf8xVGno(mo3940getPositionnOccac(), this.zIndex, this.layerBlock);
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: screenToLocal-MK-Hz9U */
    public final long mo3834screenToLocalMKHz9U(long j) {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException(ExpectAttachedLayoutCoordinates);
        }
        return mo3829localPositionOfR5De75A(LayoutCoordinatesKt.findRootCoordinates(this), ((AndroidComposeView) LayoutNodeKt.requireOwner(getLayoutNode())).m4018screenToLocalMKHz9U(j));
    }

    public final void setForceMeasureWithLookaheadConstraints$ui(boolean z) {
        this.forceMeasureWithLookaheadConstraints = z;
    }

    public final void setForcePlaceWithLookaheadOffset$ui(boolean z) {
        this.forcePlaceWithLookaheadOffset = z;
    }

    public final void setLastClip$ui(boolean z) {
        this.lastClip = z;
    }

    public final void setLastShape$ui(Shape shape) {
        this.lastShape = shape;
    }

    public abstract void setLookaheadDelegate(LookaheadDelegate lookaheadDelegate);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [androidx.compose.runtime.collection.MutableVector] */
    public void setMeasureResult$ui(MeasureResult measureResult) {
        NodeCoordinator nodeCoordinator;
        MeasureResult measureResult2 = this._measureResult;
        if (measureResult != measureResult2) {
            this._measureResult = measureResult;
            if (measureResult2 == null || measureResult.getWidth() != measureResult2.getWidth() || measureResult.getHeight() != measureResult2.getHeight()) {
                int width = measureResult.getWidth();
                int height = measureResult.getHeight();
                OwnedLayer ownedLayer = this.layer;
                if (ownedLayer != null) {
                    ownedLayer.mo3995resizeozmzZPI((width << 32) | (height & 4294967295L));
                } else if (getLayoutNode().getMeasurePassDelegate$ui().isPlaced && (nodeCoordinator = this.wrappedBy) != null) {
                    nodeCoordinator.invalidateLayer();
                }
                m3847setMeasuredSizeozmzZPI((height & 4294967295L) | (width << 32));
                if (this.layerBlock != null) {
                    updateLayerParameters(false);
                }
                boolean zM3989getIncludeSelfInTraversalH91voCI = NodeKindKt.m3989getIncludeSelfInTraversalH91voCI(4);
                Modifier.Node tail = getTail();
                if (zM3989getIncludeSelfInTraversalH91voCI || (tail = tail.getParent$ui()) != null) {
                    for (Modifier.Node nodeHeadNode = headNode(zM3989getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.getAggregateChildKindSet$ui() & 4) != 0; nodeHeadNode = nodeHeadNode.getChild$ui()) {
                        if ((nodeHeadNode.getKindSet$ui() & 4) != 0) {
                            DelegatingNode delegatingNodeAccess$pop = nodeHeadNode;
                            ?? mutableVector = 0;
                            while (delegatingNodeAccess$pop != 0) {
                                if (delegatingNodeAccess$pop instanceof DrawModifierNode) {
                                    ((DrawModifierNode) delegatingNodeAccess$pop).onMeasureResultChanged();
                                } else if ((delegatingNodeAccess$pop.getKindSet$ui() & 4) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                                    Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                                    int i = 0;
                                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                    mutableVector = mutableVector;
                                    while (delegate$ui != null) {
                                        if ((delegate$ui.getKindSet$ui() & 4) != 0) {
                                            i++;
                                            mutableVector = mutableVector;
                                            if (i == 1) {
                                                delegatingNodeAccess$pop = delegate$ui;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (delegatingNodeAccess$pop != 0) {
                                                    mutableVector.add(delegatingNodeAccess$pop);
                                                    delegatingNodeAccess$pop = 0;
                                                }
                                                mutableVector.add(delegate$ui);
                                            }
                                        }
                                        delegate$ui = delegate$ui.getChild$ui();
                                        delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                        mutableVector = mutableVector;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                            }
                        }
                        if (nodeHeadNode == tail) {
                            break;
                        }
                    }
                }
                Owner owner$ui = getLayoutNode().getOwner$ui();
                if (owner$ui != null) {
                    owner$ui.onLayoutChange(getLayoutNode());
                }
                getLayoutNode().onCoordinatorRectChanged$ui(this);
            }
            MutableObjectIntMap mutableObjectIntMap = this.oldAlignmentLines;
            if ((mutableObjectIntMap == null || mutableObjectIntMap._size == 0) && measureResult.getAlignmentLines().isEmpty()) {
                return;
            }
            MutableObjectIntMap mutableObjectIntMap2 = this.oldAlignmentLines;
            Map<AlignmentLine, Integer> alignmentLines = measureResult.getAlignmentLines();
            if (mutableObjectIntMap2 != null && mutableObjectIntMap2.getSize() == alignmentLines.size()) {
                Object[] objArr = mutableObjectIntMap2.keys;
                int[] iArr = mutableObjectIntMap2.values;
                long[] jArr = mutableObjectIntMap2.metadata;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i2 = 0;
                loop0: while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                int i5 = (i2 << 3) + i4;
                                Object obj = objArr[i5];
                                int i6 = iArr[i5];
                                Integer num = alignmentLines.get((AlignmentLine) obj);
                                if (num == null || num.intValue() != i6) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            return;
                        }
                    }
                    if (i2 == length) {
                        return;
                    } else {
                        i2++;
                    }
                }
            }
            getAlignmentLinesOwner().getAlignmentLines().onAlignmentsChanged();
            MutableObjectIntMap mutableObjectIntMapMutableObjectIntMapOf = this.oldAlignmentLines;
            if (mutableObjectIntMapMutableObjectIntMapOf == null) {
                mutableObjectIntMapMutableObjectIntMapOf = ObjectIntMapKt.mutableObjectIntMapOf();
                this.oldAlignmentLines = mutableObjectIntMapMutableObjectIntMapOf;
            }
            mutableObjectIntMapMutableObjectIntMapOf.clear();
            for (Map.Entry<AlignmentLine, Integer> entry : measureResult.getAlignmentLines().entrySet()) {
                mutableObjectIntMapMutableObjectIntMapOf.set(entry.getValue().intValue(), entry.getKey());
            }
        }
    }

    /* renamed from: setPosition--gyyYBs, reason: not valid java name */
    public void m3981setPositiongyyYBs(long j) {
        this.position = j;
    }

    public final void setWasLayerBlockInvoked$ui(boolean z) {
        this.wasLayerBlockInvoked = z;
    }

    public final void setWrapped$ui(NodeCoordinator nodeCoordinator) {
        this.wrapped = nodeCoordinator;
    }

    public final void setWrappedBy$ui(NodeCoordinator nodeCoordinator) {
        this.wrappedBy = nodeCoordinator;
    }

    public final void setZIndex(float f) {
        this.zIndex = f;
    }

    /* renamed from: speculativeHit-Fh5PU_I, reason: not valid java name */
    public final void m3982speculativeHitFh5PU_I(final Modifier.Node node, final HitTestSource hitTestSource, final long j, final HitTestResult hitTestResult, final int i, final boolean z, final float f) {
        if (node == null) {
            mo3916hitTestChildqzLsGqo(hitTestSource, j, hitTestResult, i, z);
            return;
        }
        if (!hitTestSource.shouldHitTest(node)) {
            m3982speculativeHitFh5PU_I(NodeCoordinatorKt.m3988access$nextUntilhw7D004(node, hitTestSource.mo3987entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, i, z, f);
        } else if (hitTestSource.interceptOutOfBoundsChildEvents(node)) {
            hitTestResult.speculativeHit(node, f, z, new Function0() { // from class: androidx.compose.ui.node.NodeCoordinator$speculativeHit$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    NodeCoordinator nodeCoordinator = this.this$0;
                    Modifier.Node nodeM3988access$nextUntilhw7D004 = NodeCoordinatorKt.m3988access$nextUntilhw7D004(node, hitTestSource.mo3987entityTypeOLwlOKw());
                    NodeCoordinator.HitTestSource hitTestSource2 = hitTestSource;
                    long j2 = j;
                    HitTestResult hitTestResult2 = hitTestResult;
                    int i2 = i;
                    boolean z2 = z;
                    float f2 = f;
                    NodeCoordinator.Companion companion = NodeCoordinator.Companion;
                    nodeCoordinator.m3977outOfBoundsHit8NAm7pk(nodeM3988access$nextUntilhw7D004, hitTestSource2, j2, hitTestResult2, i2, z2, f2, false);
                    return Unit.INSTANCE;
                }
            });
        } else {
            m3977outOfBoundsHit8NAm7pk(NodeCoordinatorKt.m3988access$nextUntilhw7D004(node, hitTestSource.mo3987entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, i, z, f, false);
        }
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
    public /* bridge */ /* synthetic */ Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }

    public final Rect touchBoundsInRoot() {
        if (!getTail().isAttached) {
            return Rect.Companion.getZero();
        }
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutCoordinatesKt.findRootCoordinates(this);
        MutableRect rectCache = getRectCache();
        long jM3968calculateMinimumTouchTargetPaddingE7KxVPU = m3968calculateMinimumTouchTargetPaddingE7KxVPU(m3972getMinimumTouchTargetSizeNHjbRc());
        int i = (int) (jM3968calculateMinimumTouchTargetPaddingE7KxVPU >> 32);
        rectCache.setLeft(-Float.intBitsToFloat(i));
        int i2 = (int) (jM3968calculateMinimumTouchTargetPaddingE7KxVPU & 4294967295L);
        rectCache.setTop(-Float.intBitsToFloat(i2));
        rectCache.setRight(Float.intBitsToFloat(i) + getMeasuredWidth());
        rectCache.setBottom(Float.intBitsToFloat(i2) + getMeasuredHeight());
        while (this != layoutCoordinatesFindRootCoordinates) {
            this.rectInParent$ui(rectCache, false, true);
            if (rectCache.isEmpty()) {
                return Rect.Companion.getZero();
            }
            this = this.wrappedBy;
            this.getClass();
        }
        return MutableRectKt.toRect(rectCache);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: transformFrom-EL8BTi8 */
    public void mo3835transformFromEL8BTi8(LayoutCoordinates layoutCoordinates, float[] fArr) {
        NodeCoordinator coordinator = toCoordinator(layoutCoordinates);
        coordinator.onCoordinatesUsed$ui();
        NodeCoordinator nodeCoordinatorFindCommonAncestor$ui = findCommonAncestor$ui(coordinator);
        Matrix.m3096resetimpl(fArr);
        coordinator.m3984transformToAncestorEL8BTi8(nodeCoordinatorFindCommonAncestor$ui, fArr);
        m3983transformFromAncestorEL8BTi8(nodeCoordinatorFindCommonAncestor$ui, fArr);
    }

    /* renamed from: transformFromAncestor-EL8BTi8, reason: not valid java name */
    public final void m3983transformFromAncestorEL8BTi8(NodeCoordinator nodeCoordinator, float[] fArr) {
        if (Intrinsics.areEqual(nodeCoordinator, this)) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        nodeCoordinator2.getClass();
        nodeCoordinator2.m3983transformFromAncestorEL8BTi8(nodeCoordinator, fArr);
        if (!IntOffset.m4549equalsimpl0(mo3940getPositionnOccac(), IntOffset.Companion.m4554getZeronOccac())) {
            float[] fArr2 = tmpMatrix;
            Matrix.m3096resetimpl(fArr2);
            Matrix.m3104translateimpl(fArr2, -((int) (mo3940getPositionnOccac() >> 32)), -((int) (mo3940getPositionnOccac() & 4294967295L)));
            Matrix.m3102timesAssign58bKbWc(fArr, fArr2);
        }
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.mo3991inverseTransform58bKbWc(fArr);
        }
    }

    /* renamed from: transformToAncestor-EL8BTi8, reason: not valid java name */
    public final void m3984transformToAncestorEL8BTi8(NodeCoordinator nodeCoordinator, float[] fArr) {
        while (!this.equals(nodeCoordinator)) {
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                ownedLayer.mo3996transform58bKbWc(fArr);
            }
            if (!IntOffset.m4549equalsimpl0(this.mo3940getPositionnOccac(), IntOffset.Companion.m4554getZeronOccac())) {
                float[] fArr2 = tmpMatrix;
                Matrix.m3096resetimpl(fArr2);
                Matrix.m3104translateimpl(fArr2, (int) (r0 >> 32), (int) (r0 & 4294967295L));
                Matrix.m3102timesAssign58bKbWc(fArr, fArr2);
            }
            this = this.wrappedBy;
            this.getClass();
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: transformToScreen-58bKbWc */
    public void mo3836transformToScreen58bKbWc(float[] fArr) {
        Owner ownerRequireOwner = LayoutNodeKt.requireOwner(getLayoutNode());
        NodeCoordinator coordinator = toCoordinator(LayoutCoordinatesKt.findRootCoordinates(this));
        m3984transformToAncestorEL8BTi8(coordinator, fArr);
        if (ownerRequireOwner instanceof MatrixPositionCalculator) {
            ((MatrixPositionCalculator) ownerRequireOwner).mo3739localToScreen58bKbWc(fArr);
            return;
        }
        long jPositionOnScreen = LayoutCoordinatesKt.positionOnScreen(coordinator);
        if ((9223372034707292159L & jPositionOnScreen) != 9205357640488583168L) {
            Matrix.m3104translateimpl(fArr, Float.intBitsToFloat((int) (jPositionOnScreen >> 32)), Float.intBitsToFloat((int) (jPositionOnScreen & 4294967295L)));
        }
    }

    public final void updateLayerBlock(Function1 function1, boolean z) {
        Owner owner$ui;
        if (function1 != null && this.explicitLayer != null) {
            InlineClassHelperKt.throwIllegalArgumentException("layerBlock can't be provided when explicitLayer is provided");
        }
        LayoutNode layoutNode = getLayoutNode();
        boolean z2 = (!z && this.layerBlock == function1 && Intrinsics.areEqual(this.layerDensity, layoutNode.getDensity()) && this.layerLayoutDirection == layoutNode.getLayoutDirection()) ? false : true;
        this.layerDensity = layoutNode.getDensity();
        this.layerLayoutDirection = layoutNode.getLayoutDirection();
        if (!layoutNode.isAttached$1() || function1 == null) {
            this.layerBlock = null;
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                if (!MatrixKt.m3106isIdentity58bKbWc(ownedLayer.mo3990getUnderlyingMatrixsQKQjiQ())) {
                    layoutNode.onCoordinatorRectChanged$ui(this);
                }
                ownedLayer.destroy();
                this.layer = null;
                layoutNode.setInnerLayerCoordinatorIsDirty$ui(true);
                this.invalidateParentLayer.invoke();
                if (getTail().isAttached && layoutNode.getMeasurePassDelegate$ui().isPlaced && (owner$ui = layoutNode.getOwner$ui()) != null) {
                    owner$ui.onLayoutChange(layoutNode);
                }
            }
            this.lastLayerDrawingWasSkipped = false;
            return;
        }
        this.layerBlock = function1;
        if (this.layer != null) {
            if (z2) {
                updateLayerParameters(true);
                return;
            }
            return;
        }
        Owner ownerRequireOwner = LayoutNodeKt.requireOwner(layoutNode);
        Function2 drawBlock = getDrawBlock();
        Function0 function0 = this.invalidateParentLayer;
        Owner.Companion companion = Owner.Companion;
        OwnedLayer ownedLayerCreateLayer = ownerRequireOwner.createLayer(drawBlock, function0, null);
        ownedLayerCreateLayer.mo3995resizeozmzZPI(m3844getMeasuredSizeYbymL2g());
        ownedLayerCreateLayer.mo3994movegyyYBs(mo3940getPositionnOccac());
        this.layer = ownedLayerCreateLayer;
        updateLayerParameters(true);
        layoutNode.setInnerLayerCoordinatorIsDirty$ui(true);
        this.invalidateParentLayer.invoke();
    }

    public final void updateLayerParameters(boolean z) {
        Owner owner$ui;
        if (this.explicitLayer != null) {
            return;
        }
        OwnedLayer ownedLayer = this.layer;
        final Function1 function1 = this.layerBlock;
        if (ownedLayer == null) {
            if (function1 == null) {
                return;
            }
            InlineClassHelperKt.throwIllegalStateException("null layer with a non-null layerBlock");
            return;
        }
        if (function1 == null) {
            throw AndroidAutofill$$ExternalSyntheticOutline0.m("updateLayerParameters requires a non-null layerBlock");
        }
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = graphicsLayerScope;
        reusableGraphicsLayerScope.reset();
        reusableGraphicsLayerScope.setGraphicsDensity$ui(getLayoutNode().getDensity());
        reusableGraphicsLayerScope.setLayoutDirection$ui(getLayoutNode().getLayoutDirection());
        reusableGraphicsLayerScope.m3135setSizeuvyYCjk(IntSizeKt.m4581toSizeozmzZPI(mo3828getSizeYbymL2g()));
        getSnapshotObserver().observer.observeReads(this, onCommitAffectingLayerParams, new Function0() { // from class: androidx.compose.ui.node.NodeCoordinator.updateLayerParameters.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                function1.invoke(NodeCoordinator.graphicsLayerScope);
                boolean zAreEqual = Intrinsics.areEqual(this.getLastShape$ui(), NodeCoordinator.graphicsLayerScope.getShape());
                boolean z2 = this.getLastClip$ui() != NodeCoordinator.graphicsLayerScope.getClip();
                if (!zAreEqual || z2) {
                    this.setLastShape$ui(NodeCoordinator.graphicsLayerScope.getShape());
                    this.setLastClip$ui(NodeCoordinator.graphicsLayerScope.getClip());
                    if (this.getWasLayerBlockInvoked$ui() && (z2 || (this.getLastClip$ui() && !zAreEqual))) {
                        this.getLayoutNode().invalidateSemantics$ui();
                    }
                }
                this.setWasLayerBlockInvoked$ui(true);
                NodeCoordinator.graphicsLayerScope.updateOutline$ui();
                return Unit.INSTANCE;
            }
        });
        LayerPositionalProperties layerPositionalProperties = this.layerPositionalProperties;
        if (layerPositionalProperties == null) {
            layerPositionalProperties = new LayerPositionalProperties();
            this.layerPositionalProperties = layerPositionalProperties;
        }
        LayerPositionalProperties layerPositionalProperties2 = tmpLayerPositionalProperties;
        layerPositionalProperties2.copyFrom(layerPositionalProperties);
        layerPositionalProperties.copyFrom(reusableGraphicsLayerScope);
        ownedLayer.updateLayerProperties(reusableGraphicsLayerScope);
        boolean z2 = this.isClipping;
        this.isClipping = reusableGraphicsLayerScope.getClip();
        this.lastLayerAlpha = reusableGraphicsLayerScope.getAlpha();
        boolean zHasSameValuesAs = layerPositionalProperties2.hasSameValuesAs(layerPositionalProperties);
        if (z && ((!zHasSameValuesAs || z2 != this.isClipping) && (owner$ui = getLayoutNode().getOwner$ui()) != null)) {
            owner$ui.onLayoutChange(getLayoutNode());
        }
        if (zHasSameValuesAs) {
            return;
        }
        LayoutNode layoutNode = getLayoutNode();
        layoutNode.onCoordinatorRectChanged$ui(this);
        if (layoutNode.getGloballyPositionedObservers() > 0) {
            LayoutNodeKt.requireOwner(layoutNode).requestOnPositionedCallback(layoutNode);
        }
    }

    public final void visitNodes(int i, boolean z, Function1 function1) {
        Modifier.Node tail = getTail();
        if (!z && (tail = tail.getParent$ui()) == null) {
            return;
        }
        for (Modifier.Node nodeHeadNode = headNode(z); nodeHeadNode != null && (nodeHeadNode.getAggregateChildKindSet$ui() & i) != 0; nodeHeadNode = nodeHeadNode.getChild$ui()) {
            if ((nodeHeadNode.getKindSet$ui() & i) != 0) {
                function1.invoke(nodeHeadNode);
            }
            if (nodeHeadNode == tail) {
                return;
            }
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: windowToLocal-MK-Hz9U */
    public final long mo3837windowToLocalMKHz9U(long j) {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException(ExpectAttachedLayoutCoordinates);
        }
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutCoordinatesKt.findRootCoordinates(this);
        return mo3829localPositionOfR5De75A(layoutCoordinatesFindRootCoordinates, Offset.m2834minusMKHz9U(((AndroidComposeView) LayoutNodeKt.requireOwner(getLayoutNode())).m4012calculateLocalPositionMKHz9U(j), LayoutCoordinatesKt.positionInRoot(layoutCoordinatesFindRootCoordinates)));
    }

    public final void withPositionTranslation(Canvas canvas, Function1 function1) {
        float fMo3940getPositionnOccac = (int) (mo3940getPositionnOccac() >> 32);
        float fMo3940getPositionnOccac2 = (int) (mo3940getPositionnOccac() & 4294967295L);
        canvas.translate(fMo3940getPositionnOccac, fMo3940getPositionnOccac2);
        function1.invoke(canvas);
        canvas.translate(-fMo3940getPositionnOccac, -fMo3940getPositionnOccac2);
    }

    /* renamed from: withinLayerBounds-k-4lQ0M, reason: not valid java name */
    public final boolean m3985withinLayerBoundsk4lQ0M(long j) {
        if ((((9187343241974906880L ^ (j & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        OwnedLayer ownedLayer = this.layer;
        return ownedLayer == null || !this.isClipping || ownedLayer.mo3992isInLayerk4lQ0M(j);
    }

    @Override // androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno */
    public void mo3826placeAtf8xVGno(long j, float f, Function1 function1) {
        if (this.forcePlaceWithLookaheadOffset) {
            LookaheadDelegate lookaheadDelegate = getLookaheadDelegate();
            lookaheadDelegate.getClass();
            m3979placeSelfMLgxB_4(lookaheadDelegate.mo3940getPositionnOccac(), f, function1, null);
            return;
        }
        m3979placeSelfMLgxB_4(j, f, function1, null);
    }
}
