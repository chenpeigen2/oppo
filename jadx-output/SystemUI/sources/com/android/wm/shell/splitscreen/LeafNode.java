package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Rect;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LeafNode implements LayoutNode {
    private final Rect bounds;
    private final String debugName;
    private BranchNode parent;
    private final ActivityManager.RunningTaskInfo taskInfo;
    private float weight;

    public LeafNode(ActivityManager.RunningTaskInfo runningTaskInfo, float f, String str) {
        this.taskInfo = runningTaskInfo;
        this.weight = f;
        this.debugName = str;
        this.bounds = new Rect();
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public Rect getBounds() {
        return this.bounds;
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public String getDebugName() {
        return this.debugName;
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public BranchNode getParent() {
        return this.parent;
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public float getWeight() {
        return this.weight;
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public void setParent(BranchNode branchNode) {
        this.parent = branchNode;
    }

    @Override // com.android.wm.shell.splitscreen.LayoutNode
    public void setWeight(float f) {
        this.weight = f;
    }

    public String toString() {
        String debugName = getDebugName();
        if (debugName == null) {
            debugName = "";
        }
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.taskInfo.taskId, ")", ConstraintSet$$ExternalSyntheticOutline0.m("LeafNode(", debugName, ", w=", getWeight(), ", taskId="));
    }

    public /* synthetic */ LeafNode(ActivityManager.RunningTaskInfo runningTaskInfo, float f, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(runningTaskInfo, (i & 2) != 0 ? 1.0f : f, (i & 4) != 0 ? null : str);
    }
}
