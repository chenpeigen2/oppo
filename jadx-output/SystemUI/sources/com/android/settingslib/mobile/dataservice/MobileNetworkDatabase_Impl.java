package com.android.settingslib.mobile.dataservice;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MobileNetworkDatabase_Impl extends MobileNetworkDatabase {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.mobile.dataservice.MobileNetworkDatabase_Impl$1, reason: invalid class name */
    public final class AnonymousClass1 extends RoomOpenHelper.Delegate {
        public /* synthetic */ MobileNetworkDatabase_Impl this$0;

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `subscriptionInfo` (`sudId` TEXT NOT NULL, `simSlotIndex` INTEGER NOT NULL, `isEmbedded` INTEGER NOT NULL, `isOpportunistic` INTEGER NOT NULL, `uniqueName` TEXT, `isSubscriptionVisible` INTEGER NOT NULL, `isDefaultSubscriptionSelection` INTEGER NOT NULL, `isValidSubscription` INTEGER NOT NULL, `isActiveSubscription` INTEGER NOT NULL, PRIMARY KEY(`sudId`))");
            supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_subscriptionInfo_sudId` ON `subscriptionInfo` (`sudId`)");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `MobileNetworkInfo` (`subId` TEXT NOT NULL, `isMobileDataEnabled` INTEGER NOT NULL, PRIMARY KEY(`subId`))");
            supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_MobileNetworkInfo_subId` ON `MobileNetworkInfo` (`subId`)");
            supportSQLiteDatabase.execSQL(RoomMasterTable.CREATE_QUERY);
            supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c4b8b3a0a8ec44684d55f07bbe0fbdb5')");
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `subscriptionInfo`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `MobileNetworkInfo`");
            MobileNetworkDatabase_Impl mobileNetworkDatabase_Impl = this.this$0;
            if (((RoomDatabase) mobileNetworkDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) mobileNetworkDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) mobileNetworkDatabase_Impl).mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            MobileNetworkDatabase_Impl mobileNetworkDatabase_Impl = this.this$0;
            if (((RoomDatabase) mobileNetworkDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) mobileNetworkDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) mobileNetworkDatabase_Impl).mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
            MobileNetworkDatabase_Impl mobileNetworkDatabase_Impl = this.this$0;
            ((RoomDatabase) mobileNetworkDatabase_Impl).mDatabase = supportSQLiteDatabase;
            mobileNetworkDatabase_Impl.internalInitInvalidationTracker(supportSQLiteDatabase);
            if (((RoomDatabase) mobileNetworkDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) mobileNetworkDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) mobileNetworkDatabase_Impl).mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
            HashMap map = new HashMap(9);
            map.put("sudId", new TableInfo.Column("sudId", "TEXT", true, 1, null, 1));
            map.put("simSlotIndex", new TableInfo.Column("simSlotIndex", "INTEGER", true, 0, null, 1));
            map.put("isEmbedded", new TableInfo.Column("isEmbedded", "INTEGER", true, 0, null, 1));
            map.put("isOpportunistic", new TableInfo.Column("isOpportunistic", "INTEGER", true, 0, null, 1));
            map.put("uniqueName", new TableInfo.Column("uniqueName", "TEXT", false, 0, null, 1));
            map.put("isSubscriptionVisible", new TableInfo.Column("isSubscriptionVisible", "INTEGER", true, 0, null, 1));
            map.put("isDefaultSubscriptionSelection", new TableInfo.Column("isDefaultSubscriptionSelection", "INTEGER", true, 0, null, 1));
            map.put("isValidSubscription", new TableInfo.Column("isValidSubscription", "INTEGER", true, 0, null, 1));
            map.put("isActiveSubscription", new TableInfo.Column("isActiveSubscription", "INTEGER", true, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new TableInfo.Index("index_subscriptionInfo_sudId", false, Arrays.asList("sudId"), Arrays.asList("ASC")));
            TableInfo tableInfo = new TableInfo("subscriptionInfo", map, hashSet, hashSet2);
            TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "subscriptionInfo");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(false, "subscriptionInfo(com.android.settingslib.mobile.dataservice.SubscriptionInfoEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(2);
            map2.put("subId", new TableInfo.Column("subId", "TEXT", true, 1, null, 1));
            map2.put("isMobileDataEnabled", new TableInfo.Column("isMobileDataEnabled", "INTEGER", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(1);
            hashSet4.add(new TableInfo.Index("index_MobileNetworkInfo_subId", false, Arrays.asList("subId"), Arrays.asList("ASC")));
            TableInfo tableInfo3 = new TableInfo("MobileNetworkInfo", map2, hashSet3, hashSet4);
            TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "MobileNetworkInfo");
            if (tableInfo3.equals(tableInfo4)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "MobileNetworkInfo(com.android.settingslib.mobile.dataservice.MobileNetworkInfoEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
        }
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "subscriptionInfo", "MobileNetworkInfo");
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.version = 1;
        VarHandle.storeStoreFence();
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, anonymousClass1, "c4b8b3a0a8ec44684d55f07bbe0fbdb5", "1cdce0c1e59b9e90ca6bdf9ec4c4e881")).build());
    }

    @Override // androidx.room.RoomDatabase
    public final List getAutoMigrations(Map map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(SubscriptionInfoDao_Impl.class, SubscriptionInfoDao_Impl.getRequiredConverters());
        map.put(MobileNetworkInfoDao_Impl.class, MobileNetworkInfoDao_Impl.getRequiredConverters());
        return map;
    }
}
