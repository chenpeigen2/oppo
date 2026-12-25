package com.android.wm.shell.recents;

import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RecentsTransitionHandler.RecentsController.AnonymousClass1 f$0;
    public /* synthetic */ TransitionInfo f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ Transitions.TransitionFinishCallback f$3;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onTransitionFinished$0(this.f$1, this.f$2, this.f$3);
    }
}
