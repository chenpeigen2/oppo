package com.oplus.zoom;

import android.app.ActivityManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomRootTaskController$$ExternalSyntheticLambda13 implements Consumer {
    public /* synthetic */ ZoomRootTaskController f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$onZoomExit$12(this.f$1, this.f$2, (ZoomRootTaskManager) obj);
    }
}
