package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeImplKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ Events f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Events events = this.f$0;
        ((Integer) obj3).intValue();
        return (EventsImpl) EventsKt.getInit(events).connect((EvalScope) obj);
    }
}
