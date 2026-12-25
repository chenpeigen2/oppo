package com.android.wm.shell.common;

import android.util.Log;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface ShellExecutor extends BoostExecutor {
    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$executeBlocking$0(Runnable runnable, CountDownLatch countDownLatch) {
        runnable.run();
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$executeBlockingForResult$1(Object[] objArr, Supplier supplier, CountDownLatch countDownLatch) {
        objArr[0] = supplier.get();
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$executeBlockingForResultWithTimeout$2(Object[] objArr, Supplier supplier, CountDownLatch countDownLatch) {
        objArr[0] = supplier.get();
        countDownLatch.countDown();
    }

    default void assertCurrentThread() {
    }

    @Override // java.util.concurrent.Executor
    void execute(Runnable runnable);

    default void executeBlocking(Runnable runnable, int i, TimeUnit timeUnit) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ShellExecutor$$ExternalSyntheticLambda1 shellExecutor$$ExternalSyntheticLambda1 = new ShellExecutor$$ExternalSyntheticLambda1();
        shellExecutor$$ExternalSyntheticLambda1.f$0 = runnable;
        shellExecutor$$ExternalSyntheticLambda1.f$1 = countDownLatch;
        VarHandle.storeStoreFence();
        execute(shellExecutor$$ExternalSyntheticLambda1);
        countDownLatch.await(i, timeUnit);
    }

    default <T> T executeBlockingForResult(Supplier<T> supplier, Class cls) throws InterruptedException {
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, 1);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ShellExecutor$$ExternalSyntheticLambda0 shellExecutor$$ExternalSyntheticLambda0 = new ShellExecutor$$ExternalSyntheticLambda0(1);
        shellExecutor$$ExternalSyntheticLambda0.f$0 = objArr;
        shellExecutor$$ExternalSyntheticLambda0.f$1 = supplier;
        shellExecutor$$ExternalSyntheticLambda0.f$2 = countDownLatch;
        VarHandle.storeStoreFence();
        execute(shellExecutor$$ExternalSyntheticLambda0);
        try {
            countDownLatch.await();
            return (T) objArr[0];
        } catch (InterruptedException unused) {
            return null;
        }
    }

    default <T> T executeBlockingForResultWithTimeout(Supplier<T> supplier, Class cls, int i, TimeUnit timeUnit) throws InterruptedException {
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, 1);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ShellExecutor$$ExternalSyntheticLambda0 shellExecutor$$ExternalSyntheticLambda0 = new ShellExecutor$$ExternalSyntheticLambda0(0);
        shellExecutor$$ExternalSyntheticLambda0.f$0 = objArr;
        shellExecutor$$ExternalSyntheticLambda0.f$1 = supplier;
        shellExecutor$$ExternalSyntheticLambda0.f$2 = countDownLatch;
        VarHandle.storeStoreFence();
        execute(shellExecutor$$ExternalSyntheticLambda0);
        try {
            countDownLatch.await(i, timeUnit);
            return (T) objArr[0];
        } catch (InterruptedException e) {
            Log.e("ShellExecutor", "executeBlockingForResultWithTimeout get error," + e);
            return null;
        }
    }

    void executeDelayed(Runnable runnable, long j);

    boolean hasCallback(Runnable runnable);

    void removeCallbacks(Runnable runnable);

    default void executeBlocking(Runnable runnable) throws InterruptedException {
        executeBlocking(runnable, 2, TimeUnit.SECONDS);
    }
}
