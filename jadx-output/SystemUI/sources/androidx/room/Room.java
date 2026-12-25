package androidx.room;

import android.content.Context;
import androidx.room.RoomDatabase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Room {
    public static final Room INSTANCE = new Room();
    public static final String LOG_TAG = "ROOM";
    public static final String MASTER_TABLE_NAME = "room_master_table";

    public static final <T extends RoomDatabase> RoomDatabase.Builder databaseBuilder(Context context, Class<T> cls, String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            Path$$ExternalSyntheticBUOutline0.m("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            return null;
        }
        if (!Intrinsics.areEqual(str, ":memory:")) {
            return new RoomDatabase.Builder(context, cls, str);
        }
        Path$$ExternalSyntheticBUOutline0.m("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        return null;
    }

    public static final <T extends RoomDatabase> RoomDatabase.Builder inMemoryDatabaseBuilder(Context context, Class<T> cls) {
        return new RoomDatabase.Builder(context, cls, null);
    }
}
