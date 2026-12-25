package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MutableEvents$emit$2$newEmit$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableEvents f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableEvents mutableEvents = this.f$0;
        Object obj2 = this.f$1;
        mutableEvents.getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().visit((EvalScope) obj, obj2);
        return Unit.INSTANCE;
    }
}
