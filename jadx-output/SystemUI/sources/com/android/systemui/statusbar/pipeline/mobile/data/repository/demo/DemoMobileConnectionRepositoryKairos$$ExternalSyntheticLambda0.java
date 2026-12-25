package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Events f$0;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$1;

    public /* synthetic */ DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DemoMobileConnectionRepositoryKairos.$r8$lambda$66LiL6_1Yld_dxx2YCQMKCnsXCU(this.f$0, this.f$1, (BuildScope) obj);
            default:
                Events events = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$1;
                BuildScope buildScope = (BuildScope) obj;
                Events map = EventsKt.map(events, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(14));
                Boolean bool = Boolean.FALSE;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(5);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                State stateHoldState = buildScope.holdState(map, bool, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31));
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(6);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312.f$0 = demoMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312), stateHoldState, demoMobileConnectionRepositoryKairos.getTableLogBuffer(), "", "isNtn");
                return stateHoldState;
        }
    }
}
