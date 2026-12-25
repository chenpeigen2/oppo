package androidx.sqlite;

import android.database.SQLException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract /* synthetic */ class SQLite__SQLiteKt {
    public static final Void throwSQLiteException(int i, String str) {
        StringBuilder sb = new StringBuilder();
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(i, "Error code: ", sb);
        if (str != null) {
            sb.append(", message: ".concat(str));
        }
        throw new SQLException(sb.toString());
    }
}
