package com.android.systemui.screencapture.common.domain.model;

import android.content.ComponentName;
import android.content.Intent;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.wm.shell.shared.split.SplitBounds;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureRecentTask implements TargetModel {
    private final Integer backgroundColor;
    private final Intent baseIntent;
    private final ComponentName component;
    public final int displayId;
    public final boolean isForegroundTask;
    private final SplitBounds splitBounds;
    public final int taskId;
    private final String traceTag;
    public final int userId;

    public ScreenCaptureRecentTask(RecentTask recentTask) {
        this(recentTask.getTaskId(), recentTask.getDisplayId(), recentTask.getUserId(), recentTask.getBaseIntentComponent(), recentTask.getColorBackground(), recentTask.getSplitBounds(), recentTask.getBaseIntent(), recentTask.isForegroundTask);
    }

    public final ComponentName component4() {
        return this.component;
    }

    public final Integer component5() {
        return this.backgroundColor;
    }

    public final SplitBounds component6() {
        return this.splitBounds;
    }

    public final Intent component7() {
        return this.baseIntent;
    }

    public final ScreenCaptureRecentTask copy(int i, int i2, int i3, ComponentName componentName, Integer num, SplitBounds splitBounds, Intent intent, boolean z) {
        return new ScreenCaptureRecentTask(i, i2, i3, componentName, num, splitBounds, intent, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenCaptureRecentTask)) {
            return false;
        }
        ScreenCaptureRecentTask screenCaptureRecentTask = (ScreenCaptureRecentTask) obj;
        return this.taskId == screenCaptureRecentTask.taskId && this.displayId == screenCaptureRecentTask.displayId && this.userId == screenCaptureRecentTask.userId && Intrinsics.areEqual(this.component, screenCaptureRecentTask.component) && Intrinsics.areEqual(this.backgroundColor, screenCaptureRecentTask.backgroundColor) && Intrinsics.areEqual(this.splitBounds, screenCaptureRecentTask.splitBounds) && Intrinsics.areEqual(this.baseIntent, screenCaptureRecentTask.baseIntent) && this.isForegroundTask == screenCaptureRecentTask.isForegroundTask;
    }

    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Intent getBaseIntent() {
        return this.baseIntent;
    }

    public final ComponentName getComponent() {
        return this.component;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final SplitBounds getSplitBounds() {
        return this.splitBounds;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    @Override // com.android.systemui.screencapture.common.domain.model.TargetModel
    public String getTraceTag() {
        return this.traceTag;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.userId, MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, Integer.hashCode(this.taskId) * 31, 31), 31);
        ComponentName componentName = this.component;
        int iHashCode = (iM + (componentName == null ? 0 : componentName.hashCode())) * 31;
        Integer num = this.backgroundColor;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        SplitBounds splitBounds = this.splitBounds;
        int iHashCode3 = (iHashCode2 + (splitBounds == null ? 0 : splitBounds.hashCode())) * 31;
        Intent intent = this.baseIntent;
        return Boolean.hashCode(this.isForegroundTask) + ((iHashCode3 + (intent != null ? intent.hashCode() : 0)) * 31);
    }

    public String toString() {
        ComponentName componentName = this.component;
        Integer num = this.backgroundColor;
        SplitBounds splitBounds = this.splitBounds;
        Intent intent = this.baseIntent;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("ScreenCaptureRecentTask(taskId=", this.taskId, this.displayId, ", displayId=", ", userId=");
        sbM.append(this.userId);
        sbM.append(", component=");
        sbM.append(componentName);
        sbM.append(", backgroundColor=");
        sbM.append(num);
        sbM.append(", splitBounds=");
        sbM.append(splitBounds);
        sbM.append(", baseIntent=");
        sbM.append(intent);
        sbM.append(", isForegroundTask=");
        sbM.append(this.isForegroundTask);
        sbM.append(")");
        return sbM.toString();
    }

    public ScreenCaptureRecentTask(int i, int i2, int i3, ComponentName componentName, Integer num, SplitBounds splitBounds, Intent intent, boolean z) {
        this.taskId = i;
        this.displayId = i2;
        this.userId = i3;
        this.component = componentName;
        this.backgroundColor = num;
        this.splitBounds = splitBounds;
        this.baseIntent = intent;
        this.isForegroundTask = z;
        this.traceTag = ActionsConstraints$$ExternalSyntheticOutline0.m(i, "RecentTask(", ")");
    }
}
