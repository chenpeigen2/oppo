package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitDecorManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda23 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ SplitDecorManager f$1;
    public /* synthetic */ SplitDecorManager f$2;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        this.f$0.lambda$switchSplitPosition$6(this.f$1, this.f$2, transaction);
    }
}
