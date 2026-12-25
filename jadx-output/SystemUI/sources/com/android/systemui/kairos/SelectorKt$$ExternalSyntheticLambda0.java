package com.android.systemui.kairos;

import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SelectorKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(obj2, Boolean.TRUE), TuplesKt.to(((TransactionScope) obj).sampleDeferred(this.f$0).getValue(), Boolean.FALSE));
    }
}
