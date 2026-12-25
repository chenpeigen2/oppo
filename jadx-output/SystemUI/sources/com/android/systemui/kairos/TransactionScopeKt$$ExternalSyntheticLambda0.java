package com.android.systemui.kairos;

import com.android.systemui.kairos.util.These;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TransactionScopeKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TransactionScope transactionScope = (TransactionScope) obj;
        switch (this.$r8$classId) {
            case 0:
                return transactionScope.sample((Transactional) obj2);
            default:
                return These.Companion.second(obj2);
        }
    }
}
