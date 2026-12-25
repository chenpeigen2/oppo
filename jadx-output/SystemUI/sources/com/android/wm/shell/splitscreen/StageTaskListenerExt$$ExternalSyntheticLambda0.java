package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageTaskListenerExt$$ExternalSyntheticLambda0 implements SyncTransactionQueue.TransactionRunnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageTaskListenerExt f$0;

    public /* synthetic */ StageTaskListenerExt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        int i = this.$r8$classId;
        StageTaskListenerExt stageTaskListenerExt = this.f$0;
        switch (i) {
            case 0:
                stageTaskListenerExt.lambda$onRootTaskVisibleChanged$0(transaction);
                break;
            default:
                stageTaskListenerExt.lambda$relaeseSplitControlBar$2(transaction);
                break;
        }
    }
}
