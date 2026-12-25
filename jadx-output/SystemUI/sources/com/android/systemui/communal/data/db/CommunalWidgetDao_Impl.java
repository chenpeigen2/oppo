package com.android.systemui.communal.data.db;

import android.content.ComponentName;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.android.systemui.communal.data.model.CommunalWidgetId;
import com.android.systemui.communal.nano.CommunalHubState;
import com.android.systemui.communal.shared.model.SpanValue;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalWidgetDao_Impl implements CommunalWidgetDao {
    public static final Companion Companion = new Companion();
    private final RoomDatabase __db;
    private final EntityDeleteOrUpdateAdapter __deleteAdapterOfCommunalWidgetItem;
    private final EntityDeleteOrUpdateAdapter __updateAdapterOfCommunalWidgetItem;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final List<KClass> getRequiredConverters() {
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public static Unit $r8$lambda$0D_SrnVAICqeiSkSB2qxko2hvZI(CommunalWidgetDao_Impl communalWidgetDao_Impl, int i, SpanValue spanValue, Map map) {
        super.resizeWidget(i, spanValue, map);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$EIG6S8vCD9GfE_lUrZzu7ingRso(CommunalWidgetDao_Impl communalWidgetDao_Impl, Map map) {
        super.updateWidgetOrder(map);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$HEN7P2SzoXJ75RoG99cgSjesDU0(CommunalWidgetDao_Impl communalWidgetDao_Impl, CommunalHubState communalHubState) {
        super.restoreCommunalHubState(communalHubState);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$UX86DzlT0iGjTWHjdALOcNzBtAE(CommunalWidgetDao_Impl communalWidgetDao_Impl, CommunalWidgetItem communalWidgetItem, SQLiteConnection sQLiteConnection) {
        communalWidgetDao_Impl.__updateAdapterOfCommunalWidgetItem.handle(sQLiteConnection, communalWidgetItem);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$YvtKfsBAHeC4bD7pDFMRNi5M1IY(CommunalWidgetDao_Impl communalWidgetDao_Impl, CommunalWidgetItem[] communalWidgetItemArr, SQLiteConnection sQLiteConnection) {
        communalWidgetDao_Impl.__deleteAdapterOfCommunalWidgetItem.handleMultiple(sQLiteConnection, communalWidgetItemArr);
        return Unit.INSTANCE;
    }

    public CommunalWidgetDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        final int i = 0;
        this.__deleteAdapterOfCommunalWidgetItem = new EntityDeleteOrUpdateAdapter() { // from class: com.android.systemui.communal.data.db.CommunalWidgetDao_Impl.1
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public final void bind(SQLiteStatement sQLiteStatement, Object obj) {
                switch (i) {
                    case 0:
                        sQLiteStatement.bindLong(1, ((CommunalWidgetItem) obj).getUid());
                        break;
                    default:
                        CommunalWidgetItem communalWidgetItem = (CommunalWidgetItem) obj;
                        sQLiteStatement.bindLong(1, communalWidgetItem.getUid());
                        sQLiteStatement.bindLong(2, communalWidgetItem.m5579getWidgetIdtEVnVg());
                        sQLiteStatement.bindText(3, communalWidgetItem.getComponentName());
                        sQLiteStatement.bindLong(4, communalWidgetItem.getItemId());
                        sQLiteStatement.bindLong(5, communalWidgetItem.getUserSerialNumber());
                        sQLiteStatement.bindLong(6, communalWidgetItem.getSpanY());
                        sQLiteStatement.bindLong(7, communalWidgetItem.getSpanYNew());
                        sQLiteStatement.bindLong(8, communalWidgetItem.getUid());
                        break;
                }
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public final String createQuery() {
                switch (i) {
                    case 0:
                        return "DELETE FROM `communal_widget_table` WHERE `uid` = ?";
                    default:
                        return "UPDATE OR ABORT `communal_widget_table` SET `uid` = ?,`widget_id` = ?,`component_name` = ?,`item_id` = ?,`user_serial_number` = ?,`span_y` = ?,`span_y_new` = ? WHERE `uid` = ?";
                }
            }
        };
        final int i2 = 1;
        this.__updateAdapterOfCommunalWidgetItem = new EntityDeleteOrUpdateAdapter() { // from class: com.android.systemui.communal.data.db.CommunalWidgetDao_Impl.1
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public final void bind(SQLiteStatement sQLiteStatement, Object obj) {
                switch (i2) {
                    case 0:
                        sQLiteStatement.bindLong(1, ((CommunalWidgetItem) obj).getUid());
                        break;
                    default:
                        CommunalWidgetItem communalWidgetItem = (CommunalWidgetItem) obj;
                        sQLiteStatement.bindLong(1, communalWidgetItem.getUid());
                        sQLiteStatement.bindLong(2, communalWidgetItem.m5579getWidgetIdtEVnVg());
                        sQLiteStatement.bindText(3, communalWidgetItem.getComponentName());
                        sQLiteStatement.bindLong(4, communalWidgetItem.getItemId());
                        sQLiteStatement.bindLong(5, communalWidgetItem.getUserSerialNumber());
                        sQLiteStatement.bindLong(6, communalWidgetItem.getSpanY());
                        sQLiteStatement.bindLong(7, communalWidgetItem.getSpanYNew());
                        sQLiteStatement.bindLong(8, communalWidgetItem.getUid());
                        break;
                }
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public final String createQuery() {
                switch (i2) {
                    case 0:
                        return "DELETE FROM `communal_widget_table` WHERE `uid` = ?";
                    default:
                        return "UPDATE OR ABORT `communal_widget_table` SET `uid` = ?,`widget_id` = ?,`component_name` = ?,`item_id` = ?,`user_serial_number` = ?,`span_y` = ?,`span_y_new` = ? WHERE `uid` = ?";
                }
            }
        };
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    /* renamed from: addWidget-wc2mQCs */
    public long mo5570addWidgetwc2mQCs(CommunalWidgetId communalWidgetId, ComponentName componentName, Integer num, int i, SpanValue spanValue) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda7 communalWidgetDao_Impl$$ExternalSyntheticLambda7 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda7(1);
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$0 = this;
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$1 = communalWidgetId;
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$2 = componentName;
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$3 = num;
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$4 = i;
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$5 = spanValue;
        VarHandle.storeStoreFence();
        return ((Number) DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda7)).longValue();
    }

    public final void clearCommunalItemRankTable() {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda2 communalWidgetDao_Impl$$ExternalSyntheticLambda2 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda2(0);
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda2);
    }

    public final void clearCommunalWidgetsTable() {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda2 communalWidgetDao_Impl$$ExternalSyntheticLambda2 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda2(1);
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda2);
    }

    public final void deleteItemRankById(long j) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda17 communalWidgetDao_Impl$$ExternalSyntheticLambda17 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda17();
        communalWidgetDao_Impl$$ExternalSyntheticLambda17.f$1 = j;
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda17);
    }

    /* renamed from: deleteWidgetById-qNBbaOQ, reason: not valid java name */
    public final boolean m5575deleteWidgetByIdqNBbaOQ(int i) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda6 communalWidgetDao_Impl$$ExternalSyntheticLambda6 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda6(1);
        communalWidgetDao_Impl$$ExternalSyntheticLambda6.f$0 = this;
        communalWidgetDao_Impl$$ExternalSyntheticLambda6.f$1 = i;
        VarHandle.storeStoreFence();
        return ((Boolean) DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda6)).booleanValue();
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    public void deleteWidgets(CommunalWidgetItem... communalWidgetItemArr) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda0 communalWidgetDao_Impl$$ExternalSyntheticLambda0 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda0(1);
        communalWidgetDao_Impl$$ExternalSyntheticLambda0.f$0 = this;
        communalWidgetDao_Impl$$ExternalSyntheticLambda0.f$1 = communalWidgetItemArr;
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    /* renamed from: getWidgetByIdNow-qNBbaOQ */
    public CommunalWidgetItem mo5572getWidgetByIdNowqNBbaOQ(int i) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda5 communalWidgetDao_Impl$$ExternalSyntheticLambda5 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda5(1);
        communalWidgetDao_Impl$$ExternalSyntheticLambda5.f$1 = i;
        VarHandle.storeStoreFence();
        return (CommunalWidgetItem) DBUtil.performBlocking(roomDatabase, true, false, communalWidgetDao_Impl$$ExternalSyntheticLambda5);
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    public Flow getWidgets() {
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda2 communalWidgetDao_Impl$$ExternalSyntheticLambda2 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda2(3);
        VarHandle.storeStoreFence();
        return FlowUtil.createFlow(this.__db, false, new String[]{"communal_widget_table", "communal_item_rank_table"}, communalWidgetDao_Impl$$ExternalSyntheticLambda2);
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    public Map<CommunalItemRank, CommunalWidgetItem> getWidgetsNow() {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda2 communalWidgetDao_Impl$$ExternalSyntheticLambda2 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda2(2);
        VarHandle.storeStoreFence();
        return (Map) DBUtil.performBlocking(roomDatabase, true, false, communalWidgetDao_Impl$$ExternalSyntheticLambda2);
    }

    public final long insertItemRank(int i) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda5 communalWidgetDao_Impl$$ExternalSyntheticLambda5 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda5(0);
        communalWidgetDao_Impl$$ExternalSyntheticLambda5.f$1 = i;
        VarHandle.storeStoreFence();
        return ((Number) DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda5)).longValue();
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    /* renamed from: insertWidget-lVsBIXI */
    public long mo5573insertWidgetlVsBIXI(int i, String str, long j, int i2, int i3, int i4) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda11 communalWidgetDao_Impl$$ExternalSyntheticLambda11 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda11();
        communalWidgetDao_Impl$$ExternalSyntheticLambda11.f$1 = i;
        communalWidgetDao_Impl$$ExternalSyntheticLambda11.f$2 = str;
        communalWidgetDao_Impl$$ExternalSyntheticLambda11.f$3 = j;
        communalWidgetDao_Impl$$ExternalSyntheticLambda11.f$4 = i2;
        communalWidgetDao_Impl$$ExternalSyntheticLambda11.f$5 = i3;
        communalWidgetDao_Impl$$ExternalSyntheticLambda11.f$6 = i4;
        VarHandle.storeStoreFence();
        return ((Number) DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda11)).longValue();
    }

    /* renamed from: removeAllWidgetsById-qNBbaOQ, reason: not valid java name */
    public final void m5576removeAllWidgetsByIdqNBbaOQ(int i) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda6 communalWidgetDao_Impl$$ExternalSyntheticLambda6 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda6(0);
        communalWidgetDao_Impl$$ExternalSyntheticLambda6.f$0 = this;
        communalWidgetDao_Impl$$ExternalSyntheticLambda6.f$1 = i;
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda6);
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    public void resizeWidget(int i, SpanValue spanValue, Map<Integer, Integer> map) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda15 communalWidgetDao_Impl$$ExternalSyntheticLambda15 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda15();
        communalWidgetDao_Impl$$ExternalSyntheticLambda15.f$0 = this;
        communalWidgetDao_Impl$$ExternalSyntheticLambda15.f$1 = i;
        communalWidgetDao_Impl$$ExternalSyntheticLambda15.f$2 = spanValue;
        communalWidgetDao_Impl$$ExternalSyntheticLambda15.f$3 = map;
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda15);
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    public void restoreCommunalHubState(CommunalHubState communalHubState) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda0 communalWidgetDao_Impl$$ExternalSyntheticLambda0 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda0(0);
        communalWidgetDao_Impl$$ExternalSyntheticLambda0.f$0 = this;
        communalWidgetDao_Impl$$ExternalSyntheticLambda0.f$1 = communalHubState;
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda0);
    }

    public final void updateItemRank(int i, long j) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda13 communalWidgetDao_Impl$$ExternalSyntheticLambda13 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda13();
        communalWidgetDao_Impl$$ExternalSyntheticLambda13.f$1 = i;
        communalWidgetDao_Impl$$ExternalSyntheticLambda13.f$2 = j;
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda13);
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    public void updateWidget(CommunalWidgetItem communalWidgetItem) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda0 communalWidgetDao_Impl$$ExternalSyntheticLambda0 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda0(2);
        communalWidgetDao_Impl$$ExternalSyntheticLambda0.f$0 = this;
        communalWidgetDao_Impl$$ExternalSyntheticLambda0.f$1 = communalWidgetItem;
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    public void updateWidgetOrder(Map<Integer, Integer> map) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda0 communalWidgetDao_Impl$$ExternalSyntheticLambda0 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda0(3);
        communalWidgetDao_Impl$$ExternalSyntheticLambda0.f$0 = this;
        communalWidgetDao_Impl$$ExternalSyntheticLambda0.f$1 = map;
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.communal.data.db.CommunalWidgetDao
    /* renamed from: addWidget-wc2mQCs */
    public long mo5571addWidgetwc2mQCs(CommunalWidgetId communalWidgetId, String str, Integer num, int i, SpanValue spanValue) {
        RoomDatabase roomDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda7 communalWidgetDao_Impl$$ExternalSyntheticLambda7 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda7(0);
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$0 = this;
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$1 = communalWidgetId;
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$2 = str;
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$3 = num;
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$4 = i;
        communalWidgetDao_Impl$$ExternalSyntheticLambda7.f$5 = spanValue;
        VarHandle.storeStoreFence();
        return ((Number) DBUtil.performBlocking(roomDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda7)).longValue();
    }
}
