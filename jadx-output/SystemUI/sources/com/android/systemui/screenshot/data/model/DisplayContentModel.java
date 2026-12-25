package com.android.systemui.screenshot.data.model;

import android.app.ActivityTaskManager;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DisplayContentModel {
    public final int displayId;
    private final List<ActivityTaskManager.RootTaskInfo> rootTasks;
    private final SystemUiState systemUiState;

    public DisplayContentModel(int i, SystemUiState systemUiState, List<? extends ActivityTaskManager.RootTaskInfo> list) {
        this.displayId = i;
        this.systemUiState = systemUiState;
        this.rootTasks = list;
    }

    public final SystemUiState component2() {
        return this.systemUiState;
    }

    public final List<ActivityTaskManager.RootTaskInfo> component3() {
        return this.rootTasks;
    }

    public final DisplayContentModel copy(int i, SystemUiState systemUiState, List<? extends ActivityTaskManager.RootTaskInfo> list) {
        return new DisplayContentModel(i, systemUiState, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayContentModel)) {
            return false;
        }
        DisplayContentModel displayContentModel = (DisplayContentModel) obj;
        return this.displayId == displayContentModel.displayId && Intrinsics.areEqual(this.systemUiState, displayContentModel.systemUiState) && Intrinsics.areEqual(this.rootTasks, displayContentModel.rootTasks);
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final List<ActivityTaskManager.RootTaskInfo> getRootTasks() {
        return this.rootTasks;
    }

    public final SystemUiState getSystemUiState() {
        return this.systemUiState;
    }

    public final int hashCode() {
        return this.rootTasks.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.displayId) * 31, 31, this.systemUiState.shadeExpanded);
    }

    public String toString() {
        SystemUiState systemUiState = this.systemUiState;
        List<ActivityTaskManager.RootTaskInfo> list = this.rootTasks;
        StringBuilder sb = new StringBuilder("DisplayContentModel(displayId=");
        sb.append(this.displayId);
        sb.append(", systemUiState=");
        sb.append(systemUiState);
        sb.append(", rootTasks=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list, ")");
    }
}
