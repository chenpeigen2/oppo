package com.android.systemui.shared.system;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.content.pm.UserInfo;
import android.os.RemoteException;
import android.util.Log;
import android.window.TaskSnapshot;
import android.window.TaskSnapshotManager;
import com.android.systemui.shared.recents.model.ThumbnailData;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ActivityManagerWrapper {
    public static final ActivityManagerWrapper sInstance;
    public ActivityTaskManager mAtm;

    static {
        ActivityManagerWrapper activityManagerWrapper = new ActivityManagerWrapper();
        activityManagerWrapper.mAtm = ActivityTaskManager.getInstance();
        VarHandle.storeStoreFence();
        sInstance = activityManagerWrapper;
    }

    public static ActivityManagerWrapper getInstance() {
        return sInstance;
    }

    public static ThumbnailData getTaskThumbnail(int i) {
        TaskSnapshot taskSnapshot;
        try {
            taskSnapshot = TaskSnapshotManager.getInstance().getTaskSnapshot(i, TaskSnapshotManager.convertRetrieveFlag(false));
        } catch (RemoteException e) {
            Log.w("ActivityManagerWrapper", "Failed to retrieve task snapshot", e);
            taskSnapshot = null;
        }
        return taskSnapshot != null ? ThumbnailData.fromSnapshot(taskSnapshot) : new ThumbnailData();
    }

    public static boolean startActivityFromRecents(ActivityOptions activityOptions, int i) {
        try {
            return ActivityManager.isStartResultSuccessful(ActivityTaskManager.getService().startActivityFromRecents(i, activityOptions.toBundle()));
        } catch (Exception unused) {
            return false;
        }
    }

    public static ThumbnailData takeTaskThumbnail(int i) {
        TaskSnapshot taskSnapshotTakeTaskSnapshot;
        try {
            taskSnapshotTakeTaskSnapshot = TaskSnapshotManager.getInstance().takeTaskSnapshot(i, true);
        } catch (RemoteException e) {
            Log.w("ActivityManagerWrapper", "Failed to take task snapshot", e);
            taskSnapshotTakeTaskSnapshot = null;
        }
        return taskSnapshotTakeTaskSnapshot != null ? ThumbnailData.fromSnapshot(taskSnapshotTakeTaskSnapshot) : new ThumbnailData();
    }

    public int getCurrentUserId() {
        try {
            UserInfo currentUser = ActivityManager.getService().getCurrentUser();
            if (currentUser != null) {
                return currentUser.id;
            }
            return 0;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public ActivityManager.RunningTaskInfo getRunningTask() {
        List tasks = this.mAtm.getTasks(1, false);
        if (tasks.isEmpty()) {
            return null;
        }
        return (ActivityManager.RunningTaskInfo) tasks.get(0);
    }
}
