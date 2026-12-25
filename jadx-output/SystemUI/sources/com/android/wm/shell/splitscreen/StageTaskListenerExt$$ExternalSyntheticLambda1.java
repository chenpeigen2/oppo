package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageTaskListenerExt$$ExternalSyntheticLambda1 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ StageTaskListenerExt f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        this.f$0.lambda$onRootTaskVisibleChanged$1(this.f$1, transaction);
    }
}
