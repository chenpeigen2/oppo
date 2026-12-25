package com.android.wm.shell.pip;

import android.app.TaskInfo;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTransition$$ExternalSyntheticLambda4 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ PipTransition f$0;
    public /* synthetic */ TaskInfo f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ WindowContainerToken f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ SurfaceControl.Transaction f$5;
    public /* synthetic */ SurfaceControl f$6;
    public /* synthetic */ Transitions.TransitionFinishCallback f$7;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        this.f$0.lambda$startExitAnimation$4(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, windowContainerTransaction);
    }
}
