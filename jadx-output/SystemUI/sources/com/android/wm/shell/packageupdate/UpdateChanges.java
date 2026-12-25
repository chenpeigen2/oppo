package com.android.wm.shell.packageupdate;

import android.window.TransitionInfo;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class UpdateChanges {
    private final List<TransitionInfo.Change> closingChanges;
    private final List<TransitionInfo.Change> openingChanges;
    private final int totalTasks;

    public UpdateChanges(List<TransitionInfo.Change> list, List<TransitionInfo.Change> list2, int i) {
        this.closingChanges = list;
        this.openingChanges = list2;
        this.totalTasks = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateChanges copy$default(UpdateChanges updateChanges, List list, List list2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = updateChanges.closingChanges;
        }
        if ((i2 & 2) != 0) {
            list2 = updateChanges.openingChanges;
        }
        if ((i2 & 4) != 0) {
            i = updateChanges.totalTasks;
        }
        return updateChanges.copy(list, list2, i);
    }

    public final List<TransitionInfo.Change> component1() {
        return this.closingChanges;
    }

    public final List<TransitionInfo.Change> component2() {
        return this.openingChanges;
    }

    public final int component3() {
        return this.totalTasks;
    }

    public final UpdateChanges copy(List<TransitionInfo.Change> list, List<TransitionInfo.Change> list2, int i) {
        return new UpdateChanges(list, list2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateChanges)) {
            return false;
        }
        UpdateChanges updateChanges = (UpdateChanges) obj;
        return Intrinsics.areEqual(this.closingChanges, updateChanges.closingChanges) && Intrinsics.areEqual(this.openingChanges, updateChanges.openingChanges) && this.totalTasks == updateChanges.totalTasks;
    }

    public final List<TransitionInfo.Change> getClosingChanges() {
        return this.closingChanges;
    }

    public final List<TransitionInfo.Change> getOpeningChanges() {
        return this.openingChanges;
    }

    public final int getTotalTasks() {
        return this.totalTasks;
    }

    public int hashCode() {
        return Integer.hashCode(this.totalTasks) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.closingChanges.hashCode() * 31, 31, this.openingChanges);
    }

    public String toString() {
        List<TransitionInfo.Change> list = this.closingChanges;
        List<TransitionInfo.Change> list2 = this.openingChanges;
        int i = this.totalTasks;
        StringBuilder sb = new StringBuilder("UpdateChanges(closingChanges=");
        sb.append(list);
        sb.append(", openingChanges=");
        sb.append(list2);
        sb.append(", totalTasks=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(i, ")", sb);
    }
}
