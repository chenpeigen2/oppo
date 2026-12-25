package com.android.wm.shell.common;

import android.annotation.NonNull;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class HandlerExecutor implements ShellExecutor {
    private int mBoostCount;
    private final Object mBoostLock;
    private final int mBoostedThreadPriority;
    private final int mDefaultThreadPriority;

    @NonNull
    private final Handler mHandler;
    private BiConsumer<Integer, Integer> mSetThreadPriorityFn;

    public HandlerExecutor(@NonNull Handler handler, int i, int i2) {
        this.mBoostLock = new Object();
        this.mSetThreadPriorityFn = new HandlerExecutor$$ExternalSyntheticLambda0();
        this.mHandler = handler;
        this.mDefaultThreadPriority = i;
        this.mBoostedThreadPriority = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setThreadPriorityInternal(Integer num, Integer num2) throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(num.intValue(), num2.intValue());
    }

    @Override // com.android.wm.shell.common.ShellExecutor
    public void assertCurrentThread() {
        if (this.mHandler.getLooper().isCurrentThread()) {
            return;
        }
        JsonUtil$$ExternalSyntheticBUOutline0.m(this.mHandler, "must be called on ");
    }

    @Override // com.android.wm.shell.common.ShellExecutor, java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        if (this.mHandler.getLooper().isCurrentThread()) {
            runnable.run();
        } else {
            if (this.mHandler.post(runnable)) {
                return;
            }
            throw new RuntimeException(this.mHandler + " is probably exiting");
        }
    }

    @Override // com.android.wm.shell.common.ShellExecutor
    public void executeDelayed(@NonNull Runnable runnable, long j) {
        if (this.mHandler.postDelayed(runnable, j)) {
            return;
        }
        throw new RuntimeException(this.mHandler + " is probably exiting");
    }

    @Override // com.android.wm.shell.common.BoostExecutor
    @NonNull
    public Looper getLooper() {
        return this.mHandler.getLooper();
    }

    @Override // com.android.wm.shell.common.ShellExecutor
    public boolean hasCallback(Runnable runnable) {
        return this.mHandler.hasCallbacks(runnable);
    }

    @Override // com.android.wm.shell.common.BoostExecutor
    public boolean isBoosted() {
        boolean z;
        synchronized (this.mBoostLock) {
            z = this.mBoostCount > 0;
        }
        return z;
    }

    @Override // com.android.wm.shell.common.ShellExecutor
    public void removeCallbacks(@NonNull Runnable runnable) {
        this.mHandler.removeCallbacks(runnable);
    }

    public void replaceSetThreadPriorityFn(BiConsumer<Integer, Integer> biConsumer) {
        this.mSetThreadPriorityFn = biConsumer;
    }

    @Override // com.android.wm.shell.common.BoostExecutor
    public void resetBoost() {
        synchronized (this.mBoostLock) {
            try {
                int i = this.mBoostCount - 1;
                this.mBoostCount = i;
                if (i == 0) {
                    this.mSetThreadPriorityFn.accept(Integer.valueOf(((HandlerThread) this.mHandler.getLooper().getThread()).getThreadId()), Integer.valueOf(this.mDefaultThreadPriority));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.wm.shell.common.BoostExecutor
    public void setBoost() {
        synchronized (this.mBoostLock) {
            try {
                if (this.mDefaultThreadPriority == this.mBoostedThreadPriority) {
                    return;
                }
                if (this.mBoostCount == 0) {
                    this.mSetThreadPriorityFn.accept(Integer.valueOf(((HandlerThread) this.mHandler.getLooper().getThread()).getThreadId()), Integer.valueOf(this.mBoostedThreadPriority));
                }
                this.mBoostCount++;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public HandlerExecutor(@NonNull Handler handler) {
        this(handler, 0, 0);
    }
}
