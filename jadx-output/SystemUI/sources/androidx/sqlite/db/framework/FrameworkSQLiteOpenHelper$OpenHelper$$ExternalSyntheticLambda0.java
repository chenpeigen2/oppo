package androidx.sqlite.db.framework;

import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FrameworkSQLiteOpenHelper$OpenHelper$$ExternalSyntheticLambda0 implements DatabaseErrorHandler {
    public /* synthetic */ SupportSQLiteOpenHelper.Callback f$0;
    public /* synthetic */ FrameworkSQLiteOpenHelper.DBRefHolder f$1;

    @Override // android.database.DatabaseErrorHandler
    public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
        SupportSQLiteOpenHelper.Callback callback = this.f$0;
        FrameworkSQLiteOpenHelper.DBRefHolder dBRefHolder = this.f$1;
        FrameworkSQLiteOpenHelper.OpenHelper.Companion companion = FrameworkSQLiteOpenHelper.OpenHelper.Companion;
        sQLiteDatabase.getClass();
        callback.onCorruption(companion.getWrappedDb(dBRefHolder, sQLiteDatabase));
    }
}
