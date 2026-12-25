package com.android.systemui.statusbar.pipeline.satellite.data;

import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface RealDeviceBasedSatelliteRepository extends DeviceBasedSatelliteRepository {
    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    /* synthetic */ StateFlow getConnectionState();

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    /* synthetic */ StateFlow getSignalStrength();

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    /* synthetic */ StateFlow isSatelliteAllowedForCurrentLocation();

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    /* synthetic */ StateFlow isSatelliteProvisioned();
}
