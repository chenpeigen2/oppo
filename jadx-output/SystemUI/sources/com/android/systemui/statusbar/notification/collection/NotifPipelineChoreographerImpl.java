package com.android.systemui.statusbar.notification.collection;

import android.view.Choreographer;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.concurrency.DelayableExecutor;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotifPipelineChoreographerImpl implements NotifPipelineChoreographer {
    private final DelayableExecutor executor;
    private final Choreographer.FrameCallback frameCallback;
    public boolean isScheduled;
    private final ListenerSet listeners = new ListenerSet();
    private Runnable timeoutSubscription;
    private final Choreographer viewChoreographer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.NotifPipelineChoreographerImpl$schedule$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ NotifPipelineChoreographerImpl $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            NotifPipelineChoreographerImpl.access$onTimeout(this.$tmp0);
        }
    }

    public NotifPipelineChoreographerImpl(Choreographer choreographer, DelayableExecutor delayableExecutor) {
        this.viewChoreographer = choreographer;
        this.executor = delayableExecutor;
        NotifPipelineChoreographerImpl$frameCallback$1 notifPipelineChoreographerImpl$frameCallback$1 = new NotifPipelineChoreographerImpl$frameCallback$1();
        notifPipelineChoreographerImpl$frameCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.frameCallback = notifPipelineChoreographerImpl$frameCallback$1;
    }

    public static final void access$onTimeout(NotifPipelineChoreographerImpl notifPipelineChoreographerImpl) {
        if (notifPipelineChoreographerImpl.isScheduled) {
            notifPipelineChoreographerImpl.isScheduled = false;
            notifPipelineChoreographerImpl.viewChoreographer.removeFrameCallback(notifPipelineChoreographerImpl.frameCallback);
            Iterator<E> it = notifPipelineChoreographerImpl.listeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifPipelineChoreographer
    public void addOnEvalListener(Runnable runnable) {
        this.listeners.addIfAbsent(runnable);
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifPipelineChoreographer
    public void removeOnEvalListener(Runnable runnable) {
        this.listeners.remove(runnable);
    }

    public final void schedule() {
        if (this.isScheduled) {
            return;
        }
        this.isScheduled = true;
        this.viewChoreographer.postFrameCallback(this.frameCallback);
        if (this.isScheduled) {
            DelayableExecutor delayableExecutor = this.executor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$tmp0 = this;
            VarHandle.storeStoreFence();
            this.timeoutSubscription = delayableExecutor.executeDelayed(anonymousClass1, 100L);
        }
    }
}
