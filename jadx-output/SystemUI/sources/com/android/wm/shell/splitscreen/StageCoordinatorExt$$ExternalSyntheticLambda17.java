package com.android.wm.shell.splitscreen;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinatorExt$$ExternalSyntheticLambda17 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ int f$0;
    public /* synthetic */ Rect f$1;
    public /* synthetic */ float f$2;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        StageCoordinatorExt.lambda$switchToZoom$9(this.f$0, this.f$1, this.f$2, transaction);
    }
}
