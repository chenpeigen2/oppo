package com.android.systemui.lowlight.data.repository;

import android.hardware.Sensor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.keyguard.domain.interactor.DevicePostureInteractor;
import com.android.systemui.lowlight.AmbientLightModeMonitor;
import com.android.systemui.lowlight.dagger.AmbientLightModeComponent;
import java.util.Optional;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenAwareAmbientLightModeMonitorRepository implements AmbientLightModeMonitorRepository {
    private final Flow binnedSensor;
    private final DisplayStateInteractor displayStateInteractor;
    private final AmbientLightModeComponent.Factory monitorFactory;
    private final AmbientLightModeMonitor screenOnMonitor;

    public ScreenAwareAmbientLightModeMonitorRepository(Optional<Sensor>[] optionalArr, DevicePostureInteractor devicePostureInteractor, AmbientLightModeMonitor.DebounceAlgorithm debounceAlgorithm, DisplayStateInteractor displayStateInteractor, AmbientLightModeComponent.Factory factory, AmbientLightModeMonitor ambientLightModeMonitor) {
        this.displayStateInteractor = displayStateInteractor;
        this.monitorFactory = factory;
        this.screenOnMonitor = ambientLightModeMonitor;
        this.binnedSensor = FlowKt.mapLatest(devicePostureInteractor.getPosture(), new ScreenAwareAmbientLightModeMonitorRepository$binnedSensor$1(optionalArr, debounceAlgorithm, null));
    }

    @Override // com.android.systemui.lowlight.data.repository.AmbientLightModeMonitorRepository
    public Flow getCurrentMonitor() {
        return FlowKt.transformLatest(this.displayStateInteractor.isDefaultDisplayOff(), new ScreenAwareAmbientLightModeMonitorRepository$special$$inlined$flatMapLatest$1(this, null));
    }
}
