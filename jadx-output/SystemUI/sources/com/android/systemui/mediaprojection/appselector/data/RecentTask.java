package com.android.systemui.mediaprojection.appselector.data;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Intent;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.users.UserType;
import com.android.wm.shell.shared.split.SplitBounds;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecentTask {
    private final Intent baseIntent;
    private final ComponentName baseIntentComponent;
    private final Integer colorBackground;
    public final int displayId;
    public final boolean isForegroundTask;
    private final SplitBounds splitBounds;
    public final int taskId;
    private final ComponentName topActivityComponent;
    public final int userId;
    private final UserType userType;

    /* JADX WARN: Illegal instructions before constructor call */
    public RecentTask(TaskInfo taskInfo, boolean z, UserType userType, SplitBounds splitBounds) {
        int i = taskInfo.taskId;
        int i2 = taskInfo.displayId;
        int i3 = taskInfo.userId;
        ComponentName componentName = taskInfo.topActivity;
        Intent intent = taskInfo.baseIntent;
        ComponentName component = intent != null ? intent.getComponent() : null;
        Intent intent2 = taskInfo.baseIntent;
        ActivityManager.TaskDescription taskDescription = taskInfo.taskDescription;
        this(i, i2, i3, componentName, component, intent2, taskDescription != null ? Integer.valueOf(taskDescription.getBackgroundColor()) : null, z, userType, splitBounds);
    }

    public final SplitBounds component10() {
        return this.splitBounds;
    }

    public final ComponentName component4() {
        return this.topActivityComponent;
    }

    public final ComponentName component5() {
        return this.baseIntentComponent;
    }

    public final Intent component6() {
        return this.baseIntent;
    }

    public final Integer component7() {
        return this.colorBackground;
    }

    public final UserType component9() {
        return this.userType;
    }

    public final RecentTask copy(int i, int i2, int i3, ComponentName componentName, ComponentName componentName2, Intent intent, Integer num, boolean z, UserType userType, SplitBounds splitBounds) {
        return new RecentTask(i, i2, i3, componentName, componentName2, intent, num, z, userType, splitBounds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecentTask)) {
            return false;
        }
        RecentTask recentTask = (RecentTask) obj;
        return this.taskId == recentTask.taskId && this.displayId == recentTask.displayId && this.userId == recentTask.userId && Intrinsics.areEqual(this.topActivityComponent, recentTask.topActivityComponent) && Intrinsics.areEqual(this.baseIntentComponent, recentTask.baseIntentComponent) && Intrinsics.areEqual(this.baseIntent, recentTask.baseIntent) && Intrinsics.areEqual(this.colorBackground, recentTask.colorBackground) && this.isForegroundTask == recentTask.isForegroundTask && this.userType == recentTask.userType && Intrinsics.areEqual(this.splitBounds, recentTask.splitBounds);
    }

    public final Intent getBaseIntent() {
        return this.baseIntent;
    }

    public final ComponentName getBaseIntentComponent() {
        return this.baseIntentComponent;
    }

    public final Integer getColorBackground() {
        return this.colorBackground;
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

    public final ComponentName getTopActivityComponent() {
        return this.topActivityComponent;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final UserType getUserType() {
        return this.userType;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.userId, MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, Integer.hashCode(this.taskId) * 31, 31), 31);
        ComponentName componentName = this.topActivityComponent;
        int iHashCode = (iM + (componentName == null ? 0 : componentName.hashCode())) * 31;
        ComponentName componentName2 = this.baseIntentComponent;
        int iHashCode2 = (iHashCode + (componentName2 == null ? 0 : componentName2.hashCode())) * 31;
        Intent intent = this.baseIntent;
        int iHashCode3 = (iHashCode2 + (intent == null ? 0 : intent.hashCode())) * 31;
        Integer num = this.colorBackground;
        int iHashCode4 = (this.userType.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31, 31, this.isForegroundTask)) * 31;
        SplitBounds splitBounds = this.splitBounds;
        return iHashCode4 + (splitBounds != null ? splitBounds.hashCode() : 0);
    }

    public String toString() {
        ComponentName componentName = this.topActivityComponent;
        ComponentName componentName2 = this.baseIntentComponent;
        Intent intent = this.baseIntent;
        Integer num = this.colorBackground;
        UserType userType = this.userType;
        SplitBounds splitBounds = this.splitBounds;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("RecentTask(taskId=", this.taskId, this.displayId, ", displayId=", ", userId=");
        sbM.append(this.userId);
        sbM.append(", topActivityComponent=");
        sbM.append(componentName);
        sbM.append(", baseIntentComponent=");
        sbM.append(componentName2);
        sbM.append(", baseIntent=");
        sbM.append(intent);
        sbM.append(", colorBackground=");
        sbM.append(num);
        sbM.append(", isForegroundTask=");
        sbM.append(this.isForegroundTask);
        sbM.append(", userType=");
        sbM.append(userType);
        sbM.append(", splitBounds=");
        sbM.append(splitBounds);
        sbM.append(")");
        return sbM.toString();
    }

    public RecentTask(int i, int i2, int i3, ComponentName componentName, ComponentName componentName2, Intent intent, Integer num, boolean z, UserType userType, SplitBounds splitBounds) {
        this.taskId = i;
        this.displayId = i2;
        this.userId = i3;
        this.topActivityComponent = componentName;
        this.baseIntentComponent = componentName2;
        this.baseIntent = intent;
        this.colorBackground = num;
        this.isForegroundTask = z;
        this.userType = userType;
        this.splitBounds = splitBounds;
    }
}
