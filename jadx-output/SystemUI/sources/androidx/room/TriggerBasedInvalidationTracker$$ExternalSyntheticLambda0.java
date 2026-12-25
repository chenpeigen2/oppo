package androidx.room;

import androidx.sqlite.SQLiteStatement;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TriggerBasedInvalidationTracker$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SQLiteStatement sQLiteStatement = (SQLiteStatement) obj;
        Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder();
        while (sQLiteStatement.step()) {
            setCreateSetBuilder.add(Integer.valueOf((int) sQLiteStatement.getLong(0)));
        }
        return SetsKt__SetsJVMKt.build(setCreateSetBuilder);
    }
}
