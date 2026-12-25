package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.MuxDeferredKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MergeKt$merge$$inlined$mergeNodes$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Iterable $this_merge$inlined;

    public /* synthetic */ MergeKt$merge$$inlined$mergeNodes$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                EvalScope evalScope = (EvalScope) obj;
                Iterable iterable = this.$this_merge$inlined;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add((EventsImpl) EventsKt.getInit((Events) it.next()).connect(evalScope));
                }
                return MuxDeferredKt.asIterableWithIndex(arrayList);
            case 1:
                EvalScope evalScope2 = (EvalScope) obj;
                Iterable iterable2 = this.$this_merge$inlined;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable2, 10));
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((EventsImpl) EventsKt.getInit((Events) it2.next()).connect(evalScope2));
                }
                return MuxDeferredKt.asIterableWithIndex(arrayList2);
            case 2:
                EvalScope evalScope3 = (EvalScope) obj;
                Iterable iterable3 = this.$this_merge$inlined;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable3, 10));
                Iterator it3 = iterable3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add((EventsImpl) EventsKt.getInit((Events) it3.next()).connect(evalScope3));
                }
                return MuxDeferredKt.asIterableWithIndex(arrayList3);
            default:
                EvalScope evalScope4 = (EvalScope) obj;
                Iterable iterable4 = this.$this_merge$inlined;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable4, 10));
                Iterator it4 = iterable4.iterator();
                while (it4.hasNext()) {
                    arrayList4.add((EventsImpl) EventsKt.getInit((Events) it4.next()).connect(evalScope4));
                }
                return MuxDeferredKt.asIterableWithIndex(arrayList4);
        }
    }
}
