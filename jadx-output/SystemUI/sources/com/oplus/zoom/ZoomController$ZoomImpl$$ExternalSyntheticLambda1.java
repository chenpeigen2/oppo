package com.oplus.zoom;

import android.content.res.Configuration;
import com.oplus.zoom.ZoomController;
import com.oplus.zoomwindow.OplusZoomTaskInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ZoomController$ZoomImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ZoomController$ZoomImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ZoomController.ZoomImpl) this.f$0).lambda$onConfigChanged$2((Configuration) this.f$1);
                break;
            default:
                ((ZoomController.OplusZoomTaskListenerImpl) this.f$0).lambda$onZoomTaskChanged$1((OplusZoomTaskInfo) this.f$1);
                break;
        }
    }
}
