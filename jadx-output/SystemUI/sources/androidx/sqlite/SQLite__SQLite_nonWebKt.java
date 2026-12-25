package androidx.sqlite;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jdk7.AutoCloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class SQLite__SQLite_nonWebKt {
    public static final void execSQL(SQLiteConnection sQLiteConnection, String str) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            sQLiteStatementPrepare.step();
            AutoCloseableKt.closeFinally(sQLiteStatementPrepare, null);
        } finally {
        }
    }

    public static final Object executeSQL(SQLiteConnection sQLiteConnection, String str, Continuation continuation) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            sQLiteStatementPrepare.step();
            AutoCloseableKt.closeFinally(sQLiteStatementPrepare, null);
            return Unit.INSTANCE;
        } finally {
        }
    }

    public static final Object open(SQLiteDriver sQLiteDriver, String str, Continuation continuation) {
        return sQLiteDriver.open(str);
    }

    public static final Object prepare(SQLiteConnection sQLiteConnection, String str, Continuation continuation) {
        return sQLiteConnection.prepare(str);
    }

    public static final Object step(SQLiteStatement sQLiteStatement, Continuation continuation) {
        return Boxing.boxBoolean(sQLiteStatement.step());
    }
}
