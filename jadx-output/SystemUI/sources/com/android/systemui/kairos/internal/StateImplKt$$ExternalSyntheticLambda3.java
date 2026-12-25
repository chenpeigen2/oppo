package com.android.systemui.kairos.internal;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Init f$0;
    public /* synthetic */ Init f$1;
    public /* synthetic */ Init f$2;
    public /* synthetic */ Init f$3;
    public /* synthetic */ Init f$4;
    public /* synthetic */ Init f$5;
    public /* synthetic */ Init f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EvalScope evalScope = (EvalScope) obj;
        return MuxDeferredKt.asIterableWithIndex(CollectionsKt__CollectionsKt.listOf((Object[]) new EventsImpl[]{((StateImpl) this.f$0.connect(evalScope)).getChanges(), ((StateImpl) this.f$1.connect(evalScope)).getChanges(), ((StateImpl) this.f$2.connect(evalScope)).getChanges(), ((StateImpl) this.f$3.connect(evalScope)).getChanges(), ((StateImpl) this.f$4.connect(evalScope)).getChanges(), ((StateImpl) this.f$5.connect(evalScope)).getChanges(), ((StateImpl) this.f$6.connect(evalScope)).getChanges()}));
    }
}
