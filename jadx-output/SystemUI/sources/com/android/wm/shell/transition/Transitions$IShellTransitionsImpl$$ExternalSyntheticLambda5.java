package com.android.wm.shell.transition;

import com.android.wm.shell.shared.IOplusTaskListener;
import com.android.wm.shell.transition.Transitions;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IOplusTaskListener f$0;

    public /* synthetic */ Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        IOplusTaskListener iOplusTaskListener = this.f$0;
        Transitions transitions = (Transitions) obj;
        switch (i) {
            case 0:
                Transitions.IShellTransitionsImpl.lambda$registerRemoteTaskListener$9(iOplusTaskListener, transitions);
                break;
            default:
                Transitions.IShellTransitionsImpl.lambda$unregisterRemoteTaskListener$10(iOplusTaskListener, transitions);
                break;
        }
    }
}
