package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LayoutDefinition {
    private List<LayoutDefinition> children;
    private int orientation;
    private ActivityManager.RunningTaskInfo taskInfo;
    private float weight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private final List<LayoutDefinition> children = new ArrayList();
        private final int orientation;
        private float totalWeight;

        public Builder(int i) {
            this.orientation = i;
        }

        public final Builder addNode(float f, LayoutDefinition layoutDefinition) {
            layoutDefinition.setWeight(f);
            this.children.add(layoutDefinition);
            this.totalWeight += f;
            return this;
        }

        public final Builder addTask(float f, ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.children.add(new LayoutDefinition(runningTaskInfo, 0, null, f, 6, null));
            this.totalWeight += f;
            return this;
        }

        public final LayoutDefinition build() {
            if (this.totalWeight > 1.0f) {
                for (LayoutDefinition layoutDefinition : this.children) {
                    layoutDefinition.setWeight(layoutDefinition.getWeight() / this.totalWeight);
                }
            }
            return new LayoutDefinition(null, this.orientation, this.children, 0.0f, 9, null);
        }
    }

    public /* synthetic */ LayoutDefinition(ActivityManager.RunningTaskInfo runningTaskInfo, int i, List list, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : runningTaskInfo, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? 0.0f : f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LayoutDefinition copy$default(LayoutDefinition layoutDefinition, ActivityManager.RunningTaskInfo runningTaskInfo, int i, List list, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            runningTaskInfo = layoutDefinition.taskInfo;
        }
        if ((i2 & 2) != 0) {
            i = layoutDefinition.orientation;
        }
        if ((i2 & 4) != 0) {
            list = layoutDefinition.children;
        }
        if ((i2 & 8) != 0) {
            f = layoutDefinition.weight;
        }
        return layoutDefinition.copy(runningTaskInfo, i, list, f);
    }

    public final ActivityManager.RunningTaskInfo component1() {
        return this.taskInfo;
    }

    public final int component2() {
        return this.orientation;
    }

    public final List<LayoutDefinition> component3() {
        return this.children;
    }

    public final float component4() {
        return this.weight;
    }

    public final LayoutDefinition copy(ActivityManager.RunningTaskInfo runningTaskInfo, int i, List<LayoutDefinition> list, float f) {
        return new LayoutDefinition(runningTaskInfo, i, list, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayoutDefinition)) {
            return false;
        }
        LayoutDefinition layoutDefinition = (LayoutDefinition) obj;
        return Intrinsics.areEqual(this.taskInfo, layoutDefinition.taskInfo) && this.orientation == layoutDefinition.orientation && Intrinsics.areEqual(this.children, layoutDefinition.children) && Float.compare(this.weight, layoutDefinition.weight) == 0;
    }

    public final List<LayoutDefinition> getChildren() {
        return this.children;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public final float getWeight() {
        return this.weight;
    }

    public int hashCode() {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.orientation, (runningTaskInfo == null ? 0 : runningTaskInfo.hashCode()) * 31, 31);
        List<LayoutDefinition> list = this.children;
        return Float.hashCode(this.weight) + ((iM + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final boolean isLeaf() {
        return this.taskInfo != null;
    }

    public final void setChildren(List<LayoutDefinition> list) {
        this.children = list;
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void setTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.taskInfo = runningTaskInfo;
    }

    public final void setWeight(float f) {
        this.weight = f;
    }

    public String toString() {
        return "LayoutDefinition(taskInfo=" + this.taskInfo + ", orientation=" + this.orientation + ", children=" + this.children + ", weight=" + this.weight + ")";
    }

    public LayoutDefinition(ActivityManager.RunningTaskInfo runningTaskInfo, int i, List<LayoutDefinition> list, float f) {
        this.taskInfo = runningTaskInfo;
        this.orientation = i;
        this.children = list;
        this.weight = f;
    }

    public LayoutDefinition() {
        this(null, 0, null, 0.0f, 15, null);
    }
}
