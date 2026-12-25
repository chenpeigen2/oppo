package com.oplus.zoom;

import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import com.oplus.zoom.ZoomController;
import com.oplus.zoomwindow.IOplusZoomTaskInfoCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ZoomController$OplusZoomTaskListenerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZoomController.OplusZoomTaskListenerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ ZoomController$OplusZoomTaskListenerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$getCurrentZoomInfo$7(this.f$1, (IOplusZoomTaskInfoCallback) this.f$2);
                break;
            case 1:
                this.f$0.lambda$onRemoteTransitionStart$6(this.f$1, (RemoteAnimationTarget[]) this.f$2);
                break;
            default:
                this.f$0.lambda$onRemoteTransitionCancel$8(this.f$1, (IRemoteAnimationFinishedCallback) this.f$2);
                break;
        }
    }
}
