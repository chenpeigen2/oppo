package com.android.wm.shell.recents;

import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecentTasksController.IRecentTasksImpl f$0;

    public /* synthetic */ RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        RecentTasksController.IRecentTasksImpl iRecentTasksImpl = this.f$0;
        RecentTasksController recentTasksController = (RecentTasksController) obj;
        switch (i) {
            case 0:
                iRecentTasksImpl.lambda$new$0(recentTasksController);
                break;
            default:
                iRecentTasksImpl.lambda$unregisterRecentTasksListener$3(recentTasksController);
                break;
        }
    }
}
