package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DemoMobileConnectionsRepositoryKairos f$0;

    public /* synthetic */ DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return DemoMobileConnectionsRepositoryKairos.m6797$r8$lambda$Ni3LjZEsO8moPqtewKznPN1E_A(this.f$0, (TransactionScope) obj, (FakeNetworkEventModel) obj2);
            case 1:
                return DemoMobileConnectionsRepositoryKairos.m6798$r8$lambda$IFA2CUwZ4nSdtyME2t5reR92w(this.f$0, (TransactionScope) obj, (FakeNetworkEventModel) obj2);
            case 2:
                DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos = this.f$0;
                int iIntValue = ((Number) ((Map.Entry) obj2).getKey()).intValue();
                DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23();
                demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23.f$0 = demoMobileConnectionsRepositoryKairos;
                demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23.f$1 = iIntValue;
                VarHandle.storeStoreFence();
                return demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda23;
            default:
                Set<Map.Entry> setEntrySet = ((Map) obj2).entrySet();
                int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
                if (iMapCapacity < 16) {
                    iMapCapacity = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                for (Map.Entry entry : setEntrySet) {
                    Pair pair = TuplesKt.to(entry.getValue(), entry.getKey());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                return linkedHashMap;
        }
    }
}
