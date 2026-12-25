package com.android.systemui.mediaprojection.taskswitcher.data.repository;

import android.app.ActivityManager;
import android.os.IBinder;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TasksRepository {
    Object findRunningTaskFromWindowContainerToken(IBinder iBinder, Continuation continuation);

    Flow getForegroundTask();

    Object launchRecentTask(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation);
}
