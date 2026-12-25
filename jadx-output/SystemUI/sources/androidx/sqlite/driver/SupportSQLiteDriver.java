package androidx.sqlite.driver;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SupportSQLiteDriver implements SQLiteDriver {
    private final SupportSQLiteOpenHelper openHelper;

    public SupportSQLiteDriver(SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        this.openHelper = supportSQLiteOpenHelper;
    }

    @Override // androidx.sqlite.SQLiteDriver
    public final boolean hasConnectionPool() {
        return true;
    }

    @Override // androidx.sqlite.SQLiteDriver
    public SupportSQLiteConnection open(String str) {
        String databaseName = this.openHelper.getDatabaseName();
        if (databaseName == null) {
            if (!Intrinsics.areEqual(str, ":memory:")) {
                Path$$ExternalSyntheticBUOutline0.m$1((Object) Bundler$$ExternalSyntheticOutline0.m("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str) && !Intrinsics.areEqual(StringsKt__StringsKt.substringAfterLast(databaseName, '/', databaseName), StringsKt__StringsKt.substringAfterLast(str, '/', str))) {
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m("This driver is configured to open a database named '", this.openHelper.getDatabaseName(), "' but '", str, "' was requested.");
            return null;
        }
        return new SupportSQLiteConnection(this.openHelper.getWritableDatabase());
    }
}
