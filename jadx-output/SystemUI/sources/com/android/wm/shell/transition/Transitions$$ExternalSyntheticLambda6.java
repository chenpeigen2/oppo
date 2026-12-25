package com.android.wm.shell.transition;

import android.window.StartingWindowRemovalInfo;
import android.window.TransitionInfo;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class Transitions$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ Transitions$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Transitions) this.f$0).lambda$releaseSurfaces$4((TransitionInfo) this.f$1);
                break;
            case 1:
                ((Transitions.ShellTransitionImpl) this.f$0).lambda$unsetFocusTransitionListener$4((FocusTransitionListener) this.f$1);
                break;
            default:
                ((Transitions.TransitionPlayerImpl) this.f$0).lambda$removeStartingWindow$4((StartingWindowRemovalInfo) this.f$1);
                break;
        }
    }
}
