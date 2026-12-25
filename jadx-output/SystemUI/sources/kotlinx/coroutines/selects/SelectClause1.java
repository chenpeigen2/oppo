package kotlinx.coroutines.selects;

import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SelectClause1 extends SelectClause {
    @Override // kotlinx.coroutines.selects.SelectClause
    /* synthetic */ Object getClauseObject();

    @Override // kotlinx.coroutines.selects.SelectClause
    /* synthetic */ Function3 getOnCancellationConstructor();

    @Override // kotlinx.coroutines.selects.SelectClause
    /* synthetic */ Function3 getProcessResFunc();

    @Override // kotlinx.coroutines.selects.SelectClause
    /* synthetic */ Function3 getRegFunc();
}
