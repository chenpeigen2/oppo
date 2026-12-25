package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsViewModelKairos$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileIconsViewModelKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                MobileIconInteractorKairos mobileIconInteractorKairos = (MobileIconInteractorKairos) obj2;
                if (mobileIconInteractorKairos != null) {
                    return Integer.valueOf(mobileIconInteractorKairos.getSubscriptionId());
                }
                return null;
            case 1:
                return Boolean.valueOf(((Icon.Resource) obj2) != null);
            case 2:
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((SubscriptionModel) it.next()).getSubscriptionId()));
                }
                return arrayList;
            case 3:
                Map map = (Map) obj2;
                ArrayList arrayList2 = new ArrayList(map.size());
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((MobileIconViewModelKairos) ((Map.Entry) it2.next()).getValue()).isVisible());
                }
                return CombineKt.combine(arrayList2, new MobileIconsViewModelKairos$$ExternalSyntheticLambda0(5));
            case 4:
                return (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) obj2);
            default:
                List list2 = (List) obj2;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z = true;
                } else {
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (!((Boolean) it3.next()).booleanValue()) {
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
