package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.FilterKt;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DemoMobileConnectionsRepositoryKairos f$0;

    public /* synthetic */ DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return buildScope.holdState(MergeKt.mergeLeft(EventsKt.mapCheap(demoMobileConnectionsRepositoryKairos.mobileEventsWithSubId, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(3)), EventsKt.mapCheap(demoMobileConnectionsRepositoryKairos.carrierMergedEvents, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(4))), null, TaggingKt.nameTag("DemoMobileConnectionsRepositoryKairos.lastSeenSubId"));
            case 1:
                return DemoMobileConnectionsRepositoryKairos.$r8$lambda$9DuT7DIfurxNI_ZydO878aL8VWo(demoMobileConnectionsRepositoryKairos, buildScope);
            default:
                return buildScope.holdState(MergeKt.mergeLeft(EventsKt.mapCheap(demoMobileConnectionsRepositoryKairos.carrierMergedEvents, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(5)), EventsKt.map(FilterKt.filter(demoMobileConnectionsRepositoryKairos.getWifiEvents(), new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(6)), new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(7))), null, TaggingKt.nameTag("DemoMobileConnectionsRepositoryKairos.activeCarrierMergedSubscription"));
        }
    }
}
