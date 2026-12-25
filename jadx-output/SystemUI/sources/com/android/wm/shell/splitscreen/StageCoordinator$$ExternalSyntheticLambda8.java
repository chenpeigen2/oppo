package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.splitscreen.StageCoordinator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda8 implements SyncTransactionQueue.TransactionRunnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StageCoordinator$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((StageCoordinator) obj).lambda$onRootTaskAppeared$34(transaction);
                break;
            case 1:
                ((StageCoordinator) obj).lambda$setDividerVisibility$35(transaction);
                break;
            case 2:
                ((StageCoordinator) obj).lambda$applyExitSplitScreen$9(transaction);
                break;
            default:
                ((StageCoordinator.AnonymousClass1) obj).lambda$onLeashReady$0(transaction);
                break;
        }
    }
}
