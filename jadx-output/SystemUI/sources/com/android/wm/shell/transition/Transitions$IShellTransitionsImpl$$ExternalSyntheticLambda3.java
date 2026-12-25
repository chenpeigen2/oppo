package com.android.wm.shell.transition;

import android.view.SurfaceControl;
import com.android.wm.shell.shared.IFocusTransitionListener;
import com.android.wm.shell.transition.Transitions;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Transitions.IShellTransitionsImpl.lambda$getHomeTaskOverlayContainer$8((SurfaceControl[]) obj2, (Transitions) obj);
                break;
            default:
                Transitions.IShellTransitionsImpl.lambda$setFocusTransitionListener$4((IFocusTransitionListener) obj2, (Transitions) obj);
                break;
        }
    }
}
