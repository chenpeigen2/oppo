package com.android.wm.shell.pip2.phone;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipTransition$$ExternalSyntheticLambda5 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ PipTransition f$0;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        this.f$0.lambda$startSubHandlerAnimation$1(windowContainerTransaction);
    }
}
