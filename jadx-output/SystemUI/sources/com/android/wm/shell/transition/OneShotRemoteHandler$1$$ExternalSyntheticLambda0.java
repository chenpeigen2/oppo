package com.android.wm.shell.transition;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OneShotRemoteHandler$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Transitions.TransitionFinishCallback f$0;
    public /* synthetic */ WindowContainerTransaction f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onTransitionFinished(this.f$1);
    }
}
