package androidx.room;

import androidx.room.Transactor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TransactorKt {
    public static final <R> Object deferredTransaction(Transactor transactor, Function2 function2, Continuation continuation) {
        return transactor.withTransaction(Transactor.SQLiteTransactionType.DEFERRED, function2, continuation);
    }

    public static final <R> Object exclusiveTransaction(Transactor transactor, Function2 function2, Continuation continuation) {
        return transactor.withTransaction(Transactor.SQLiteTransactionType.EXCLUSIVE, function2, continuation);
    }

    public static final Object execSQL(PooledConnection pooledConnection, String str, Continuation continuation) {
        Object objUsePrepared = pooledConnection.usePrepared(str, new TransactorKt$$ExternalSyntheticLambda0(), continuation);
        return objUsePrepared == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUsePrepared : Unit.INSTANCE;
    }

    public static final <R> Object immediateTransaction(Transactor transactor, Function2 function2, Continuation continuation) {
        return transactor.withTransaction(Transactor.SQLiteTransactionType.IMMEDIATE, function2, continuation);
    }
}
