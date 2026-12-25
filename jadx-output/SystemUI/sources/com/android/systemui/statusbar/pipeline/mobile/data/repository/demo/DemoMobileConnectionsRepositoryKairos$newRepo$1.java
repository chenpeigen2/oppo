package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableFactory;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.FilterKt;
import com.android.systemui.log.table.TableLogBufferFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DemoMobileConnectionsRepositoryKairos$newRepo$1 implements KairosActivatableFactory {
    public /* synthetic */ int $subId;
    public /* synthetic */ DemoMobileConnectionsRepositoryKairos this$0;

    @Override // com.android.systemui.KairosActivatableFactory
    public final KairosActivatable create(BuildScope buildScope) {
        int i = this.$subId;
        DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos = this.this$0;
        TableLogBufferFactory tableLogBufferFactory = demoMobileConnectionsRepositoryKairos.logFactory;
        int i2 = this.$subId;
        return new DemoMobileConnectionRepositoryKairos(i, tableLogBufferFactory.getOrCreate("DemoMobileConnectionLog[" + i2 + "]", 100), FilterKt.filterNotNull(EventsKt.mapCheap(demoMobileConnectionsRepositoryKairos.mobileEventsBySubId.get(Integer.valueOf(i2)), DemoMobileConnectionsRepositoryKairos$special$$inlined$filterIsInstance$1.INSTANCE$1)), EventsKt.mapNotNull(demoMobileConnectionsRepositoryKairos.getWifiEvents(), new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(10)), demoMobileConnectionsRepositoryKairos.wifiEventsBySubId.get(Integer.valueOf(i2)), demoMobileConnectionsRepositoryKairos.mobileMappingsReverseLookup);
    }
}
