package com.android.systemui.communal.data.db;

import androidx.room.AmbiguousColumnResolver;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CommunalWidgetDao_Impl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        SQLiteStatement sQLiteStatementPrepare;
        char c = 1;
        char c2 = 0;
        char c3 = 2;
        char c4 = 3;
        switch (this.$r8$classId) {
            case 0:
                sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("DELETE FROM communal_item_rank_table");
                try {
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.close();
                    return Unit.INSTANCE;
                } finally {
                }
            case 1:
                sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("DELETE FROM communal_widget_table");
                try {
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.close();
                    return Unit.INSTANCE;
                } finally {
                }
            case 2:
                sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * FROM communal_widget_table JOIN communal_item_rank_table ON communal_item_rank_table.uid = communal_widget_table.item_id ORDER BY communal_item_rank_table.rank ASC");
                try {
                    int[][] iArrResolve = AmbiguousColumnResolver.resolve(sQLiteStatementPrepare.getColumnNames(), new String[][]{new String[]{"uid", "rank"}, new String[]{"uid", "widget_id", "component_name", "item_id", "user_serial_number", "span_y", "span_y_new"}});
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (sQLiteStatementPrepare.step()) {
                        CommunalItemRank communalItemRank = new CommunalItemRank((int) sQLiteStatementPrepare.getLong(iArrResolve[0][1]), sQLiteStatementPrepare.getLong(iArrResolve[0][0]));
                        if (sQLiteStatementPrepare.isNull(iArrResolve[1][0]) && sQLiteStatementPrepare.isNull(iArrResolve[1][1]) && sQLiteStatementPrepare.isNull(iArrResolve[1][2]) && sQLiteStatementPrepare.isNull(iArrResolve[1][3]) && sQLiteStatementPrepare.isNull(iArrResolve[1][4]) && sQLiteStatementPrepare.isNull(iArrResolve[1][5]) && sQLiteStatementPrepare.isNull(iArrResolve[1][6])) {
                            throw new IllegalStateException("The column(s) of the map value object of type 'CommunalWidgetItem' are NULL but the map's value type argument expect it to be NON-NULL");
                        }
                        CommunalWidgetItem communalWidgetItem = new CommunalWidgetItem(sQLiteStatementPrepare.getLong(iArrResolve[1][0]), (int) sQLiteStatementPrepare.getLong(iArrResolve[1][1]), sQLiteStatementPrepare.getText(iArrResolve[1][2]), sQLiteStatementPrepare.getLong(iArrResolve[1][3]), (int) sQLiteStatementPrepare.getLong(iArrResolve[1][4]), (int) sQLiteStatementPrepare.getLong(iArrResolve[1][5]), (int) sQLiteStatementPrepare.getLong(iArrResolve[1][6]));
                        if (!linkedHashMap.containsKey(communalItemRank)) {
                            linkedHashMap.put(communalItemRank, communalWidgetItem);
                        }
                    }
                    return linkedHashMap;
                } finally {
                }
            default:
                sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * FROM communal_widget_table JOIN communal_item_rank_table ON communal_item_rank_table.uid = communal_widget_table.item_id ORDER BY communal_item_rank_table.rank ASC");
                try {
                    int[][] iArrResolve2 = AmbiguousColumnResolver.resolve(sQLiteStatementPrepare.getColumnNames(), new String[][]{new String[]{"uid", "rank"}, new String[]{"uid", "widget_id", "component_name", "item_id", "user_serial_number", "span_y", "span_y_new"}});
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    while (sQLiteStatementPrepare.step()) {
                        CommunalItemRank communalItemRank2 = new CommunalItemRank((int) sQLiteStatementPrepare.getLong(iArrResolve2[c2][c]), sQLiteStatementPrepare.getLong(iArrResolve2[c2][c2]));
                        if (sQLiteStatementPrepare.isNull(iArrResolve2[c][c2]) && sQLiteStatementPrepare.isNull(iArrResolve2[c][c]) && sQLiteStatementPrepare.isNull(iArrResolve2[c][c3]) && sQLiteStatementPrepare.isNull(iArrResolve2[c][c4]) && sQLiteStatementPrepare.isNull(iArrResolve2[c][4]) && sQLiteStatementPrepare.isNull(iArrResolve2[c][5]) && sQLiteStatementPrepare.isNull(iArrResolve2[c][6])) {
                            throw new IllegalStateException("The column(s) of the map value object of type 'CommunalWidgetItem' are NULL but the map's value type argument expect it to be NON-NULL");
                        }
                        char c5 = c;
                        char c6 = c2;
                        char c7 = c3;
                        char c8 = c4;
                        CommunalWidgetItem communalWidgetItem2 = new CommunalWidgetItem(sQLiteStatementPrepare.getLong(iArrResolve2[c][c2]), (int) sQLiteStatementPrepare.getLong(iArrResolve2[c][c]), sQLiteStatementPrepare.getText(iArrResolve2[c][c3]), sQLiteStatementPrepare.getLong(iArrResolve2[c][c4]), (int) sQLiteStatementPrepare.getLong(iArrResolve2[c][4]), (int) sQLiteStatementPrepare.getLong(iArrResolve2[c][5]), (int) sQLiteStatementPrepare.getLong(iArrResolve2[c5][6]));
                        if (!linkedHashMap2.containsKey(communalItemRank2)) {
                            linkedHashMap2.put(communalItemRank2, communalWidgetItem2);
                        }
                        c = c5;
                        c3 = c7;
                        c2 = c6;
                        c4 = c8;
                    }
                    return linkedHashMap2;
                } finally {
                }
        }
    }
}
