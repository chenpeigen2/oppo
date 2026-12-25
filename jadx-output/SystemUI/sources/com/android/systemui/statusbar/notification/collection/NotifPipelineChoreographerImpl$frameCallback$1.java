package com.android.systemui.statusbar.notification.collection;

import android.view.Choreographer;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotifPipelineChoreographerImpl$frameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ NotifPipelineChoreographerImpl this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        NotifPipelineChoreographerImpl notifPipelineChoreographerImpl = this.this$0;
        if (notifPipelineChoreographerImpl.isScheduled) {
            notifPipelineChoreographerImpl.isScheduled = false;
            Runnable runnable = notifPipelineChoreographerImpl.timeoutSubscription;
            if (runnable != null) {
                runnable.run();
            }
            Iterator<E> it = this.this$0.listeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }
}
