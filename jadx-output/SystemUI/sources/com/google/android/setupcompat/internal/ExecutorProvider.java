package com.google.android.setupcompat.internal;

import java.lang.invoke.VarHandle;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ExecutorProvider {
    public static final ExecutorProvider setupCompatServiceInvoker;
    public Executor executor;
    public Executor injectedExecutor;

    static {
        ExecutorService executorServiceCreateSizeBoundedExecutor = createSizeBoundedExecutor("SetupCompatServiceInvoker", 50);
        ExecutorProvider executorProvider = new ExecutorProvider();
        executorProvider.executor = executorServiceCreateSizeBoundedExecutor;
        VarHandle.storeStoreFence();
        setupCompatServiceInvoker = executorProvider;
    }

    public static ExecutorService createSizeBoundedExecutor(String str, int i) {
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
        ExecutorProvider$$ExternalSyntheticLambda0 executorProvider$$ExternalSyntheticLambda0 = new ExecutorProvider$$ExternalSyntheticLambda0();
        executorProvider$$ExternalSyntheticLambda0.f$0 = str;
        VarHandle.storeStoreFence();
        return new ThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, arrayBlockingQueue, executorProvider$$ExternalSyntheticLambda0);
    }

    public static void resetExecutors() {
        setupCompatServiceInvoker.injectedExecutor = null;
    }

    public Executor get() {
        Executor executor = this.injectedExecutor;
        return executor != null ? executor : this.executor;
    }

    public void injectExecutor(Executor executor) {
        this.injectedExecutor = executor;
    }
}
