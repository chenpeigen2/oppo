package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.os.OutcomeReceiver;
import android.telephony.satellite.SatelliteManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1 implements OutcomeReceiver {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    @Override // android.os.OutcomeReceiver
    public final void onError(Throwable th) {
        DeviceBasedSatelliteRepositoryImpl.Companion.access$e(DeviceBasedSatelliteRepositoryImpl.Companion, this.this$0.logBuffer, "requestIsProvisioned.onError:", (SatelliteManager.SatelliteException) th);
        this.$continuation.resumeWith(Result.m10817constructorimpl(Boolean.FALSE));
    }

    @Override // android.os.OutcomeReceiver
    public final void onResult(Object obj) {
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        DeviceBasedSatelliteRepositoryImpl.Companion companion = DeviceBasedSatelliteRepositoryImpl.Companion;
        LogBuffer logBuffer = this.this$0.logBuffer;
        DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1 deviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1 = new DeviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1();
        deviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1.$result = zBooleanValue;
        VarHandle.storeStoreFence();
        DeviceBasedSatelliteRepositoryImpl.Companion.i$default(companion, logBuffer, deviceBasedSatelliteRepositoryImpl$queryIsSatelliteProvisioned$2$1$receiver$1$onResult$1);
        this.$continuation.resumeWith(Result.m10817constructorimpl(bool));
    }
}
