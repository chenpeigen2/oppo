package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.LottieThreadFactory;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LottieTask {
    public static final Executor EXECUTOR = Executors.newCachedThreadPool(new LottieThreadFactory());
    public final Handler uiHandler;
    public final Set successListeners = new LinkedHashSet(1);
    public final Set failureListeners = new LinkedHashSet(1);
    public volatile LottieResult result = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class LottieFutureTask extends FutureTask {
        public LottieTask lottieTask;

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.lottieTask.setResult((LottieResult) get());
                } catch (InterruptedException | ExecutionException e) {
                    this.lottieTask.setResult(new LottieResult(e));
                }
            } finally {
                this.lottieTask = null;
            }
        }
    }

    public LottieTask(Looper looper, Callable callable, boolean z) {
        this.uiHandler = new Handler(looper);
        if (z) {
            try {
                setResult((LottieResult) callable.call());
                return;
            } catch (Throwable th) {
                setResult(new LottieResult(th));
                return;
            }
        }
        Executor executor = EXECUTOR;
        LottieFutureTask lottieFutureTask = new LottieFutureTask(callable);
        lottieFutureTask.lottieTask = this;
        executor.execute(lottieFutureTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResult(LottieResult lottieResult) {
        if (this.result != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("A task may only be set once.");
            return;
        }
        this.result = lottieResult;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.uiHandler;
        if (looperMyLooper == handler.getLooper()) {
            notifyListenersInternal();
            return;
        }
        LottieTask$$ExternalSyntheticLambda0 lottieTask$$ExternalSyntheticLambda0 = new LottieTask$$ExternalSyntheticLambda0();
        lottieTask$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(lottieTask$$ExternalSyntheticLambda0);
    }

    public final synchronized void addFailureListener(LottieListener lottieListener) {
        try {
            LottieResult lottieResult = this.result;
            if (lottieResult != null && lottieResult.getException() != null) {
                lottieListener.onResult(lottieResult.getException());
            }
            this.failureListeners.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void addListener(LottieListener lottieListener) {
        try {
            LottieResult lottieResult = this.result;
            if (lottieResult != null && lottieResult.getValue() != null) {
                lottieListener.onResult(lottieResult.getValue());
            }
            this.successListeners.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
    }

    public Looper getLooper() {
        return this.uiHandler.getLooper();
    }

    public LottieResult getResult() {
        return this.result;
    }

    public final void notifyListenersInternal() {
        LottieResult lottieResult = this.result;
        if (lottieResult == null) {
            return;
        }
        int i = 0;
        if (lottieResult.getValue() != null) {
            Object value = lottieResult.getValue();
            synchronized (this) {
                ArrayList arrayList = new ArrayList(this.successListeners);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((LottieListener) obj).onResult(value);
                }
            }
            return;
        }
        Throwable exception = lottieResult.getException();
        synchronized (this) {
            ArrayList arrayList2 = new ArrayList(this.failureListeners);
            if (arrayList2.isEmpty()) {
                Logger.warning("Lottie encountered an error but no failure listener was added:", exception);
                return;
            }
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((LottieListener) obj2).onResult(exception);
            }
        }
    }

    public LottieTask(Looper looper, LottieComposition lottieComposition) {
        this.uiHandler = new Handler(looper);
        setResult(new LottieResult(lottieComposition));
    }
}
