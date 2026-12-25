package com.android.systemui.keyguard.data.model;

import android.app.ActivityManager;
import com.android.systemui.keyguard.shared.TaskInfoExtKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShowWhenLockedActivityInfoModel {
    public final boolean isOnTop;
    private final ActivityManager.RunningTaskInfo taskInfo;

    public ShowWhenLockedActivityInfoModel(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.isOnTop = z;
        this.taskInfo = runningTaskInfo;
    }

    public static /* synthetic */ ShowWhenLockedActivityInfoModel copy$default(ShowWhenLockedActivityInfoModel showWhenLockedActivityInfoModel, ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        boolean z = (i & 1) != 0 ? showWhenLockedActivityInfoModel.isOnTop : true;
        if ((i & 2) != 0) {
            runningTaskInfo = showWhenLockedActivityInfoModel.taskInfo;
        }
        return showWhenLockedActivityInfoModel.copy(z, runningTaskInfo);
    }

    public final ActivityManager.RunningTaskInfo component2() {
        return this.taskInfo;
    }

    public final ShowWhenLockedActivityInfoModel copy(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo) {
        return new ShowWhenLockedActivityInfoModel(z, runningTaskInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowWhenLockedActivityInfoModel)) {
            return false;
        }
        ShowWhenLockedActivityInfoModel showWhenLockedActivityInfoModel = (ShowWhenLockedActivityInfoModel) obj;
        return this.isOnTop == showWhenLockedActivityInfoModel.isOnTop && Intrinsics.areEqual(this.taskInfo, showWhenLockedActivityInfoModel.taskInfo);
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isOnTop) * 31;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        return iHashCode + (runningTaskInfo == null ? 0 : runningTaskInfo.hashCode());
    }

    public String toString() {
        return "ShowWhenLockedActivityInfoModel(isOnTop=" + this.isOnTop + ", taskInfo=" + TaskInfoExtKt.format(this.taskInfo) + ")";
    }
}
