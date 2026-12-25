package com.android.systemui.communal.data.db;

import android.content.Context;
import android.database.Cursor;
import android.os.Process;
import android.util.Log;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.android.systemui.R;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import com.android.systemui.communal.shared.model.SpanValue;
import com.android.systemui.communal.shared.model.SpanValueKt;
import java.lang.invoke.VarHandle;
import kotlin.io.CloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CommunalDatabase extends RoomDatabase {
    public static final Companion Companion = new Companion();
    private static final Migration MIGRATION_1_2;
    private static final Migration MIGRATION_2_3;
    private static final Migration MIGRATION_3_4;
    private static final Migration MIGRATION_4_5;
    private static final Migration MIGRATION_5_6;
    private static final String TAG = "CommunalDatabase";
    private static CommunalDatabase instance;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getMIGRATION_1_2$annotations() {
        }

        public static /* synthetic */ void getMIGRATION_2_3$annotations() {
        }

        public static /* synthetic */ void getMIGRATION_3_4$annotations() {
        }

        public static /* synthetic */ void getMIGRATION_4_5$annotations() {
        }

        public static /* synthetic */ void getMIGRATION_5_6$annotations() {
        }

        public final CommunalDatabase getInstance(Context context, RoomDatabase.Callback callback) {
            new GlanceableHubMultiUserHelperImpl(Process.myUserHandle()).assertNotInHeadlessSystemUser();
            if (CommunalDatabase.instance == null) {
                RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context, CommunalDatabase.class, context.getResources().getString(R.string.config_communalDatabase));
                Companion companion = CommunalDatabase.Companion;
                builderDatabaseBuilder.addMigrations(companion.getMIGRATION_1_2(), companion.getMIGRATION_2_3(), companion.getMIGRATION_3_4(), companion.getMIGRATION_4_5(), companion.getMIGRATION_5_6());
                builderDatabaseBuilder.fallbackToDestructiveMigration(true);
                if (callback != null) {
                    builderDatabaseBuilder.addCallback(callback);
                }
                CommunalDatabase.instance = (CommunalDatabase) builderDatabaseBuilder.build();
            }
            CommunalDatabase communalDatabase = CommunalDatabase.instance;
            communalDatabase.getClass();
            return communalDatabase;
        }

        public final Migration getMIGRATION_1_2() {
            return CommunalDatabase.MIGRATION_1_2;
        }

        public final Migration getMIGRATION_2_3() {
            return CommunalDatabase.MIGRATION_2_3;
        }

        public final Migration getMIGRATION_3_4() {
            return CommunalDatabase.MIGRATION_3_4;
        }

        public final Migration getMIGRATION_4_5() {
            return CommunalDatabase.MIGRATION_4_5;
        }

        public final Migration getMIGRATION_5_6() {
            return CommunalDatabase.MIGRATION_5_6;
        }

        public final void setInstance(CommunalDatabase communalDatabase) {
            CommunalDatabase.instance = communalDatabase;
        }
    }

    static {
        final int i = 0;
        final int i2 = 1;
        final int i3 = 2;
        MIGRATION_1_2 = new Migration(i2, i3) { // from class: com.android.systemui.communal.data.db.CommunalDatabase$Companion$MIGRATION_1_2$1
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                Cursor cursorQuery;
                switch (i) {
                    case 0:
                        Log.i("CommunalDatabase", "Migrating from version 1 to 2");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN user_serial_number INTEGER NOT NULL DEFAULT -1");
                        return;
                    case 1:
                        Log.i("CommunalDatabase", "Migrating from version 2 to 3");
                        supportSQLiteDatabase.execSQL("UPDATE communal_item_rank_table SET rank = (SELECT MAX(rank) FROM communal_item_rank_table) - rank");
                        return;
                    case 2:
                        Log.i("CommunalDatabase", "Migrating from version 3 to 4");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN span_y INTEGER NOT NULL DEFAULT 3");
                        return;
                    case 3:
                        Log.i("CommunalDatabase", "Migrating from version 4 to 5");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN span_y_new INTEGER NOT NULL DEFAULT 1");
                        cursorQuery = supportSQLiteDatabase.query("SELECT item_id, span_y FROM communal_widget_table");
                        while (cursorQuery.moveToNext()) {
                            try {
                                int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("item_id"));
                                int i5 = cursorQuery.getInt(cursorQuery.getColumnIndex("span_y"));
                                SpanValue.Fixed fixed = new SpanValue.Fixed();
                                fixed.value = i5;
                                VarHandle.storeStoreFence();
                                supportSQLiteDatabase.execSQL("UPDATE communal_widget_table SET span_y_new = " + SpanValueKt.toResponsive(fixed) + " WHERE item_id = " + i4);
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        return;
                    default:
                        Log.i("CommunalDatabase", "Migrating from version 5 to 6");
                        cursorQuery = supportSQLiteDatabase.query("SELECT item_id, widget_id FROM communal_widget_table WHERE widget_id IN (SELECT widget_id FROM communal_widget_table GROUP BY widget_id HAVING COUNT(widget_id) > 1)");
                        while (cursorQuery.moveToNext()) {
                            try {
                                int i6 = cursorQuery.getInt(cursorQuery.getColumnIndex("item_id"));
                                supportSQLiteDatabase.execSQL("DELETE FROM communal_widget_table WHERE item_id = " + i6);
                                supportSQLiteDatabase.execSQL("DELETE FROM communal_item_rank_table WHERE uid = " + i6);
                            } finally {
                            }
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        supportSQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `widget_id_index` ON `communal_widget_table` (`widget_id`)");
                        return;
                }
            }
        };
        final int i4 = 1;
        final int i5 = 3;
        MIGRATION_2_3 = new Migration(i3, i5) { // from class: com.android.systemui.communal.data.db.CommunalDatabase$Companion$MIGRATION_1_2$1
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                Cursor cursorQuery;
                switch (i4) {
                    case 0:
                        Log.i("CommunalDatabase", "Migrating from version 1 to 2");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN user_serial_number INTEGER NOT NULL DEFAULT -1");
                        return;
                    case 1:
                        Log.i("CommunalDatabase", "Migrating from version 2 to 3");
                        supportSQLiteDatabase.execSQL("UPDATE communal_item_rank_table SET rank = (SELECT MAX(rank) FROM communal_item_rank_table) - rank");
                        return;
                    case 2:
                        Log.i("CommunalDatabase", "Migrating from version 3 to 4");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN span_y INTEGER NOT NULL DEFAULT 3");
                        return;
                    case 3:
                        Log.i("CommunalDatabase", "Migrating from version 4 to 5");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN span_y_new INTEGER NOT NULL DEFAULT 1");
                        cursorQuery = supportSQLiteDatabase.query("SELECT item_id, span_y FROM communal_widget_table");
                        while (cursorQuery.moveToNext()) {
                            try {
                                int i42 = cursorQuery.getInt(cursorQuery.getColumnIndex("item_id"));
                                int i52 = cursorQuery.getInt(cursorQuery.getColumnIndex("span_y"));
                                SpanValue.Fixed fixed = new SpanValue.Fixed();
                                fixed.value = i52;
                                VarHandle.storeStoreFence();
                                supportSQLiteDatabase.execSQL("UPDATE communal_widget_table SET span_y_new = " + SpanValueKt.toResponsive(fixed) + " WHERE item_id = " + i42);
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        return;
                    default:
                        Log.i("CommunalDatabase", "Migrating from version 5 to 6");
                        cursorQuery = supportSQLiteDatabase.query("SELECT item_id, widget_id FROM communal_widget_table WHERE widget_id IN (SELECT widget_id FROM communal_widget_table GROUP BY widget_id HAVING COUNT(widget_id) > 1)");
                        while (cursorQuery.moveToNext()) {
                            try {
                                int i6 = cursorQuery.getInt(cursorQuery.getColumnIndex("item_id"));
                                supportSQLiteDatabase.execSQL("DELETE FROM communal_widget_table WHERE item_id = " + i6);
                                supportSQLiteDatabase.execSQL("DELETE FROM communal_item_rank_table WHERE uid = " + i6);
                            } finally {
                            }
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        supportSQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `widget_id_index` ON `communal_widget_table` (`widget_id`)");
                        return;
                }
            }
        };
        final int i6 = 2;
        final int i7 = 4;
        MIGRATION_3_4 = new Migration(i5, i7) { // from class: com.android.systemui.communal.data.db.CommunalDatabase$Companion$MIGRATION_1_2$1
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                Cursor cursorQuery;
                switch (i6) {
                    case 0:
                        Log.i("CommunalDatabase", "Migrating from version 1 to 2");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN user_serial_number INTEGER NOT NULL DEFAULT -1");
                        return;
                    case 1:
                        Log.i("CommunalDatabase", "Migrating from version 2 to 3");
                        supportSQLiteDatabase.execSQL("UPDATE communal_item_rank_table SET rank = (SELECT MAX(rank) FROM communal_item_rank_table) - rank");
                        return;
                    case 2:
                        Log.i("CommunalDatabase", "Migrating from version 3 to 4");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN span_y INTEGER NOT NULL DEFAULT 3");
                        return;
                    case 3:
                        Log.i("CommunalDatabase", "Migrating from version 4 to 5");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN span_y_new INTEGER NOT NULL DEFAULT 1");
                        cursorQuery = supportSQLiteDatabase.query("SELECT item_id, span_y FROM communal_widget_table");
                        while (cursorQuery.moveToNext()) {
                            try {
                                int i42 = cursorQuery.getInt(cursorQuery.getColumnIndex("item_id"));
                                int i52 = cursorQuery.getInt(cursorQuery.getColumnIndex("span_y"));
                                SpanValue.Fixed fixed = new SpanValue.Fixed();
                                fixed.value = i52;
                                VarHandle.storeStoreFence();
                                supportSQLiteDatabase.execSQL("UPDATE communal_widget_table SET span_y_new = " + SpanValueKt.toResponsive(fixed) + " WHERE item_id = " + i42);
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        return;
                    default:
                        Log.i("CommunalDatabase", "Migrating from version 5 to 6");
                        cursorQuery = supportSQLiteDatabase.query("SELECT item_id, widget_id FROM communal_widget_table WHERE widget_id IN (SELECT widget_id FROM communal_widget_table GROUP BY widget_id HAVING COUNT(widget_id) > 1)");
                        while (cursorQuery.moveToNext()) {
                            try {
                                int i62 = cursorQuery.getInt(cursorQuery.getColumnIndex("item_id"));
                                supportSQLiteDatabase.execSQL("DELETE FROM communal_widget_table WHERE item_id = " + i62);
                                supportSQLiteDatabase.execSQL("DELETE FROM communal_item_rank_table WHERE uid = " + i62);
                            } finally {
                            }
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        supportSQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `widget_id_index` ON `communal_widget_table` (`widget_id`)");
                        return;
                }
            }
        };
        final int i8 = 3;
        final int i9 = 5;
        MIGRATION_4_5 = new Migration(i7, i9) { // from class: com.android.systemui.communal.data.db.CommunalDatabase$Companion$MIGRATION_1_2$1
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                Cursor cursorQuery;
                switch (i8) {
                    case 0:
                        Log.i("CommunalDatabase", "Migrating from version 1 to 2");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN user_serial_number INTEGER NOT NULL DEFAULT -1");
                        return;
                    case 1:
                        Log.i("CommunalDatabase", "Migrating from version 2 to 3");
                        supportSQLiteDatabase.execSQL("UPDATE communal_item_rank_table SET rank = (SELECT MAX(rank) FROM communal_item_rank_table) - rank");
                        return;
                    case 2:
                        Log.i("CommunalDatabase", "Migrating from version 3 to 4");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN span_y INTEGER NOT NULL DEFAULT 3");
                        return;
                    case 3:
                        Log.i("CommunalDatabase", "Migrating from version 4 to 5");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN span_y_new INTEGER NOT NULL DEFAULT 1");
                        cursorQuery = supportSQLiteDatabase.query("SELECT item_id, span_y FROM communal_widget_table");
                        while (cursorQuery.moveToNext()) {
                            try {
                                int i42 = cursorQuery.getInt(cursorQuery.getColumnIndex("item_id"));
                                int i52 = cursorQuery.getInt(cursorQuery.getColumnIndex("span_y"));
                                SpanValue.Fixed fixed = new SpanValue.Fixed();
                                fixed.value = i52;
                                VarHandle.storeStoreFence();
                                supportSQLiteDatabase.execSQL("UPDATE communal_widget_table SET span_y_new = " + SpanValueKt.toResponsive(fixed) + " WHERE item_id = " + i42);
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        return;
                    default:
                        Log.i("CommunalDatabase", "Migrating from version 5 to 6");
                        cursorQuery = supportSQLiteDatabase.query("SELECT item_id, widget_id FROM communal_widget_table WHERE widget_id IN (SELECT widget_id FROM communal_widget_table GROUP BY widget_id HAVING COUNT(widget_id) > 1)");
                        while (cursorQuery.moveToNext()) {
                            try {
                                int i62 = cursorQuery.getInt(cursorQuery.getColumnIndex("item_id"));
                                supportSQLiteDatabase.execSQL("DELETE FROM communal_widget_table WHERE item_id = " + i62);
                                supportSQLiteDatabase.execSQL("DELETE FROM communal_item_rank_table WHERE uid = " + i62);
                            } finally {
                            }
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        supportSQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `widget_id_index` ON `communal_widget_table` (`widget_id`)");
                        return;
                }
            }
        };
        final int i10 = 6;
        MIGRATION_5_6 = new Migration(i9, i10) { // from class: com.android.systemui.communal.data.db.CommunalDatabase$Companion$MIGRATION_1_2$1
            @Override // androidx.room.migration.Migration
            public final void migrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                Cursor cursorQuery;
                switch (i7) {
                    case 0:
                        Log.i("CommunalDatabase", "Migrating from version 1 to 2");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN user_serial_number INTEGER NOT NULL DEFAULT -1");
                        return;
                    case 1:
                        Log.i("CommunalDatabase", "Migrating from version 2 to 3");
                        supportSQLiteDatabase.execSQL("UPDATE communal_item_rank_table SET rank = (SELECT MAX(rank) FROM communal_item_rank_table) - rank");
                        return;
                    case 2:
                        Log.i("CommunalDatabase", "Migrating from version 3 to 4");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN span_y INTEGER NOT NULL DEFAULT 3");
                        return;
                    case 3:
                        Log.i("CommunalDatabase", "Migrating from version 4 to 5");
                        supportSQLiteDatabase.execSQL("ALTER TABLE communal_widget_table ADD COLUMN span_y_new INTEGER NOT NULL DEFAULT 1");
                        cursorQuery = supportSQLiteDatabase.query("SELECT item_id, span_y FROM communal_widget_table");
                        while (cursorQuery.moveToNext()) {
                            try {
                                int i42 = cursorQuery.getInt(cursorQuery.getColumnIndex("item_id"));
                                int i52 = cursorQuery.getInt(cursorQuery.getColumnIndex("span_y"));
                                SpanValue.Fixed fixed = new SpanValue.Fixed();
                                fixed.value = i52;
                                VarHandle.storeStoreFence();
                                supportSQLiteDatabase.execSQL("UPDATE communal_widget_table SET span_y_new = " + SpanValueKt.toResponsive(fixed) + " WHERE item_id = " + i42);
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        return;
                    default:
                        Log.i("CommunalDatabase", "Migrating from version 5 to 6");
                        cursorQuery = supportSQLiteDatabase.query("SELECT item_id, widget_id FROM communal_widget_table WHERE widget_id IN (SELECT widget_id FROM communal_widget_table GROUP BY widget_id HAVING COUNT(widget_id) > 1)");
                        while (cursorQuery.moveToNext()) {
                            try {
                                int i62 = cursorQuery.getInt(cursorQuery.getColumnIndex("item_id"));
                                supportSQLiteDatabase.execSQL("DELETE FROM communal_widget_table WHERE item_id = " + i62);
                                supportSQLiteDatabase.execSQL("DELETE FROM communal_item_rank_table WHERE uid = " + i62);
                            } finally {
                            }
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        supportSQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `widget_id_index` ON `communal_widget_table` (`widget_id`)");
                        return;
                }
            }
        };
    }

    public abstract CommunalWidgetDao communalWidgetDao();
}
