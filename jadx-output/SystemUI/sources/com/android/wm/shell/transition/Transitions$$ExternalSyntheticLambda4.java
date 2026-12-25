package com.android.wm.shell.transition;

import android.os.IBinder;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class Transitions$$ExternalSyntheticLambda4 implements Transitions.TransitionFinishCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transitions f$0;
    public /* synthetic */ IBinder f$1;

    public /* synthetic */ Transitions$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$playTransition$2(this.f$1, windowContainerTransaction);
                break;
            default:
                this.f$0.lambda$playTransition$3(this.f$1, windowContainerTransaction);
                break;
        }
    }
}
