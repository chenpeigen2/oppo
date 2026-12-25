package com.android.systemui.screenshot.policy;

import android.content.ComponentName;
import android.graphics.Rect;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TaskReference {
    private final Rect bounds;
    private final ComponentName component;
    private final UserHandle owner;
    public final int taskId;

    public TaskReference(int i, ComponentName componentName, UserHandle userHandle, Rect rect) {
        this.taskId = i;
        this.component = componentName;
        this.owner = userHandle;
        this.bounds = rect;
    }

    public final ComponentName component2() {
        return this.component;
    }

    public final UserHandle component3() {
        return this.owner;
    }

    public final Rect component4() {
        return this.bounds;
    }

    public final TaskReference copy(int i, ComponentName componentName, UserHandle userHandle, Rect rect) {
        return new TaskReference(i, componentName, userHandle, rect);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskReference)) {
            return false;
        }
        TaskReference taskReference = (TaskReference) obj;
        return this.taskId == taskReference.taskId && Intrinsics.areEqual(this.component, taskReference.component) && Intrinsics.areEqual(this.owner, taskReference.owner) && Intrinsics.areEqual(this.bounds, taskReference.bounds);
    }

    public final Rect getBounds() {
        return this.bounds;
    }

    public final ComponentName getComponent() {
        return this.component;
    }

    public final UserHandle getOwner() {
        return this.owner;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.taskId) * 31;
        ComponentName componentName = this.component;
        return this.bounds.hashCode() + ((this.owner.hashCode() + ((iHashCode + (componentName == null ? 0 : componentName.hashCode())) * 31)) * 31);
    }

    public String toString() {
        return "TaskReference(taskId=" + this.taskId + ", component=" + this.component + ", owner=" + this.owner + ", bounds=" + this.bounds + ")";
    }
}
