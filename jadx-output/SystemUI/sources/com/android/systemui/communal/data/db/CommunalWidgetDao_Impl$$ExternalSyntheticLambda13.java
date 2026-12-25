package com.android.systemui.communal.data.db;

import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda13 implements Function1 {
    public /* synthetic */ int f$1;
    public /* synthetic */ long f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i = this.f$1;
        long j = this.f$2;
        SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("UPDATE communal_item_rank_table SET rank = ? WHERE uid = ?");
        try {
            sQLiteStatementPrepare.bindLong(1, i);
            sQLiteStatementPrepare.bindLong(2, j);
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }
}
