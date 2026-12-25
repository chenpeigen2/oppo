package com.android.systemui.kairos.internal;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StateImplKt$flattenStateImpl$lambda$14$$inlined$mergeNodes$1 implements Function1 {
    public /* synthetic */ StateImpl $newInner$inlined;
    public /* synthetic */ StateImplKt$mapStateImpl$$inlined$mapImpl$1 $switchEvents$inlined;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return MuxDeferredKt.asIterableWithIndex(CollectionsKt__CollectionsKt.listOf((Object[]) new EventsImpl[]{this.$switchEvents$inlined, this.$newInner$inlined.getChanges()}));
    }
}
