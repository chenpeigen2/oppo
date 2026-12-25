package com.google.common.util.concurrent;

import com.android.settingslib.notification.modes.ZenIconLoader$$ExternalSyntheticLambda1;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.FluentFuture;
import java.util.concurrent.ExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class AbstractCatchingFuture extends FluentFuture.TrustedFuture implements Runnable {
    public Class exceptionType;
    public ZenIconLoader$$ExternalSyntheticLambda1 fallback;
    public FluentFuture inputFuture;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CatchingFuture extends AbstractCatchingFuture {
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        public void setResult(Object obj) {
            set(obj);
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void afterDone() {
        maybePropagateCancellationTo(this.inputFuture);
        this.inputFuture = null;
        this.exceptionType = null;
        this.fallback = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        String str;
        FluentFuture fluentFuture = this.inputFuture;
        Class cls = this.exceptionType;
        ZenIconLoader$$ExternalSyntheticLambda1 zenIconLoader$$ExternalSyntheticLambda1 = this.fallback;
        String strPendingToString = super.pendingToString();
        if (fluentFuture != null) {
            str = "inputFuture=[" + fluentFuture + "], ";
        } else {
            str = "";
        }
        if (cls == null || zenIconLoader$$ExternalSyntheticLambda1 == null) {
            if (strPendingToString != null) {
                return str.concat(strPendingToString);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + zenIconLoader$$ExternalSyntheticLambda1 + "]";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable th;
        FluentFuture fluentFuture = this.inputFuture;
        Class cls = this.exceptionType;
        ZenIconLoader$$ExternalSyntheticLambda1 zenIconLoader$$ExternalSyntheticLambda1 = this.fallback;
        if (((zenIconLoader$$ExternalSyntheticLambda1 == null) || ((fluentFuture == null) | (cls == null))) || (this.value instanceof AbstractFuture.Cancellation)) {
            return;
        }
        this.inputFuture = null;
        if (fluentFuture != null) {
            try {
                th = fluentFuture.tryInternalFastPathGetFailure();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = new NullPointerException("Future type " + fluentFuture.getClass() + " threw " + e.getClass() + " without a cause");
                }
                th = cause;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            th = null;
        }
        Object done = th == null ? Futures.getDone(fluentFuture) : null;
        if (th == null) {
            set(done);
            return;
        }
        if (!cls.isInstance(th)) {
            setFuture(fluentFuture);
            return;
        }
        try {
            Object objApply = zenIconLoader$$ExternalSyntheticLambda1.apply(th);
            this.exceptionType = null;
            this.fallback = null;
            setResult(objApply);
        } catch (Throwable th3) {
            try {
                if (th3 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                setException(th3);
            } finally {
                this.exceptionType = null;
                this.fallback = null;
            }
        }
    }

    public abstract void setResult(Object obj);
}
