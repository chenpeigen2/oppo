package com.android.wm.shell.splitscreen;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitScreenTransitions$$ExternalSyntheticLambda2 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ SplitScreenTransitions f$0;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        this.f$0.onFinish(windowContainerTransaction);
    }
}
