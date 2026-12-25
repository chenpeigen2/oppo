package com.android.wm.shell.transition;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class DefaultMixedHandler$$ExternalSyntheticLambda0 implements Transitions.TransitionFinishCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultMixedHandler f$0;
    public /* synthetic */ DefaultMixedHandler.MixedTransition f$1;
    public /* synthetic */ Transitions.TransitionFinishCallback f$2;

    public /* synthetic */ DefaultMixedHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$animatePendingSplitWithDisplayChange$7((DefaultMixedTransition) this.f$1, this.f$2, windowContainerTransaction);
                break;
            case 1:
                this.f$0.lambda$animatePendingEnterPipFromSplit$6((DefaultMixedTransition) this.f$1, this.f$2, windowContainerTransaction);
                break;
            case 2:
                this.f$0.lambda$animateEnteringPipWithDisplayChange$8((DefaultMixedTransition) this.f$1, this.f$2, windowContainerTransaction);
                break;
            case 3:
                this.f$0.lambda$startAnimation$4((DefaultMixedTransition) this.f$1, this.f$2, windowContainerTransaction);
                break;
            default:
                this.f$0.lambda$startAnimation$5(this.f$1, this.f$2, windowContainerTransaction);
                break;
        }
    }
}
