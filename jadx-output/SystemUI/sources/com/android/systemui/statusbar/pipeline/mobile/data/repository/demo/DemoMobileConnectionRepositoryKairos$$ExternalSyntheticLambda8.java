package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ Events f$0;
    public /* synthetic */ Events f$1;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Events events = this.f$0;
        Events events2 = this.f$1;
        DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$2;
        Events map = EventsKt.map(MergeKt.mergeLeft(events, events2), new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(12));
        DataConnectionState dataConnectionState = DataConnectionState.Disconnected;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(0);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        return ((BuildScope) obj).holdState(map, dataConnectionState, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31));
    }
}
