package com.android.systemui.util.concurrency;

import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.RepeatableExecutorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RepeatableExecutorImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RepeatableExecutorImpl.ExecutionToken f$0;

    @Override // java.lang.Runnable
    public final void run() {
        RepeatableExecutorImpl.ExecutionToken executionToken = this.f$0;
        synchronized (executionToken.mLock) {
            try {
                ExecutorImpl.ExecutionToken executionToken2 = executionToken.mCancel;
                if (executionToken2 != null) {
                    executionToken2.run();
                    executionToken.mCancel = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
