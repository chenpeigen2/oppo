package com.android.systemui.statusbar.pipeline.wifi.data.repository.demo;

import com.android.systemui.KairosActivatable;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import javax.inject.Provider;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DemoModeWifiDataSourceKairos implements KairosActivatable {
    private final KairosBuilder kairosBuilder;
    private final DemoModeWifiDataSource unwrapped;
    private final Events wifiEvents;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Module {
        public static final Module INSTANCE = new Module();

        public final Set<KairosActivatable> kairosActivatable(Provider provider) {
            return SetsKt__SetsKt.emptySet();
        }
    }

    public static Events $r8$lambda$iUXGZMJAsXF5vWaBhBtc40imM_o(DemoModeWifiDataSourceKairos demoModeWifiDataSourceKairos, BuildScope buildScope) {
        Events events = buildScope.toEvents(demoModeWifiDataSourceKairos.unwrapped.getWifiEvents(), TaggingKt.nameTag("DemoModeWifiDataSourceKairos.wifiEvents"));
        BuildScope.observeSync$default(buildScope, null, events, 3);
        return events;
    }

    public DemoModeWifiDataSourceKairos(DemoModeWifiDataSource demoModeWifiDataSource) {
        KairosBuilder kairosBuilder = KairosBuilderKt.kairosBuilder();
        this.unwrapped = demoModeWifiDataSource;
        this.kairosBuilder = kairosBuilder;
        DemoModeWifiDataSourceKairos$$ExternalSyntheticLambda0 demoModeWifiDataSourceKairos$$ExternalSyntheticLambda0 = new DemoModeWifiDataSourceKairos$$ExternalSyntheticLambda0();
        demoModeWifiDataSourceKairos$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.wifiEvents = kairosBuilder.buildEvents(demoModeWifiDataSourceKairos$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.KairosActivatable
    public void activate(BuildScope buildScope) {
        this.kairosBuilder.activate(buildScope);
    }

    public final Events getWifiEvents() {
        return this.wifiEvents;
    }
}
