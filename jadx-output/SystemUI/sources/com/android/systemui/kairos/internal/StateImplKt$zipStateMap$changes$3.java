package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterMap;
import com.android.systemui.kairos.internal.store.FastIterable;
import com.android.systemui.kairos.internal.store.HashMapK;
import com.android.systemui.kairos.internal.store.MapK;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StateImplKt$zipStateMap$changes$3 implements Function2 {
    public /* synthetic */ int $numStates;
    public /* synthetic */ DerivedZippedMap $stateStore;
    public /* synthetic */ Init $states;
    public /* synthetic */ HashMapK.Factory $storeFactory;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EvalScope evalScope = (EvalScope) obj;
        MutableScatterMap mutableScatterMapM5856unboximpl = ((HashMapK) ((MapK) obj2)).m5856unboximpl();
        MutableScatterMap mutableScatterMapM5857createZs_TqIE = this.$storeFactory.m5857createZs_TqIE(Integer.valueOf(this.$numStates));
        FastIterable fastIterable = (FastIterable) this.$states.connect(evalScope);
        StateImplKt$$ExternalSyntheticLambda25 stateImplKt$$ExternalSyntheticLambda25 = new StateImplKt$$ExternalSyntheticLambda25(1);
        stateImplKt$$ExternalSyntheticLambda25.f$0 = mutableScatterMapM5857createZs_TqIE;
        stateImplKt$$ExternalSyntheticLambda25.f$1 = mutableScatterMapM5856unboximpl;
        stateImplKt$$ExternalSyntheticLambda25.f$2 = evalScope;
        VarHandle.storeStoreFence();
        fastIterable.forEach(stateImplKt$$ExternalSyntheticLambda25);
        DerivedZippedMap derivedZippedMap = this.$stateStore;
        derivedZippedMap.getCurrentWithEpoch(evalScope);
        derivedZippedMap.setCacheFromPush(evalScope.getEpoch(), new HashMapK(mutableScatterMapM5857createZs_TqIE));
        return new HashMapK(mutableScatterMapM5857createZs_TqIE);
    }
}
