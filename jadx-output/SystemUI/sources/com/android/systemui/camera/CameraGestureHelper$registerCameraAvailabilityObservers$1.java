package com.android.systemui.camera;

import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CameraGestureHelper$registerCameraAvailabilityObservers$1 implements Executor {
    public /* synthetic */ CameraGestureHelper this$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.this$0.bgHandler.post(runnable);
    }
}
