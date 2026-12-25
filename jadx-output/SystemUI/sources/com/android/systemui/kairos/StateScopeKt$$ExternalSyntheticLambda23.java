package com.android.systemui.kairos;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda23 implements Function3 {
    public /* synthetic */ Function3 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function3 function3 = this.f$0;
        StateScopeKt$$ExternalSyntheticLambda47 stateScopeKt$$ExternalSyntheticLambda47 = new StateScopeKt$$ExternalSyntheticLambda47();
        stateScopeKt$$ExternalSyntheticLambda47.f$0 = function3;
        stateScopeKt$$ExternalSyntheticLambda47.f$1 = obj2;
        stateScopeKt$$ExternalSyntheticLambda47.f$2 = obj3;
        VarHandle.storeStoreFence();
        return TransactionalKt.transactionally(stateScopeKt$$ExternalSyntheticLambda47);
    }
}
