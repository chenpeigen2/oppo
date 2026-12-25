package androidx.room.coroutines;

import androidx.room.TransactionScope;
import androidx.room.Transactor;
import androidx.room.concurrent.ThreadLocal_jvmAndroidKt;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PooledConnectionImpl implements Transactor, RawConnectionAccessor {
    private final ConnectionElementKey connectionElementKey;
    private final ConnectionWithLock delegate;
    public final boolean isReadOnly;
    public volatile boolean isRecycled;
    private final ArrayDeque transactionStack = new ArrayDeque();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StatementWrapper implements SQLiteStatement {
        private final SQLiteStatement delegate;
        public final long threadId = ThreadLocal_jvmAndroidKt.currentThreadId();

        public StatementWrapper(SQLiteStatement sQLiteStatement) {
            this.delegate = sQLiteStatement;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public void bindBlob(int i, byte[] bArr) {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId != ThreadLocal_jvmAndroidKt.currentThreadId()) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
            }
            this.delegate.bindBlob(i, bArr);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindLong(int i, long j) {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId != ThreadLocal_jvmAndroidKt.currentThreadId()) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
            }
            this.delegate.bindLong(i, j);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindNull(int i) {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId != ThreadLocal_jvmAndroidKt.currentThreadId()) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
            }
            this.delegate.bindNull(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public void bindText(int i, String str) {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId != ThreadLocal_jvmAndroidKt.currentThreadId()) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
            }
            this.delegate.bindText(i, str);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void clearBindings() {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId != ThreadLocal_jvmAndroidKt.currentThreadId()) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
            }
            this.delegate.clearBindings();
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws Exception {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId != ThreadLocal_jvmAndroidKt.currentThreadId()) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
            }
            this.delegate.close();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public byte[] getBlob(int i) {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.getBlob(i);
            }
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
        }

        @Override // androidx.sqlite.SQLiteStatement
        public int getColumnCount() {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.getColumnCount();
            }
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
        }

        @Override // androidx.sqlite.SQLiteStatement
        public String getColumnName(int i) {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.getColumnName(i);
            }
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
        }

        @Override // androidx.sqlite.SQLiteStatement
        public /* bridge */ /* synthetic */ List getColumnNames() {
            return super.getColumnNames();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.getLong(i);
            }
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
        }

        @Override // androidx.sqlite.SQLiteStatement
        public String getText(int i) {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.getText(i);
            }
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.isNull(i);
            }
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void reset() {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId != ThreadLocal_jvmAndroidKt.currentThreadId()) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
            }
            this.delegate.reset();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean step() {
            if (PooledConnectionImpl.this.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Statement is recycled");
            }
            if (this.threadId == ThreadLocal_jvmAndroidKt.currentThreadId()) {
                return this.delegate.step();
            }
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use statement on a different thread");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransactionImpl implements TransactionScope, RawConnectionAccessor {
        public /* synthetic */ PooledConnectionImpl this$0;

        @Override // androidx.room.coroutines.RawConnectionAccessor
        public SQLiteConnection getRawConnection() {
            return this.this$0.getRawConnection();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.room.TransactionScope
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object rollback(java.lang.Object r7, kotlin.coroutines.Continuation r8) throws androidx.room.coroutines.ConnectionPool.RollbackException {
            /*
                r6 = this;
                boolean r0 = r8 instanceof androidx.room.coroutines.PooledConnectionImpl$TransactionImpl$rollback$1
                if (r0 == 0) goto L13
                r0 = r8
                androidx.room.coroutines.PooledConnectionImpl$TransactionImpl$rollback$1 r0 = (androidx.room.coroutines.PooledConnectionImpl$TransactionImpl$rollback$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.room.coroutines.PooledConnectionImpl$TransactionImpl$rollback$1 r0 = new androidx.room.coroutines.PooledConnectionImpl$TransactionImpl$rollback$1
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L3a
                if (r2 == r3) goto L2c
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r4
            L2c:
                java.lang.Object r6 = r0.L$2
                kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
                java.lang.Object r7 = r0.L$1
                androidx.room.coroutines.PooledConnectionImpl r7 = (androidx.room.coroutines.PooledConnectionImpl) r7
                java.lang.Object r0 = r0.L$0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7b
            L3a:
                kotlin.ResultKt.throwOnFailure(r8)
                androidx.room.coroutines.PooledConnectionImpl r6 = r6.this$0
                boolean r8 = r6.isRecycled
                r2 = 21
                if (r8 != 0) goto La3
                kotlin.coroutines.CoroutineContext r8 = r0.getContext()
                androidx.room.coroutines.ConnectionElementKey r5 = r6.getConnectionElementKey()
                kotlin.coroutines.CoroutineContext$Element r8 = r8.get(r5)
                androidx.room.coroutines.ConnectionElement r8 = (androidx.room.coroutines.ConnectionElement) r8
                if (r8 == 0) goto L9c
                androidx.room.coroutines.PooledConnectionImpl r8 = r8.getConnectionWrapper()
                if (r8 != r6) goto L9c
                kotlin.collections.ArrayDeque r8 = androidx.room.coroutines.PooledConnectionImpl.access$getTransactionStack$p(r6)
                boolean r8 = r8.isEmpty()
                if (r8 != 0) goto L96
                androidx.room.coroutines.ConnectionWithLock r8 = r6.getDelegate()
                r0.L$0 = r7
                r0.L$1 = r6
                r0.L$2 = r8
                r0.label = r3
                java.lang.Object r0 = r8.lock(r4, r0)
                if (r0 != r1) goto L78
                return r1
            L78:
                r0 = r7
                r7 = r6
                r6 = r8
            L7b:
                kotlin.collections.ArrayDeque r7 = androidx.room.coroutines.PooledConnectionImpl.access$getTransactionStack$p(r7)     // Catch: java.lang.Throwable -> L91
                java.lang.Object r7 = r7.last()     // Catch: java.lang.Throwable -> L91
                androidx.room.coroutines.PooledConnectionImpl$TransactionItem r7 = (androidx.room.coroutines.PooledConnectionImpl.TransactionItem) r7     // Catch: java.lang.Throwable -> L91
                r7.setShouldRollback(r3)     // Catch: java.lang.Throwable -> L91
                r6.unlock(r4)
                androidx.room.coroutines.ConnectionPool$RollbackException r6 = new androidx.room.coroutines.ConnectionPool$RollbackException
                r6.<init>(r0)
                throw r6
            L91:
                r7 = move-exception
                r6.unlock(r4)
                throw r7
            L96:
                java.lang.String r6 = "Not in a transaction"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r4
            L9c:
                java.lang.String r6 = "Attempted to use connection on a different coroutine"
                kotlin.KotlinNothingValueException r6 = androidx.room.coroutines.ConnectionPoolImpl$$ExternalSyntheticOutline0.m(r2, r6)
                throw r6
            La3:
                java.lang.String r6 = "Connection is recycled"
                kotlin.KotlinNothingValueException r6 = androidx.room.coroutines.ConnectionPoolImpl$$ExternalSyntheticOutline0.m(r2, r6)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.TransactionImpl.rollback(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // androidx.room.TransactionScope, androidx.room.PooledConnection
        public <R> Object usePrepared(String str, Function1 function1, Continuation continuation) {
            return this.this$0.usePrepared(str, function1, continuation);
        }

        @Override // androidx.room.TransactionScope
        public <R> Object withNestedTransaction(Function2 function2, Continuation continuation) {
            PooledConnectionImpl pooledConnectionImpl = this.this$0;
            if (pooledConnectionImpl.isRecycled) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Connection is recycled");
            }
            ConnectionElement connectionElement = (ConnectionElement) continuation.getContext().get(pooledConnectionImpl.getConnectionElementKey());
            if (connectionElement == null || connectionElement.getConnectionWrapper() != pooledConnectionImpl) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use connection on a different coroutine");
            }
            return pooledConnectionImpl.transaction$1(null, function2, continuation);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransactionItem {
        public int id;
        public boolean shouldRollback;

        public final int getId() {
            return this.id;
        }

        public final boolean getShouldRollback() {
            return this.shouldRollback;
        }

        public final void setShouldRollback(boolean z) {
            this.shouldRollback = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PooledConnectionImpl.this.beginTransaction(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.coroutines.PooledConnectionImpl$endTransaction$1, reason: invalid class name and case insensitive filesystem */
    final class C11331 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C11331(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PooledConnectionImpl.this.endTransaction(false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.coroutines.PooledConnectionImpl$usePrepared$1, reason: invalid class name and case insensitive filesystem */
    final class C11341<R> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C11341(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PooledConnectionImpl.this.usePrepared(null, null, this);
        }
    }

    public PooledConnectionImpl(ConnectionElementKey connectionElementKey, ConnectionWithLock connectionWithLock, boolean z) {
        this.connectionElementKey = connectionElementKey;
        this.delegate = connectionWithLock;
        this.isReadOnly = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r7v9, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object beginTransaction(androidx.room.Transactor.SQLiteTransactionType r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            java.lang.String r0 = "SAVEPOINT '"
            boolean r1 = r8 instanceof androidx.room.coroutines.PooledConnectionImpl.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r8
            androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1 r1 = (androidx.room.coroutines.PooledConnectionImpl.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1 r1 = new androidx.room.coroutines.PooledConnectionImpl$beginTransaction$1
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L3c
            if (r3 != r4) goto L36
            java.lang.Object r7 = r1.L$1
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r1 = r1.L$0
            androidx.room.Transactor$SQLiteTransactionType r1 = (androidx.room.Transactor.SQLiteTransactionType) r1
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            r7 = r1
            goto L4e
        L36:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.room.coroutines.ConnectionWithLock r8 = r6.delegate
            r1.L$0 = r7
            r1.L$1 = r8
            r1.label = r4
            java.lang.Object r1 = r8.lock(r5, r1)
            if (r1 != r2) goto L4e
            return r2
        L4e:
            kotlin.collections.ArrayDeque r1 = r6.transactionStack     // Catch: java.lang.Throwable -> L6f
            int r1 = r1.getSize()     // Catch: java.lang.Throwable -> L6f
            kotlin.collections.ArrayDeque r2 = r6.transactionStack     // Catch: java.lang.Throwable -> L6f
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L6f
            if (r2 == 0) goto L87
            int r7 = r7.ordinal()     // Catch: java.lang.Throwable -> L6f
            if (r7 == 0) goto L7f
            if (r7 == r4) goto L77
            r0 = 2
            if (r7 != r0) goto L71
            androidx.room.coroutines.ConnectionWithLock r7 = r6.delegate     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "BEGIN EXCLUSIVE TRANSACTION"
            androidx.sqlite.SQLite.execSQL(r7, r0)     // Catch: java.lang.Throwable -> L6f
            goto L9d
        L6f:
            r6 = move-exception
            goto Lb5
        L71:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L6f
            r6.<init>()     // Catch: java.lang.Throwable -> L6f
            throw r6     // Catch: java.lang.Throwable -> L6f
        L77:
            androidx.room.coroutines.ConnectionWithLock r7 = r6.delegate     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "BEGIN IMMEDIATE TRANSACTION"
            androidx.sqlite.SQLite.execSQL(r7, r0)     // Catch: java.lang.Throwable -> L6f
            goto L9d
        L7f:
            androidx.room.coroutines.ConnectionWithLock r7 = r6.delegate     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "BEGIN DEFERRED TRANSACTION"
            androidx.sqlite.SQLite.execSQL(r7, r0)     // Catch: java.lang.Throwable -> L6f
            goto L9d
        L87:
            androidx.room.coroutines.ConnectionWithLock r7 = r6.delegate     // Catch: java.lang.Throwable -> L6f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L6f
            r2.append(r1)     // Catch: java.lang.Throwable -> L6f
            r0 = 39
            r2.append(r0)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L6f
            androidx.sqlite.SQLite.execSQL(r7, r0)     // Catch: java.lang.Throwable -> L6f
        L9d:
            kotlin.collections.ArrayDeque r6 = r6.transactionStack     // Catch: java.lang.Throwable -> L6f
            androidx.room.coroutines.PooledConnectionImpl$TransactionItem r7 = new androidx.room.coroutines.PooledConnectionImpl$TransactionItem     // Catch: java.lang.Throwable -> L6f
            r7.<init>()     // Catch: java.lang.Throwable -> L6f
            r7.id = r1     // Catch: java.lang.Throwable -> L6f
            r0 = 0
            r7.shouldRollback = r0     // Catch: java.lang.Throwable -> L6f
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L6f
            r6.addLast(r7)     // Catch: java.lang.Throwable -> L6f
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6f
            r8.unlock(r5)
            return r6
        Lb5:
            r8.unlock(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.beginTransaction(androidx.room.Transactor$SQLiteTransactionType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object endTransaction(boolean r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            java.lang.String r0 = "ROLLBACK TRANSACTION TO SAVEPOINT '"
            java.lang.String r1 = "RELEASE SAVEPOINT '"
            boolean r2 = r9 instanceof androidx.room.coroutines.PooledConnectionImpl.C11331
            if (r2 == 0) goto L17
            r2 = r9
            androidx.room.coroutines.PooledConnectionImpl$endTransaction$1 r2 = (androidx.room.coroutines.PooledConnectionImpl.C11331) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            androidx.room.coroutines.PooledConnectionImpl$endTransaction$1 r2 = new androidx.room.coroutines.PooledConnectionImpl$endTransaction$1
            r2.<init>(r9)
        L1c:
            java.lang.Object r9 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L3a
            if (r4 != r5) goto L34
            boolean r8 = r2.Z$0
            java.lang.Object r2 = r2.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4d
        L34:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.room.coroutines.ConnectionWithLock r9 = r7.delegate
            r2.L$0 = r9
            r2.Z$0 = r8
            r2.label = r5
            java.lang.Object r2 = r9.lock(r6, r2)
            if (r2 != r3) goto L4c
            return r3
        L4c:
            r2 = r9
        L4d:
            kotlin.collections.ArrayDeque r9 = r7.transactionStack     // Catch: java.lang.Throwable -> L77
            boolean r9 = r9.isEmpty()     // Catch: java.lang.Throwable -> L77
            if (r9 != 0) goto Lbc
            kotlin.collections.ArrayDeque r9 = r7.transactionStack     // Catch: java.lang.Throwable -> L77
            java.lang.Object r9 = kotlin.collections.CollectionsKt__MutableCollectionsKt.removeLast(r9)     // Catch: java.lang.Throwable -> L77
            androidx.room.coroutines.PooledConnectionImpl$TransactionItem r9 = (androidx.room.coroutines.PooledConnectionImpl.TransactionItem) r9     // Catch: java.lang.Throwable -> L77
            r3 = 39
            if (r8 == 0) goto L90
            boolean r8 = r9.getShouldRollback()     // Catch: java.lang.Throwable -> L77
            if (r8 != 0) goto L90
            kotlin.collections.ArrayDeque r8 = r7.transactionStack     // Catch: java.lang.Throwable -> L77
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L77
            androidx.room.coroutines.ConnectionWithLock r7 = r7.delegate
            if (r8 == 0) goto L79
            java.lang.String r8 = "END TRANSACTION"
            androidx.sqlite.SQLite.execSQL(r7, r8)     // Catch: java.lang.Throwable -> L77
            goto Lb6
        L77:
            r7 = move-exception
            goto Lc4
        L79:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L77
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L77
            int r9 = r9.getId()     // Catch: java.lang.Throwable -> L77
            r8.append(r9)     // Catch: java.lang.Throwable -> L77
            r8.append(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L77
            androidx.sqlite.SQLite.execSQL(r7, r8)     // Catch: java.lang.Throwable -> L77
            goto Lb6
        L90:
            kotlin.collections.ArrayDeque r8 = r7.transactionStack     // Catch: java.lang.Throwable -> L77
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L77
            androidx.room.coroutines.ConnectionWithLock r7 = r7.delegate
            if (r8 == 0) goto La0
            java.lang.String r8 = "ROLLBACK TRANSACTION"
            androidx.sqlite.SQLite.execSQL(r7, r8)     // Catch: java.lang.Throwable -> L77
            goto Lb6
        La0:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L77
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L77
            int r9 = r9.getId()     // Catch: java.lang.Throwable -> L77
            r8.append(r9)     // Catch: java.lang.Throwable -> L77
            r8.append(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L77
            androidx.sqlite.SQLite.execSQL(r7, r8)     // Catch: java.lang.Throwable -> L77
        Lb6:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L77
            r2.unlock(r6)
            return r7
        Lbc:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = "Not in a transaction"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L77
            throw r7     // Catch: java.lang.Throwable -> L77
        Lc4:
            r2.unlock(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.endTransaction(boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final ConnectionElementKey getConnectionElementKey() {
        return this.connectionElementKey;
    }

    public final ConnectionWithLock getDelegate() {
        return this.delegate;
    }

    @Override // androidx.room.coroutines.RawConnectionAccessor
    public SQLiteConnection getRawConnection() {
        return this.delegate;
    }

    @Override // androidx.room.Transactor
    public Object inTransaction(Continuation continuation) {
        if (this.isRecycled) {
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Connection is recycled");
        }
        ConnectionElement connectionElement = (ConnectionElement) continuation.getContext().get(getConnectionElementKey());
        if (connectionElement == null || connectionElement.getConnectionWrapper() != this) {
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use connection on a different coroutine");
        }
        return Boxing.boxBoolean(!this.transactionStack.isEmpty() || this.delegate.inTransaction());
    }

    public final void markRecycled() {
        if (this.isRecycled) {
            return;
        }
        this.isRecycled = true;
        if (this.delegate.inTransaction()) {
            SQLite.execSQL(this.delegate, "ROLLBACK TRANSACTION");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object transaction$1(androidx.room.Transactor.SQLiteTransactionType r11, kotlin.jvm.functions.Function2 r12, kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.transaction$1(androidx.room.Transactor$SQLiteTransactionType, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v5, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // androidx.room.Transactor, androidx.room.PooledConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <R> java.lang.Object usePrepared(java.lang.String r7, kotlin.jvm.functions.Function1 r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof androidx.room.coroutines.PooledConnectionImpl.C11341
            if (r0 == 0) goto L13
            r0 = r9
            androidx.room.coroutines.PooledConnectionImpl$usePrepared$1 r0 = (androidx.room.coroutines.PooledConnectionImpl.C11341) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.coroutines.PooledConnectionImpl$usePrepared$1 r0 = new androidx.room.coroutines.PooledConnectionImpl$usePrepared$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L38
            java.lang.Object r7 = r0.L$2
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r8 = r0.L$1
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r7
            r7 = r0
            goto L6e
        L38:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r4
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = r6.isRecycled
            r2 = 21
            if (r9 != 0) goto L98
            kotlin.coroutines.CoroutineContext r9 = r0.getContext()
            androidx.room.coroutines.ConnectionElementKey r5 = r6.getConnectionElementKey()
            kotlin.coroutines.CoroutineContext$Element r9 = r9.get(r5)
            androidx.room.coroutines.ConnectionElement r9 = (androidx.room.coroutines.ConnectionElement) r9
            if (r9 == 0) goto L91
            androidx.room.coroutines.PooledConnectionImpl r9 = r9.getConnectionWrapper()
            if (r9 != r6) goto L91
            androidx.room.coroutines.ConnectionWithLock r9 = r6.delegate
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r3
            java.lang.Object r0 = r9.lock(r4, r0)
            if (r0 != r1) goto L6e
            return r1
        L6e:
            androidx.room.coroutines.PooledConnectionImpl$StatementWrapper r0 = new androidx.room.coroutines.PooledConnectionImpl$StatementWrapper     // Catch: java.lang.Throwable -> L84
            androidx.room.coroutines.ConnectionWithLock r1 = r6.delegate     // Catch: java.lang.Throwable -> L84
            androidx.sqlite.SQLiteStatement r7 = r1.prepare(r7)     // Catch: java.lang.Throwable -> L84
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L84
            java.lang.Object r6 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L86
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r4)     // Catch: java.lang.Throwable -> L84
            r9.unlock(r4)
            return r6
        L84:
            r6 = move-exception
            goto L8d
        L86:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L88
        L88:
            r7 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r6)     // Catch: java.lang.Throwable -> L84
            throw r7     // Catch: java.lang.Throwable -> L84
        L8d:
            r9.unlock(r4)
            throw r6
        L91:
            java.lang.String r6 = "Attempted to use connection on a different coroutine"
            kotlin.KotlinNothingValueException r6 = androidx.room.coroutines.ConnectionPoolImpl$$ExternalSyntheticOutline0.m(r2, r6)
            throw r6
        L98:
            java.lang.String r6 = "Connection is recycled"
            kotlin.KotlinNothingValueException r6 = androidx.room.coroutines.ConnectionPoolImpl$$ExternalSyntheticOutline0.m(r2, r6)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.PooledConnectionImpl.usePrepared(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.room.Transactor
    public <R> Object withTransaction(Transactor.SQLiteTransactionType sQLiteTransactionType, Function2 function2, Continuation continuation) {
        if (this.isRecycled) {
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Connection is recycled");
        }
        ConnectionElement connectionElement = (ConnectionElement) continuation.getContext().get(getConnectionElementKey());
        if (connectionElement == null || connectionElement.getConnectionWrapper() != this) {
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "Attempted to use connection on a different coroutine");
        }
        return transaction$1(sQLiteTransactionType, function2, continuation);
    }
}
