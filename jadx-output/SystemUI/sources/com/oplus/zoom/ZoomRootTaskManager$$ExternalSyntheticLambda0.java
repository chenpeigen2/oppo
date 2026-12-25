package com.oplus.zoom;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.zoom.ZoomRootTaskManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomRootTaskManager$$ExternalSyntheticLambda0 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ ZoomRootTaskManager.State f$0;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        ZoomRootTaskManager.lambda$onChildTaskInfoChanged$1(this.f$0, transaction);
    }
}
