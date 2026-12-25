package com.android.systemui.kairos;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda13 implements Function5 {
    public /* synthetic */ Function5 f$0;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Function5 function5 = this.f$0;
        StateScopeKt$$ExternalSyntheticLambda44 stateScopeKt$$ExternalSyntheticLambda44 = new StateScopeKt$$ExternalSyntheticLambda44();
        stateScopeKt$$ExternalSyntheticLambda44.f$0 = function5;
        stateScopeKt$$ExternalSyntheticLambda44.f$1 = obj2;
        stateScopeKt$$ExternalSyntheticLambda44.f$2 = obj3;
        stateScopeKt$$ExternalSyntheticLambda44.f$3 = obj4;
        stateScopeKt$$ExternalSyntheticLambda44.f$4 = obj5;
        VarHandle.storeStoreFence();
        return TransactionalKt.transactionally(stateScopeKt$$ExternalSyntheticLambda44);
    }
}
