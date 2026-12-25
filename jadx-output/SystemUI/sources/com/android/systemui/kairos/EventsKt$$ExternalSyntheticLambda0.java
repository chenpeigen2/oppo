package com.android.systemui.kairos;

import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.MaybeKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EventsKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    public /* synthetic */ EventsKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Function2 function2 = this.f$0;
        TransactionScope transactionScope = (TransactionScope) obj;
        switch (i) {
            case 0:
                function2.invoke(transactionScope, obj2);
                return obj2;
            default:
                Object objInvoke = function2.invoke(transactionScope, obj2);
                return new Maybe(objInvoke != null ? MaybeKt.maybeOf(objInvoke) : MaybeKt.maybeOf());
        }
    }
}
