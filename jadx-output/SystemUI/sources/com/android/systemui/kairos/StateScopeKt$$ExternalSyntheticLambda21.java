package com.android.systemui.kairos;

import com.android.systemui.kairos.util.Maybe;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda21 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;
    public /* synthetic */ Function3 f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                State state = this.f$0;
                Function3 function3 = this.f$1;
                TransactionScope transactionScope = (TransactionScope) obj;
                Object objM5871unboximpl = ((Maybe) transactionScope.sample(state)).m5871unboximpl();
                return new Maybe(objM5871unboximpl == Maybe.MissingValue.INSTANCE ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(function3.invoke(transactionScope, obj2, objM5871unboximpl)));
            default:
                TransactionScope transactionScope2 = (TransactionScope) obj;
                return this.f$1.invoke(transactionScope2, transactionScope2.sample(this.f$0), obj2);
        }
    }
}
