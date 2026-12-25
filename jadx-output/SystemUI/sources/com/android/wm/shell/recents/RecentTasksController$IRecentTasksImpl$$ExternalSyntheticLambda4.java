package com.android.wm.shell.recents;

import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ RecentTasksController.IRecentTasksImpl f$0;
    public /* synthetic */ IRecentTasksListener f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$registerRecentTasksListener$2(this.f$1, (RecentTasksController) obj);
    }
}
