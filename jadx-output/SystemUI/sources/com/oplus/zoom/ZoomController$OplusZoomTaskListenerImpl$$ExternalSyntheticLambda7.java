package com.oplus.zoom;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import com.oplus.zoom.ZoomController;
import com.oplus.zoomwindow.OplusZoomTaskInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ZoomController$OplusZoomTaskListenerImpl$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ ZoomController.OplusZoomTaskListenerImpl f$0;
    public /* synthetic */ OplusZoomTaskInfo f$1;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$2;
    public /* synthetic */ SurfaceControl f$3;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onZoomEnter$0(this.f$1, this.f$2, this.f$3);
    }
}
