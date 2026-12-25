package com.android.systemui.kairos;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TransactionScopeKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                TransactionScope transactionScope = (TransactionScope) obj;
                return this.f$0.invoke(transactionScope, obj2, transactionScope.sample((Transactional) this.f$1));
            default:
                TransactionScope transactionScope2 = (TransactionScope) obj;
                return this.f$0.invoke(transactionScope2, obj2, transactionScope2.sample((State) this.f$1));
        }
    }
}
