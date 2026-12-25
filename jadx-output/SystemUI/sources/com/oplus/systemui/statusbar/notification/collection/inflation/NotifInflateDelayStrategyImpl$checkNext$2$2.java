package com.oplus.systemui.statusbar.notification.collection.inflation;

import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotifInflateDelayStrategyImpl$checkNext$2$2 implements Choreographer.FrameCallback {
    public /* synthetic */ Runnable $task;
    public /* synthetic */ NotifInflateDelayStrategyImpl this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.$task.run();
        this.this$0.checkNext();
    }
}
