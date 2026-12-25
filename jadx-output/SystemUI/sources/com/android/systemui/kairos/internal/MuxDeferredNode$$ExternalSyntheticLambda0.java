package com.android.systemui.kairos.internal;

import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MuxDeferredNode$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ List f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        List list2 = this.f$1;
        EventsImpl eventsImpl = (EventsImpl) obj2;
        if (eventsImpl == null) {
            list.add(obj);
        } else {
            list2.add(TuplesKt.to(obj, eventsImpl));
        }
        return Unit.INSTANCE;
    }
}
