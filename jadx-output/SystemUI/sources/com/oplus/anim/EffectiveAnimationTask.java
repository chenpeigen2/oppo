package com.oplus.anim;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EffectiveAnimationTask {
    public static final Executor EXECUTOR = Executors.newCachedThreadPool();
    public static boolean mEnableAsync = false;
    public final Handler handler;
    public final Set successListeners = new LinkedHashSet(1);
    public final Set failureListeners = new LinkedHashSet(1);
    public volatile EffectiveAnimationResult result = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EffectiveFutureTask extends FutureTask {
        public EffectiveFutureTask(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            if (isCancelled()) {
                return;
            }
            try {
                EffectiveAnimationTask.this.setResult((EffectiveAnimationResult) get());
            } catch (InterruptedException | ExecutionException e) {
                EffectiveAnimationTask.this.setResult(new EffectiveAnimationResult(e));
            }
        }
    }

    public EffectiveAnimationTask(Callable callable, boolean z) {
        if (!mEnableAsync || Looper.myLooper() == null) {
            this.handler = new Handler(Looper.getMainLooper());
        } else {
            this.handler = new Handler(Looper.myLooper());
        }
        if (!z) {
            EXECUTOR.execute(new EffectiveFutureTask(callable));
            return;
        }
        try {
            setResult((EffectiveAnimationResult) callable.call());
        } catch (Throwable th) {
            setResult(new EffectiveAnimationResult(th));
        }
    }

    public static void setEnableAsync(boolean z) {
        mEnableAsync = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResult(EffectiveAnimationResult effectiveAnimationResult) {
        if (this.result != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("A task may only be set once.");
            return;
        }
        this.result = effectiveAnimationResult;
        Handler handler = this.handler;
        EffectiveAnimationTask$$ExternalSyntheticLambda0 effectiveAnimationTask$$ExternalSyntheticLambda0 = new EffectiveAnimationTask$$ExternalSyntheticLambda0();
        effectiveAnimationTask$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(effectiveAnimationTask$$ExternalSyntheticLambda0);
    }

    public final synchronized void addFailureListener(EffectiveAnimationListener effectiveAnimationListener) {
        try {
            EffectiveAnimationResult effectiveAnimationResult = this.result;
            if (effectiveAnimationResult != null && effectiveAnimationResult.getException() != null) {
                effectiveAnimationListener.onResult(effectiveAnimationResult.getException());
            }
            this.failureListeners.add(effectiveAnimationListener);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void addListener(EffectiveAnimationListener effectiveAnimationListener) {
        try {
            EffectiveAnimationResult effectiveAnimationResult = this.result;
            if (effectiveAnimationResult != null && effectiveAnimationResult.getValue() != null) {
                effectiveAnimationListener.onResult(effectiveAnimationResult.getValue());
            }
            this.successListeners.add(effectiveAnimationListener);
        } catch (Throwable th) {
            throw th;
        }
    }
}
