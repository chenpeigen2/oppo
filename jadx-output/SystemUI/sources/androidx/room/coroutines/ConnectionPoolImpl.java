package androidx.room.coroutines;

import android.database.SQLException;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteDriver;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ConnectionPoolImpl implements ConnectionPool {
    private final ConnectionElementKey connectionElementKey = new ConnectionElementKey();
    private final ThreadLocal<PooledConnectionImpl> connectionThreadLocal = new ThreadLocal<>();
    private final SQLiteDriver driver;
    public volatile boolean isClosed;
    public int onTimeout;
    private final Pool readers;
    public long timeout;
    private final Pool writers;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.coroutines.ConnectionPoolImpl$useConnection$1, reason: invalid class name */
    final class AnonymousClass1<R> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConnectionPoolImpl.this.useConnection(false, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.coroutines.ConnectionPoolImpl$useConnection$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ PooledConnectionImpl $confinedConnection;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, PooledConnectionImpl pooledConnectionImpl, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$confinedConnection = pooledConnectionImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$block, this.$confinedConnection, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Function2 function2 = this.$block;
            PooledConnectionImpl pooledConnectionImpl = this.$confinedConnection;
            this.label = 1;
            Object objInvoke = function2.invoke(pooledConnectionImpl, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.coroutines.ConnectionPoolImpl$useConnection$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ Ref$ObjectRef<PooledConnectionImpl> $connection;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Function2 function2, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$connection = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.$block, this.$connection, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Function2 function2 = this.$block;
            PooledConnectionImpl pooledConnectionImpl = this.$connection.element;
            this.label = 1;
            Object objInvoke = function2.invoke(pooledConnectionImpl, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    public static Unit $r8$lambda$2YqOiCofN2j4fCYelVb9B9KXm0Y(ConnectionPoolImpl connectionPoolImpl, boolean z) {
        connectionPoolImpl.getClass();
        String str = z ? "reader" : "writer";
        StringBuilder sb = new StringBuilder();
        sb.append("Timed out attempting to acquire a " + str + " connection.");
        sb.append("\n\nWriter pool:\n");
        connectionPoolImpl.writers.dump(sb);
        sb.append("Reader pool:");
        sb.append('\n');
        connectionPoolImpl.readers.dump(sb);
        try {
            SQLite.throwSQLiteException(5, sb.toString());
            throw new KotlinNothingValueException();
        } catch (SQLException e) {
            int i = connectionPoolImpl.onTimeout;
            if (i == 1) {
                throw e;
            }
            if (i == 2) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }

    public ConnectionPoolImpl(SQLiteDriver sQLiteDriver, String str, int i, int i2, int i3) {
        Duration.Companion companion = Duration.Companion;
        this.timeout = DurationKt.toDuration(30, DurationUnit.SECONDS);
        this.onTimeout = 2;
        if (i <= 0) {
            Path$$ExternalSyntheticBUOutline0.m("Maximum number of readers must be greater than 0");
            throw null;
        }
        if (i2 <= 0) {
            Path$$ExternalSyntheticBUOutline0.m("Maximum number of writers must be greater than 0");
            throw null;
        }
        this.driver = sQLiteDriver;
        ConnectionPoolImpl$$ExternalSyntheticLambda1 connectionPoolImpl$$ExternalSyntheticLambda1 = new ConnectionPoolImpl$$ExternalSyntheticLambda1(0);
        connectionPoolImpl$$ExternalSyntheticLambda1.f$0 = sQLiteDriver;
        connectionPoolImpl$$ExternalSyntheticLambda1.f$1 = str;
        VarHandle.storeStoreFence();
        this.readers = new Pool(i, connectionPoolImpl$$ExternalSyntheticLambda1, i3);
        ConnectionPoolImpl$$ExternalSyntheticLambda1 connectionPoolImpl$$ExternalSyntheticLambda12 = new ConnectionPoolImpl$$ExternalSyntheticLambda1(1);
        connectionPoolImpl$$ExternalSyntheticLambda12.f$0 = sQLiteDriver;
        connectionPoolImpl$$ExternalSyntheticLambda12.f$1 = str;
        VarHandle.storeStoreFence();
        this.writers = new Pool(i2, connectionPoolImpl$$ExternalSyntheticLambda12, i3);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.isClosed) {
            return;
        }
        this.isClosed = true;
        this.readers.close();
        this.writers.close();
    }

    public final int getOnTimeout$room_runtime() {
        return this.onTimeout;
    }

    /* renamed from: getTimeout-UwyO8pc$room_runtime, reason: not valid java name */
    public final long m4697getTimeoutUwyO8pc$room_runtime() {
        return this.timeout;
    }

    public final void setOnTimeout$room_runtime(int i) {
        this.onTimeout = i;
    }

    /* renamed from: setTimeout-LRDsOJo$room_runtime, reason: not valid java name */
    public final void m4698setTimeoutLRDsOJo$room_runtime(long j) {
        this.timeout = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0148 A[Catch: all -> 0x018f, TRY_LEAVE, TryCatch #4 {all -> 0x018f, blocks: (B:64:0x012d, B:69:0x013d, B:71:0x0148, B:81:0x0193, B:82:0x019a), top: B:105:0x012d }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0193 A[Catch: all -> 0x018f, TRY_ENTER, TryCatch #4 {all -> 0x018f, blocks: (B:64:0x012d, B:69:0x013d, B:71:0x0148, B:81:0x0193, B:82:0x019a), top: B:105:0x012d }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, androidx.room.coroutines.PooledConnectionImpl] */
    @Override // androidx.room.coroutines.ConnectionPool
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <R> java.lang.Object useConnection(boolean r18, kotlin.jvm.functions.Function2 r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.ConnectionPoolImpl.useConnection(boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public ConnectionPoolImpl(SQLiteDriver sQLiteDriver, String str, int i) {
        Duration.Companion companion = Duration.Companion;
        this.timeout = DurationKt.toDuration(30, DurationUnit.SECONDS);
        this.onTimeout = 2;
        this.driver = sQLiteDriver;
        ConnectionPoolImpl$$ExternalSyntheticLambda1 connectionPoolImpl$$ExternalSyntheticLambda1 = new ConnectionPoolImpl$$ExternalSyntheticLambda1(2);
        connectionPoolImpl$$ExternalSyntheticLambda1.f$0 = sQLiteDriver;
        connectionPoolImpl$$ExternalSyntheticLambda1.f$1 = str;
        VarHandle.storeStoreFence();
        Pool pool = new Pool(1, connectionPoolImpl$$ExternalSyntheticLambda1, i);
        this.readers = pool;
        this.writers = pool;
    }
}
