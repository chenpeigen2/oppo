package com.android.systemui.statusbar.pipeline.satellite.data.demo;

import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DemoDeviceBasedSatelliteDataSource {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    private static final DemoSatelliteEvent DEFAULT_VALUE = new DemoSatelliteEvent(SatelliteConnectionState.Unknown, 0);
    private final Flow _satelliteCommands;
    private final Flow demoCommandStream;
    private final StateFlow satelliteEvents;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DemoSatelliteEvent getDEFAULT_VALUE() {
            return DemoDeviceBasedSatelliteDataSource.DEFAULT_VALUE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DemoSatelliteEvent {
        private final SatelliteConnectionState connectionState;
        public final int signalStrength;

        public DemoSatelliteEvent(SatelliteConnectionState satelliteConnectionState, int i) {
            this.connectionState = satelliteConnectionState;
            this.signalStrength = i;
        }

        public final SatelliteConnectionState component1() {
            return this.connectionState;
        }

        public final DemoSatelliteEvent copy(SatelliteConnectionState satelliteConnectionState, int i) {
            return new DemoSatelliteEvent(satelliteConnectionState, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DemoSatelliteEvent)) {
                return false;
            }
            DemoSatelliteEvent demoSatelliteEvent = (DemoSatelliteEvent) obj;
            return this.connectionState == demoSatelliteEvent.connectionState && this.signalStrength == demoSatelliteEvent.signalStrength;
        }

        public final SatelliteConnectionState getConnectionState() {
            return this.connectionState;
        }

        public final int getSignalStrength() {
            return this.signalStrength;
        }

        public final int hashCode() {
            return Integer.hashCode(this.signalStrength) + (this.connectionState.hashCode() * 31);
        }

        public String toString() {
            return "DemoSatelliteEvent(connectionState=" + this.connectionState + ", signalStrength=" + this.signalStrength + ")";
        }
    }

    public DemoDeviceBasedSatelliteDataSource(DemoModeController demoModeController, CoroutineScope coroutineScope) {
        Flow flowDemoFlowForCommand = demoModeController.demoFlowForCommand("network");
        this.demoCommandStream = flowDemoFlowForCommand;
        DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1 demoDeviceBasedSatelliteDataSource$special$$inlined$map$1 = new DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1();
        demoDeviceBasedSatelliteDataSource$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDemoFlowForCommand;
        demoDeviceBasedSatelliteDataSource$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFilterNotNull = FlowKt.filterNotNull(demoDeviceBasedSatelliteDataSource$special$$inlined$map$1);
        this._satelliteCommands = flowFilterNotNull;
        this.satelliteEvents = FlowKt.stateIn(flowFilterNotNull, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), DEFAULT_VALUE);
    }

    public final StateFlow getSatelliteEvents() {
        return this.satelliteEvents;
    }
}
