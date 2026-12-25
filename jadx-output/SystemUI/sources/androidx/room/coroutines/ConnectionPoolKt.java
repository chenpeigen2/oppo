package androidx.room.coroutines;

import androidx.sqlite.SQLiteDriver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ConnectionPoolKt {
    public static final ConnectionPool newConnectionPool(SQLiteDriver sQLiteDriver, String str, int i, int i2, int i3) {
        return new ConnectionPoolImpl(sQLiteDriver, str, i, i2, i3);
    }

    public static final ConnectionPool newSingleConnectionPool(SQLiteDriver sQLiteDriver, String str, int i) {
        return new ConnectionPoolImpl(sQLiteDriver, str, i);
    }
}
