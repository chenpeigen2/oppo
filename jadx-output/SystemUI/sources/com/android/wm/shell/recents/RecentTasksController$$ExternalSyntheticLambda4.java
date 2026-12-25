package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.app.TaskInfo;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class RecentTasksController$$ExternalSyntheticLambda4 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RecentTasksController$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Integer.valueOf(((ActivityManager.RunningTaskInfo) obj).getTaskId());
            case 1:
                return RecentTasksController.lambda$onVisibleTasksChanged$2((ActivityManager.RunningTaskInfo) obj);
            case 2:
                return Integer.valueOf(((TaskInfo) obj).getTaskId());
            default:
                return RecentTasksController.lambda$generateList$4((TaskInfo) obj);
        }
    }
}
