package com.android.wm.shell.common;

import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Intent;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.recents.RecentTasksController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ComponentUtils {
    public static final ComponentUtils INSTANCE = new ComponentUtils();

    private ComponentUtils() {
    }

    public static final String getPackageName(Intent intent) {
        ComponentName component;
        String packageName;
        if (intent != null && (component = intent.getComponent()) != null && (packageName = component.getPackageName()) != null) {
            return packageName;
        }
        if (intent != null) {
            return intent.getPackage();
        }
        return null;
    }

    public static final String getPackageName(PendingIntent pendingIntent) {
        return getPackageName(pendingIntent != null ? pendingIntent.getIntent() : null);
    }

    public static final String getPackageName(int i, ShellTaskOrganizer shellTaskOrganizer) {
        return getPackageName(shellTaskOrganizer.getRunningTaskInfo(i));
    }

    public static final String getPackageName(int i, RecentTasksController recentTasksController) {
        return getPackageName(recentTasksController != null ? recentTasksController.findTaskInBackground(i) : null);
    }

    public static final String getPackageName(TaskInfo taskInfo) {
        return getPackageName(taskInfo != null ? taskInfo.baseIntent : null);
    }
}
