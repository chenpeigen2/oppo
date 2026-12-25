package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MutableMapK;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DerivedZippedMap$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ EvalScope f$0;
    public /* synthetic */ Ref$LongRef f$1;
    public /* synthetic */ MutableMapK f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EvalScope evalScope = this.f$0;
        Ref$LongRef ref$LongRef = this.f$1;
        MutableMapK mutableMapK = this.f$2;
        Pair<Object, Long> currentWithEpoch = ((StateImpl) obj2).getStore().getCurrentWithEpoch(evalScope);
        Object objComponent1 = currentWithEpoch.component1();
        ref$LongRef.element = Math.max(ref$LongRef.element, ((Number) currentWithEpoch.component2()).longValue());
        mutableMapK.set(obj, objComponent1);
        return Unit.INSTANCE;
    }
}
