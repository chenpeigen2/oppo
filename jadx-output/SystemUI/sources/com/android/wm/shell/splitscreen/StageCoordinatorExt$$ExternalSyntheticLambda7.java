package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinatorExt$$ExternalSyntheticLambda7 implements SyncTransactionQueue.TransactionRunnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageCoordinatorExt f$0;
    public /* synthetic */ SplitLayout f$1;

    public /* synthetic */ StageCoordinatorExt$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$startPairIntentForSafeControlApp$0(this.f$1, transaction);
                break;
            default:
                this.f$0.lambda$moveToSplitScreen$2(this.f$1, transaction);
                break;
        }
    }
}
