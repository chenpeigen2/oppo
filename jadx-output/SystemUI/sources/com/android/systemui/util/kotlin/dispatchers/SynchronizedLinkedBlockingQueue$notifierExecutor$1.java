package com.android.systemui.util.kotlin.dispatchers;

import java.util.concurrent.ThreadFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SynchronizedLinkedBlockingQueue$notifierExecutor$1 implements ThreadFactory {
    public static final SynchronizedLinkedBlockingQueue$notifierExecutor$1 INSTANCE = new SynchronizedLinkedBlockingQueue$notifierExecutor$1();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "IntrinsicQueueNotifier");
        thread.setDaemon(true);
        return thread;
    }
}
