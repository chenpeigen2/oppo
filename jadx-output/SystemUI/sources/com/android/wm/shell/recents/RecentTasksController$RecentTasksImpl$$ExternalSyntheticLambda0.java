package com.android.wm.shell.recents;

import android.graphics.Color;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                RecentTasksController.RecentTasksImpl.lambda$getRecentTasks$0((Consumer) this.f$0, (List) this.f$1);
                break;
            default:
                ((RecentTasksController.RecentTasksImpl) this.f$0).lambda$setTransitionBackgroundColor$3((Color) this.f$1);
                break;
        }
    }
}
