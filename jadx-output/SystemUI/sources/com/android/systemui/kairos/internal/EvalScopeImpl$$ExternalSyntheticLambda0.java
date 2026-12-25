package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.Transactional;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EvalScopeImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ EvalScopeImpl f$1;

    public /* synthetic */ EvalScopeImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Function1 function1 = (Function1) this.f$0;
                EvalScopeImpl evalScopeImpl = this.f$1;
                KProperty[] kPropertyArr = EvalScopeImpl.$$delegatedProperties;
                return function1.invoke(evalScopeImpl);
            case 1:
                EvalScopeImpl evalScopeImpl2 = this.f$1;
                Transactional transactional = (Transactional) this.f$0;
                KProperty[] kPropertyArr2 = EvalScopeImpl.$$delegatedProperties;
                return TransactionalImplKt.sample((TransactionalImpl) evalScopeImpl2.sample(transactional.getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos()), evalScopeImpl2).getValue();
            default:
                State state = (State) this.f$0;
                EvalScopeImpl evalScopeImpl3 = this.f$1;
                KProperty[] kPropertyArr3 = EvalScopeImpl.$$delegatedProperties;
                return ((StateImpl) state.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(evalScopeImpl3)).getStore().getCurrentWithEpoch(evalScopeImpl3).getFirst();
        }
    }
}
