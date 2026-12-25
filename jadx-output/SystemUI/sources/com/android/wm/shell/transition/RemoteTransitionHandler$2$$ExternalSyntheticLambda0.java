package com.android.wm.shell.transition;

import android.os.IBinder;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.RemoteTransitionHandler;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RemoteTransitionHandler$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RemoteTransitionHandler.AnonymousClass2 f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ Transitions.TransitionFinishCallback f$2;
    public /* synthetic */ WindowContainerTransaction f$3;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onTransitionFinished$0(this.f$1, this.f$2, this.f$3);
    }
}
