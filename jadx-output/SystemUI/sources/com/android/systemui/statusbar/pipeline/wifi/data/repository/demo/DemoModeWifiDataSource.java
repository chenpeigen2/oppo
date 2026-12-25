package com.android.systemui.statusbar.pipeline.wifi.data.repository.demo;

import com.android.systemui.demomode.DemoModeController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DemoModeWifiDataSource {
    public static final Companion Companion = new Companion();
    private final Flow _wifiCommands;
    private final Flow demoCommandStream;
    private final SharedFlow wifiEvents;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DemoModeWifiDataSource(DemoModeController demoModeController, CoroutineScope coroutineScope) {
        Flow flowDemoFlowForCommand = demoModeController.demoFlowForCommand("network");
        this.demoCommandStream = flowDemoFlowForCommand;
        DemoModeWifiDataSource$special$$inlined$map$1 demoModeWifiDataSource$special$$inlined$map$1 = new DemoModeWifiDataSource$special$$inlined$map$1();
        demoModeWifiDataSource$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDemoFlowForCommand;
        demoModeWifiDataSource$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this._wifiCommands = demoModeWifiDataSource$special$$inlined$map$1;
        this.wifiEvents = FlowKt.shareIn(demoModeWifiDataSource$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), 0);
    }

    public static int toActivity(String str) {
        if (str == null) {
            return 0;
        }
        int iHashCode = str.hashCode();
        return iHashCode != 3365 ? iHashCode != 110414 ? (iHashCode == 100357129 && str.equals("inout")) ? 3 : 0 : !str.equals("out") ? 0 : 2 : !str.equals("in") ? 0 : 1;
    }

    public final SharedFlow getWifiEvents() {
        return this.wifiEvents;
    }
}
