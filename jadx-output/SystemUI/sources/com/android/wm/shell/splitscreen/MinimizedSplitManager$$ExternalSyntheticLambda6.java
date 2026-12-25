package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MinimizedSplitManager$$ExternalSyntheticLambda6 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ MinimizedSplitManager f$0;
    public /* synthetic */ SplitLayout f$1;
    public /* synthetic */ Rect f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Rect f$4;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$5;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        this.f$0.lambda$exitMinimizedToFullscreen$5(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, transaction);
    }
}
