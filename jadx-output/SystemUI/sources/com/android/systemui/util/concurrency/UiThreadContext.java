package com.android.systemui.util.concurrency;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.android.systemui.util.Assert;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UiThreadContext {
    private final Choreographer choreographer;
    private final Executor executor;
    private final Handler handler;
    private final Looper looper;

    public UiThreadContext(Looper looper, Handler handler, Executor executor, Choreographer choreographer) {
        this.looper = looper;
        this.handler = handler;
        this.executor = executor;
        this.choreographer = choreographer;
    }

    public final Choreographer getChoreographer() {
        return this.choreographer;
    }

    public final Executor getExecutor() {
        return this.executor;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public final Looper getLooper() {
        return this.looper;
    }

    public final void isCurrentThread() {
        Looper looper = this.looper;
        Looper looper2 = Assert.sMainLooper;
        if (looper.isCurrentThread()) {
            return;
        }
        Thread thread = Assert.sTestThread;
        if (thread == null || thread != Thread.currentThread()) {
            Status$$ExternalSyntheticBUOutline0.m("Called on wrong thread thread. wanted ", looper.getThread().getName(), " but instead got Thread.currentThread()=", Thread.currentThread().getName());
        }
    }

    public final void runWithScissors(Runnable runnable) {
        this.handler.runWithScissors(runnable, 150L);
    }

    public final <T> T runWithScissors(Function0 function0) {
        return (T) UiThreadContextKt.runWithScissors(this.handler, function0);
    }
}
