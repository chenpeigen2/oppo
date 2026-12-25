package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface WindowDecorTaskResourceLoader {
    Object getNameAndHeaderIcon(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation);

    void getNameAndHeaderIcon(ActivityManager.RunningTaskInfo runningTaskInfo, Function2 function2);

    Object getVeilIcon(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation);

    void onWindowDecorClosed(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onWindowDecorCreated(ActivityManager.RunningTaskInfo runningTaskInfo);
}
