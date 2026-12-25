package com.android.systemui.statusbar.pipeline.wifi.data.repository;

import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.DemoWifiRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WifiRepositorySwitcher implements WifiRepository {
    private final StateFlow activeRepo;
    private final DemoWifiRepository demoImpl;
    private final DemoModeController demoModeController;
    private final StateFlow isDemoMode;
    private final StateFlow isWifiDefault;
    private final StateFlow isWifiEnabled;
    private final RealWifiRepository realImpl;
    private final StateFlow secondaryNetworks;
    private final StateFlow wifiActivity;
    private final StateFlow wifiNetwork;
    private final StateFlow wifiScanResults;
    private final StateFlow wifiToggleState;

    public static WifiRepository $r8$lambda$25ASv11hC9y8TvREgBw9X60Aa5U(WifiRepositorySwitcher wifiRepositorySwitcher, boolean z) {
        return z ? wifiRepositorySwitcher.demoImpl : wifiRepositorySwitcher.realImpl;
    }

    public WifiRepositorySwitcher(RealWifiRepository realWifiRepository, DemoWifiRepository demoWifiRepository, DemoModeController demoModeController, CoroutineScope coroutineScope) {
        this.realImpl = realWifiRepository;
        this.demoImpl = demoWifiRepository;
        this.demoModeController = demoModeController;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new WifiRepositorySwitcher$isDemoMode$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowConflatedCallbackFlow, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(demoModeController.isInDemoMode));
        this.isDemoMode = stateFlowStateIn;
        WifiRepositorySwitcher$$ExternalSyntheticLambda0 wifiRepositorySwitcher$$ExternalSyntheticLambda0 = new WifiRepositorySwitcher$$ExternalSyntheticLambda0();
        wifiRepositorySwitcher$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(stateFlowStateIn);
        WifiRepositorySwitcher$special$$inlined$mapDirect$1 wifiRepositorySwitcher$special$$inlined$mapDirect$1 = new WifiRepositorySwitcher$special$$inlined$mapDirect$1();
        wifiRepositorySwitcher$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        wifiRepositorySwitcher$special$$inlined$mapDirect$1.$callee$inlined = wifiRepositorySwitcher$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(wifiRepositorySwitcher$special$$inlined$mapDirect$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realWifiRepository);
        this.activeRepo = stateFlowStateIn2;
        this.isWifiEnabled = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realWifiRepository.isWifiEnabled().getValue());
        this.isWifiDefault = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realWifiRepository.isWifiDefault().getValue());
        this.wifiNetwork = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$3(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realWifiRepository.getWifiNetwork().getValue());
        this.secondaryNetworks = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$4(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realWifiRepository.getSecondaryNetworks().getValue());
        this.wifiActivity = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$5(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realWifiRepository.getWifiActivity().getValue());
        this.wifiScanResults = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$6(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realWifiRepository.getWifiScanResults().getValue());
        this.wifiToggleState = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new WifiRepositorySwitcher$special$$inlined$flatMapLatest$7(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realWifiRepository.getWifiToggleState().getValue());
    }

    public static /* synthetic */ void getActiveRepo$annotations() {
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void enableWifi() {
        ((WifiRepository) this.activeRepo.getValue()).enableWifi();
    }

    public final StateFlow getActiveRepo() {
        return this.activeRepo;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getSecondaryNetworks() {
        return this.secondaryNetworks;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiActivity() {
        return this.wifiActivity;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiNetwork() {
        return this.wifiNetwork;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiScanResults() {
        return this.wifiScanResults;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiToggleState() {
        return this.wifiToggleState;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow isWifiDefault() {
        return this.isWifiDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow isWifiEnabled() {
        return this.isWifiEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void pauseWifi() {
        ((WifiRepository) this.activeRepo.getValue()).pauseWifi();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void scanForWifi() {
        ((WifiRepository) this.activeRepo.getValue()).scanForWifi();
    }
}
