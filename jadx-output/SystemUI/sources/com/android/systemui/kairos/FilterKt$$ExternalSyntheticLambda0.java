package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FilterKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) ((TransactionScope) obj).sample((State) obj3);
                bool.booleanValue();
                return bool;
            default:
                Boolean bool2 = (Boolean) ((Function2) obj3).invoke((EvalScope) obj, obj2);
                bool2.booleanValue();
                return bool2;
        }
    }
}
