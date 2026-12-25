package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.EffectScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda4 implements Function3 {
    public /* synthetic */ Function2 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function2 function2 = this.f$0;
        BuildScopeImpl$observeSync$1$scope$1 buildScopeImpl$observeSync$1$scope$1 = new BuildScopeImpl$observeSync$1$scope$1();
        buildScopeImpl$observeSync$1$scope$1.$$delegate_0 = (EvalScope) obj;
        buildScopeImpl$observeSync$1$scope$1.$$delegate_1 = (EffectScope) obj2;
        VarHandle.storeStoreFence();
        function2.invoke(buildScopeImpl$observeSync$1$scope$1, obj3);
        return Unit.INSTANCE;
    }
}
