package androidx.room.coroutines;

import androidx.collection.LruCache;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.sync.Mutex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ConnectionWithLock implements SQLiteConnection, Mutex {
    private CoroutineContext acquireCoroutineContext;
    private Throwable acquireThrowable;
    private final SQLiteConnection delegate;
    private final Mutex lock;
    private final PreparedStatementCache preparedStatementCache;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CachedStatement implements SQLiteStatement {
        private final SQLiteStatement delegate;

        public CachedStatement(SQLiteStatement sQLiteStatement) {
            this.delegate = sQLiteStatement;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public void bindBlob(int i, byte[] bArr) {
            this.delegate.bindBlob(i, bArr);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindLong(int i, long j) {
            this.delegate.bindLong(i, j);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindNull(int i) {
            this.delegate.bindNull(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public void bindText(int i, String str) {
            this.delegate.bindText(i, str);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void clearBindings() {
            this.delegate.clearBindings();
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            this.delegate.reset();
            this.delegate.clearBindings();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public byte[] getBlob(int i) {
            return this.delegate.getBlob(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean getBoolean() {
            return this.delegate.getBoolean();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public int getColumnCount() {
            return this.delegate.getColumnCount();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public String getColumnName(int i) {
            return this.delegate.getColumnName(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public List<String> getColumnNames() {
            return this.delegate.getColumnNames();
        }

        public final SQLiteStatement getDelegate() {
            return this.delegate;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            return this.delegate.getLong(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public String getText(int i) {
            return this.delegate.getText(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            return this.delegate.isNull(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void reset() {
            this.delegate.reset();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean step() {
            return this.delegate.step();
        }
    }

    public ConnectionWithLock(SQLiteConnection sQLiteConnection, Mutex mutex, int i) {
        this.delegate = sQLiteConnection;
        this.lock = mutex;
        this.preparedStatementCache = i > 0 ? new PreparedStatementCache(i) : null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        PreparedStatementCache preparedStatementCache = this.preparedStatementCache;
        if (preparedStatementCache != null) {
            preparedStatementCache.trimToSize(-1);
        }
        this.delegate.close();
    }

    public final void dump(StringBuilder sb) {
        if (this.acquireCoroutineContext == null && this.acquireThrowable == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            CoroutineContext coroutineContext = this.acquireCoroutineContext;
            if (coroutineContext != null) {
                sb.append("\t\tCoroutine: " + coroutineContext);
                sb.append('\n');
            }
            Throwable th = this.acquireThrowable;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                Iterator it = CollectionsKt___CollectionsKt.drop(StringsKt__StringsKt.lines(ExceptionsKt__ExceptionsKt.stackTraceToString(th)), 1).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (this.preparedStatementCache != null) {
            sb.append("\t\tPrepared Statement Cache Size: " + this.preparedStatementCache.size());
            sb.append('\n');
        }
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public SelectClause2 getOnLock() {
        return this.lock.getOnLock();
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public boolean holdsLock(Object obj) {
        return this.lock.holdsLock(obj);
    }

    @Override // androidx.sqlite.SQLiteConnection
    public final boolean inTransaction() {
        return this.delegate.inTransaction();
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final boolean isLocked() {
        return this.lock.isLocked();
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public Object lock(Object obj, Continuation continuation) {
        return this.lock.lock(obj, continuation);
    }

    public final ConnectionWithLock markAcquired(CoroutineContext coroutineContext) {
        this.acquireCoroutineContext = coroutineContext;
        this.acquireThrowable = new Throwable();
        return this;
    }

    public final ConnectionWithLock markReleased() {
        this.acquireCoroutineContext = null;
        this.acquireThrowable = null;
        return this;
    }

    @Override // androidx.sqlite.SQLiteConnection
    public SQLiteStatement prepare(String str) {
        PreparedStatementCache preparedStatementCache = this.preparedStatementCache;
        if (preparedStatementCache == null) {
            return this.delegate.prepare(str);
        }
        Object obj = preparedStatementCache.get(str);
        obj.getClass();
        return new CachedStatement((SQLiteStatement) obj);
    }

    public String toString() {
        return this.delegate.toString();
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public boolean tryLock(Object obj) {
        return this.lock.tryLock(obj);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public void unlock(Object obj) {
        this.lock.unlock(obj);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PreparedStatementCache extends LruCache {
        public PreparedStatementCache(int i) {
            super(i);
        }

        @Override // androidx.collection.LruCache
        public SQLiteStatement create(String str) {
            return ConnectionWithLock.this.delegate.prepare(str);
        }

        @Override // androidx.collection.LruCache
        public void entryRemoved(boolean z, String str, SQLiteStatement sQLiteStatement, SQLiteStatement sQLiteStatement2) throws Exception {
            sQLiteStatement.close();
            super.entryRemoved(z, (Object) str, (Object) sQLiteStatement, (Object) sQLiteStatement2);
        }
    }
}
