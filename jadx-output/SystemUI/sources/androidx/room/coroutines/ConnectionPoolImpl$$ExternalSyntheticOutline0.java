package androidx.room.coroutines;

import androidx.sqlite.SQLite;
import kotlin.KotlinNothingValueException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract /* synthetic */ class ConnectionPoolImpl$$ExternalSyntheticOutline0 {
    public static KotlinNothingValueException m(int i, String str) {
        SQLite.throwSQLiteException(i, str);
        return new KotlinNothingValueException();
    }
}
