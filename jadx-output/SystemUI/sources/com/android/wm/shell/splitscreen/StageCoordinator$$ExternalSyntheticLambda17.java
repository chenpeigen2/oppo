package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda17 implements SplitScreenTransitions.TransitionFinishedCallback {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ SplitScreenTransitions.EnterSession f$1;
    public /* synthetic */ WindowContainerTransaction f$10;
    public /* synthetic */ TransitionInfo.Change f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ StageTaskListener f$4;
    public /* synthetic */ Set f$5;
    public /* synthetic */ TransitionInfo.Change f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ StageTaskListener f$8;
    public /* synthetic */ Set f$9;

    @Override // com.android.wm.shell.splitscreen.SplitScreenTransitions.TransitionFinishedCallback
    public final void onFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        this.f$0.lambda$startPendingEnterAnimation$56(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, windowContainerTransaction, transaction);
    }
}
