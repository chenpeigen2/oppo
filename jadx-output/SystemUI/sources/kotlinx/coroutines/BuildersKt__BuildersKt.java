package kotlinx.coroutines;

import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class BuildersKt__BuildersKt {
    public static final <T> T runBlocking(CoroutineContext coroutineContext, Function2 function2) {
        EventLoop eventLoopCurrentOrNull$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host;
        CoroutineContext coroutineContextNewCoroutineContext;
        Thread threadCurrentThread = Thread.currentThread();
        if (((ContinuationInterceptor) coroutineContext.get(ContinuationInterceptor.Key)) == null) {
            eventLoopCurrentOrNull$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = ThreadLocalEventLoop.INSTANCE.getEventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
            coroutineContextNewCoroutineContext = CoroutineContextKt.newCoroutineContext(GlobalScope.INSTANCE, coroutineContext.plus(eventLoopCurrentOrNull$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host));
        } else {
            eventLoopCurrentOrNull$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = ThreadLocalEventLoop.INSTANCE.currentOrNull$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
            coroutineContextNewCoroutineContext = CoroutineContextKt.newCoroutineContext(GlobalScope.INSTANCE, coroutineContext);
        }
        threadCurrentThread.getClass();
        BlockingCoroutine blockingCoroutine = new BlockingCoroutine(coroutineContextNewCoroutineContext, threadCurrentThread, eventLoopCurrentOrNull$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host);
        blockingCoroutine.start(CoroutineStart.DEFAULT, blockingCoroutine, function2);
        return (T) blockingCoroutine.joinBlocking();
    }
}
