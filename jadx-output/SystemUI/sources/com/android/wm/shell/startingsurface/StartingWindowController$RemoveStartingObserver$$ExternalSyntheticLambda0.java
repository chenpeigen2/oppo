package com.android.wm.shell.startingsurface;

import android.view.SurfaceControl;
import com.android.wm.shell.startingsurface.StartingWindowController;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0 implements SurfaceControl.TransactionCommittedListener {
    public /* synthetic */ StartingWindowController.RemoveStartingObserver f$0;
    public /* synthetic */ ArrayList f$1;

    @Override // android.view.SurfaceControl.TransactionCommittedListener
    public final void onTransactionCommitted() {
        this.f$0.lambda$onTransitionReady$0(this.f$1);
    }
}
