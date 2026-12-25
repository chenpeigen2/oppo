package com.android.wm.shell.transition;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MixedTransitionHelper$$ExternalSyntheticLambda0 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ DefaultMixedHandler.MixedTransition f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ StageCoordinator f$2;
    public /* synthetic */ Transitions.TransitionFinishCallback f$3;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        MixedTransitionHelper.lambda$animateEnterPipFromSplit$0(this.f$0, this.f$1, this.f$2, this.f$3, windowContainerTransaction);
    }
}
