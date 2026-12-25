package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.telephony.satellite.SatelliteManager;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceBasedSatelliteRepositoryImpl$signalStrengthFlow$1$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ SatelliteManager f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ DeviceBasedSatelliteRepositoryImpl f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Ref$BooleanRef ref$BooleanRef = this.f$0;
                SatelliteManager satelliteManager = this.f$1;
                DeviceBasedSatelliteRepositoryImpl$signalStrengthFlow$1$cb$1 deviceBasedSatelliteRepositoryImpl$signalStrengthFlow$1$cb$1 = (DeviceBasedSatelliteRepositoryImpl$signalStrengthFlow$1$cb$1) this.f$2;
                DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = this.f$3;
                if (ref$BooleanRef.element) {
                    satelliteManager.unregisterForNtnSignalStrengthChanged(deviceBasedSatelliteRepositoryImpl$signalStrengthFlow$1$cb$1);
                    DeviceBasedSatelliteRepositoryImpl.Companion.i$default(DeviceBasedSatelliteRepositoryImpl.Companion, deviceBasedSatelliteRepositoryImpl.logBuffer, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(12));
                }
                break;
            case 1:
                Ref$BooleanRef ref$BooleanRef2 = this.f$0;
                DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl2 = this.f$3;
                SatelliteManager satelliteManager2 = this.f$1;
                DeviceBasedSatelliteRepositoryImpl$isSatelliteAvailableFlow$1$callback$1 deviceBasedSatelliteRepositoryImpl$isSatelliteAvailableFlow$1$callback$1 = (DeviceBasedSatelliteRepositoryImpl$isSatelliteAvailableFlow$1$callback$1) this.f$2;
                if (ref$BooleanRef2.element) {
                    DeviceBasedSatelliteRepositoryImpl.Companion.i$default(DeviceBasedSatelliteRepositoryImpl.Companion, deviceBasedSatelliteRepositoryImpl2.logBuffer, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(5));
                    satelliteManager2.unregisterForCommunicationAccessStateChanged(deviceBasedSatelliteRepositoryImpl$isSatelliteAvailableFlow$1$callback$1);
                }
                break;
            default:
                Ref$BooleanRef ref$BooleanRef3 = this.f$0;
                DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl3 = this.f$3;
                SatelliteManager satelliteManager3 = this.f$1;
                DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1 deviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1 = (DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1) this.f$2;
                if (ref$BooleanRef3.element) {
                    DeviceBasedSatelliteRepositoryImpl.Companion.i$default(DeviceBasedSatelliteRepositoryImpl.Companion, deviceBasedSatelliteRepositoryImpl3.logBuffer, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(10));
                    satelliteManager3.unregisterForProvisionStateChanged(deviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1$callback$1);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
