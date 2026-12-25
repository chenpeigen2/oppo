package com.android.systemui.kairos.internal;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateDerived$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EvalScope f$0;
    public /* synthetic */ StateDerived f$1;

    public /* synthetic */ StateDerived$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                EvalScope evalScope = this.f$0;
                StateDerived stateDerived = this.f$1;
                StateDerived$$ExternalSyntheticLambda0 stateDerived$$ExternalSyntheticLambda0 = new StateDerived$$ExternalSyntheticLambda0(1);
                stateDerived$$ExternalSyntheticLambda0.f$1 = stateDerived;
                stateDerived$$ExternalSyntheticLambda0.f$0 = evalScope;
                VarHandle.storeStoreFence();
                return evalScope.deferAsync(stateDerived$$ExternalSyntheticLambda0);
            default:
                return this.f$1.pull(this.f$0);
        }
    }
}
