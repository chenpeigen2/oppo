package com.android.wm.shell.transition;

import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DefaultMixedHandler$$ExternalSyntheticLambda2 implements Transitions.TransitionFinishCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DefaultMixedHandler$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        switch (this.$r8$classId) {
            case 0:
                ((DefaultMixedHandler) this.f$0).lambda$animateEnteringPipWithDisplayChange$9((DefaultMixedHandler$$ExternalSyntheticLambda0) this.f$1, windowContainerTransaction);
                break;
            default:
                ((DefaultMixedHandler.MixedTransition) this.f$0).lambda$startSubAnimation$0((TransitionInfo) this.f$1, windowContainerTransaction);
                break;
        }
    }
}
