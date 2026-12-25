package com.android.wm.shell.back;

import android.view.SurfaceControl;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BackAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ BackAnimationController.BackTransitionHandler f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ Transitions.TransitionFinishCallback f$2;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$handleCloseTransition$1(this.f$1, this.f$2);
    }
}
