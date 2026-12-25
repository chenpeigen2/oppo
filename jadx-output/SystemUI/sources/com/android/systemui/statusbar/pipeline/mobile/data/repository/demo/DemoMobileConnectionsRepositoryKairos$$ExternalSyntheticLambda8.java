package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ DemoModeMobileConnectionDataSourceKairos f$0;
    public /* synthetic */ DemoMobileConnectionsRepositoryKairos f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DemoModeMobileConnectionDataSourceKairos demoModeMobileConnectionDataSourceKairos = this.f$0;
        DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos = this.f$1;
        Events mobileEvents = demoModeMobileConnectionDataSourceKairos.getMobileEvents();
        DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0(1);
        demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0.f$0 = demoMobileConnectionsRepositoryKairos;
        VarHandle.storeStoreFence();
        return ((BuildScope) obj).foldState(EventsKt.mapNotNull(mobileEvents, demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0), SetsKt__SetsKt.emptySet(), TaggingKt.nameTag("DemoMobileConnectionsRepositoryKairos.activeMobileSubscriptions"), new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda2(1));
    }
}
