package com.android.systemui.kairos.internal;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda11 implements Function3 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ BuildScopeImpl f$1;
    public /* synthetic */ CoroutineScope f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function2 function2 = this.f$0;
        BuildScopeImpl buildScopeImpl = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        ((Integer) obj3).getClass();
        return function2.invoke(BuildScopeImplKt.access$reenterBuildScope((EvalScope) obj, buildScopeImpl, coroutineScope), obj2);
    }
}
