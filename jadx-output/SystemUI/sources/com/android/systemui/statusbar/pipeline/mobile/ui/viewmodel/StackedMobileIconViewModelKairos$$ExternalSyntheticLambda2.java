package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.CombineKt;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        int i2 = 2;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                StackedMobileIconViewModelKairos stackedMobileIconViewModelKairos = (StackedMobileIconViewModelKairos) obj3;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MobileIconViewModelKairos) it.next()).getContentDescription());
                }
                StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 = new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2(i2);
                stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2.f$0 = stackedMobileIconViewModelKairos;
                VarHandle.storeStoreFence();
                return CombineKt.combine(arrayList, stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2);
            case 1:
                return StackedMobileIconViewModelKairos.$r8$lambda$kc2IZyWNMyB1k3CdNdKxcxpQS5I((StackedMobileIconViewModelKairos) obj3, (List) obj2);
            case 2:
                StackedMobileIconViewModelKairos stackedMobileIconViewModelKairos2 = (StackedMobileIconViewModelKairos) obj3;
                List list2 = (List) obj2;
                if (list2.size() != 2 || list2.contains(null)) {
                    return null;
                }
                StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10 stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10 = new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10(1);
                stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10.f$0 = stackedMobileIconViewModelKairos2;
                VarHandle.storeStoreFence();
                return CollectionsKt___CollectionsKt.joinToString$default(list2, " ", null, null, stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10, 30);
            default:
                return TuplesKt.to(Integer.valueOf(((MobileIconViewModelKairos) obj3).getSubscriptionId()), (SignalIconModel) obj2);
        }
    }
}
