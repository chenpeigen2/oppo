package androidx.compose.ui.node;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.ui.internal.InlineClassHelperKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DepthSortedSet {
    public final boolean extraAssertions;
    private MutableObjectIntMap mapOfOriginalDepth;
    private final SortedSet<LayoutNode> set = new SortedSet<>(DepthSortedSetKt.DepthComparator);

    public DepthSortedSet(boolean z) {
        this.extraAssertions = z;
    }

    public final void add(LayoutNode layoutNode) {
        if (!layoutNode.isAttached$1()) {
            InlineClassHelperKt.throwIllegalStateException("DepthSortedSet.add called on an unattached node");
        }
        if (this.extraAssertions) {
            if (this.mapOfOriginalDepth == null) {
                this.mapOfOriginalDepth = ObjectIntMapKt.mutableObjectIntMapOf();
            }
            MutableObjectIntMap mutableObjectIntMap = this.mapOfOriginalDepth;
            mutableObjectIntMap.getClass();
            int iFindKeyIndex = mutableObjectIntMap.findKeyIndex(layoutNode);
            int i = iFindKeyIndex >= 0 ? mutableObjectIntMap.values[iFindKeyIndex] : Integer.MAX_VALUE;
            if (i == Integer.MAX_VALUE) {
                mutableObjectIntMap.set(layoutNode.getDepth$ui(), layoutNode);
            } else if (i != layoutNode.getDepth$ui()) {
                InlineClassHelperKt.throwIllegalStateException("invalid node depth");
            }
        }
        this.set.add(layoutNode);
    }

    public final boolean contains(LayoutNode layoutNode) {
        boolean zContains = this.set.contains(layoutNode);
        if (this.extraAssertions) {
            if (this.mapOfOriginalDepth == null) {
                this.mapOfOriginalDepth = ObjectIntMapKt.mutableObjectIntMapOf();
            }
            MutableObjectIntMap mutableObjectIntMap = this.mapOfOriginalDepth;
            mutableObjectIntMap.getClass();
            if (zContains == (mutableObjectIntMap.findKeyIndex(layoutNode) >= 0)) {
                return zContains;
            }
            InlineClassHelperKt.throwIllegalStateException("inconsistency in TreeSet");
        }
        return zContains;
    }

    public final boolean isEmpty() {
        return this.set.isEmpty();
    }

    public final LayoutNode pop() {
        LayoutNode layoutNodeFirst = this.set.first();
        remove(layoutNodeFirst);
        return layoutNodeFirst;
    }

    public final void popEach(Function1 function1) {
        while (!this.set.isEmpty()) {
            function1.invoke(pop());
        }
    }

    public final boolean remove(LayoutNode layoutNode) {
        if (!layoutNode.isAttached$1()) {
            InlineClassHelperKt.throwIllegalStateException("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.set.remove(layoutNode);
        if (this.extraAssertions) {
            if (this.mapOfOriginalDepth == null) {
                this.mapOfOriginalDepth = ObjectIntMapKt.mutableObjectIntMapOf();
            }
            MutableObjectIntMap mutableObjectIntMap = this.mapOfOriginalDepth;
            mutableObjectIntMap.getClass();
            if (mutableObjectIntMap.findKeyIndex(layoutNode) >= 0) {
                int i = mutableObjectIntMap.get(layoutNode);
                mutableObjectIntMap.remove(layoutNode);
                if (i == (zRemove ? layoutNode.getDepth$ui() : Integer.MAX_VALUE)) {
                    return zRemove;
                }
                InlineClassHelperKt.throwIllegalStateException("invalid node depth");
            }
        }
        return zRemove;
    }

    public String toString() {
        return this.set.toString();
    }
}
