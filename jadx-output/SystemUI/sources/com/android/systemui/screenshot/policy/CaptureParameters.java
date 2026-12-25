package com.android.systemui.screenshot.policy;

import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CaptureParameters {
    private final TaskReference contentTask;
    private final UserHandle owner;
    private final CaptureType type;

    public CaptureParameters(CaptureType captureType, UserHandle userHandle, TaskReference taskReference) {
        this.type = captureType;
        this.owner = userHandle;
        this.contentTask = taskReference;
    }

    public final CaptureType component1() {
        return this.type;
    }

    public final UserHandle component2() {
        return this.owner;
    }

    public final TaskReference component3() {
        return this.contentTask;
    }

    public final CaptureParameters copy(CaptureType captureType, UserHandle userHandle, TaskReference taskReference) {
        return new CaptureParameters(captureType, userHandle, taskReference);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CaptureParameters)) {
            return false;
        }
        CaptureParameters captureParameters = (CaptureParameters) obj;
        return Intrinsics.areEqual(this.type, captureParameters.type) && Intrinsics.areEqual(this.owner, captureParameters.owner) && Intrinsics.areEqual(this.contentTask, captureParameters.contentTask);
    }

    public final TaskReference getContentTask() {
        return this.contentTask;
    }

    public final UserHandle getOwner() {
        return this.owner;
    }

    public final CaptureType getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.contentTask.hashCode() + ((this.owner.hashCode() + (this.type.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "CaptureParameters(type=" + this.type + ", owner=" + this.owner + ", contentTask=" + this.contentTask + ")";
    }
}
