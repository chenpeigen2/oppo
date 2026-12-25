package com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel;

import android.content.Context;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.satellite.domain.interactor.DeviceBasedSatelliteInteractor;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DeviceBasedSatelliteViewModelImpl implements DeviceBasedSatelliteViewModel {
    public static final String COL_CARRIER_TEXT = "carrierText";
    public static final String COL_VISIBLE = "visible";
    public static final String COL_VISIBLE_FOR_OOS = "visibleForOos";
    public static final Companion Companion = new Companion();
    public static final long DELAY_DURATION;
    private static final String TAG = "DeviceBasedSatelliteViewModel";
    private final Flow canShowIcon;
    private final StateFlow carrierText;
    private final StateFlow icon;
    private final StateFlow shouldShowIconForOosAfterHysteresis;
    private final StateFlow showIcon;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DELAY_DURATION = DurationKt.toDuration(10, DurationUnit.SECONDS);
    }

    public DeviceBasedSatelliteViewModelImpl(Context context, DeviceBasedSatelliteInteractor deviceBasedSatelliteInteractor, CoroutineScope coroutineScope, AirplaneModeInteractor airplaneModeInteractor, LogBuffer logBuffer, TableLogBuffer tableLogBuffer) {
        Flow flowLogDiffsForTable = deviceBasedSatelliteInteractor.isOpportunisticSatelliteIconEnabled ? DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.transformLatest(deviceBasedSatelliteInteractor.getAreAllConnectionsOutOfService(), new DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1(logBuffer, null))), tableLogBuffer, "vm", COL_VISIBLE_FOR_OOS, false) : FlowKt.flowOf(Boolean.FALSE);
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.shouldShowIconForOosAfterHysteresis = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        Flow flowCombine = FlowKt.combine(deviceBasedSatelliteInteractor.isSatelliteAllowed(), deviceBasedSatelliteInteractor.isSatelliteProvisioned(), new DeviceBasedSatelliteViewModelImpl$canShowIcon$1(3, null));
        this.canShowIcon = flowCombine;
        StateFlow stateFlowStateIn = FlowKt.stateIn(deviceBasedSatelliteInteractor.isOpportunisticSatelliteIconEnabled ? DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.transformLatest(flowCombine, new DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2(null, this, deviceBasedSatelliteInteractor, airplaneModeInteractor))), tableLogBuffer, "vm", "visible", false) : FlowKt.flowOf(bool), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.showIcon = stateFlowStateIn;
        this.icon = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn, deviceBasedSatelliteInteractor.getConnectionState(), deviceBasedSatelliteInteractor.getSignalStrength(), new DeviceBasedSatelliteViewModelImpl$icon$1(4, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.carrierText = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(stateFlowStateIn, deviceBasedSatelliteInteractor.getConnectionState(), new DeviceBasedSatelliteViewModelImpl$carrierText$1(logBuffer, context, null))), tableLogBuffer, "vm", COL_CARRIER_TEXT, (String) null), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModel
    public StateFlow getCarrierText() {
        return this.carrierText;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModel
    public StateFlow getIcon() {
        return this.icon;
    }
}
