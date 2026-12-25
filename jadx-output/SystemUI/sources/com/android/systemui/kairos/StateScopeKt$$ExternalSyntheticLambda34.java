package com.android.systemui.kairos;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda34 implements Function2 {
    public /* synthetic */ State f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Function2 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        State state = this.f$0;
        Object obj3 = this.f$1;
        Function2 function2 = this.f$2;
        Object objSample = ((TransactionScope) obj).sample(state);
        return Boolean.valueOf((objSample == obj3 || ((Boolean) function2.invoke(obj2, objSample)).booleanValue()) ? false : true);
    }
}
