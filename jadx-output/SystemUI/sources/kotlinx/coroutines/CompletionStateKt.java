package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CompletionStateKt {
    public static final <T> Object recoverResult(Object obj, Continuation continuation) {
        return obj instanceof CompletedExceptionally ? Result.m10817constructorimpl(ResultKt.createFailure(((CompletedExceptionally) obj).cause)) : Result.m10817constructorimpl(obj);
    }

    public static final <T> Object toState(Object obj) {
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(obj);
        return thM10818exceptionOrNullimpl == null ? obj : new CompletedExceptionally(thM10818exceptionOrNullimpl, false);
    }

    public static final <T> Object toState(Object obj, CancellableContinuation cancellableContinuation) {
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(obj);
        return thM10818exceptionOrNullimpl == null ? obj : new CompletedExceptionally(thM10818exceptionOrNullimpl, false);
    }
}
