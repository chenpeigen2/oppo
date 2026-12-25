package androidx.compose.ui.node;

import android.os.Trace;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.RootForTest;
import androidx.compose.ui.unit.Constraints;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MeasureAndLayoutDelegate {
    private final LayoutTreeConsistencyChecker consistencyChecker;
    public boolean duringFullMeasureLayoutPass;
    public boolean duringMeasureLayout;
    public final long measureIteration;
    private final MutableVector onLayoutCompletedListeners;
    private final OnPositionedDispatcher onPositionedDispatcher;
    private final MutableVector postponedMeasureRequests;
    private final DepthSortedSetsForDifferentPasses relayoutNodes;
    private final LayoutNode root;
    private Constraints rootConstraints;
    private RootForTest.UncaughtExceptionHandler uncaughtExceptionHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class PostponedRequest {
        public final boolean isForced;
        public final boolean isLookahead;
        private final LayoutNode node;

        public PostponedRequest(LayoutNode layoutNode, boolean z, boolean z2) {
            this.node = layoutNode;
            this.isLookahead = z;
            this.isForced = z2;
        }

        public final LayoutNode getNode() {
            return this.node;
        }
    }

    public MeasureAndLayoutDelegate(LayoutNode layoutNode) {
        this.root = layoutNode;
        Owner.Companion companion = Owner.Companion;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = new DepthSortedSetsForDifferentPasses(companion.getEnableExtraAssertions());
        this.relayoutNodes = depthSortedSetsForDifferentPasses;
        this.onPositionedDispatcher = new OnPositionedDispatcher();
        this.onLayoutCompletedListeners = new MutableVector(new Owner.OnLayoutCompletedListener[16], 0);
        this.measureIteration = 1L;
        MutableVector mutableVector = new MutableVector(new PostponedRequest[16], 0);
        this.postponedMeasureRequests = mutableVector;
        this.consistencyChecker = companion.getEnableExtraAssertions() ? new LayoutTreeConsistencyChecker(layoutNode, depthSortedSetsForDifferentPasses, mutableVector.asMutableList()) : null;
    }

    public static final boolean access$remeasureAndRelayoutIfNeeded(MeasureAndLayoutDelegate measureAndLayoutDelegate, LayoutNode layoutNode, boolean z) {
        Constraints constraints;
        LayoutNode parent$ui;
        if (!layoutNode.isDeactivated && isUsedInMeasureOrLayout(layoutNode)) {
            if (layoutNode == measureAndLayoutDelegate.root) {
                constraints = measureAndLayoutDelegate.rootConstraints;
                constraints.getClass();
            } else {
                constraints = null;
            }
            if (z) {
                zM3956doRemeasuresdFAvZA = layoutNode.getLookaheadMeasurePending$ui() ? m3955doLookaheadRemeasuresdFAvZA(layoutNode, constraints) : false;
                if ((zM3956doRemeasuresdFAvZA || layoutNode.getLookaheadLayoutPending$ui()) && Intrinsics.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE)) {
                    layoutNode.lookaheadReplace$ui();
                }
            } else {
                zM3956doRemeasuresdFAvZA = layoutNode.getMeasurePending$ui() ? m3956doRemeasuresdFAvZA(layoutNode, constraints) : false;
                if (layoutNode.getLayoutPending$ui() && (layoutNode == measureAndLayoutDelegate.root || ((parent$ui = layoutNode.getParent$ui()) != null && parent$ui.getMeasurePassDelegate$ui().isPlaced && layoutNode.getMeasurePassDelegate$ui().isPlacedByParent))) {
                    if (layoutNode == measureAndLayoutDelegate.root) {
                        layoutNode.place$ui();
                    } else {
                        layoutNode.replace$ui();
                    }
                    measureAndLayoutDelegate.onPositionedDispatcher.onNodePositioned(layoutNode);
                    LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = measureAndLayoutDelegate.consistencyChecker;
                    if (layoutTreeConsistencyChecker != null) {
                        layoutTreeConsistencyChecker.assertConsistent();
                    }
                }
            }
            measureAndLayoutDelegate.drainPostponedMeasureRequests();
        }
        return zM3956doRemeasuresdFAvZA;
    }

    /* renamed from: doLookaheadRemeasure-sdFAvZA, reason: not valid java name */
    public static boolean m3955doLookaheadRemeasuresdFAvZA(LayoutNode layoutNode, Constraints constraints) {
        if (layoutNode.getLookaheadRoot$ui() == null) {
            return false;
        }
        boolean zM3926lookaheadRemeasure_Sx5XlM$ui = constraints != null ? layoutNode.m3926lookaheadRemeasure_Sx5XlM$ui(constraints) : layoutNode.m3926lookaheadRemeasure_Sx5XlM$ui(layoutNode.layoutDelegate.m3937getLastLookaheadConstraintsDWUhwKw());
        LayoutNode parent$ui = layoutNode.getParent$ui();
        if (zM3926lookaheadRemeasure_Sx5XlM$ui && parent$ui != null) {
            if (parent$ui.getLookaheadRoot$ui() == null) {
                LayoutNode.requestRemeasure$ui$default(parent$ui, false, 3);
                return zM3926lookaheadRemeasure_Sx5XlM$ui;
            }
            if (layoutNode.getMeasuredByParentInLookahead$ui() == LayoutNode.UsageByParent.InMeasureBlock) {
                LayoutNode.requestLookaheadRemeasure$ui$default(parent$ui, false, 3);
                return zM3926lookaheadRemeasure_Sx5XlM$ui;
            }
            if (layoutNode.getMeasuredByParentInLookahead$ui() == LayoutNode.UsageByParent.InLayoutBlock) {
                parent$ui.requestLookaheadRelayout$ui(false);
            }
        }
        return zM3926lookaheadRemeasure_Sx5XlM$ui;
    }

    /* renamed from: doRemeasure-sdFAvZA, reason: not valid java name */
    public static boolean m3956doRemeasuresdFAvZA(LayoutNode layoutNode, Constraints constraints) {
        boolean zM3927remeasure_Sx5XlM$ui = constraints != null ? layoutNode.m3927remeasure_Sx5XlM$ui(constraints) : layoutNode.m3927remeasure_Sx5XlM$ui(layoutNode.layoutDelegate.m3936getLastConstraintsDWUhwKw());
        LayoutNode parent$ui = layoutNode.getParent$ui();
        if (zM3927remeasure_Sx5XlM$ui && parent$ui != null) {
            if (layoutNode.getMeasuredByParent$ui() == LayoutNode.UsageByParent.InMeasureBlock) {
                LayoutNode.requestRemeasure$ui$default(parent$ui, false, 3);
                return zM3927remeasure_Sx5XlM$ui;
            }
            if (layoutNode.getMeasuredByParent$ui() == LayoutNode.UsageByParent.InLayoutBlock) {
                parent$ui.requestRelayout$ui(false);
            }
        }
        return zM3927remeasure_Sx5XlM$ui;
    }

    public static boolean getCanAffectParentInLookahead(LayoutNode layoutNode) {
        AlignmentLinesOwner lookaheadAlignmentLinesOwner$ui;
        AlignmentLines alignmentLines;
        if (layoutNode.getLookaheadMeasurePending$ui()) {
            return (layoutNode.getMeasuredByParentInLookahead$ui() == LayoutNode.UsageByParent.NotUsed && ((lookaheadAlignmentLinesOwner$ui = layoutNode.getLayoutDelegate$ui().getLookaheadAlignmentLinesOwner$ui()) == null || (alignmentLines = lookaheadAlignmentLinesOwner$ui.getAlignmentLines()) == null || !alignmentLines.getRequired$ui())) ? false : true;
        }
        return false;
    }

    public static boolean getCanAffectPlacedParent(LayoutNode layoutNode) {
        if (!layoutNode.getMeasurePending$ui()) {
            return false;
        }
        do {
            if (layoutNode.getMeasuredByParent$ui() == LayoutNode.UsageByParent.NotUsed && !layoutNode.getLayoutDelegate$ui().getAlignmentLinesOwner$ui().getAlignmentLines().getRequired$ui()) {
                LayoutNode parent$ui = layoutNode.getParent$ui();
                if ((parent$ui != null ? parent$ui.getLayoutState$ui() : null) != LayoutNode.LayoutState.Measuring) {
                    return false;
                }
            }
            layoutNode = layoutNode.getParent$ui();
            if (layoutNode == null) {
                return false;
            }
        } while (!layoutNode.getMeasurePassDelegate$ui().isPlaced);
        return true;
    }

    public static boolean isUsedInMeasureOrLayout(LayoutNode layoutNode) {
        return layoutNode.getMeasurePassDelegate$ui().isPlaced || layoutNode.getMeasurePassDelegate$ui().isPlacedByParent || getCanAffectPlacedParent(layoutNode) || Intrinsics.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE) || getCanAffectParentInLookahead(layoutNode) || layoutNode.getAlignmentLinesRequired$ui();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void callOnLayoutCompletedListeners() {
        MutableVector mutableVector = this.onLayoutCompletedListeners;
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            LayoutNode layoutNode = (LayoutNode) ((Owner.OnLayoutCompletedListener) objArr[i]);
            NodeCoordinator innerCoordinator$ui = layoutNode.getInnerCoordinator$ui();
            boolean zM3989getIncludeSelfInTraversalH91voCI = NodeKindKt.m3989getIncludeSelfInTraversalH91voCI(4194304);
            Modifier.Node tail = innerCoordinator$ui.getTail();
            if (zM3989getIncludeSelfInTraversalH91voCI || (tail = tail.getParent$ui()) != null) {
                NodeCoordinator.Companion companion = NodeCoordinator.Companion;
                for (Modifier.Node nodeHeadNode = innerCoordinator$ui.headNode(zM3989getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.getAggregateChildKindSet$ui() & 4194304) != 0; nodeHeadNode = nodeHeadNode.getChild$ui()) {
                    if ((nodeHeadNode.getKindSet$ui() & 4194304) != 0) {
                        DelegatingNode delegatingNodeAccess$pop = nodeHeadNode;
                        ?? mutableVector2 = 0;
                        while (delegatingNodeAccess$pop != 0) {
                            if (delegatingNodeAccess$pop instanceof LayoutAwareModifierNode) {
                                ((LayoutAwareModifierNode) delegatingNodeAccess$pop).onPlaced(layoutNode.getInnerCoordinator$ui());
                            } else if ((delegatingNodeAccess$pop.getKindSet$ui() & 4194304) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                                Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                                int i2 = 0;
                                delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                mutableVector2 = mutableVector2;
                                while (delegate$ui != null) {
                                    if ((delegate$ui.getKindSet$ui() & 4194304) != 0) {
                                        i2++;
                                        mutableVector2 = mutableVector2;
                                        if (i2 == 1) {
                                            delegatingNodeAccess$pop = delegate$ui;
                                        } else {
                                            if (mutableVector2 == 0) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (delegatingNodeAccess$pop != 0) {
                                                mutableVector2.add(delegatingNodeAccess$pop);
                                                delegatingNodeAccess$pop = 0;
                                            }
                                            mutableVector2.add(delegate$ui);
                                        }
                                    }
                                    delegate$ui = delegate$ui.getChild$ui();
                                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                    mutableVector2 = mutableVector2;
                                }
                                if (i2 == 1) {
                                }
                            }
                            delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector2);
                        }
                    }
                    if (nodeHeadNode != tail) {
                    }
                }
            }
        }
        this.onLayoutCompletedListeners.clear();
    }

    public final void dispatchOnPositionedCallbacks(boolean z) {
        if (z) {
            this.onPositionedDispatcher.onRootNodePositioned(this.root);
        }
        if (this.onPositionedDispatcher.isNotEmpty()) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                this.onPositionedDispatcher.dispatch();
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void drainPostponedMeasureRequests() {
        if (this.postponedMeasureRequests.getSize() != 0) {
            MutableVector mutableVector = this.postponedMeasureRequests;
            Object[] objArr = mutableVector.content;
            int size = mutableVector.getSize();
            for (int i = 0; i < size; i++) {
                PostponedRequest postponedRequest = (PostponedRequest) objArr[i];
                LayoutNode node = postponedRequest.getNode();
                boolean z = postponedRequest.isForced;
                if (node.isAttached$1()) {
                    if (postponedRequest.isLookahead) {
                        LayoutNode.requestLookaheadRemeasure$ui$default(postponedRequest.getNode(), z, 2);
                    } else {
                        LayoutNode.requestRemeasure$ui$default(postponedRequest.getNode(), z, 2);
                    }
                }
            }
            this.postponedMeasureRequests.clear();
        }
    }

    public final void ensureSubtreeLookaheadReplaced(LayoutNode layoutNode) {
        MutableVector mutableVector = layoutNode.get_children$ui();
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i];
            if (Intrinsics.areEqual(layoutNode2.isPlacedInLookahead(), Boolean.TRUE) && !layoutNode2.isDeactivated) {
                if (this.relayoutNodes.contains(layoutNode2, true)) {
                    layoutNode2.lookaheadReplace$ui();
                }
                ensureSubtreeLookaheadReplaced(layoutNode2);
            }
        }
    }

    public final void forceMeasureTheSubtree(LayoutNode layoutNode, boolean z) {
        if (!this.duringMeasureLayout) {
            InlineClassHelperKt.throwIllegalStateException("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? layoutNode.getLookaheadMeasurePending$ui() : layoutNode.getMeasurePending$ui()) {
            InlineClassHelperKt.throwIllegalArgumentException("node not yet measured");
        }
        forceMeasureTheSubtreeInternal(layoutNode, z);
    }

    public final void forceMeasureTheSubtreeInternal(LayoutNode layoutNode, boolean z) {
        AlignmentLinesOwner lookaheadAlignmentLinesOwner$ui;
        AlignmentLines alignmentLines;
        MutableVector mutableVector = layoutNode.get_children$ui();
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i];
            if ((!z && (layoutNode2.getMeasuredByParent$ui() == LayoutNode.UsageByParent.InMeasureBlock || layoutNode2.getLayoutDelegate$ui().getAlignmentLinesOwner$ui().getAlignmentLines().getRequired$ui())) || (z && (layoutNode2.getMeasuredByParentInLookahead$ui() == LayoutNode.UsageByParent.InMeasureBlock || ((lookaheadAlignmentLinesOwner$ui = layoutNode2.getLayoutDelegate$ui().getLookaheadAlignmentLinesOwner$ui()) != null && (alignmentLines = lookaheadAlignmentLinesOwner$ui.getAlignmentLines()) != null && alignmentLines.getRequired$ui())))) {
                if (LayoutNodeLayoutDelegateKt.isOutMostLookaheadRoot(layoutNode2) && !z) {
                    if (layoutNode2.getLookaheadMeasurePending$ui() && this.relayoutNodes.contains(layoutNode2, true)) {
                        remeasureIfNeeded(layoutNode2, true);
                    } else {
                        forceMeasureTheSubtree(layoutNode2, true);
                    }
                }
                if (z ? layoutNode2.getLookaheadMeasurePending$ui() : layoutNode2.getMeasurePending$ui()) {
                    remeasureIfNeeded(layoutNode2, z);
                }
                if (!(z ? layoutNode2.getLookaheadMeasurePending$ui() : layoutNode2.getMeasurePending$ui())) {
                    forceMeasureTheSubtreeInternal(layoutNode2, z);
                }
            }
        }
        if (z ? layoutNode.getLookaheadMeasurePending$ui() : layoutNode.getMeasurePending$ui()) {
            remeasureIfNeeded(layoutNode, z);
        }
    }

    public final boolean getDuringMeasureLayout$ui() {
        return this.duringMeasureLayout;
    }

    public final boolean getHasPendingMeasureOrLayout() {
        return this.relayoutNodes.isNotEmpty();
    }

    public final boolean getHasPendingOnPositionedCallbacks() {
        return this.onPositionedDispatcher.isNotEmpty();
    }

    public final long getMeasureIteration() {
        if (!this.duringMeasureLayout) {
            InlineClassHelperKt.throwIllegalArgumentException("measureIteration should be only used during the measure/layout pass");
        }
        return this.measureIteration;
    }

    public final RootForTest.UncaughtExceptionHandler getUncaughtExceptionHandler$ui() {
        return null;
    }

    public final boolean measureAndLayout(Function0 function0) {
        boolean z;
        LayoutNode layoutNodePop;
        boolean z2;
        boolean z3;
        boolean zRemeasureIfNeeded;
        if (!this.root.isAttached$1()) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!this.root.getMeasurePassDelegate$ui().isPlaced) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        boolean z4 = false;
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = true;
            try {
                if (this.relayoutNodes.isNotEmpty()) {
                    DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.relayoutNodes;
                    z = false;
                    while (true) {
                        if (!depthSortedSetsForDifferentPasses.lookaheadAndAncestorMeasureSet.isEmpty()) {
                            layoutNodePop = depthSortedSetsForDifferentPasses.lookaheadAndAncestorMeasureSet.pop();
                            z3 = layoutNodePop.getLookaheadRoot$ui() != null;
                            z2 = false;
                        } else if (!depthSortedSetsForDifferentPasses.lookaheadAndAncestorPlaceSet.isEmpty()) {
                            layoutNodePop = depthSortedSetsForDifferentPasses.lookaheadAndAncestorPlaceSet.pop();
                            z3 = layoutNodePop.getLookaheadRoot$ui() != null;
                            z2 = true;
                        } else {
                            if (depthSortedSetsForDifferentPasses.approachSet.isEmpty()) {
                                break;
                            }
                            layoutNodePop = depthSortedSetsForDifferentPasses.approachSet.pop();
                            z2 = true;
                            z3 = false;
                        }
                        if (z2) {
                            zRemeasureIfNeeded = access$remeasureAndRelayoutIfNeeded(this, layoutNodePop, z3);
                        } else {
                            zRemeasureIfNeeded = remeasureIfNeeded(layoutNodePop, z3);
                            if (layoutNodePop.getLookaheadLayoutPending$ui()) {
                                this.relayoutNodes.add(layoutNodePop, Invalidation.LookaheadPlacement);
                            }
                            if (layoutNodePop.getLayoutPending$ui()) {
                                this.relayoutNodes.add(layoutNodePop, Invalidation.Placement);
                            }
                        }
                        if (layoutNodePop == this.root && zRemeasureIfNeeded) {
                            z = true;
                        }
                    }
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    z = false;
                }
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
                if (layoutTreeConsistencyChecker != null) {
                    layoutTreeConsistencyChecker.assertConsistent();
                }
                z4 = z;
            } finally {
            }
        }
        callOnLayoutCompletedListeners();
        return z4;
    }

    /* renamed from: measureAndLayout-0kLqBqw, reason: not valid java name */
    public final void m3957measureAndLayout0kLqBqw(LayoutNode layoutNode, long j) {
        if (layoutNode.isDeactivated) {
            return;
        }
        if (layoutNode == this.root) {
            InlineClassHelperKt.throwIllegalArgumentException("measureAndLayout called on root");
        }
        if (!this.root.isAttached$1()) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!this.root.getMeasurePassDelegate$ui().isPlaced) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = false;
            try {
                this.relayoutNodes.remove(layoutNode);
                if (m3955doLookaheadRemeasuresdFAvZA(layoutNode, Constraints.m4489boximpl(j)) || layoutNode.getLookaheadLayoutPending$ui()) {
                    if (Intrinsics.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE)) {
                        layoutNode.lookaheadReplace$ui();
                    }
                }
                ensureSubtreeLookaheadReplaced(layoutNode);
                m3956doRemeasuresdFAvZA(layoutNode, Constraints.m4489boximpl(j));
                if (layoutNode.getLayoutPending$ui() && layoutNode.getMeasurePassDelegate$ui().isPlaced) {
                    layoutNode.replace$ui();
                    this.onPositionedDispatcher.onNodePositioned(layoutNode);
                }
                drainPostponedMeasureRequests();
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
                if (layoutTreeConsistencyChecker != null) {
                    layoutTreeConsistencyChecker.assertConsistent();
                }
            } finally {
            }
        }
        callOnLayoutCompletedListeners();
    }

    public final void measureOnly() {
        if (this.relayoutNodes.isNotEmpty()) {
            if (!this.root.isAttached$1()) {
                InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unattached root");
            }
            if (!this.root.getMeasurePassDelegate$ui().isPlaced) {
                InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unplaced root");
            }
            if (this.duringMeasureLayout) {
                InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called during measure layout");
            }
            if (this.rootConstraints != null) {
                this.duringMeasureLayout = true;
                this.duringFullMeasureLayoutPass = false;
                try {
                    if (this.relayoutNodes.getAffectsLookaheadMeasure()) {
                        LayoutNode lookaheadRoot$ui = this.root.getLookaheadRoot$ui();
                        LayoutNode layoutNode = this.root;
                        if (lookaheadRoot$ui != null) {
                            remeasureOnly(layoutNode, true);
                        } else {
                            remeasureLookaheadRootsInSubtree(layoutNode);
                        }
                    }
                    remeasureOnly(this.root, false);
                    this.duringMeasureLayout = false;
                    this.duringFullMeasureLayoutPass = false;
                    LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
                    if (layoutTreeConsistencyChecker != null) {
                        layoutTreeConsistencyChecker.assertConsistent();
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.duringMeasureLayout = false;
                        this.duringFullMeasureLayoutPass = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public final void onNodeDetached(LayoutNode layoutNode) {
        this.relayoutNodes.remove(layoutNode);
        this.onPositionedDispatcher.remove(layoutNode);
    }

    public final void registerOnLayoutCompletedListener(Owner.OnLayoutCompletedListener onLayoutCompletedListener) {
        this.onLayoutCompletedListeners.add(onLayoutCompletedListener);
    }

    public final boolean remeasureIfNeeded(LayoutNode layoutNode, boolean z) {
        Constraints constraints;
        boolean zM3956doRemeasuresdFAvZA = false;
        if (!layoutNode.isDeactivated && isUsedInMeasureOrLayout(layoutNode)) {
            if (layoutNode == this.root) {
                constraints = this.rootConstraints;
                constraints.getClass();
            } else {
                constraints = null;
            }
            if (z) {
                if (layoutNode.getLookaheadMeasurePending$ui()) {
                    zM3956doRemeasuresdFAvZA = m3955doLookaheadRemeasuresdFAvZA(layoutNode, constraints);
                }
            } else if (layoutNode.getMeasurePending$ui()) {
                zM3956doRemeasuresdFAvZA = m3956doRemeasuresdFAvZA(layoutNode, constraints);
            }
            drainPostponedMeasureRequests();
        }
        return zM3956doRemeasuresdFAvZA;
    }

    public final void remeasureLookaheadRootsInSubtree(LayoutNode layoutNode) {
        MutableVector mutableVector = layoutNode.get_children$ui();
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i];
            if (layoutNode2.getMeasuredByParent$ui() == LayoutNode.UsageByParent.InMeasureBlock || layoutNode2.getLayoutDelegate$ui().getAlignmentLinesOwner$ui().getAlignmentLines().getRequired$ui()) {
                if (LayoutNodeLayoutDelegateKt.isOutMostLookaheadRoot(layoutNode2)) {
                    remeasureOnly(layoutNode2, true);
                } else {
                    remeasureLookaheadRootsInSubtree(layoutNode2);
                }
            }
        }
    }

    public final void remeasureOnly(LayoutNode layoutNode, boolean z) {
        Constraints constraints;
        if (layoutNode.isDeactivated) {
            return;
        }
        if (layoutNode == this.root) {
            constraints = this.rootConstraints;
            constraints.getClass();
        } else {
            constraints = null;
        }
        if (z) {
            m3955doLookaheadRemeasuresdFAvZA(layoutNode, constraints);
        } else {
            m3956doRemeasuresdFAvZA(layoutNode, constraints);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean requestLookaheadRelayout(androidx.compose.ui.node.LayoutNode r5, boolean r6) {
        /*
            r4 = this;
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r5.getLayoutState$ui()
            int r0 = r0.ordinal()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L24
            if (r0 == r2) goto L1c
            r3 = 2
            if (r0 == r3) goto L24
            r3 = 3
            if (r0 == r3) goto L1c
            r3 = 4
            if (r0 != r3) goto L18
            goto L24
        L18:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r1
        L1c:
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r4 = r4.consistencyChecker
            if (r4 == 0) goto L95
            r4.assertConsistent()
            return r1
        L24:
            boolean r0 = r5.getLookaheadMeasurePending$ui()
            if (r0 != 0) goto L30
            boolean r0 = r5.getLookaheadLayoutPending$ui()
            if (r0 == 0) goto L3a
        L30:
            if (r6 != 0) goto L3a
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r4 = r4.consistencyChecker
            if (r4 == 0) goto L95
            r4.assertConsistent()
            return r1
        L3a:
            r5.markLookaheadLayoutPending$ui()
            r5.markLayoutPending$ui()
            boolean r6 = r5.isDeactivated
            if (r6 == 0) goto L45
            goto L95
        L45:
            androidx.compose.ui.node.LayoutNode r6 = r5.getParent$ui()
            java.lang.Boolean r0 = r5.isPlacedInLookahead()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L6f
            if (r6 == 0) goto L5e
            boolean r0 = r6.getLookaheadMeasurePending$ui()
            if (r0 != r2) goto L5e
            goto L6f
        L5e:
            if (r6 == 0) goto L67
            boolean r0 = r6.getLookaheadLayoutPending$ui()
            if (r0 != r2) goto L67
            goto L6f
        L67:
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r6 = r4.relayoutNodes
            androidx.compose.ui.node.Invalidation r0 = androidx.compose.ui.node.Invalidation.LookaheadPlacement
            r6.add(r5, r0)
            goto L90
        L6f:
            androidx.compose.ui.node.MeasurePassDelegate r0 = r5.getMeasurePassDelegate$ui()
            boolean r0 = r0.isPlaced
            if (r0 == 0) goto L90
            if (r6 == 0) goto L80
            boolean r0 = r6.getLayoutPending$ui()
            if (r0 != r2) goto L80
            goto L90
        L80:
            if (r6 == 0) goto L89
            boolean r6 = r6.getMeasurePending$ui()
            if (r6 != r2) goto L89
            goto L90
        L89:
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r6 = r4.relayoutNodes
            androidx.compose.ui.node.Invalidation r0 = androidx.compose.ui.node.Invalidation.Placement
            r6.add(r5, r0)
        L90:
            boolean r4 = r4.duringFullMeasureLayoutPass
            if (r4 != 0) goto L95
            return r2
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.requestLookaheadRelayout(androidx.compose.ui.node.LayoutNode, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean requestLookaheadRemeasure(androidx.compose.ui.node.LayoutNode r5, boolean r6) {
        /*
            r4 = this;
            androidx.compose.ui.node.LayoutNode r0 = r5.getLookaheadRoot$ui()
            if (r0 == 0) goto L7
            goto Lc
        L7:
            java.lang.String r0 = "Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lc:
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r5.getLayoutState$ui()
            int r0 = r0.ordinal()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L89
            if (r0 == r2) goto L9a
            r3 = 2
            if (r0 == r3) goto L89
            r3 = 3
            if (r0 == r3) goto L89
            r3 = 4
            if (r0 != r3) goto L85
            boolean r0 = r5.getLookaheadMeasurePending$ui()
            if (r0 == 0) goto L2d
            if (r6 != 0) goto L2d
            goto L9a
        L2d:
            r5.markLookaheadMeasurePending$ui()
            r5.markMeasurePending$ui()
            boolean r6 = r5.isDeactivated
            if (r6 == 0) goto L38
            goto L9a
        L38:
            java.lang.Boolean r6 = r5.isPlacedInLookahead()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r6 != 0) goto L4a
            boolean r6 = getCanAffectParentInLookahead(r5)
            if (r6 == 0) goto L56
        L4a:
            androidx.compose.ui.node.LayoutNode r6 = r5.getParent$ui()
            if (r6 == 0) goto L79
            boolean r6 = r6.getLookaheadMeasurePending$ui()
            if (r6 != r2) goto L79
        L56:
            androidx.compose.ui.node.MeasurePassDelegate r6 = r5.getMeasurePassDelegate$ui()
            boolean r6 = r6.isPlaced
            if (r6 != 0) goto L64
            boolean r6 = getCanAffectPlacedParent(r5)
            if (r6 == 0) goto L80
        L64:
            androidx.compose.ui.node.LayoutNode r6 = r5.getParent$ui()
            if (r6 == 0) goto L71
            boolean r6 = r6.getMeasurePending$ui()
            if (r6 != r2) goto L71
            goto L80
        L71:
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r6 = r4.relayoutNodes
            androidx.compose.ui.node.Invalidation r0 = androidx.compose.ui.node.Invalidation.Measurement
            r6.add(r5, r0)
            goto L80
        L79:
            androidx.compose.ui.node.DepthSortedSetsForDifferentPasses r6 = r4.relayoutNodes
            androidx.compose.ui.node.Invalidation r0 = androidx.compose.ui.node.Invalidation.LookaheadMeasurement
            r6.add(r5, r0)
        L80:
            boolean r4 = r4.duringFullMeasureLayoutPass
            if (r4 != 0) goto L9a
            return r2
        L85:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r1
        L89:
            androidx.compose.runtime.collection.MutableVector r0 = r4.postponedMeasureRequests
            androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest r3 = new androidx.compose.ui.node.MeasureAndLayoutDelegate$PostponedRequest
            r3.<init>(r5, r2, r6)
            r0.add(r3)
            androidx.compose.ui.node.LayoutTreeConsistencyChecker r4 = r4.consistencyChecker
            if (r4 == 0) goto L9a
            r4.assertConsistent()
        L9a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.requestLookaheadRemeasure(androidx.compose.ui.node.LayoutNode, boolean):boolean");
    }

    public final void requestOnPositionedCallback(LayoutNode layoutNode) {
        this.onPositionedDispatcher.onNodePositioned(layoutNode);
    }

    public final boolean requestRelayout(LayoutNode layoutNode, boolean z) {
        int iOrdinal = layoutNode.getLayoutState$ui().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
            if (layoutTreeConsistencyChecker != null) {
                layoutTreeConsistencyChecker.assertConsistent();
            }
        } else {
            if (iOrdinal != 4) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            LayoutNode parent$ui = layoutNode.getParent$ui();
            boolean z2 = parent$ui == null || parent$ui.getMeasurePassDelegate$ui().isPlaced;
            if (z || !(layoutNode.getMeasurePending$ui() || (layoutNode.getLayoutPending$ui() && layoutNode.getMeasurePassDelegate$ui().isPlaced == z2 && layoutNode.getMeasurePassDelegate$ui().isPlaced == layoutNode.getMeasurePassDelegate$ui().isPlacedByParent))) {
                layoutNode.markLayoutPending$ui();
                if (!layoutNode.isDeactivated && layoutNode.getMeasurePassDelegate$ui().isPlacedByParent && z2) {
                    if ((parent$ui == null || !parent$ui.getLayoutPending$ui()) && (parent$ui == null || !parent$ui.getMeasurePending$ui())) {
                        this.relayoutNodes.add(layoutNode, Invalidation.Placement);
                    }
                    if (!this.duringFullMeasureLayoutPass) {
                        return true;
                    }
                }
            } else {
                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker2 = this.consistencyChecker;
                if (layoutTreeConsistencyChecker2 != null) {
                    layoutTreeConsistencyChecker2.assertConsistent();
                    return false;
                }
            }
        }
        return false;
    }

    public final boolean requestRemeasure(LayoutNode layoutNode, boolean z) {
        int iOrdinal = layoutNode.getLayoutState$ui().ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                this.postponedMeasureRequests.add(new PostponedRequest(layoutNode, false, z));
                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
                if (layoutTreeConsistencyChecker != null) {
                    layoutTreeConsistencyChecker.assertConsistent();
                }
            } else {
                if (iOrdinal != 4) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return false;
                }
                if (!layoutNode.getMeasurePending$ui() || z) {
                    layoutNode.markMeasurePending$ui();
                    if (!layoutNode.isDeactivated && (layoutNode.getMeasurePassDelegate$ui().isPlaced || getCanAffectPlacedParent(layoutNode))) {
                        LayoutNode parent$ui = layoutNode.getParent$ui();
                        if (parent$ui == null || !parent$ui.getMeasurePending$ui()) {
                            this.relayoutNodes.add(layoutNode, Invalidation.Measurement);
                        }
                        if (!this.duringFullMeasureLayoutPass) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void setDuringMeasureLayout$ui(boolean z) {
        this.duringMeasureLayout = z;
    }

    public final void setUncaughtExceptionHandler$ui(RootForTest.UncaughtExceptionHandler uncaughtExceptionHandler) {
    }

    /* renamed from: updateRootConstraints-BRTryo0, reason: not valid java name */
    public final void m3958updateRootConstraintsBRTryo0(long j) {
        Constraints constraints = this.rootConstraints;
        if (constraints == null ? false : Constraints.m4492equalsimpl0(constraints.value, j)) {
            return;
        }
        if (this.duringMeasureLayout) {
            InlineClassHelperKt.throwIllegalArgumentException("updateRootConstraints called while measuring");
        }
        this.rootConstraints = Constraints.m4489boximpl(j);
        if (this.root.getLookaheadRoot$ui() != null) {
            this.root.markLookaheadMeasurePending$ui();
        }
        this.root.markMeasurePending$ui();
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.relayoutNodes;
        LayoutNode layoutNode = this.root;
        depthSortedSetsForDifferentPasses.add(layoutNode, layoutNode.getLookaheadRoot$ui() != null ? Invalidation.LookaheadMeasurement : Invalidation.Measurement);
    }
}
