package com.android.wm.shell.transition;

import android.os.IBinder;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class Transitions$$ExternalSyntheticLambda0 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ Transitions f$0;
    public /* synthetic */ Transitions.ActiveTransition f$1;
    public /* synthetic */ Transitions.Track f$2;
    public /* synthetic */ Transitions.ActiveTransition f$3;
    public /* synthetic */ IBinder f$4;
    public /* synthetic */ IBinder f$5;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        this.f$0.lambda$processReadyQueue$1(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, windowContainerTransaction);
    }
}
