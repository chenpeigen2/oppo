package com.android.systemui.util.kotlin.dispatchers;

import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class IntrinsicLockDispatcher extends CoroutineDispatcher implements Closeable {
    public static final Companion Companion = new Companion();
    private final ExecutorService executor;
    private final SynchronizedLinkedBlockingQueue queue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public IntrinsicLockDispatcher(int i, int i2, long j, TimeUnit timeUnit, String str) {
        SynchronizedLinkedBlockingQueue synchronizedLinkedBlockingQueue = new SynchronizedLinkedBlockingQueue();
        this.queue = synchronizedLinkedBlockingQueue;
        Companion.getClass();
        IntrinsicLockDispatcher$Companion$threadFactory$1 intrinsicLockDispatcher$Companion$threadFactory$1 = new IntrinsicLockDispatcher$Companion$threadFactory$1();
        intrinsicLockDispatcher$Companion$threadFactory$1.$namePrefix = str;
        intrinsicLockDispatcher$Companion$threadFactory$1.count = new AtomicInteger(0);
        VarHandle.storeStoreFence();
        this.executor = new ThreadPoolExecutor(i, i2, j, timeUnit, synchronizedLinkedBlockingQueue, intrinsicLockDispatcher$Companion$threadFactory$1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.executor.shutdown();
        this.queue.close();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: dispatch */
    public void mo11160dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        this.executor.execute(runnable);
    }
}
