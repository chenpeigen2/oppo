package com.android.wm.shell.splitscreen;

import android.graphics.Point;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RecursiveSplitLayout {
    private LayoutNode currentTree;
    private OnLayoutChangeListener listener;
    private final LayoutPolicy layoutPolicy = new LayoutPolicy();
    private final DividerSnapAlgorithmTemp snapAlgorithm = new DividerSnapAlgorithmTemp();
    private final LayoutEngine layoutEngine = new LayoutEngine();

    private final LayoutNode cloneTreeWithChanges(LayoutNode layoutNode, Map<LayoutNode, Float> map) {
        Float f = map.get(layoutNode);
        float fFloatValue = f != null ? f.floatValue() : layoutNode.getWeight();
        if (layoutNode instanceof LeafNode) {
            return new LeafNode(((LeafNode) layoutNode).getTaskInfo(), fFloatValue, null, 4, null);
        }
        if (!(layoutNode instanceof BranchNode)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Unknown LayoutNode type");
            return null;
        }
        BranchNode branchNode = (BranchNode) layoutNode;
        List<LayoutNode> children = branchNode.getChildren();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(children, 10));
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            arrayList.add(cloneTreeWithChanges((LayoutNode) it.next(), map));
        }
        BranchNode branchNode2 = new BranchNode(branchNode.getOrientation(), arrayList, fFloatValue, branchNode.getDividerSize(), branchNode.isOffscreen(), branchNode.getMainChildIndex(), null, 64, null);
        Iterator<T> it2 = branchNode2.getChildren().iterator();
        while (it2.hasNext()) {
            ((LayoutNode) it2.next()).setParent(branchNode2);
        }
        return branchNode2;
    }

    public final CalculatedBounds calculateLayout(Rect rect) {
        LayoutNode layoutNode = this.currentTree;
        return layoutNode == null ? new CalculatedBounds(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap()) : this.layoutEngine.calculateLayout(layoutNode, rect);
    }

    public final OnLayoutChangeListener getListener() {
        return this.listener;
    }

    public final void onDividerReleased(LayoutNode layoutNode, LayoutNode layoutNode2, Point point) {
        BranchNode parent = layoutNode.getParent();
        if (parent == null) {
            return;
        }
        Rect rect = new Rect(layoutNode.getBounds());
        rect.union(layoutNode2.getBounds());
        int orientation = parent.getOrientation();
        SnapTargetTemp snapTargetTempFindClosestSnapTarget = this.snapAlgorithm.findClosestSnapTarget(orientation == 1 ? point.x : point.y, this.layoutPolicy.getAvailableSnapPoints(layoutNode, layoutNode2), rect, orientation);
        float weight = layoutNode2.getWeight() + layoutNode.getWeight();
        float proportion = snapTargetTempFindClosestSnapTarget.getProportion() * weight;
        Map<LayoutNode, Float> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(layoutNode, Float.valueOf(proportion)), TuplesKt.to(layoutNode2, Float.valueOf(weight - proportion)));
        LayoutNode layoutNode3 = this.currentTree;
        layoutNode3.getClass();
        setLayout(cloneTreeWithChanges(layoutNode3, mapMapOf));
        CalculatedBounds calculatedBoundsCalculateLayout = calculateLayout(parent.getBounds());
        OnLayoutChangeListener onLayoutChangeListener = this.listener;
        if (onLayoutChangeListener != null) {
            onLayoutChangeListener.onLayoutChanged(calculatedBoundsCalculateLayout);
        }
    }

    public final void setLayout(LayoutNode layoutNode) {
        this.currentTree = layoutNode;
    }

    public final void setListener(OnLayoutChangeListener onLayoutChangeListener) {
        this.listener = onLayoutChangeListener;
    }
}
