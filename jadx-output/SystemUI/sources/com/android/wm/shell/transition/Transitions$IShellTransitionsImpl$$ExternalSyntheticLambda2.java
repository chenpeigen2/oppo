package com.android.wm.shell.transition;

import android.view.SurfaceControl;
import com.android.wm.shell.shared.IHomeTransitionListener;
import com.android.wm.shell.transition.Transitions;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Transitions.IShellTransitionsImpl.lambda$setHomeTransitionListener$3((IHomeTransitionListener) this.f$0, this.f$1, (Transitions) obj);
                break;
            default:
                Transitions.IShellTransitionsImpl.lambda$getOverviewOverlayContainer$5((SurfaceControl[]) this.f$0, this.f$1, (Transitions) obj);
                break;
        }
    }
}
