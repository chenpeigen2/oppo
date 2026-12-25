package com.oplus.zoom;

import com.oplus.zoom.ZoomController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomController$ZoomImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ ZoomController$ZoomImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ZoomController.ZoomImpl) this.f$0).lambda$hideZoomWindow$0(this.f$1);
                break;
            default:
                ((ZoomController.OplusZoomTaskListenerImpl) this.f$0).lambda$notifySystemEvent$4(this.f$1);
                break;
        }
    }
}
