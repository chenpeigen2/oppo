package com.android.wm.shell.splitscreen;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.SyncTransactionQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinatorExt$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageCoordinatorExt f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StageCoordinatorExt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$startIntentAndTaskWithSlideAnim$3((WindowContainerTransaction) this.f$1);
                break;
            default:
                this.f$0.lambda$runWithTransactionDelayed$16((SyncTransactionQueue.TransactionRunnable) this.f$1);
                break;
        }
    }
}
