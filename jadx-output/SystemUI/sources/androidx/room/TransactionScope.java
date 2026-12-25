package androidx.room;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TransactionScope extends PooledConnection {
    Object rollback(Object obj, Continuation continuation);

    @Override // androidx.room.PooledConnection
    /* synthetic */ Object usePrepared(String str, Function1 function1, Continuation continuation);

    <R> Object withNestedTransaction(Function2 function2, Continuation continuation);
}
