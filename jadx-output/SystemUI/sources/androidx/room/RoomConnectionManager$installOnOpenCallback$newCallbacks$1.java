package androidx.room;

import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RoomConnectionManager$installOnOpenCallback$newCallbacks$1 extends RoomDatabase.Callback {
    public /* synthetic */ RoomConnectionManager$$ExternalSyntheticLambda0 $onOpen;

    @Override // androidx.room.RoomDatabase.Callback
    public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
        this.$onOpen.invoke(supportSQLiteDatabase);
    }
}
