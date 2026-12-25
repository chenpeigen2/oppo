package com.android.systemui.kairos;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda17 implements Function4 {
    public /* synthetic */ Function4 f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Function4 function4 = this.f$0;
        StateScopeKt$$ExternalSyntheticLambda45 stateScopeKt$$ExternalSyntheticLambda45 = new StateScopeKt$$ExternalSyntheticLambda45();
        stateScopeKt$$ExternalSyntheticLambda45.f$0 = function4;
        stateScopeKt$$ExternalSyntheticLambda45.f$1 = obj2;
        stateScopeKt$$ExternalSyntheticLambda45.f$2 = obj3;
        stateScopeKt$$ExternalSyntheticLambda45.f$3 = obj4;
        VarHandle.storeStoreFence();
        return TransactionalKt.transactionally(stateScopeKt$$ExternalSyntheticLambda45);
    }
}
