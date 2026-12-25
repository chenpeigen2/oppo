package com.oplus.splitscreen.util;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import com.oplus.splitscreen.OplusSplitScreenManager;
import com.oplus.splitscreen.ReflectionHelper;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusActivityManagerWrapper {
    public static final OplusActivityManagerWrapper sInstance;
    public ActivityTaskManager mAtm;
    public OplusSplitScreenManager mOplusSplitScreenManager;

    static {
        OplusActivityManagerWrapper oplusActivityManagerWrapper = new OplusActivityManagerWrapper();
        oplusActivityManagerWrapper.mAtm = ActivityTaskManager.getInstance();
        oplusActivityManagerWrapper.mOplusSplitScreenManager = OplusSplitScreenManager.getInstance();
        VarHandle.storeStoreFence();
        sInstance = oplusActivityManagerWrapper;
    }

    public static OplusActivityManagerWrapper getInstance() {
        return sInstance;
    }

    public ActivityManager.RunningTaskInfo getRunningTask() {
        List tasks = this.mAtm.getTasks(1, false);
        if (tasks.isEmpty()) {
            return null;
        }
        return (ActivityManager.RunningTaskInfo) tasks.get(0);
    }

    public ActivityManager.RunningTaskInfo getRunningTaskWithoutZoom() {
        List<ActivityManager.RunningTaskInfo> tasks = this.mAtm.getTasks(4, false);
        if (tasks == null || tasks.isEmpty()) {
            return null;
        }
        for (ActivityManager.RunningTaskInfo runningTaskInfo : tasks) {
            int windowingMode = runningTaskInfo.configuration.windowConfiguration.getWindowingMode();
            if (runningTaskInfo.displayId == 0 && windowingMode != 100) {
                return runningTaskInfo;
            }
        }
        return null;
    }

    public ActivityManager.RunningTaskInfo getSmartBackendTask() {
        List<ActivityManager.RunningTaskInfo> tasks = this.mAtm.getTasks(5, false);
        if (tasks == null || tasks.isEmpty()) {
            return null;
        }
        for (ActivityManager.RunningTaskInfo runningTaskInfo : tasks) {
            if (runningTaskInfo != null && runningTaskInfo.isVisible && runningTaskInfo.isRunning && ReflectionHelper.FlexibleWindowManager_isInFlexibleEmbedded(runningTaskInfo)) {
                return runningTaskInfo;
            }
        }
        return null;
    }
}
