package com.android.wm.shell.pip;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda6 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ PipTaskOrganizer f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ Rect f$2;
    public /* synthetic */ Rect f$3;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        this.f$0.lambda$finishResize$7(this.f$1, this.f$2, this.f$3, transaction);
    }
}
