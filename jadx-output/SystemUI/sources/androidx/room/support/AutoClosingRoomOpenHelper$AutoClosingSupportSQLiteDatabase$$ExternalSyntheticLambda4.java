package androidx.room.support;

import androidx.room.support.AutoClosingRoomOpenHelper;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((SupportSQLiteDatabase) obj).execSQL((String) this.f$0, (Object[]) this.f$1);
                return Unit.INSTANCE;
            default:
                return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.$r8$lambda$o_YyUWDlwh2377MTf9skJYHZRd4((AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement) this.f$0, (Function1) this.f$1, (SupportSQLiteDatabase) obj);
        }
    }
}
