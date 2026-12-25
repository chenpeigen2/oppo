package kotlinx.coroutines.selects;

import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SelectBuilder {
    void invoke(SelectClause0 selectClause0, Function1 function1);

    <Q> void invoke(SelectClause1 selectClause1, Function2 function2);

    <P, Q> void invoke(SelectClause2 selectClause2, P p, Function2 function2);

    default <P, Q> void invoke(SelectClause2 selectClause2, Function2 function2) {
        invoke(selectClause2, null, function2);
    }

    @Deprecated
    default void onTimeout(long j, Function1 function1) {
        OnTimeoutKt.onTimeout(this, j, function1);
    }
}
