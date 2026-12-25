package com.android.wm.shell.compatui;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CompatUIWindowManagerAbstract$$ExternalSyntheticLambda1 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ CompatUIWindowManagerAbstract f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ int f$2;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        this.f$0.lambda$initSurface$0(this.f$1, this.f$2, transaction);
    }
}
