package com.android.wm.shell.common;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SyncTransactionQueue$SyncCallback$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SyncTransactionQueue.SyncCallback f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onTransactionReady$0(this.f$1, this.f$2);
    }
}
