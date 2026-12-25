package com.android.systemui.screencapture.record.largescreen.shared.model;

import android.graphics.Rect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppWindowModel {
    private final List<Rect> overlappingBounds;
    private final Rect taskBounds;

    public AppWindowModel(Rect rect, List<Rect> list) {
        this.taskBounds = rect;
        this.overlappingBounds = list;
    }

    public final Rect component1() {
        return this.taskBounds;
    }

    public final List<Rect> component2() {
        return this.overlappingBounds;
    }

    public final AppWindowModel copy(Rect rect, List<Rect> list) {
        return new AppWindowModel(rect, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppWindowModel)) {
            return false;
        }
        AppWindowModel appWindowModel = (AppWindowModel) obj;
        return Intrinsics.areEqual(this.taskBounds, appWindowModel.taskBounds) && Intrinsics.areEqual(this.overlappingBounds, appWindowModel.overlappingBounds);
    }

    public final List<Rect> getOverlappingBounds() {
        return this.overlappingBounds;
    }

    public final Rect getTaskBounds() {
        return this.taskBounds;
    }

    public final int hashCode() {
        return this.overlappingBounds.hashCode() + (this.taskBounds.hashCode() * 31);
    }

    public String toString() {
        return "AppWindowModel(taskBounds=" + this.taskBounds + ", overlappingBounds=" + this.overlappingBounds + ")";
    }
}
