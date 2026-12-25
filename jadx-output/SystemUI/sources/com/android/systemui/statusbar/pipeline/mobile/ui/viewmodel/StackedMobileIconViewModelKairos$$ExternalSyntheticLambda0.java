package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StackedMobileIconViewModelKairos$$ExternalSyntheticLambda0 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MobileIconViewModelKairos mobileIconViewModelKairos;
        Map map = (Map) obj2;
        Integer num = (Integer) obj3;
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (num != null && (mobileIconViewModelKairos = (MobileIconViewModelKairos) map.get(num)) != null) {
            listCreateListBuilder.add(mobileIconViewModelKairos);
        }
        Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(map.values());
        StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10 stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10 = new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10(0);
        stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10.f$0 = num;
        VarHandle.storeStoreFence();
        CollectionsKt__MutableCollectionsKt.addAll(listCreateListBuilder, SequencesKt___SequencesKt.filter(sequenceAsSequence, stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10));
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }
}
