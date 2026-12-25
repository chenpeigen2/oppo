package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinatorExt$$ExternalSyntheticLambda8 implements SyncTransactionQueue.TransactionRunnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageCoordinatorExt f$0;

    public /* synthetic */ StageCoordinatorExt$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        int i = this.$r8$classId;
        StageCoordinatorExt stageCoordinatorExt = this.f$0;
        switch (i) {
            case 0:
                stageCoordinatorExt.lambda$resetStateOnDismissTransitionConsumed$14(transaction);
                break;
            default:
                stageCoordinatorExt.lambda$onRemoteAnimationCancelled$11(transaction);
                break;
        }
    }
}
