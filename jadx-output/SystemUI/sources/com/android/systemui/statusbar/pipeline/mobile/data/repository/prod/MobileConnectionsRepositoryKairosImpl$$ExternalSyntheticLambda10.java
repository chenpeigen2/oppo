package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.Intent;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.util.WithPrev;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(((DefaultConnectionModel) obj2).getMobile().isDefault);
            case 1:
                return Integer.valueOf(((DefaultConnectionModel) obj2).getCellularSubId().getCellularSubId());
            case 2:
                return Boolean.valueOf(((Integer) obj2) != null);
            case 3:
                return Boolean.valueOf(((DefaultConnectionModel) obj2).isValidated);
            case 4:
                return Boolean.valueOf(!((Collection) ((Pair) obj2).getSecond()).isEmpty());
            case 5:
                List list = (List) obj2;
                int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                if (iMapCapacity < 16) {
                    iMapCapacity = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                for (Object obj3 : list) {
                    linkedHashMap.put(Integer.valueOf(((SubscriptionModel) obj3).getSubscriptionId()), obj3);
                }
                return linkedHashMap;
            case 6:
                return (Integer) ((Pair) obj2).getFirst();
            case 7:
                ((Intent) obj).getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                return Unit.INSTANCE;
            case 8:
                Map map = (Map) obj2;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap2.put(entry.getKey(), ((MobileConnectionRepositoryKairos) entry.getValue()).isInEcmMode());
                }
                return StateKt.map(CombineKt.combine(linkedHashMap2), new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(12));
            case 9:
                int intExtra = ((Intent) obj).getIntExtra("subscription", -1);
                Integer numValueOf = Integer.valueOf(intExtra);
                if (intExtra != -1) {
                    return numValueOf;
                }
                return null;
            case 10:
                Map map2 = (Map) obj2;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    linkedHashMap3.put(((Map.Entry) it.next()).getKey(), Unit.INSTANCE);
                }
                return linkedHashMap3;
            case 11:
                WithPrev withPrev = (WithPrev) obj2;
                Integer num = (Integer) withPrev.previousValue;
                Integer num2 = (Integer) withPrev.newValue;
                if (num == null || num2 == null) {
                    return null;
                }
                return new WithPrev(num, num2);
            default:
                Collection collectionValues = ((Map) obj2).values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it2 = collectionValues.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((Boolean) it2.next()).booleanValue()) {
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
