package com.android.systemui.kairos;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;

    public /* synthetic */ StateScopeKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        State state = this.f$0;
        switch (i) {
            case 0:
                StateScope stateScope = (StateScope) obj;
                return ((Function1) stateScope.sample(state)).invoke(stateScope);
            case 1:
                TransactionScope transactionScope = (TransactionScope) obj;
                return transactionScope.sample((Transactional) transactionScope.sample(state));
            default:
                StateScope stateScope2 = (StateScope) obj;
                return stateScope2.applyStateful((Function1) stateScope2.sampleDeferred(state).getValue());
        }
    }
}
