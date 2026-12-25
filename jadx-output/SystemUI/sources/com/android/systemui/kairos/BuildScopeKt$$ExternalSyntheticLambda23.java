package com.android.systemui.kairos;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda23 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        State state = this.f$0;
        TransactionScope transactionScope = (TransactionScope) obj;
        switch (i) {
        }
        return transactionScope.sample(state);
    }
}
