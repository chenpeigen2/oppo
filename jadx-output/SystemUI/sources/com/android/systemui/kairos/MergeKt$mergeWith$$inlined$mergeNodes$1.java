package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.MuxDeferredKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MergeKt$mergeWith$$inlined$mergeNodes$1 implements Function1 {
    public /* synthetic */ Events $other$inlined;
    public /* synthetic */ Events $this_mergeWith$inlined;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EvalScope evalScope = (EvalScope) obj;
        return MuxDeferredKt.asIterableWithIndex(CollectionsKt__CollectionsKt.listOf((Object[]) new EventsImpl[]{(EventsImpl) EventsKt.getInit(this.$this_mergeWith$inlined).connect(evalScope), (EventsImpl) EventsKt.getInit(this.$other$inlined).connect(evalScope)}));
    }
}
