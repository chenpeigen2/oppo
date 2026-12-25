package androidx.room;

import androidx.room.RoomDatabase;
import androidx.room.RoomOpenDelegate;
import androidx.room.concurrent.ExclusiveLock;
import androidx.room.migration.Migration;
import androidx.room.util.MigrationUtil;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.SQLiteStatement;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BaseRoomConnectionManager {
    public static final Companion Companion = new Companion();
    public boolean isConfigured;
    public boolean isInitializing;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class DriverWrapper implements SQLiteDriver {
        private final SQLiteDriver actual;

        public static SQLiteConnection $r8$lambda$npawJpzGW_LQCHyPkGm5j4d35mo(BaseRoomConnectionManager baseRoomConnectionManager, DriverWrapper driverWrapper, String str) {
            if (baseRoomConnectionManager.isInitializing) {
                Path$$ExternalSyntheticBUOutline0.m$1("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                return null;
            }
            SQLiteConnection sQLiteConnectionOpen = driverWrapper.actual.open(str);
            if (!baseRoomConnectionManager.isConfigured) {
                try {
                    baseRoomConnectionManager.isInitializing = true;
                    BaseRoomConnectionManager.access$configureDatabase(baseRoomConnectionManager, sQLiteConnectionOpen);
                    return sQLiteConnectionOpen;
                } finally {
                    baseRoomConnectionManager.isInitializing = false;
                }
            }
            BaseRoomConnectionManager.configureBusyTimeout(sQLiteConnectionOpen);
            if (baseRoomConnectionManager.getConfiguration().journalMode == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING) {
                SQLite.execSQL(sQLiteConnectionOpen, "PRAGMA synchronous = NORMAL");
            } else {
                SQLite.execSQL(sQLiteConnectionOpen, "PRAGMA synchronous = FULL");
            }
            baseRoomConnectionManager.getOpenDelegate().onOpen(sQLiteConnectionOpen);
            return sQLiteConnectionOpen;
        }

        public DriverWrapper(SQLiteDriver sQLiteDriver) {
            this.actual = sQLiteDriver;
        }

        @Override // androidx.sqlite.SQLiteDriver
        public final boolean hasConnectionPool() {
            return this.actual.hasConnectionPool();
        }

        @Override // androidx.sqlite.SQLiteDriver
        public SQLiteConnection open(String str) {
            BaseRoomConnectionManager baseRoomConnectionManager = BaseRoomConnectionManager.this;
            String strResolveFileName$room_runtime = baseRoomConnectionManager.resolveFileName$room_runtime(str);
            ExclusiveLock exclusiveLock = new ExclusiveLock(strResolveFileName$room_runtime, (baseRoomConnectionManager.isConfigured || baseRoomConnectionManager.isInitializing || Intrinsics.areEqual(strResolveFileName$room_runtime, ":memory:")) ? false : true);
            BaseRoomConnectionManager$DriverWrapper$$ExternalSyntheticLambda0 baseRoomConnectionManager$DriverWrapper$$ExternalSyntheticLambda0 = new BaseRoomConnectionManager$DriverWrapper$$ExternalSyntheticLambda0();
            baseRoomConnectionManager$DriverWrapper$$ExternalSyntheticLambda0.f$0 = baseRoomConnectionManager;
            baseRoomConnectionManager$DriverWrapper$$ExternalSyntheticLambda0.f$1 = this;
            baseRoomConnectionManager$DriverWrapper$$ExternalSyntheticLambda0.f$2 = strResolveFileName$room_runtime;
            VarHandle.storeStoreFence();
            BaseRoomConnectionManager$DriverWrapper$openLocked$2 baseRoomConnectionManager$DriverWrapper$openLocked$2 = new BaseRoomConnectionManager$DriverWrapper$openLocked$2();
            baseRoomConnectionManager$DriverWrapper$openLocked$2.$filename = strResolveFileName$room_runtime;
            VarHandle.storeStoreFence();
            return (SQLiteConnection) exclusiveLock.withLock(baseRoomConnectionManager$DriverWrapper$$ExternalSyntheticLambda0, baseRoomConnectionManager$DriverWrapper$openLocked$2);
        }
    }

    public static final void access$configureDatabase(BaseRoomConnectionManager baseRoomConnectionManager, SQLiteConnection sQLiteConnection) throws Throwable {
        Object objM10817constructorimpl;
        baseRoomConnectionManager.getClass();
        configureBusyTimeout(sQLiteConnection);
        RoomDatabase.JournalMode journalMode = baseRoomConnectionManager.getConfiguration().journalMode;
        RoomDatabase.JournalMode journalMode2 = RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING;
        if (journalMode == journalMode2) {
            SQLite.execSQL(sQLiteConnection, "PRAGMA journal_mode = WAL");
        } else {
            SQLite.execSQL(sQLiteConnection, "PRAGMA journal_mode = TRUNCATE");
        }
        if (baseRoomConnectionManager.getConfiguration().journalMode == journalMode2) {
            SQLite.execSQL(sQLiteConnection, "PRAGMA synchronous = NORMAL");
        } else {
            SQLite.execSQL(sQLiteConnection, "PRAGMA synchronous = FULL");
        }
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("PRAGMA user_version");
        try {
            sQLiteStatementPrepare.step();
            int i = (int) sQLiteStatementPrepare.getLong(0);
            AutoCloseableKt.closeFinally(sQLiteStatementPrepare, null);
            if (i != baseRoomConnectionManager.getOpenDelegate().getVersion()) {
                SQLite.execSQL(sQLiteConnection, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i == 0) {
                        baseRoomConnectionManager.onCreate(sQLiteConnection);
                    } else {
                        baseRoomConnectionManager.onMigrate(sQLiteConnection, i, baseRoomConnectionManager.getOpenDelegate().getVersion());
                    }
                    SQLite.execSQL(sQLiteConnection, "PRAGMA user_version = " + baseRoomConnectionManager.getOpenDelegate().getVersion());
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                if (!(objM10817constructorimpl instanceof Result.Failure)) {
                    SQLite.execSQL(sQLiteConnection, "END TRANSACTION");
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    SQLite.execSQL(sQLiteConnection, "ROLLBACK TRANSACTION");
                    throw thM10818exceptionOrNullimpl;
                }
            }
            baseRoomConnectionManager.onOpen(sQLiteConnection);
        } finally {
        }
    }

    public static void configureBusyTimeout(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("PRAGMA busy_timeout");
        try {
            sQLiteStatementPrepare.step();
            long j = sQLiteStatementPrepare.getLong(0);
            AutoCloseableKt.closeFinally(sQLiteStatementPrepare, null);
            if (j < 3000) {
                SQLite.execSQL(sQLiteConnection, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(sQLiteStatementPrepare, th);
                throw th2;
            }
        }
    }

    public abstract List<RoomDatabase.Callback> getCallbacks();

    public abstract DatabaseConfiguration getConfiguration();

    public final int getMaxNumberOfReaders(RoomDatabase.JournalMode journalMode) {
        int iOrdinal = journalMode.ordinal();
        if (iOrdinal == 1) {
            return 1;
        }
        if (iOrdinal == 2) {
            return 4;
        }
        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + journalMode + '\'').toString());
    }

    public final int getMaxNumberOfWriters(RoomDatabase.JournalMode journalMode) {
        int iOrdinal = journalMode.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return 1;
        }
        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + journalMode + '\'').toString());
    }

    public abstract RoomOpenDelegate getOpenDelegate();

    public final void onCreate(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.getLong(0) == 0) {
                    z = true;
                }
            }
            AutoCloseableKt.closeFinally(sQLiteStatementPrepare, null);
            getOpenDelegate().createAllTables(sQLiteConnection);
            if (!z) {
                RoomOpenDelegate.ValidationResult validationResultOnValidateSchema = getOpenDelegate().onValidateSchema(sQLiteConnection);
                if (!validationResultOnValidateSchema.isValid) {
                    BaseRoomConnectionManager$$ExternalSyntheticBUOutline0.m(validationResultOnValidateSchema.expectedFoundMsg, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            updateIdentity(sQLiteConnection);
            getOpenDelegate().onCreate(sQLiteConnection);
            Iterator<T> it = getCallbacks().iterator();
            while (it.hasNext()) {
                ((RoomDatabase.Callback) it.next()).onCreate(sQLiteConnection);
            }
        } finally {
        }
    }

    public final void onMigrate(SQLiteConnection sQLiteConnection, int i, int i2) {
        List<Migration> listFindMigrationPath = MigrationUtil.findMigrationPath(getConfiguration().migrationContainer, i, i2);
        if (listFindMigrationPath != null) {
            getOpenDelegate().onPreMigrate(sQLiteConnection);
            Iterator<T> it = listFindMigrationPath.iterator();
            while (it.hasNext()) {
                ((Migration) it.next()).migrate(sQLiteConnection);
            }
            RoomOpenDelegate.ValidationResult validationResultOnValidateSchema = getOpenDelegate().onValidateSchema(sQLiteConnection);
            if (!validationResultOnValidateSchema.isValid) {
                BaseRoomConnectionManager$$ExternalSyntheticBUOutline0.m(validationResultOnValidateSchema.expectedFoundMsg, "Migration didn't properly handle: ");
                return;
            } else {
                getOpenDelegate().onPostMigrate(sQLiteConnection);
                updateIdentity(sQLiteConnection);
                return;
            }
        }
        if (MigrationUtil.isMigrationRequired(getConfiguration(), i, i2)) {
            throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (getConfiguration().allowDestructiveMigrationForAllTables) {
            SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                while (sQLiteStatementPrepare.step()) {
                    String text = sQLiteStatementPrepare.getText(0);
                    if (!StringsKt__StringsJVMKt.startsWith(text, "sqlite_", false) && !Intrinsics.areEqual(text, "android_metadata")) {
                        listCreateListBuilder.add(TuplesKt.to(text, Boolean.valueOf(Intrinsics.areEqual(sQLiteStatementPrepare.getText(1), "view"))));
                    }
                }
                List<Pair> listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                AutoCloseableKt.closeFinally(sQLiteStatementPrepare, null);
                for (Pair pair : listBuild) {
                    String str = (String) pair.component1();
                    if (((Boolean) pair.component2()).booleanValue()) {
                        SQLite.execSQL(sQLiteConnection, "DROP VIEW IF EXISTS `" + str + '`');
                    } else {
                        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `" + str + '`');
                    }
                }
            } finally {
            }
        } else {
            getOpenDelegate().dropAllTables(sQLiteConnection);
        }
        Iterator<T> it2 = getCallbacks().iterator();
        while (it2.hasNext()) {
            ((RoomDatabase.Callback) it2.next()).onDestructiveMigration(sQLiteConnection);
        }
        getOpenDelegate().createAllTables(sQLiteConnection);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onOpen(androidx.sqlite.SQLiteConnection r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.BaseRoomConnectionManager.onOpen(androidx.sqlite.SQLiteConnection):void");
    }

    public String resolveFileName$room_runtime(String str) {
        return str;
    }

    public final void updateIdentity(SQLiteConnection sQLiteConnection) {
        SQLite.execSQL(sQLiteConnection, RoomMasterTable.CREATE_QUERY);
        SQLite.execSQL(sQLiteConnection, RoomMasterTable.createInsertQuery(getOpenDelegate().getIdentityHash()));
    }

    public abstract <R> Object useConnection(boolean z, Function2 function2, Continuation continuation);
}
