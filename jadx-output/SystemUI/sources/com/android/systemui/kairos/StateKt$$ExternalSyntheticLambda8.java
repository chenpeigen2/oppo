package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.NoScope;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.util.WithPrev;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateKt$$ExternalSyntheticLambda8 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StateKt$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                return ((Function2) obj3).invoke(NoScope.INSTANCE, obj2);
            case 1:
                return (StateImpl) ((State) ((Function2) obj3).invoke(NoScope.INSTANCE, obj2)).getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect((EvalScope) obj);
            case 2:
                return ((Function2) obj3).invoke(NoScope.INSTANCE, obj2);
            default:
                return new WithPrev(((TransactionScope) obj).sample((State) obj3), obj2);
        }
    }
}
