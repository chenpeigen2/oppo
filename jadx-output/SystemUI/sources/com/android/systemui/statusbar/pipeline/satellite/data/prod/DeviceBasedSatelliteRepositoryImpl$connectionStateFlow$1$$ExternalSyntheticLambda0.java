package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.os.DeadObjectException;
import android.telephony.satellite.SatelliteManager;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Ref$BooleanRef ref$BooleanRef = this.f$0;
                SatelliteManager satelliteManager = (SatelliteManager) this.f$1;
                DeviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$cb$1 deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$cb$1 = (DeviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$cb$1) this.f$2;
                if (ref$BooleanRef.element) {
                    satelliteManager.unregisterForModemStateChanged(deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$cb$1);
                }
                break;
            default:
                Ref$BooleanRef ref$BooleanRef2 = this.f$0;
                DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = (DeviceBasedSatelliteRepositoryImpl) this.f$1;
                DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1 deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1 = (DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1) this.f$2;
                if (ref$BooleanRef2.element) {
                    DeviceBasedSatelliteRepositoryImpl.Companion.i$default(DeviceBasedSatelliteRepositoryImpl.Companion, deviceBasedSatelliteRepositoryImpl.logBuffer, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(8));
                    try {
                        deviceBasedSatelliteRepositoryImpl.satelliteManager.unregisterForSupportedStateChanged(deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1);
                    } catch (DeadObjectException e) {
                        DeviceBasedSatelliteRepositoryImpl.Companion.access$e(DeviceBasedSatelliteRepositoryImpl.Companion, deviceBasedSatelliteRepositoryImpl.logBuffer, "error unregistering for supported state change", e);
                    } catch (RuntimeException e2) {
                        DeviceBasedSatelliteRepositoryImpl.Companion.access$e(DeviceBasedSatelliteRepositoryImpl.Companion, deviceBasedSatelliteRepositoryImpl.logBuffer, "error unregistering for supported state change", e2);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
