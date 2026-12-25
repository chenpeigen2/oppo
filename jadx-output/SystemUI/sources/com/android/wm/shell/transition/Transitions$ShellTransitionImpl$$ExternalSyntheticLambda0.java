package com.android.wm.shell.transition;

import android.window.RemoteTransition;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transitions.ShellTransitionImpl f$0;
    public /* synthetic */ RemoteTransition f$1;

    public /* synthetic */ Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$registerRemoteForTakeover$1(this.f$1);
                break;
            case 1:
                this.f$0.lambda$unregisterRemote$2(this.f$1);
                break;
            default:
                this.f$0.lambda$registerRemote$0(this.f$1);
                break;
        }
    }
}
