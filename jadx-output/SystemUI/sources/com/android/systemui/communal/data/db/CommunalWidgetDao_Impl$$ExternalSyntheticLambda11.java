package com.android.systemui.communal.data.db;

import androidx.room.util.SQLiteConnectionUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda11 implements Function1 {
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i = this.f$1;
        String str = this.f$2;
        long j = this.f$3;
        int i2 = this.f$4;
        int i3 = this.f$5;
        int i4 = this.f$6;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("INSERT INTO communal_widget_table(widget_id, component_name, item_id, user_serial_number, span_y, span_y_new) VALUES(?, ?, ?, ?, ?, ?)");
        try {
            sQLiteStatementPrepare.bindLong(1, i);
            sQLiteStatementPrepare.bindText(2, str);
            sQLiteStatementPrepare.bindLong(3, j);
            sQLiteStatementPrepare.bindLong(4, i2);
            sQLiteStatementPrepare.bindLong(5, i3);
            sQLiteStatementPrepare.bindLong(6, i4);
            sQLiteStatementPrepare.step();
            long lastInsertedRowId = SQLiteConnectionUtil.getLastInsertedRowId(sQLiteConnection);
            sQLiteStatementPrepare.close();
            return Long.valueOf(lastInsertedRowId);
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }
}
