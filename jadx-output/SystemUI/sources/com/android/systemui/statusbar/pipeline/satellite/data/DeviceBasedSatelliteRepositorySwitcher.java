package com.android.systemui.statusbar.pipeline.satellite.data;

import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceBasedSatelliteRepositorySwitcher implements DeviceBasedSatelliteRepository {
    private final StateFlow activeRepo;
    private final StateFlow connectionState;
    private final DemoDeviceBasedSatelliteRepository demoImpl;
    private final DemoModeController demoModeController;
    private final StateFlow isDemoMode;
    private final StateFlow isSatelliteAllowedForCurrentLocation;
    private final StateFlow isSatelliteProvisioned;
    private final RealDeviceBasedSatelliteRepository realImpl;
    private final StateFlow signalStrength;

    public static DeviceBasedSatelliteRepository $r8$lambda$0251C3cuDrn1TjTngZ_HRODASLs(DeviceBasedSatelliteRepositorySwitcher deviceBasedSatelliteRepositorySwitcher, boolean z) {
        return z ? deviceBasedSatelliteRepositorySwitcher.demoImpl : deviceBasedSatelliteRepositorySwitcher.realImpl;
    }

    public DeviceBasedSatelliteRepositorySwitcher(RealDeviceBasedSatelliteRepository realDeviceBasedSatelliteRepository, DemoDeviceBasedSatelliteRepository demoDeviceBasedSatelliteRepository, DemoModeController demoModeController, CoroutineScope coroutineScope) {
        this.realImpl = realDeviceBasedSatelliteRepository;
        this.demoImpl = demoDeviceBasedSatelliteRepository;
        this.demoModeController = demoModeController;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositorySwitcher$isDemoMode$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowConflatedCallbackFlow, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(demoModeController.isInDemoMode));
        this.isDemoMode = stateFlowStateIn;
        DeviceBasedSatelliteRepositorySwitcher$$ExternalSyntheticLambda0 deviceBasedSatelliteRepositorySwitcher$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteRepositorySwitcher$$ExternalSyntheticLambda0();
        deviceBasedSatelliteRepositorySwitcher$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(stateFlowStateIn);
        DeviceBasedSatelliteRepositorySwitcher$special$$inlined$mapDirect$1 deviceBasedSatelliteRepositorySwitcher$special$$inlined$mapDirect$1 = new DeviceBasedSatelliteRepositorySwitcher$special$$inlined$mapDirect$1();
        deviceBasedSatelliteRepositorySwitcher$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        deviceBasedSatelliteRepositorySwitcher$special$$inlined$mapDirect$1.$callee$inlined = deviceBasedSatelliteRepositorySwitcher$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(deviceBasedSatelliteRepositorySwitcher$special$$inlined$mapDirect$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realDeviceBasedSatelliteRepository);
        this.activeRepo = stateFlowStateIn2;
        this.isSatelliteProvisioned = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new DeviceBasedSatelliteRepositorySwitcher$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realDeviceBasedSatelliteRepository.isSatelliteProvisioned().getValue());
        this.connectionState = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new DeviceBasedSatelliteRepositorySwitcher$special$$inlined$flatMapLatest$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realDeviceBasedSatelliteRepository.getConnectionState().getValue());
        this.signalStrength = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new DeviceBasedSatelliteRepositorySwitcher$special$$inlined$flatMapLatest$3(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realDeviceBasedSatelliteRepository.getSignalStrength().getValue());
        this.isSatelliteAllowedForCurrentLocation = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new DeviceBasedSatelliteRepositorySwitcher$special$$inlined$flatMapLatest$4(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), realDeviceBasedSatelliteRepository.isSatelliteAllowedForCurrentLocation().getValue());
    }

    public static /* synthetic */ void getActiveRepo$annotations() {
    }

    public final StateFlow getActiveRepo() {
        return this.activeRepo;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public StateFlow getConnectionState() {
        return this.connectionState;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public StateFlow getSignalStrength() {
        return this.signalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final boolean isOpportunisticSatelliteIconEnabled() {
        return ((DeviceBasedSatelliteRepository) this.activeRepo.getValue()).isOpportunisticSatelliteIconEnabled();
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public StateFlow isSatelliteAllowedForCurrentLocation() {
        return this.isSatelliteAllowedForCurrentLocation;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public StateFlow isSatelliteProvisioned() {
        return this.isSatelliteProvisioned;
    }
}
