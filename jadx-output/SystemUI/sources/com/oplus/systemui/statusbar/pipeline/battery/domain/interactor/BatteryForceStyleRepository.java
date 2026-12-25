package com.oplus.systemui.statusbar.pipeline.battery.domain.interactor;

import com.oplus.systemui.statusbar.SysUiStateControllerImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BatteryForceStyleRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BatteryForceStyleRepository";
    private final MutableStateFlow forceShowStyle;
    private final ForceShowStyleInteractor homeInteractor;
    private final Flow isFiltered;
    private final ForceShowStyleInteractor keyguardInteractor;
    private final ForceShowStyleInteractor qsInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BatteryForceStyleRepository(SysUiStateControllerImpl sysUiStateControllerImpl) {
        MutableStateFlow mutableStateFlow = null;
        Flow flowFlowCombine = FlowKt.flowCombine(sysUiStateControllerImpl.isKeyguardShowing(), sysUiStateControllerImpl.isPanelExpanded(), new BatteryForceStyleRepository$isFiltered$1(3, null));
        this.isFiltered = flowFlowCombine;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this.forceShowStyle = MutableStateFlow;
        this.homeInteractor = new ForceShowStyleInteractor(MutableStateFlow, flowFlowCombine, true, sysUiStateControllerImpl.isPanelExpanded());
        this.qsInteractor = new ForceShowStyleInteractor(MutableStateFlow, flowFlowCombine, 8);
        this.keyguardInteractor = new ForceShowStyleInteractor(mutableStateFlow, mutableStateFlow, 15);
    }

    public final ForceShowStyleInteractor getHomeInteractor() {
        return this.homeInteractor;
    }

    public final ForceShowStyleInteractor getKeyguardInteractor() {
        return this.keyguardInteractor;
    }

    public final ForceShowStyleInteractor getQsInteractor() {
        return this.qsInteractor;
    }
}
