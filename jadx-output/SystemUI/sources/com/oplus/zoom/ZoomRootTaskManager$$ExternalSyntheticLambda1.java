package com.oplus.zoom;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomRootTaskManager$$ExternalSyntheticLambda1 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ ZoomRootTaskManager f$0;
    public /* synthetic */ SurfaceControl f$1;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        this.f$0.lambda$initChildTask$0(this.f$1, transaction);
    }
}
