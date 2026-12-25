package com.android.wm.shell.transition;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.transition.Transitions;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class Transitions$ShellTransitionImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ Transitions$ShellTransitionImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Transitions.ShellTransitionImpl) this.f$0).lambda$setFocusTransitionListener$3((FocusTransitionListener) this.f$1, (Executor) this.f$2);
                break;
            case 1:
                Transitions.TransitionPlayerImpl.lambda$startPreReadyRecents$5((TransitionInfo) this.f$0, (SurfaceControl.Transaction) this.f$1, (SurfaceControl.Transaction) this.f$2);
                break;
            default:
                ((Transitions.TransitionPlayerImpl) this.f$0).lambda$requestStartTransition$1((IBinder) this.f$1, (TransitionRequestInfo) this.f$2);
                break;
        }
    }
}
