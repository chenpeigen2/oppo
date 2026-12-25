package com.android.systemui.util.kotlin.dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SynchronizedLinkedBlockingQueue$signalConsumersRunnable$1 implements Runnable {
    public /* synthetic */ SynchronizedLinkedBlockingQueue this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.notificationPending.set(false);
        Object obj = this.this$0.takeLock;
        SynchronizedLinkedBlockingQueue synchronizedLinkedBlockingQueue = this.this$0;
        synchronized (obj) {
            synchronizedLinkedBlockingQueue.takeLock.notify();
        }
    }
}
