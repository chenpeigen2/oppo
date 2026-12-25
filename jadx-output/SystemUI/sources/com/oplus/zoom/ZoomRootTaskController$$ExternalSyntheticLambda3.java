package com.oplus.zoom;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomRootTaskController$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;

    public /* synthetic */ ZoomRootTaskController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((ZoomRootTaskController) this.f$0).lambda$onTaskVanished$2(this.f$1, (ZoomRootTaskManager) obj);
                break;
            case 1:
                ((ZoomRootTaskController) this.f$0).lambda$onTaskInfoChanged$3(this.f$1, (ZoomRootTaskManager) obj);
                break;
            default:
                ((ZoomRootTaskManager) obj).onTaskAppeared(this.f$1, (SurfaceControl) this.f$0);
                break;
        }
    }
}
