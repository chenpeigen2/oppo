package com.android.wm.shell.startingsurface;

import android.os.IBinder;
import com.android.wm.shell.startingsurface.StartingSurface;
import com.android.wm.shell.startingsurface.StartingWindowController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((StartingWindowController.StartingSurfaceImpl) this.f$0).lambda$setSysuiProxy$0((StartingSurface.SysuiProxy) this.f$1);
                break;
            default:
                ((StartingWindowController.RemoveStartingObserver) this.f$0).lambda$onTransitionReady$1((IBinder) this.f$1);
                break;
        }
    }
}
