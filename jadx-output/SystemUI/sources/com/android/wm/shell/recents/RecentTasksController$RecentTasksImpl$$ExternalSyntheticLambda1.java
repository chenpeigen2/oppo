package com.android.wm.shell.recents;

import com.android.wm.shell.recents.RecentTasksController;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ RecentTasksController.RecentTasksImpl f$0;
    public /* synthetic */ Executor f$1;
    public /* synthetic */ Consumer f$2;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$addAnimationStateListener$2(this.f$1, this.f$2);
    }
}
