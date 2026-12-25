package com.android.wm.shell.transition;

import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RecentsMixedTransition$$ExternalSyntheticLambda1 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ RecentsMixedTransition f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ Transitions.TransitionFinishCallback f$2;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        this.f$0.lambda$animateRecentsDuringSplit$1(this.f$1, this.f$2, windowContainerTransaction);
    }
}
