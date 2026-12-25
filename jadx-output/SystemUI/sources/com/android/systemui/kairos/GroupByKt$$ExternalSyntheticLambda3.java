package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GroupByKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Events f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return (EventsImpl) EventsKt.getInit(this.f$0).connect((EvalScope) obj);
    }
}
