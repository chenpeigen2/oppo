package com.android.systemui.util.concurrency;

import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RepeatableExecutorImpl implements RepeatableExecutor {
    public final DelayableExecutor mExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class ExecutionToken implements Runnable {
        public ExecutorImpl.ExecutionToken mCancel;
        public SeekBarViewModel.RunnableC14541 mCommand;
        public long mDelay;
        public Object mLock;
        public TimeUnit mUnit;
        public /* synthetic */ RepeatableExecutorImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.mCommand.run();
            synchronized (this.mLock) {
                try {
                    if (this.mCancel != null) {
                        this.mCancel = ((ExecutorImpl) this.this$0.mExecutor).executeDelayed(this, this.mDelay, this.mUnit);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public RepeatableExecutorImpl(DelayableExecutor delayableExecutor) {
        this.mExecutor = delayableExecutor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((ExecutorImpl) this.mExecutor).execute(runnable);
    }
}
