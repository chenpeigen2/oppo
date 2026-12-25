package com.android.wm.shell.freeform;

import android.os.IBinder;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FreeformTaskTransitionHandler$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FreeformTaskTransitionHandler f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ IBinder f$2;
    public /* synthetic */ Transitions.TransitionFinishCallback f$3;

    public /* synthetic */ FreeformTaskTransitionHandler$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$startAnimation$1(this.f$1, this.f$2, this.f$3);
                break;
            default:
                this.f$0.lambda$startAnimation$0(this.f$1, this.f$2, this.f$3);
                break;
        }
    }
}
