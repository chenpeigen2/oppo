package com.android.systemui.util.concurrency;

import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.ExecutorImpl.ExecutionToken;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DelayableExecutor extends Executor {
    default ExecutorImpl.ExecutionToken executeAtTime(Runnable runnable, long j) {
        ExecutorImpl executorImpl = (ExecutorImpl) this;
        ExecutorImpl.ExecutionToken executionToken = executorImpl.new ExecutionToken(runnable);
        executorImpl.mHandler.sendMessageAtTime(executorImpl.mHandler.obtainMessage(0, executionToken), j);
        return executionToken;
    }

    default ExecutorImpl.ExecutionToken executeDelayed(Runnable runnable, long j) {
        return ((ExecutorImpl) this).executeDelayed(runnable, j, TimeUnit.MILLISECONDS);
    }
}
