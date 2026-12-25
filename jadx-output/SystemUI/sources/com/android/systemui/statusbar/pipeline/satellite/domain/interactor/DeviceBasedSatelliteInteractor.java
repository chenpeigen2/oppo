package com.android.systemui.statusbar.pipeline.satellite.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceBasedSatelliteInteractor {
    public static final String COL_ALLOWED = "allowed";
    public static final String COL_ALL_OOS = "allConnsOOS";
    public static final String COL_FULL_OOS = "allOosAndNoEmer";
    public static final String COL_LEVEL = "level";
    public static final Companion Companion = new Companion();
    public static final String TAG = "DeviceBasedSatelliteInteractor";
    private final Flow allConnectionsOos;
    private final StateFlow areAllConnectionsOutOfService;
    private final StateFlow connectionState;
    private final Flow isAnyConnectionNtn;
    public final boolean isOpportunisticSatelliteIconEnabled;
    private final StateFlow isSatelliteAllowed;
    private final StateFlow isSatelliteProvisioned;
    private final Flow isWifiActive;
    private final LogBuffer logBuffer;
    private final DeviceBasedSatelliteRepository repo;
    private final StateFlow signalStrength;
    private final TableLogBuffer tableLog;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DeviceBasedSatelliteInteractor(DeviceBasedSatelliteRepository deviceBasedSatelliteRepository, MobileIconsInteractor mobileIconsInteractor, WifiInteractor wifiInteractor, CoroutineScope coroutineScope, LogBuffer logBuffer, TableLogBuffer tableLogBuffer) {
        this.repo = deviceBasedSatelliteRepository;
        this.logBuffer = logBuffer;
        this.tableLog = tableLogBuffer;
        this.isOpportunisticSatelliteIconEnabled = deviceBasedSatelliteRepository.isOpportunisticSatelliteIconEnabled();
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable((Flow) deviceBasedSatelliteRepository.isSatelliteAllowedForCurrentLocation(), tableLogBuffer, "", COL_ALLOWED, false);
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isSatelliteAllowed = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        StateFlow connectionState = deviceBasedSatelliteRepository.getConnectionState();
        SatelliteConnectionState satelliteConnectionState = SatelliteConnectionState.Off;
        this.connectionState = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(connectionState, tableLogBuffer, "", satelliteConnectionState), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), satelliteConnectionState);
        this.signalStrength = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) deviceBasedSatelliteRepository.getSignalStrength(), tableLogBuffer, "", "level", 0), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.isSatelliteProvisioned = deviceBasedSatelliteRepository.isSatelliteProvisioned();
        Flow wifiNetwork = wifiInteractor.getWifiNetwork();
        DeviceBasedSatelliteInteractor$special$$inlined$map$1 deviceBasedSatelliteInteractor$special$$inlined$map$1 = new DeviceBasedSatelliteInteractor$special$$inlined$map$1(0);
        deviceBasedSatelliteInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = wifiNetwork;
        VarHandle.storeStoreFence();
        this.isWifiActive = deviceBasedSatelliteInteractor$special$$inlined$map$1;
        StateFlow icons = mobileIconsInteractor.getIcons();
        Boolean bool2 = Boolean.TRUE;
        DeviceBasedSatelliteInteractor$special$$inlined$map$1 deviceBasedSatelliteInteractor$special$$inlined$map$12 = new DeviceBasedSatelliteInteractor$special$$inlined$map$1(1);
        deviceBasedSatelliteInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = icons;
        VarHandle.storeStoreFence();
        Flow flowLogDiffsForTable2 = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.transformLatest(deviceBasedSatelliteInteractor$special$$inlined$map$12, new DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2(null, bool2))), tableLogBuffer, "", COL_ALL_OOS, true);
        this.allConnectionsOos = flowLogDiffsForTable2;
        this.areAllConnectionsOutOfService = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(flowLogDiffsForTable2, mobileIconsInteractor.isDeviceInEmergencyCallsOnlyMode(), new DeviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1(this, null))), tableLogBuffer, "", COL_FULL_OOS, true), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool2);
        StateFlow icons2 = mobileIconsInteractor.getIcons();
        DeviceBasedSatelliteInteractor$special$$inlined$map$1 deviceBasedSatelliteInteractor$special$$inlined$map$13 = new DeviceBasedSatelliteInteractor$special$$inlined$map$1(2);
        deviceBasedSatelliteInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = icons2;
        VarHandle.storeStoreFence();
        this.isAnyConnectionNtn = FlowKt.transformLatest(deviceBasedSatelliteInteractor$special$$inlined$map$13, new DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4(null, bool));
    }

    public final StateFlow getAreAllConnectionsOutOfService() {
        return this.areAllConnectionsOutOfService;
    }

    public final StateFlow getConnectionState() {
        return this.connectionState;
    }

    public final DeviceBasedSatelliteRepository getRepo() {
        return this.repo;
    }

    public final StateFlow getSignalStrength() {
        return this.signalStrength;
    }

    public final Flow isAnyConnectionNtn() {
        return this.isAnyConnectionNtn;
    }

    public final StateFlow isSatelliteAllowed() {
        return this.isSatelliteAllowed;
    }

    public final StateFlow isSatelliteProvisioned() {
        return this.isSatelliteProvisioned;
    }

    public final Flow isWifiActive() {
        return this.isWifiActive;
    }
}
