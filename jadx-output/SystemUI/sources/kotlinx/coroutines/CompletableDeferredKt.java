package kotlinx.coroutines;

import kotlin.Result;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class CompletableDeferredKt {
    public static final <T> CompletableDeferred CompletableDeferred(T t) {
        CompletableDeferredImpl completableDeferredImpl = new CompletableDeferredImpl(null);
        completableDeferredImpl.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(t);
        return completableDeferredImpl;
    }

    public static final <T> boolean completeWith(CompletableDeferred completableDeferred, Object obj) {
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(obj);
        return thM10818exceptionOrNullimpl == null ? ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj) : completableDeferred.completeExceptionally(thM10818exceptionOrNullimpl);
    }

    public static final <T> CompletableDeferred CompletableDeferred(Job job) {
        return new CompletableDeferredImpl(job);
    }
}
