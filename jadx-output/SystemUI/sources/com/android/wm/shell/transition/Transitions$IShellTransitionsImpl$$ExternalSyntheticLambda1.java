package com.android.wm.shell.transition;

import android.window.RemoteTransition;
import com.android.wm.shell.transition.Transitions;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RemoteTransition f$0;

    public /* synthetic */ Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        RemoteTransition remoteTransition = this.f$0;
        Transitions transitions = (Transitions) obj;
        switch (i) {
            case 0:
                Transitions.IShellTransitionsImpl.lambda$unregisterRemote$2(remoteTransition, transitions);
                break;
            case 1:
                Transitions.IShellTransitionsImpl.lambda$registerRemote$0(remoteTransition, transitions);
                break;
            default:
                Transitions.IShellTransitionsImpl.lambda$registerRemoteForTakeover$1(remoteTransition, transitions);
                break;
        }
    }
}
