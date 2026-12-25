package androidx.compose.ui.layout;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.IntSetKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntSet;
import androidx.collection.MutableScatterMap;
import androidx.collection.OrderedScatterSetKt;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PausableComposition;
import androidx.compose.runtime.PausedComposition;
import androidx.compose.runtime.PausedCompositionImpl;
import androidx.compose.runtime.ReusableComposition;
import androidx.compose.runtime.ShouldPauseCallback;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.layout.SubcomposeSlotReusePolicy;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeKt;
import androidx.compose.ui.node.LookaheadPassDelegate;
import androidx.compose.ui.node.MeasurePassDelegate;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.OutOfFrameExecutor;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.platform.SubcompositionKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LayoutNodeSubcompositionsState implements ComposeNodeLifecycleCallback {
    private final String NoIntrinsicsMessage;
    private final ApproachMeasureScopeImpl approachMeasureScope;
    private final MutableScatterMap approachPrecomposeSlotHandleMap;
    private CompositionContext compositionContext;
    public int currentApproachIndex;
    public int currentIndex;
    private final MutableScatterMap precomposeMap;
    public int precomposedCount;
    public int reusableCount;
    private final SubcomposeSlotReusePolicy.SlotIdsSet reusableSlotIdsSet;
    private final LayoutNode root;
    private final Scope scope;
    private final MutableVector slotIdsOfCompositionsNeededInApproach;
    private SubcomposeSlotReusePolicy slotReusePolicy;
    private final MutableScatterMap nodeToNodeState = ScatterMapKt.mutableScatterMapOf();
    private final MutableScatterMap slotIdToNode = ScatterMapKt.mutableScatterMapOf();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NodeState {
        public boolean composedWithReusableContentHost;
        private ReusableComposition composition;
        private Function2 content;
        public boolean forceRecompose;
        public boolean forceReuse;
        private PausedComposition pausedComposition;
        private Object slotId;
        private MutableState activeState = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
        private final MutableIntList operations = null;

        public NodeState(Object obj, Function2 function2, ReusableComposition reusableComposition) {
            this.slotId = obj;
            this.content = function2;
            this.composition = reusableComposition;
        }

        public final boolean getActive() {
            return ((Boolean) this.activeState.getValue()).booleanValue();
        }

        public final MutableState getActiveState() {
            return this.activeState;
        }

        public final boolean getComposedWithReusableContentHost() {
            return this.composedWithReusableContentHost;
        }

        public final ReusableComposition getComposition() {
            return this.composition;
        }

        public final Function2 getContent() {
            return this.content;
        }

        public final boolean getForceRecompose() {
            return this.forceRecompose;
        }

        public final boolean getForceReuse() {
            return this.forceReuse;
        }

        public final MutableIntList getOperations() {
            return this.operations;
        }

        public final PausedComposition getPausedComposition() {
            return this.pausedComposition;
        }

        public final Object getSlotId() {
            return this.slotId;
        }

        public final void setActive(boolean z) {
            this.activeState.setValue(Boolean.valueOf(z));
        }

        public final void setActiveState(MutableState mutableState) {
            this.activeState = mutableState;
        }

        public final void setComposedWithReusableContentHost(boolean z) {
            this.composedWithReusableContentHost = z;
        }

        public final void setComposition(ReusableComposition reusableComposition) {
            this.composition = reusableComposition;
        }

        public final void setContent(Function2 function2) {
            this.content = function2;
        }

        public final void setForceRecompose(boolean z) {
            this.forceRecompose = z;
        }

        public final void setForceReuse(boolean z) {
            this.forceReuse = z;
        }

        public final void setPausedComposition(PausedComposition pausedComposition) {
            this.pausedComposition = pausedComposition;
        }

        public final void setSlotId(Object obj) {
            this.slotId = obj;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$1, reason: invalid class name and case insensitive filesystem */
    public final class C11011 implements SubcomposeLayoutState.PrecomposedSlotHandle {
        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
        public final void dispose() {
        }

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
        public /* bridge */ /* synthetic */ int getPlaceablesCount() {
            return super.getPlaceablesCount();
        }

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
        public /* bridge */ /* synthetic */ void traverseDescendants(Object obj, Function1 function1) {
            super.traverseDescendants(obj, function1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$2, reason: invalid class name */
    public final class AnonymousClass2 implements SubcomposeLayoutState.PrecomposedSlotHandle {
        public /* synthetic */ Object $slotId;
        public MutableIntSet hasPremeasured;
        public /* synthetic */ LayoutNodeSubcompositionsState this$0;

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
        public final void dispose() {
            LayoutNodeSubcompositionsState.access$disposePrecomposedSlot(this.this$0, this.$slotId);
        }

        public final MutableIntSet getHasPremeasured() {
            return this.hasPremeasured;
        }

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
        public int getPlaceablesCount() {
            List<LayoutNode> children$ui;
            LayoutNode layoutNode = (LayoutNode) this.this$0.precomposeMap.get(this.$slotId);
            if (layoutNode == null || (children$ui = layoutNode.getChildren$ui()) == null) {
                return 0;
            }
            return children$ui.size();
        }

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
        /* renamed from: getSize-YEO4UFw, reason: not valid java name */
        public final long mo3838getSizeYEO4UFw(int i) {
            LayoutNode layoutNode = (LayoutNode) this.this$0.precomposeMap.get(this.$slotId);
            if (layoutNode != null && layoutNode.isAttached$1()) {
                int size = layoutNode.getChildren$ui().size();
                if (i < 0 || i >= size) {
                    InlineClassHelperKt.throwIndexOutOfBoundsException("Index (" + i + ") is out of bound of [0, " + size + ')');
                }
                if (this.hasPremeasured.contains(i)) {
                    int width = layoutNode.getChildren$ui().get(i).getWidth();
                    return (layoutNode.getChildren$ui().get(i).getHeight() & 4294967295L) | (width << 32);
                }
            }
            return IntSize.Companion.m4577getZeroYbymL2g();
        }

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
        /* renamed from: premeasure-0kLqBqw, reason: not valid java name */
        public final void mo3839premeasure0kLqBqw(int i, long j) {
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
            LayoutNode layoutNode = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.get(this.$slotId);
            if (layoutNode == null || !layoutNode.isAttached$1()) {
                return;
            }
            int size = layoutNode.getChildren$ui().size();
            if (i < 0 || i >= size) {
                InlineClassHelperKt.throwIndexOutOfBoundsException("Index (" + i + ") is out of bound of [0, " + size + ')');
            }
            if (layoutNode.getMeasurePassDelegate$ui().isPlaced) {
                InlineClassHelperKt.throwIllegalArgumentException("Pre-measure called on node that is not placed");
            }
            LayoutNode layoutNode2 = layoutNodeSubcompositionsState.root;
            layoutNode2.ignoreRemeasureRequests = true;
            LayoutNodeKt.requireOwner(layoutNode).mo3997measureAndLayout0kLqBqw(layoutNode.getChildren$ui().get(i), j);
            layoutNode2.ignoreRemeasureRequests = false;
            this.hasPremeasured.add(i);
        }

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
        public final void traverseDescendants(Object obj, Function1 function1) {
            NodeChain nodes$ui;
            LayoutNode layoutNode = (LayoutNode) this.this$0.precomposeMap.get(this.$slotId);
            Modifier.Node head$ui = (layoutNode == null || (nodes$ui = layoutNode.getNodes$ui()) == null) ? null : nodes$ui.getHead$ui();
            if (head$ui == null || !head$ui.isAttached) {
                return;
            }
            TraversableNodeKt.traverseDescendants(head$ui, obj, function1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precomposePaused$1, reason: invalid class name and case insensitive filesystem */
    public final class C11021 implements PausedPrecompositionImpl {
        public /* synthetic */ Object $slotId;
        public /* synthetic */ LayoutNodeSubcompositionsState this$0;

        @Override // androidx.compose.ui.layout.PausedPrecompositionImpl, androidx.compose.ui.layout.SubcomposeLayoutState.PausedPrecomposition
        public final SubcomposeLayoutState.PrecomposedSlotHandle apply() {
            return this.this$0.createPrecomposedSlotHandle(this.$slotId);
        }

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PausedPrecomposition
        public final void cancel() {
        }

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PausedPrecomposition
        public final boolean isComplete() {
            return true;
        }

        @Override // androidx.compose.ui.layout.PausedPrecompositionImpl, androidx.compose.ui.layout.SubcomposeLayoutState.PausedPrecomposition
        public final boolean resume(ShouldPauseCallback shouldPauseCallback) {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precomposePaused$2, reason: invalid class name and case insensitive filesystem */
    public final class C11032 implements PausedPrecompositionImpl {
        public /* synthetic */ Object $slotId;
        public /* synthetic */ LayoutNodeSubcompositionsState this$0;

        private final NodeState getNodeState() {
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
            LayoutNode layoutNode = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.get(this.$slotId);
            if (layoutNode != null) {
                return (NodeState) layoutNodeSubcompositionsState.nodeToNodeState.get(layoutNode);
            }
            return null;
        }

        @Override // androidx.compose.ui.layout.PausedPrecompositionImpl, androidx.compose.ui.layout.SubcomposeLayoutState.PausedPrecomposition
        public final SubcomposeLayoutState.PrecomposedSlotHandle apply() {
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
            NodeState nodeState = getNodeState();
            if (nodeState != null) {
                layoutNodeSubcompositionsState.applyPausedPrecomposition(nodeState, false);
            }
            return layoutNodeSubcompositionsState.createPrecomposedSlotHandle(this.$slotId);
        }

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PausedPrecomposition
        public final void cancel() {
            NodeState nodeState = getNodeState();
            if ((nodeState != null ? nodeState.getPausedComposition() : null) != null) {
                LayoutNodeSubcompositionsState.access$disposePrecomposedSlot(this.this$0, this.$slotId);
            }
        }

        @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PausedPrecomposition
        public final boolean isComplete() {
            PausedComposition pausedComposition;
            NodeState nodeState = getNodeState();
            if (nodeState == null || (pausedComposition = nodeState.getPausedComposition()) == null) {
                return true;
            }
            return ((PausedCompositionImpl) pausedComposition).isComplete();
        }

        @Override // androidx.compose.ui.layout.PausedPrecompositionImpl, androidx.compose.ui.layout.SubcomposeLayoutState.PausedPrecomposition
        public final boolean resume(ShouldPauseCallback shouldPauseCallback) {
            NodeState nodeState = getNodeState();
            PausedComposition pausedComposition = nodeState != null ? nodeState.getPausedComposition() : null;
            if (pausedComposition == null || ((PausedCompositionImpl) pausedComposition).isComplete()) {
                return true;
            }
            Snapshot.Companion companion = Snapshot.Companion;
            Object obj = this.$slotId;
            Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                boolean zResume = pausedComposition.resume(shouldPauseCallback);
                companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                return zResume;
            } catch (Throwable th) {
                try {
                    if (nodeState.getOperations() != null) {
                        throw new SubcomposeLayoutPausableCompositionException(nodeState.getOperations(), obj, th);
                    }
                    throw th;
                } catch (Throwable th2) {
                    companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    throw th2;
                }
            }
        }
    }

    public LayoutNodeSubcompositionsState(LayoutNode layoutNode, SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.root = layoutNode;
        this.slotReusePolicy = subcomposeSlotReusePolicy;
        Scope scope = new Scope();
        this.scope = scope;
        ApproachMeasureScopeImpl approachMeasureScopeImpl = new ApproachMeasureScopeImpl();
        approachMeasureScopeImpl.this$0 = this;
        approachMeasureScopeImpl.$$delegate_0 = scope;
        VarHandle.storeStoreFence();
        this.approachMeasureScope = approachMeasureScopeImpl;
        this.precomposeMap = ScatterMapKt.mutableScatterMapOf();
        this.reusableSlotIdsSet = new SubcomposeSlotReusePolicy.SlotIdsSet(OrderedScatterSetKt.mutableOrderedScatterSetOf());
        this.approachPrecomposeSlotHandleMap = ScatterMapKt.mutableScatterMapOf();
        this.slotIdsOfCompositionsNeededInApproach = new MutableVector(new Object[16], 0);
        this.NoIntrinsicsMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static final List access$approachSubcompose(LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, Object obj, Function2 function2) {
        if (layoutNodeSubcompositionsState.slotIdsOfCompositionsNeededInApproach.getSize() < layoutNodeSubcompositionsState.currentApproachIndex) {
            InlineClassHelperKt.throwIllegalArgumentException("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        LayoutNode layoutNode = (LayoutNode) layoutNodeSubcompositionsState.slotIdToNode.get(obj);
        int size = layoutNodeSubcompositionsState.slotIdsOfCompositionsNeededInApproach.getSize();
        int i = layoutNodeSubcompositionsState.currentApproachIndex;
        MutableVector mutableVector = layoutNodeSubcompositionsState.slotIdsOfCompositionsNeededInApproach;
        if (size == i) {
            mutableVector.add(obj);
        } else {
            mutableVector.set(i, obj);
        }
        layoutNodeSubcompositionsState.currentApproachIndex++;
        boolean zContains = layoutNodeSubcompositionsState.precomposeMap.contains(obj);
        if (zContains || layoutNode != null) {
            if (!zContains && layoutNode != null) {
                layoutNodeSubcompositionsState.move(layoutNodeSubcompositionsState.root.getFoldedChildren$ui().indexOf(layoutNode), layoutNodeSubcompositionsState.root.getFoldedChildren$ui().size());
                layoutNodeSubcompositionsState.precomposedCount++;
                layoutNodeSubcompositionsState.slotIdToNode.remove(obj);
                layoutNodeSubcompositionsState.precomposeMap.set(obj, layoutNode);
                layoutNodeSubcompositionsState.approachPrecomposeSlotHandleMap.set(obj, layoutNodeSubcompositionsState.createPrecomposedSlotHandle(obj));
                if (layoutNodeSubcompositionsState.root.isAttached$1()) {
                    layoutNodeSubcompositionsState.makeSureStateIsConsistent();
                }
            }
            LayoutNode layoutNode2 = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.get(obj);
            NodeState nodeState = layoutNode2 != null ? (NodeState) layoutNodeSubcompositionsState.nodeToNodeState.get(layoutNode2) : null;
            if (nodeState != null && nodeState.getForceRecompose()) {
                layoutNodeSubcompositionsState.subcompose(layoutNode2, obj, false, function2);
            }
            if ((nodeState != null ? nodeState.getPausedComposition() : null) != null) {
                layoutNodeSubcompositionsState.applyPausedPrecomposition(nodeState, true);
            }
        } else {
            layoutNodeSubcompositionsState.approachPrecomposeSlotHandleMap.set(obj, layoutNodeSubcompositionsState.precompose(obj, function2));
        }
        LayoutNode layoutNode3 = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.get(obj);
        if (layoutNode3 != null) {
            List<MeasurePassDelegate> childDelegates$ui = layoutNode3.getMeasurePassDelegate$ui().getChildDelegates$ui();
            int size2 = childDelegates$ui.size();
            for (int i2 = 0; i2 < size2; i2++) {
                childDelegates$ui.get(i2).markDetachedFromParentLookaheadPass$ui();
            }
            if (childDelegates$ui != null) {
                return childDelegates$ui;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final void access$disposePrecomposedSlot(LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, Object obj) {
        layoutNodeSubcompositionsState.makeSureStateIsConsistent();
        LayoutNode layoutNode = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.remove(obj);
        if (layoutNode != null) {
            if (layoutNodeSubcompositionsState.precomposedCount <= 0) {
                InlineClassHelperKt.throwIllegalStateException("No pre-composed items to dispose");
            }
            int iIndexOf = layoutNodeSubcompositionsState.root.getFoldedChildren$ui().indexOf(layoutNode);
            if (iIndexOf < layoutNodeSubcompositionsState.root.getFoldedChildren$ui().size() - layoutNodeSubcompositionsState.precomposedCount) {
                InlineClassHelperKt.throwIllegalStateException("Item is not in pre-composed item range");
            }
            layoutNodeSubcompositionsState.reusableCount++;
            layoutNodeSubcompositionsState.precomposedCount--;
            NodeState nodeState = (NodeState) layoutNodeSubcompositionsState.nodeToNodeState.get(layoutNode);
            if (nodeState != null) {
                cancelPausedPrecomposition(nodeState);
            }
            int size = (layoutNodeSubcompositionsState.root.getFoldedChildren$ui().size() - layoutNodeSubcompositionsState.precomposedCount) - layoutNodeSubcompositionsState.reusableCount;
            layoutNodeSubcompositionsState.move(iIndexOf, size);
            layoutNodeSubcompositionsState.disposeOrReuseStartingFromIndex(size);
        }
        if (layoutNodeSubcompositionsState.slotIdsOfCompositionsNeededInApproach.contains(obj)) {
            LayoutNode.requestRemeasure$ui$default(layoutNodeSubcompositionsState.root, true, 6);
        }
    }

    public static final void access$disposeUnusedSlotsInApproach(LayoutNodeSubcompositionsState layoutNodeSubcompositionsState) {
        MutableScatterMap mutableScatterMap = layoutNodeSubcompositionsState.approachPrecomposeSlotHandleMap;
        long[] jArr = mutableScatterMap.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = mutableScatterMap.keys[i4];
                        SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = (SubcomposeLayoutState.PrecomposedSlotHandle) mutableScatterMap.values[i4];
                        int iIndexOf = layoutNodeSubcompositionsState.slotIdsOfCompositionsNeededInApproach.indexOf(obj);
                        if (iIndexOf < 0 || iIndexOf >= layoutNodeSubcompositionsState.currentApproachIndex) {
                            if (iIndexOf >= 0) {
                                layoutNodeSubcompositionsState.slotIdsOfCompositionsNeededInApproach.set(iIndexOf, SubcomposeLayoutKt.UnspecifiedSlotId);
                            }
                            if (layoutNodeSubcompositionsState.precomposeMap.contains(obj)) {
                                precomposedSlotHandle.dispose();
                            }
                            mutableScatterMap.removeValueAt(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static void cancelPausedPrecomposition(NodeState nodeState) {
        PausedComposition pausedComposition = nodeState.getPausedComposition();
        if (pausedComposition != null) {
            ((PausedCompositionImpl) pausedComposition).cancel();
            nodeState.setPausedComposition(null);
            ReusableComposition composition = nodeState.getComposition();
            if (composition != null) {
                ((CompositionImpl) composition).dispose();
            }
            nodeState.setComposition(null);
        }
    }

    private final OutOfFrameExecutor getOutOfFrameExecutor() {
        return LayoutNodeKt.requireOwner(this.root).getOutOfFrameExecutor();
    }

    public final void applyPausedPrecomposition(NodeState nodeState, boolean z) {
        PausedComposition pausedComposition = nodeState.getPausedComposition();
        if (pausedComposition != null) {
            Snapshot.Companion companion = Snapshot.Companion;
            Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                LayoutNode layoutNode = this.root;
                layoutNode.ignoreRemeasureRequests = true;
                if (z) {
                    while (!((PausedCompositionImpl) pausedComposition).isComplete()) {
                        try {
                            pausedComposition.resume(new LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0());
                        } catch (Throwable th) {
                            MutableIntList operations = nodeState.getOperations();
                            if (operations == null) {
                                throw th;
                            }
                            throw new SubcomposeLayoutPausableCompositionException(operations, nodeState.getSlotId(), th);
                        }
                    }
                }
                ((PausedCompositionImpl) pausedComposition).apply();
                nodeState.setPausedComposition(null);
                layoutNode.ignoreRemeasureRequests = false;
            } finally {
                companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            }
        }
    }

    public final MeasurePolicy createMeasurePolicy(final Function2 function2) {
        return new LayoutNode.NoIntrinsicsMeasurePolicy(this.NoIntrinsicsMessage) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState.createMeasurePolicy.1
            @Override // androidx.compose.ui.node.LayoutNode.NoIntrinsicsMeasurePolicy, androidx.compose.ui.layout.MeasurePolicy
            /* renamed from: measure-3p2s80s */
            public final MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List list, long j) {
                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
                layoutNodeSubcompositionsState.scope.setLayoutDirection(measureScope.getLayoutDirection());
                layoutNodeSubcompositionsState.scope.setDensity(measureScope.getDensity());
                layoutNodeSubcompositionsState.scope.setFontScale(measureScope.getFontScale());
                boolean zIsLookingAhead = measureScope.isLookingAhead();
                Function2 function22 = function2;
                if (zIsLookingAhead || layoutNodeSubcompositionsState.root.getLookaheadRoot$ui() == null) {
                    layoutNodeSubcompositionsState.currentIndex = 0;
                    MeasureResult measureResult = (MeasureResult) function22.invoke(layoutNodeSubcompositionsState.scope, Constraints.m4489boximpl(j));
                    int i = layoutNodeSubcompositionsState.currentIndex;
                    LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$2 layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$2 = new LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$2();
                    layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$2.this$0 = layoutNodeSubcompositionsState;
                    layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$2.$indexAfterMeasure$inlined = i;
                    layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$2.$result$inlined = measureResult;
                    layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$2.$$delegate_0 = measureResult;
                    VarHandle.storeStoreFence();
                    return layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$2;
                }
                layoutNodeSubcompositionsState.currentApproachIndex = 0;
                MeasureResult measureResult2 = (MeasureResult) function22.invoke(layoutNodeSubcompositionsState.approachMeasureScope, Constraints.m4489boximpl(j));
                int i2 = layoutNodeSubcompositionsState.currentApproachIndex;
                LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1 layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1 = new LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1();
                layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1.this$0 = layoutNodeSubcompositionsState;
                layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1.$indexAfterMeasure$inlined = i2;
                layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1.$result$inlined = measureResult2;
                layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1.$$delegate_0 = measureResult2;
                VarHandle.storeStoreFence();
                return layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1;
            }
        };
    }

    public final SubcomposeLayoutState.PrecomposedSlotHandle createPrecomposedSlotHandle(Object obj) {
        if (!this.root.isAttached$1()) {
            return new C11011();
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$slotId = obj;
        anonymousClass2.hasPremeasured = IntSetKt.mutableIntSetOf();
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public final void disposeOrReuseStartingFromIndex(int i) {
        boolean z = false;
        this.reusableCount = 0;
        List<LayoutNode> foldedChildren$ui = this.root.getFoldedChildren$ui();
        int size = (foldedChildren$ui.size() - this.precomposedCount) - 1;
        if (i <= size) {
            this.reusableSlotIdsSet.clear();
            if (i <= size) {
                int i2 = i;
                while (true) {
                    Object obj = this.nodeToNodeState.get(foldedChildren$ui.get(i2));
                    obj.getClass();
                    this.reusableSlotIdsSet.add(((NodeState) obj).getSlotId());
                    if (i2 == size) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.slotReusePolicy.getSlotsToRetain(this.reusableSlotIdsSet);
            Snapshot.Companion companion = Snapshot.Companion;
            Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
            boolean z2 = false;
            while (size >= i) {
                try {
                    LayoutNode layoutNode = foldedChildren$ui.get(size);
                    Object obj2 = this.nodeToNodeState.get(layoutNode);
                    obj2.getClass();
                    NodeState nodeState = (NodeState) obj2;
                    Object slotId = nodeState.getSlotId();
                    if (this.reusableSlotIdsSet.contains(slotId)) {
                        this.reusableCount++;
                        if (nodeState.getActive()) {
                            MeasurePassDelegate measurePassDelegate$ui = layoutNode.getMeasurePassDelegate$ui();
                            LayoutNode.UsageByParent usageByParent = LayoutNode.UsageByParent.NotUsed;
                            measurePassDelegate$ui.setMeasuredByParent$ui(usageByParent);
                            LookaheadPassDelegate lookaheadPassDelegate$ui = layoutNode.getLookaheadPassDelegate$ui();
                            if (lookaheadPassDelegate$ui != null) {
                                lookaheadPassDelegate$ui.setMeasuredByParent$ui(usageByParent);
                            }
                            reuseComposition(nodeState, false);
                            if (nodeState.getComposedWithReusableContentHost()) {
                                z2 = true;
                            }
                        }
                    } else {
                        LayoutNode layoutNode2 = this.root;
                        layoutNode2.ignoreRemeasureRequests = true;
                        this.nodeToNodeState.remove(layoutNode);
                        ReusableComposition composition = nodeState.getComposition();
                        if (composition != null) {
                            ((CompositionImpl) composition).dispose();
                        }
                        this.root.removeAt$ui(size, 1);
                        layoutNode2.ignoreRemeasureRequests = false;
                    }
                    this.slotIdToNode.remove(slotId);
                    size--;
                } catch (Throwable th) {
                    companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            z = z2;
        }
        if (z) {
            Snapshot.Companion.getClass();
            Snapshot.Companion.sendApplyNotifications();
        }
        makeSureStateIsConsistent();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void forceRecomposeChildren() {
        /*
            r15 = this;
            androidx.compose.ui.node.LayoutNode r0 = r15.root
            java.util.List r0 = r0.getFoldedChildren$ui()
            int r0 = r0.size()
            int r1 = r15.reusableCount
            if (r1 == r0) goto L77
            androidx.collection.MutableScatterMap r0 = r15.nodeToNodeState
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            r3 = 7
            r4 = 0
            if (r2 < 0) goto L56
            r5 = r4
        L1c:
            r6 = r0[r5]
            long r8 = ~r6
            long r8 = r8 << r3
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L51
            int r8 = r5 - r2
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L35:
            if (r10 >= r8) goto L4f
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L4b
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r11 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r11
            r12 = 1
            r11.setForceRecompose(r12)
        L4b:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L35
        L4f:
            if (r8 != r9) goto L56
        L51:
            if (r5 == r2) goto L56
            int r5 = r5 + 1
            goto L1c
        L56:
            androidx.compose.ui.node.LayoutNode r0 = r15.root
            androidx.compose.ui.node.LayoutNode r0 = r0.getLookaheadRoot$ui()
            androidx.compose.ui.node.LayoutNode r1 = r15.root
            if (r0 == 0) goto L6c
            boolean r0 = r1.getLookaheadMeasurePending$ui()
            if (r0 != 0) goto L77
            androidx.compose.ui.node.LayoutNode r15 = r15.root
            androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui$default(r15, r4, r3)
            return
        L6c:
            boolean r0 = r1.getMeasurePending$ui()
            if (r0 != 0) goto L77
            androidx.compose.ui.node.LayoutNode r15 = r15.root
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui$default(r15, r4, r3)
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.LayoutNodeSubcompositionsState.forceRecomposeChildren():void");
    }

    public final CompositionContext getCompositionContext() {
        return this.compositionContext;
    }

    public final SubcomposeSlotReusePolicy getSlotReusePolicy() {
        return this.slotReusePolicy;
    }

    public final void makeSureStateIsConsistent() {
        int size = this.root.getFoldedChildren$ui().size();
        if (!(this.nodeToNodeState.getSize() == size)) {
            InlineClassHelperKt.throwIllegalArgumentException("Inconsistency between the count of nodes tracked by the state (" + this.nodeToNodeState.getSize() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if (!((size - this.reusableCount) - this.precomposedCount >= 0)) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(size, "Incorrect state. Total children ", ". Reusable children ");
            sbM.append(this.reusableCount);
            sbM.append(". Precomposed children ");
            sbM.append(this.precomposedCount);
            InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
        }
        if (this.precomposeMap.getSize() == this.precomposedCount) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Incorrect state. Precomposed children " + this.precomposedCount + ". Map size " + this.precomposeMap.getSize());
    }

    public final void markActiveNodesAsReused(boolean z) {
        this.precomposedCount = 0;
        this.precomposeMap.clear();
        List<LayoutNode> foldedChildren$ui = this.root.getFoldedChildren$ui();
        int size = foldedChildren$ui.size();
        if (this.reusableCount != size) {
            this.reusableCount = size;
            Snapshot.Companion companion = Snapshot.Companion;
            Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
            for (int i = 0; i < size; i++) {
                try {
                    LayoutNode layoutNode = foldedChildren$ui.get(i);
                    NodeState nodeState = (NodeState) this.nodeToNodeState.get(layoutNode);
                    if (nodeState != null && nodeState.getActive()) {
                        MeasurePassDelegate measurePassDelegate$ui = layoutNode.getMeasurePassDelegate$ui();
                        LayoutNode.UsageByParent usageByParent = LayoutNode.UsageByParent.NotUsed;
                        measurePassDelegate$ui.setMeasuredByParent$ui(usageByParent);
                        LookaheadPassDelegate lookaheadPassDelegate$ui = layoutNode.getLookaheadPassDelegate$ui();
                        if (lookaheadPassDelegate$ui != null) {
                            lookaheadPassDelegate$ui.setMeasuredByParent$ui(usageByParent);
                        }
                        reuseComposition(nodeState, z);
                        nodeState.setSlotId(SubcomposeLayoutKt.ReusedSlotId);
                    }
                } catch (Throwable th) {
                    companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            this.slotIdToNode.clear();
        }
        makeSureStateIsConsistent();
    }

    public final void move(int i, int i2) {
        LayoutNode layoutNode = this.root;
        layoutNode.ignoreRemeasureRequests = true;
        layoutNode.move$ui(i, i2, 1);
        layoutNode.ignoreRemeasureRequests = false;
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void onDeactivate() {
        markActiveNodesAsReused(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRelease() {
        /*
            r15 = this;
            androidx.compose.ui.node.LayoutNode r0 = r15.root
            r1 = 1
            r0.ignoreRemeasureRequests = r1
            androidx.collection.MutableScatterMap r1 = r15.nodeToNodeState
            java.lang.Object[] r2 = r1.values
            long[] r1 = r1.metadata
            int r3 = r1.length
            int r3 = r3 + (-2)
            r4 = 0
            if (r3 < 0) goto L54
            r5 = r4
        L12:
            r6 = r1[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L4f
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L2c:
            if (r10 >= r8) goto L4d
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L49
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r2[r11]
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r11 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r11
            androidx.compose.runtime.ReusableComposition r11 = r11.getComposition()
            if (r11 == 0) goto L49
            androidx.compose.runtime.CompositionImpl r11 = (androidx.compose.runtime.CompositionImpl) r11
            r11.dispose()
        L49:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L2c
        L4d:
            if (r8 != r9) goto L54
        L4f:
            if (r5 == r3) goto L54
            int r5 = r5 + 1
            goto L12
        L54:
            androidx.compose.ui.node.LayoutNode r1 = r15.root
            r1.removeAll$ui()
            r0.ignoreRemeasureRequests = r4
            androidx.collection.MutableScatterMap r0 = r15.nodeToNodeState
            r0.clear()
            androidx.collection.MutableScatterMap r0 = r15.slotIdToNode
            r0.clear()
            r15.precomposedCount = r4
            r15.reusableCount = r4
            androidx.collection.MutableScatterMap r0 = r15.precomposeMap
            r0.clear()
            r15.makeSureStateIsConsistent()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.LayoutNodeSubcompositionsState.onRelease():void");
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void onReuse() {
        markActiveNodesAsReused(false);
    }

    public final void precompose(Object obj, Function2 function2, boolean z) {
        if (this.root.isAttached$1()) {
            makeSureStateIsConsistent();
            if (this.slotIdToNode.containsKey(obj)) {
                return;
            }
            this.approachPrecomposeSlotHandleMap.remove(obj);
            MutableScatterMap mutableScatterMap = this.precomposeMap;
            Object objTakeNodeFromReusables = mutableScatterMap.get(obj);
            if (objTakeNodeFromReusables == null) {
                objTakeNodeFromReusables = takeNodeFromReusables(obj);
                LayoutNode layoutNode = this.root;
                if (objTakeNodeFromReusables != null) {
                    move(layoutNode.getFoldedChildren$ui().indexOf(objTakeNodeFromReusables), this.root.getFoldedChildren$ui().size());
                    this.precomposedCount++;
                } else {
                    int size = layoutNode.getFoldedChildren$ui().size();
                    LayoutNode layoutNode2 = new LayoutNode(2);
                    LayoutNode layoutNode3 = this.root;
                    layoutNode3.ignoreRemeasureRequests = true;
                    layoutNode3.insertAt$ui(size, layoutNode2);
                    layoutNode3.ignoreRemeasureRequests = false;
                    this.precomposedCount++;
                    objTakeNodeFromReusables = layoutNode2;
                }
                mutableScatterMap.set(obj, objTakeNodeFromReusables);
            }
            subcompose((LayoutNode) objTakeNodeFromReusables, obj, z, function2);
        }
    }

    public final SubcomposeLayoutState.PausedPrecomposition precomposePaused(Object obj, Function2 function2) {
        if (!this.root.isAttached$1()) {
            C11021 c11021 = new C11021();
            c11021.this$0 = this;
            c11021.$slotId = obj;
            VarHandle.storeStoreFence();
            return c11021;
        }
        precompose(obj, function2, true);
        C11032 c11032 = new C11032();
        c11032.this$0 = this;
        c11032.$slotId = obj;
        VarHandle.storeStoreFence();
        return c11032;
    }

    public final void reuseComposition(final NodeState nodeState, boolean z) {
        ReusableComposition composition;
        if (z || !nodeState.getComposedWithReusableContentHost()) {
            nodeState.setActiveState(SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy()));
        } else {
            nodeState.setActive(false);
        }
        if (nodeState.getPausedComposition() != null) {
            cancelPausedPrecomposition(nodeState);
            return;
        }
        if (z) {
            ReusableComposition composition2 = nodeState.getComposition();
            if (composition2 != null) {
                ((CompositionImpl) composition2).deactivate();
                return;
            }
            return;
        }
        OutOfFrameExecutor outOfFrameExecutor = getOutOfFrameExecutor();
        if (outOfFrameExecutor != null) {
            outOfFrameExecutor.schedule(new Function0() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$deactivateOutOfFrame$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ReusableComposition composition3;
                    if (!nodeState.getActive() && (composition3 = nodeState.getComposition()) != null) {
                        ((CompositionImpl) composition3).deactivate();
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            if (nodeState.getComposedWithReusableContentHost() || (composition = nodeState.getComposition()) == null) {
                return;
            }
            ((CompositionImpl) composition).deactivate();
        }
    }

    public final void setCompositionContext(CompositionContext compositionContext) {
        this.compositionContext = compositionContext;
    }

    public final void setSlotReusePolicy(SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        if (this.slotReusePolicy != subcomposeSlotReusePolicy) {
            this.slotReusePolicy = subcomposeSlotReusePolicy;
            markActiveNodesAsReused(false);
            LayoutNode.requestRemeasure$ui$default(this.root, false, 7);
        }
    }

    public final void subcompose(LayoutNode layoutNode, Object obj, boolean z, Function2 function2) {
        MutableScatterMap mutableScatterMap = this.nodeToNodeState;
        Object nodeState = mutableScatterMap.get(layoutNode);
        if (nodeState == null) {
            nodeState = new NodeState(obj, ComposableSingletons$SubcomposeLayoutKt.INSTANCE.getLambda$641200809$ui(), null);
            mutableScatterMap.set(layoutNode, nodeState);
        }
        final NodeState nodeState2 = (NodeState) nodeState;
        boolean z2 = nodeState2.getContent() != function2;
        if (nodeState2.getPausedComposition() != null) {
            if (z2) {
                cancelPausedPrecomposition(nodeState2);
            } else if (z) {
                return;
            } else {
                applyPausedPrecomposition(nodeState2, true);
            }
        }
        ReusableComposition composition = nodeState2.getComposition();
        boolean hasInvalidations = composition != null ? composition.getHasInvalidations() : true;
        if (z2 || hasInvalidations || nodeState2.getForceRecompose()) {
            nodeState2.setContent(function2);
            if (nodeState2.getPausedComposition() != null) {
                InlineClassHelperKt.throwIllegalArgumentException("new subcompose call while paused composition is still active");
            }
            Snapshot.Companion companion = Snapshot.Companion;
            Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                LayoutNode layoutNode2 = this.root;
                layoutNode2.ignoreRemeasureRequests = true;
                ReusableComposition composition2 = nodeState2.getComposition();
                CompositionContext compositionContext = this.compositionContext;
                if (compositionContext == null) {
                    InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("parent composition reference not set");
                    throw new KotlinNothingValueException();
                }
                if (composition2 == null || ((CompositionImpl) composition2).isDisposed()) {
                    composition2 = z ? SubcompositionKt.createPausableSubcomposition(layoutNode, compositionContext) : SubcompositionKt.createSubcomposition(layoutNode, compositionContext);
                }
                nodeState2.setComposition(composition2);
                final Function2 content = nodeState2.getContent();
                if (getOutOfFrameExecutor() != null) {
                    nodeState2.setComposedWithReusableContentHost(false);
                } else {
                    nodeState2.setComposedWithReusableContentHost(true);
                    content = ComposableLambdaKt.composableLambdaInstance(1524156494, true, new Function2() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$subcompose$4$1$composable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            Composer composer = (Composer) obj2;
                            int iIntValue = ((Number) obj3).intValue();
                            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1524156494, iIntValue, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:706)");
                                }
                                boolean active = nodeState2.getActive();
                                Function2 function22 = content;
                                composer.startReusableGroup(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_RIGHT, Boolean.valueOf(active));
                                boolean zChanged = composer.changed(active);
                                if (active) {
                                    function22.invoke(composer, 0);
                                } else {
                                    composer.deactivateToEndGroup(zChanged);
                                }
                                composer.endReusableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            } else {
                                composer.skipToGroupEnd();
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                if (z) {
                    if (nodeState2.getForceReuse()) {
                        nodeState2.setPausedComposition(((PausableComposition) composition2).setPausableContentWithReuse(content));
                    } else {
                        nodeState2.setPausedComposition(((PausableComposition) composition2).setPausableContent(content));
                    }
                } else if (nodeState2.getForceReuse()) {
                    composition2.setContentWithReuse(content);
                } else {
                    composition2.setContent(content);
                }
                nodeState2.setForceReuse(false);
                layoutNode2.ignoreRemeasureRequests = false;
                companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                nodeState2.setForceRecompose(false);
            } catch (Throwable th) {
                companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                throw th;
            }
        }
    }

    public final LayoutNode takeNodeFromReusables(Object obj) {
        int i;
        if (this.reusableCount == 0) {
            return null;
        }
        List<LayoutNode> foldedChildren$ui = this.root.getFoldedChildren$ui();
        int size = foldedChildren$ui.size() - this.precomposedCount;
        int i2 = size - this.reusableCount;
        int i3 = size - 1;
        int i4 = i3;
        while (true) {
            if (i4 < i2) {
                i = -1;
                break;
            }
            Object obj2 = this.nodeToNodeState.get(foldedChildren$ui.get(i4));
            obj2.getClass();
            if (Intrinsics.areEqual(((NodeState) obj2).getSlotId(), obj)) {
                i = i4;
                break;
            }
            i4--;
        }
        if (i == -1) {
            while (i3 >= i2) {
                Object obj3 = this.nodeToNodeState.get(foldedChildren$ui.get(i3));
                obj3.getClass();
                NodeState nodeState = (NodeState) obj3;
                if (nodeState.getSlotId() == SubcomposeLayoutKt.ReusedSlotId || this.slotReusePolicy.areCompatible(obj, nodeState.getSlotId())) {
                    nodeState.setSlotId(obj);
                    i4 = i3;
                    i = i4;
                    break;
                }
                i3--;
            }
            i4 = i3;
        }
        if (i == -1) {
            return null;
        }
        if (i4 != i2) {
            move(i4, i2);
        }
        this.reusableCount--;
        LayoutNode layoutNode = foldedChildren$ui.get(i2);
        Object obj4 = this.nodeToNodeState.get(layoutNode);
        obj4.getClass();
        NodeState nodeState2 = (NodeState) obj4;
        nodeState2.setActiveState(SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy()));
        nodeState2.setForceReuse(true);
        nodeState2.setForceRecompose(true);
        return layoutNode;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ApproachMeasureScopeImpl implements SubcomposeMeasureScope, MeasureScope {
        public /* synthetic */ Scope $$delegate_0;
        public /* synthetic */ LayoutNodeSubcompositionsState this$0;

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
        public float getDensity() {
            return this.$$delegate_0.getDensity();
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
        public float getFontScale() {
            return this.$$delegate_0.getFontScale();
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope
        public LayoutDirection getLayoutDirection() {
            return this.$$delegate_0.getLayoutDirection();
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean isLookingAhead() {
            return this.$$delegate_0.isLookingAhead();
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope
        public MeasureResult layout(int i, int i2, Map<AlignmentLine, Integer> map, Function1 function1) {
            return this.$$delegate_0.layout(i, i2, map, function1);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: roundToPx--R2X_6o */
        public final int mo232roundToPxR2X_6o(long j) {
            return this.$$delegate_0.mo232roundToPxR2X_6o(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: roundToPx-0680j_4 */
        public final int mo233roundToPx0680j_4(float f) {
            return this.$$delegate_0.mo233roundToPx0680j_4(f);
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public List<Measurable> subcompose(Object obj, Function2 function2) {
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
            LayoutNode layoutNode = (LayoutNode) layoutNodeSubcompositionsState.slotIdToNode.get(obj);
            return (layoutNode == null || layoutNodeSubcompositionsState.root.getFoldedChildren$ui().indexOf(layoutNode) >= layoutNodeSubcompositionsState.currentIndex) ? LayoutNodeSubcompositionsState.access$approachSubcompose(layoutNodeSubcompositionsState, obj, function2) : layoutNode.getChildMeasurables$ui();
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* renamed from: toDp-GaN1DYA */
        public final float mo234toDpGaN1DYA(long j) {
            return this.$$delegate_0.mo234toDpGaN1DYA(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDp-u2uoSUM */
        public final float mo235toDpu2uoSUM(float f) {
            return this.$$delegate_0.mo235toDpu2uoSUM(f);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDpSize-k-rfVVM */
        public final long mo237toDpSizekrfVVM(long j) {
            return this.$$delegate_0.mo237toDpSizekrfVVM(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toPx--R2X_6o */
        public final float mo238toPxR2X_6o(long j) {
            return this.$$delegate_0.mo238toPxR2X_6o(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toPx-0680j_4 */
        public final float mo239toPx0680j_4(float f) {
            return this.$$delegate_0.getDensity() * f;
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
        public Rect toRect(DpRect dpRect) {
            return this.$$delegate_0.toRect(dpRect);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSize-XkaWNTQ */
        public final long mo240toSizeXkaWNTQ(long j) {
            return this.$$delegate_0.mo240toSizeXkaWNTQ(j);
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* renamed from: toSp-0xMU5do */
        public final long mo241toSp0xMU5do(float f) {
            return this.$$delegate_0.mo241toSp0xMU5do(f);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSp-kPz2Gy4 */
        public final long mo242toSpkPz2Gy4(float f) {
            return this.$$delegate_0.mo242toSpkPz2Gy4(f);
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope
        public MeasureResult layout(int i, int i2, Map<AlignmentLine, Integer> map, Function1 function1, Function1 function12) {
            return this.$$delegate_0.layout(i, i2, map, function1, function12);
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDp-u2uoSUM */
        public final float mo236toDpu2uoSUM(int i) {
            return this.$$delegate_0.mo236toDpu2uoSUM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Scope implements SubcomposeMeasureScope {
        public float density;
        public float fontScale;
        private LayoutDirection layoutDirection = LayoutDirection.Rtl;

        public Scope() {
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
        public float getDensity() {
            return this.density;
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
        public float getFontScale() {
            return this.fontScale;
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope
        public LayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean isLookingAhead() {
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
            return layoutNodeSubcompositionsState.root.getLayoutState$ui() == LayoutNode.LayoutState.LookaheadLayingOut || layoutNodeSubcompositionsState.root.getLayoutState$ui() == LayoutNode.LayoutState.LookaheadMeasuring;
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope
        public MeasureResult layout(int i, int i2, Map<AlignmentLine, Integer> map, Function1 function1, Function1 function12) {
            if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
                InlineClassHelperKt.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            LayoutNodeSubcompositionsState$Scope$layout$1 layoutNodeSubcompositionsState$Scope$layout$1 = new LayoutNodeSubcompositionsState$Scope$layout$1();
            layoutNodeSubcompositionsState$Scope$layout$1.$width = i;
            layoutNodeSubcompositionsState$Scope$layout$1.$height = i2;
            layoutNodeSubcompositionsState$Scope$layout$1.$alignmentLines = map;
            layoutNodeSubcompositionsState$Scope$layout$1.$rulers = function1;
            layoutNodeSubcompositionsState$Scope$layout$1.this$0 = this;
            layoutNodeSubcompositionsState$Scope$layout$1.this$1 = LayoutNodeSubcompositionsState.this;
            layoutNodeSubcompositionsState$Scope$layout$1.$placementBlock = function12;
            VarHandle.storeStoreFence();
            return layoutNodeSubcompositionsState$Scope$layout$1;
        }

        public void setDensity(float f) {
            this.density = f;
        }

        public void setFontScale(float f) {
            this.fontScale = f;
        }

        public void setLayoutDirection(LayoutDirection layoutDirection) {
            this.layoutDirection = layoutDirection;
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public List<Measurable> subcompose(Object obj, Function2 function2) {
            return LayoutNodeSubcompositionsState.this.subcompose(obj, function2);
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
        public /* bridge */ /* synthetic */ Rect toRect(DpRect dpRect) {
            return super.toRect(dpRect);
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.layout.MeasureScope
        public /* bridge */ /* synthetic */ MeasureResult layout(int i, int i2, Map map, Function1 function1) {
            return super.layout(i, i2, map, function1);
        }
    }

    public final SubcomposeLayoutState.PrecomposedSlotHandle precompose(Object obj, Function2 function2) {
        precompose(obj, function2, false);
        return createPrecomposedSlotHandle(obj);
    }

    public final List<Measurable> subcompose(Object obj, Function2 function2) {
        makeSureStateIsConsistent();
        LayoutNode.LayoutState layoutState$ui = this.root.getLayoutState$ui();
        LayoutNode.LayoutState layoutState = LayoutNode.LayoutState.Measuring;
        if (layoutState$ui != layoutState && layoutState$ui != LayoutNode.LayoutState.LayingOut && layoutState$ui != LayoutNode.LayoutState.LookaheadMeasuring && layoutState$ui != LayoutNode.LayoutState.LookaheadLayingOut) {
            InlineClassHelperKt.throwIllegalStateException("subcompose can only be used inside the measure or layout blocks");
        }
        MutableScatterMap mutableScatterMap = this.slotIdToNode;
        Object objTakeNodeFromReusables = mutableScatterMap.get(obj);
        if (objTakeNodeFromReusables == null) {
            objTakeNodeFromReusables = (LayoutNode) this.precomposeMap.remove(obj);
            if (objTakeNodeFromReusables != null) {
                if (this.precomposedCount <= 0) {
                    InlineClassHelperKt.throwIllegalStateException("Check failed.");
                }
                this.precomposedCount--;
            } else {
                objTakeNodeFromReusables = takeNodeFromReusables(obj);
                if (objTakeNodeFromReusables == null) {
                    int i = this.currentIndex;
                    LayoutNode layoutNode = new LayoutNode(2);
                    LayoutNode layoutNode2 = this.root;
                    layoutNode2.ignoreRemeasureRequests = true;
                    layoutNode2.insertAt$ui(i, layoutNode);
                    layoutNode2.ignoreRemeasureRequests = false;
                    objTakeNodeFromReusables = layoutNode;
                }
            }
            mutableScatterMap.set(obj, objTakeNodeFromReusables);
        }
        LayoutNode layoutNode3 = (LayoutNode) objTakeNodeFromReusables;
        if (CollectionsKt___CollectionsKt.getOrNull(this.root.getFoldedChildren$ui(), this.currentIndex) != layoutNode3) {
            int iIndexOf = this.root.getFoldedChildren$ui().indexOf(layoutNode3);
            if (iIndexOf < this.currentIndex) {
                InlineClassHelperKt.throwIllegalArgumentException("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i2 = this.currentIndex;
            if (i2 != iIndexOf) {
                move(iIndexOf, i2);
            }
        }
        this.currentIndex++;
        subcompose(layoutNode3, obj, false, function2);
        if (layoutState$ui != layoutState && layoutState$ui != LayoutNode.LayoutState.LayingOut) {
            return layoutNode3.getChildLookaheadMeasurables$ui();
        }
        return layoutNode3.getChildMeasurables$ui();
    }
}
