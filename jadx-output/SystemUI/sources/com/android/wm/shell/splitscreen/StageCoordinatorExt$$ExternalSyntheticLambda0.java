package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.splitscreen.ReflectionHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinatorExt$$ExternalSyntheticLambda0 implements SyncTransactionQueue.TransactionRunnable {
    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        ReflectionHelper.OplusSplitScreenManager_notifyFoldUpdatingComplete();
    }
}
