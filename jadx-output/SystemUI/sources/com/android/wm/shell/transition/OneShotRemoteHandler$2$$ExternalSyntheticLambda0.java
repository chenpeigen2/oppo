package com.android.wm.shell.transition;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.OneShotRemoteHandler;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OneShotRemoteHandler$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OneShotRemoteHandler.AnonymousClass2 f$0;
    public /* synthetic */ Transitions.TransitionFinishCallback f$1;
    public /* synthetic */ WindowContainerTransaction f$2;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onTransitionFinished$0(this.f$1, this.f$2);
    }
}
