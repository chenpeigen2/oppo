package com.android.systemui.kairos.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeImpl$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ StateScopeImpl f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StateScopeImpl stateScopeImpl = this.f$0;
        ((Integer) obj3).getClass();
        return ((Function1) obj2).invoke(new StateScopeImpl(stateScopeImpl.getNameData(), stateScopeImpl.getCreatedEpoch(), (EvalScope) obj, stateScopeImpl.getDeathSignalLazy()));
    }
}
