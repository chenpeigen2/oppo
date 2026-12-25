package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Rect;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CalculatedBounds {
    private final Map<Pair<LayoutNode, LayoutNode>, Rect> dividerBounds;
    private final Map<LeafNode, Rect> leafNodeBounds;

    public CalculatedBounds(Map<LeafNode, Rect> map, Map<Pair<LayoutNode, LayoutNode>, Rect> map2) {
        this.leafNodeBounds = map;
        this.dividerBounds = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalculatedBounds copy$default(CalculatedBounds calculatedBounds, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = calculatedBounds.leafNodeBounds;
        }
        if ((i & 2) != 0) {
            map2 = calculatedBounds.dividerBounds;
        }
        return calculatedBounds.copy(map, map2);
    }

    public final Map<LeafNode, Rect> component1() {
        return this.leafNodeBounds;
    }

    public final Map<Pair<LayoutNode, LayoutNode>, Rect> component2() {
        return this.dividerBounds;
    }

    public final CalculatedBounds copy(Map<LeafNode, Rect> map, Map<Pair<LayoutNode, LayoutNode>, Rect> map2) {
        return new CalculatedBounds(map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalculatedBounds)) {
            return false;
        }
        CalculatedBounds calculatedBounds = (CalculatedBounds) obj;
        return Intrinsics.areEqual(this.leafNodeBounds, calculatedBounds.leafNodeBounds) && Intrinsics.areEqual(this.dividerBounds, calculatedBounds.dividerBounds);
    }

    public final Map<Pair<LayoutNode, LayoutNode>, Rect> getDividerBounds() {
        return this.dividerBounds;
    }

    public final Map<LeafNode, Rect> getLeafNodeBounds() {
        return this.leafNodeBounds;
    }

    public int hashCode() {
        return this.dividerBounds.hashCode() + (this.leafNodeBounds.hashCode() * 31);
    }

    public String toString() {
        ActivityManager.RunningTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo taskInfo2;
        StringBuilder sb = new StringBuilder("LayoutResult:\n  Leaf Node Bounds:\n");
        for (Map.Entry<LeafNode, Rect> entry : this.leafNodeBounds.entrySet()) {
            LeafNode key = entry.getKey();
            Rect value = entry.getValue();
            ActivityManager.RunningTaskInfo taskInfo3 = key.getTaskInfo();
            sb.append("    - Task(" + (taskInfo3 != null ? Integer.valueOf(taskInfo3.taskId) : "null") + "): " + value + OplusKeyguardSimInputViewController.LINE_BREAKS);
        }
        sb.append("  Divider Bounds:\n");
        for (Map.Entry<Pair<LayoutNode, LayoutNode>, Rect> entry2 : this.dividerBounds.entrySet()) {
            Pair<LayoutNode, LayoutNode> key2 = entry2.getKey();
            Rect value2 = entry2.getValue();
            LayoutNode first = key2.getFirst();
            LeafNode leafNode = first instanceof LeafNode ? (LeafNode) first : null;
            Object objValueOf = "Branch";
            Object objValueOf2 = (leafNode == null || (taskInfo2 = leafNode.getTaskInfo()) == null) ? "Branch" : Integer.valueOf(taskInfo2.taskId);
            LayoutNode second = key2.getSecond();
            LeafNode leafNode2 = second instanceof LeafNode ? (LeafNode) second : null;
            if (leafNode2 != null && (taskInfo = leafNode2.getTaskInfo()) != null) {
                objValueOf = Integer.valueOf(taskInfo.taskId);
            }
            sb.append("    - Divider(" + objValueOf2 + " | " + objValueOf + "): " + value2 + OplusKeyguardSimInputViewController.LINE_BREAKS);
        }
        return sb.toString();
    }
}
