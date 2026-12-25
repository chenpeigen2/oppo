package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.telephony.satellite.SatelliteModemStateCallback;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$cb$1 implements SatelliteModemStateCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    public final void onSatelliteModemStateChanged(int i) {
        DeviceBasedSatelliteRepositoryImpl.Companion companion = DeviceBasedSatelliteRepositoryImpl.Companion;
        LogBuffer logBuffer = this.this$0.logBuffer;
        DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0 deviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(3);
        companion.getClass();
        LogLevel logLevel = LogLevel.INFO;
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("DeviceBasedSatelliteRepo", logLevel, deviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0, null);
            logMessageObtain.setInt1(i);
            logBuffer.commit(logMessageObtain);
        }
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(SatelliteConnectionState.Companion.fromModemState(i));
    }
}
