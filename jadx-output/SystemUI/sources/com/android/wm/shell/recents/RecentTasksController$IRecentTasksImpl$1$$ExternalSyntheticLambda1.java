package com.android.wm.shell.recents;

import android.app.ActivityManager;
import com.android.wm.shell.common.SingleInstanceRemoteListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 implements SingleInstanceRemoteListener.RemoteCall {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    public /* synthetic */ RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        IRecentTasksListener iRecentTasksListener = (IRecentTasksListener) obj;
        switch (i) {
            case 0:
                iRecentTasksListener.onRunningTaskAppeared(runningTaskInfo);
                break;
            case 1:
                iRecentTasksListener.onRunningTaskVanished(runningTaskInfo);
                break;
            case 2:
                iRecentTasksListener.onTaskInfoChanged(runningTaskInfo);
                break;
            default:
                iRecentTasksListener.onRunningTaskChanged(runningTaskInfo);
                break;
        }
    }
}
