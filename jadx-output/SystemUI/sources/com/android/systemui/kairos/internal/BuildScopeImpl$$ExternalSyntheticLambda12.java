package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.EffectScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda12 implements Function3 {
    public /* synthetic */ ContinuationInterceptor f$0;
    public /* synthetic */ Function2 f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ContinuationInterceptor continuationInterceptor = this.f$0;
        Function2 function2 = this.f$1;
        BuildScopeImpl$$ExternalSyntheticLambda3 buildScopeImpl$$ExternalSyntheticLambda3 = new BuildScopeImpl$$ExternalSyntheticLambda3(1);
        buildScopeImpl$$ExternalSyntheticLambda3.f$0 = function2;
        buildScopeImpl$$ExternalSyntheticLambda3.f$1 = (EffectScope) obj2;
        buildScopeImpl$$ExternalSyntheticLambda3.f$2 = obj3;
        VarHandle.storeStoreFence();
        ((EvalScope) obj).scheduleDispatchedOutput(continuationInterceptor, buildScopeImpl$$ExternalSyntheticLambda3);
        return Unit.INSTANCE;
    }
}
