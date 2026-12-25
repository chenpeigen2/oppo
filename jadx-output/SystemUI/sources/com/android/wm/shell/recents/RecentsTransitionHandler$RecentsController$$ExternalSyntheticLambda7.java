package com.android.wm.shell.recents;

import android.content.res.Resources;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ RecentsTransitionHandler.RecentsController f$0;
    public /* synthetic */ Transitions.TransitionFinishCallback f$1;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) throws Resources.NotFoundException {
        this.f$0.lambda$handOffAnimation$8(this.f$1, windowContainerTransaction);
    }
}
