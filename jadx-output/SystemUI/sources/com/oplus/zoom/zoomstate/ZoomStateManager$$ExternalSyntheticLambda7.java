package com.oplus.zoom.zoomstate;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.zoomwindow.OplusZoomTaskInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomStateManager$$ExternalSyntheticLambda7 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ ZoomStateManager f$0;
    public /* synthetic */ OplusZoomTaskInfo f$1;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        this.f$0.lambda$initSurfaceState$1(this.f$1, transaction);
    }
}
