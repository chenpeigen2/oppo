package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.splitscreen.animation.AnimationRunner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DividerOrientationController$$ExternalSyntheticLambda2 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ DividerOrientationController f$0;
    public /* synthetic */ StageCoordinatorExt f$1;
    public /* synthetic */ StageTaskAnimatable f$2;
    public /* synthetic */ StageTaskAnimatable f$3;
    public /* synthetic */ AnimationRunner f$4;
    public /* synthetic */ Runnable f$5;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        this.f$0.lambda$toggleDividerOrientation$3(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, transaction);
    }
}
