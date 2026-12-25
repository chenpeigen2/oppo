package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda16 implements SplitScreenTransitions.TransitionFinishedCallback {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ int f$1;

    @Override // com.android.wm.shell.splitscreen.SplitScreenTransitions.TransitionFinishedCallback
    public final void onFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        this.f$0.lambda$startPendingEnterAnimation$53(this.f$1, windowContainerTransaction, transaction);
    }
}
