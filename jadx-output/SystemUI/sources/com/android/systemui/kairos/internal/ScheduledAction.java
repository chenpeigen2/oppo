package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.MaybeKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScheduledAction {
    private final CompletableDeferred onResult;
    private final Function1 onStartTransaction;
    private final String reason;
    private Object result = MaybeKt.maybeOf();

    public ScheduledAction(String str, CompletableDeferred completableDeferred, Function1 function1) {
        this.reason = str;
        this.onResult = completableDeferred;
        this.onStartTransaction = function1;
    }

    public final void completed() {
        Object obj;
        CompletableDeferred completableDeferred = this.onResult;
        if (completableDeferred != null && (obj = this.result) != Maybe.MissingValue.INSTANCE) {
            ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj);
        }
        this.result = MaybeKt.maybeOf();
    }

    public final void fail(Exception exc) {
        this.result = MaybeKt.maybeOf();
        CompletableDeferred completableDeferred = this.onResult;
        if (completableDeferred != null) {
            completableDeferred.completeExceptionally(exc);
        }
    }

    public final String getReason() {
        return this.reason;
    }

    public final void started(EvalScope evalScope) {
        this.result = MaybeKt.maybeOf(this.onStartTransaction.invoke(evalScope));
    }
}
