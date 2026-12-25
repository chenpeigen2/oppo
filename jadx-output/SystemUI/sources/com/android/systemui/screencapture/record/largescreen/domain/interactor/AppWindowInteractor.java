package com.android.systemui.screencapture.record.largescreen.domain.interactor;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.ComponentName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppWindowInteractor {
    private final ActivityTaskManager activityTaskManager;

    public AppWindowInteractor(ActivityTaskManager activityTaskManager) {
        this.activityTaskManager = activityTaskManager;
    }

    public final List<ActivityManager.RunningTaskInfo> getAppWindowTasks(int i) {
        List tasks = this.activityTaskManager.getTasks(Integer.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        for (Object obj : tasks) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
            if (runningTaskInfo.topActivity != null && runningTaskInfo.isVisible && runningTaskInfo.displayId == i && runningTaskInfo.configuration.windowConfiguration.getActivityType() == 1) {
                ComponentName componentName = runningTaskInfo.topActivity;
                if (!Intrinsics.areEqual(componentName != null ? componentName.getPackageName() : null, "com.android.systemui") && runningTaskInfo.numActivities > 0) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }
}
