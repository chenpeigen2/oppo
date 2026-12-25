package com.android.systemui.navigationbar.gestural.domain;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TaskInfo {
    private final ComponentName topActivity;
    public final int topActivityType;

    public TaskInfo(ComponentName componentName, int i) {
        this.topActivity = componentName;
        this.topActivityType = i;
    }

    public final ComponentName component1() {
        return this.topActivity;
    }

    public final TaskInfo copy(ComponentName componentName, int i) {
        return new TaskInfo(componentName, i);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TaskInfo)) {
            return false;
        }
        TaskInfo taskInfo = (TaskInfo) obj;
        return taskInfo.topActivityType == this.topActivityType && Intrinsics.areEqual(taskInfo.topActivity, this.topActivity);
    }

    public final ComponentName getTopActivity() {
        return this.topActivity;
    }

    public final int getTopActivityType() {
        return this.topActivityType;
    }

    public final int hashCode() {
        ComponentName componentName = this.topActivity;
        return Integer.hashCode(this.topActivityType) + ((componentName == null ? 0 : componentName.hashCode()) * 31);
    }

    public String toString() {
        return "TaskInfo(topActivity=" + this.topActivity + ", topActivityType=" + this.topActivityType + ")";
    }
}
