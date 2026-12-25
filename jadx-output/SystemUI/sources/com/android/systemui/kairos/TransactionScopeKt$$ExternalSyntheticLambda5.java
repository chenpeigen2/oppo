package com.android.systemui.kairos;

import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.MaybeKt;
import com.android.systemui.kairos.util.These;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TransactionScopeKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ Function3 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objMaybeOf;
        Function3 function3 = this.f$0;
        TransactionScope transactionScope = (TransactionScope) obj;
        These these = (These) obj2;
        if (these instanceof These.Both) {
            These.Both both = (These.Both) these;
            objMaybeOf = MaybeKt.maybeOf(function3.invoke(transactionScope, ((Pair) both.getFirst()).getFirst(), both.getSecond()));
        } else if (these instanceof These.Second) {
            objMaybeOf = MaybeKt.maybeOf();
        } else {
            if (!(these instanceof These.First)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            These.First first = (These.First) these;
            objMaybeOf = MaybeKt.maybeOf(function3.invoke(transactionScope, ((Pair) first.getValue()).getFirst(), ((Pair) first.getValue()).getSecond()));
        }
        return new Maybe(objMaybeOf);
    }
}
