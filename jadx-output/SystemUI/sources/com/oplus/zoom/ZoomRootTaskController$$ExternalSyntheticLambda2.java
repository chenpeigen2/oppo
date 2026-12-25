package com.oplus.zoom;

import android.app.ActivityManager;
import android.content.res.Configuration;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ZoomRootTaskController$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ZoomRootTaskController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((ZoomRootTaskManager) obj).onTaskVanished((ActivityManager.RunningTaskInfo) obj2);
                break;
            default:
                ((ZoomRootTaskManager) obj).onConfigChanged((Configuration) obj2);
                break;
        }
    }
}
