package androidx.room.coroutines;

import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ConnectionPoolImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SQLiteDriver f$0;
    public /* synthetic */ String f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                SQLiteConnection sQLiteConnectionOpen = this.f$0.open(this.f$1);
                SQLite.execSQL(sQLiteConnectionOpen, "PRAGMA query_only = 1");
                break;
        }
        return this.f$0.open(this.f$1);
    }
}
