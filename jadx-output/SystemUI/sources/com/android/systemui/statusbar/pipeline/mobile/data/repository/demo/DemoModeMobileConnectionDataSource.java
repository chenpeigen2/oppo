package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.demomode.DemoModeController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DemoModeMobileConnectionDataSource {
    private final Flow _mobileCommands;
    private final Flow demoCommandStream;
    private final SharedFlow mobileEvents;

    public DemoModeMobileConnectionDataSource(DemoModeController demoModeController, CoroutineScope coroutineScope) {
        Flow flowDemoFlowForCommand = demoModeController.demoFlowForCommand("network");
        this.demoCommandStream = flowDemoFlowForCommand;
        DemoModeMobileConnectionDataSource$special$$inlined$map$1 demoModeMobileConnectionDataSource$special$$inlined$map$1 = new DemoModeMobileConnectionDataSource$special$$inlined$map$1();
        demoModeMobileConnectionDataSource$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDemoFlowForCommand;
        demoModeMobileConnectionDataSource$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this._mobileCommands = demoModeMobileConnectionDataSource$special$$inlined$map$1;
        this.mobileEvents = FlowKt.shareIn(demoModeMobileConnectionDataSource$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), 0);
    }

    public final SharedFlow getMobileEvents() {
        return this.mobileEvents;
    }
}
