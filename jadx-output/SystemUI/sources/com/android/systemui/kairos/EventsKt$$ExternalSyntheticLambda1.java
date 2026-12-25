package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class EventsKt$$ExternalSyntheticLambda1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Function2 function2 = this.f$0;
        EvalScope evalScope = (EvalScope) obj;
        ((Integer) obj3).intValue();
        switch (i) {
        }
        return function2.invoke(evalScope, obj2);
    }
}
