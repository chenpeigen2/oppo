package com.android.wm.shell.pip;

import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTaskOrganizer$1$$ExternalSyntheticLambda1 implements SurfaceControl.TransactionCommittedListener {
    public /* synthetic */ PipTaskOrganizer f$0;

    @Override // android.view.SurfaceControl.TransactionCommittedListener
    public final void onTransactionCommitted() {
        this.f$0.maybePerformFinishResizeCallback();
    }
}
