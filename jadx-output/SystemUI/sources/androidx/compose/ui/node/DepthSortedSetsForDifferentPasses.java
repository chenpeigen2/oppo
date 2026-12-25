package androidx.compose.ui.node;

import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DepthSortedSetsForDifferentPasses {
    private final DepthSortedSet approachSet;
    private final DepthSortedSet lookaheadAndAncestorMeasureSet;
    private final DepthSortedSet lookaheadAndAncestorPlaceSet;

    public DepthSortedSetsForDifferentPasses(boolean z) {
        this.lookaheadAndAncestorMeasureSet = new DepthSortedSet(z);
        this.lookaheadAndAncestorPlaceSet = new DepthSortedSet(z);
        this.approachSet = new DepthSortedSet(z);
    }

    public final void add(LayoutNode layoutNode, Invalidation invalidation) {
        int iOrdinal = invalidation.ordinal();
        if (iOrdinal == 0) {
            this.lookaheadAndAncestorMeasureSet.add(layoutNode);
            this.approachSet.add(layoutNode);
            return;
        }
        if (iOrdinal == 1) {
            this.lookaheadAndAncestorPlaceSet.add(layoutNode);
            this.approachSet.add(layoutNode);
            return;
        }
        if (iOrdinal == 2) {
            if (layoutNode.getLookaheadRoot$ui() != null) {
                this.approachSet.add(layoutNode);
                return;
            } else {
                this.lookaheadAndAncestorMeasureSet.add(layoutNode);
                return;
            }
        }
        if (iOrdinal != 3) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        } else if (layoutNode.getLookaheadRoot$ui() != null) {
            this.approachSet.add(layoutNode);
        } else {
            this.lookaheadAndAncestorPlaceSet.add(layoutNode);
        }
    }

    public final boolean contains(LayoutNode layoutNode, boolean z) {
        boolean z2 = layoutNode.getLookaheadRoot$ui() == null;
        boolean z3 = this.lookaheadAndAncestorMeasureSet.contains(layoutNode) || this.lookaheadAndAncestorPlaceSet.contains(layoutNode);
        return z ? !z2 && z3 : (z2 && z3) || this.approachSet.contains(layoutNode);
    }

    public final boolean getAffectsLookaheadMeasure() {
        return (this.approachSet.isEmpty() || this.lookaheadAndAncestorMeasureSet.isEmpty()) ? false : true;
    }

    public final boolean isNotEmpty() {
        return !(this.lookaheadAndAncestorMeasureSet.isEmpty() && this.approachSet.isEmpty() && this.lookaheadAndAncestorPlaceSet.isEmpty());
    }

    public final void popEach(Function3 function3) {
        LayoutNode layoutNodePop;
        while (true) {
            boolean z = false;
            if (!this.lookaheadAndAncestorMeasureSet.isEmpty()) {
                layoutNodePop = this.lookaheadAndAncestorMeasureSet.pop();
                z = layoutNodePop.getLookaheadRoot$ui() != null;
                z = false;
            } else if (!this.lookaheadAndAncestorPlaceSet.isEmpty()) {
                layoutNodePop = this.lookaheadAndAncestorPlaceSet.pop();
                if (layoutNodePop.getLookaheadRoot$ui() != null) {
                    z = true;
                }
            } else if (this.approachSet.isEmpty()) {
                return;
            } else {
                layoutNodePop = this.approachSet.pop();
            }
            function3.invoke(layoutNodePop, Boolean.valueOf(z), Boolean.valueOf(z));
        }
    }

    public final boolean remove(LayoutNode layoutNode) {
        return this.approachSet.remove(layoutNode) || this.lookaheadAndAncestorMeasureSet.remove(layoutNode) || this.lookaheadAndAncestorPlaceSet.remove(layoutNode);
    }

    public final boolean contains(LayoutNode layoutNode) {
        return this.lookaheadAndAncestorMeasureSet.contains(layoutNode) || this.lookaheadAndAncestorPlaceSet.contains(layoutNode) || this.approachSet.contains(layoutNode);
    }
}
