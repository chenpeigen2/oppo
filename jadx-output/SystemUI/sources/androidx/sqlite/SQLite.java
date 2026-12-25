package androidx.sqlite;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public abstract class SQLite {
    public static final void execSQL(SQLiteConnection sQLiteConnection, String str) {
        SQLite__SQLite_nonWebKt.execSQL(sQLiteConnection, str);
    }

    public static final Object executeSQL(SQLiteConnection sQLiteConnection, String str, Continuation continuation) {
        return SQLite__SQLite_nonWebKt.executeSQL(sQLiteConnection, str, continuation);
    }

    public static final Object open(SQLiteDriver sQLiteDriver, String str, Continuation continuation) {
        return SQLite__SQLite_nonWebKt.open(sQLiteDriver, str, continuation);
    }

    public static final Object prepare(SQLiteConnection sQLiteConnection, String str, Continuation continuation) {
        return SQLite__SQLite_nonWebKt.prepare(sQLiteConnection, str, continuation);
    }

    public static final Object step(SQLiteStatement sQLiteStatement, Continuation continuation) {
        return SQLite__SQLite_nonWebKt.step(sQLiteStatement, continuation);
    }

    public static final Void throwSQLiteException(int i, String str) {
        return SQLite__SQLiteKt.throwSQLiteException(i, str);
    }
}
