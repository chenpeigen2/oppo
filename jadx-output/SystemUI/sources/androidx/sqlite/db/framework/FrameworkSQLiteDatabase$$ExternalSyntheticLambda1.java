package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FrameworkSQLiteDatabase$$ExternalSyntheticLambda1 implements Function4 {
    public /* synthetic */ SupportSQLiteQuery f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SupportSQLiteQuery supportSQLiteQuery = this.f$0;
        SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
        int i = FrameworkSQLiteDatabase.$r8$clinit;
        sQLiteQuery.getClass();
        supportSQLiteQuery.bindTo(new FrameworkSQLiteProgram(sQLiteQuery));
        return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
    }
}
