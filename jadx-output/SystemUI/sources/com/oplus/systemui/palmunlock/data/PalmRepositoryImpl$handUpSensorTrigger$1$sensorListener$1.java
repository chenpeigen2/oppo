package com.oplus.systemui.palmunlock.data;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PalmRepositoryImpl$handUpSensorTrigger$1$sensorListener$1 implements SensorEventListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent != null) {
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            float[] fArr = sensorEvent.values;
            if (fArr != null) {
                if ((fArr.length == 0) || fArr[0] != 5.0f) {
                    return;
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "PalmRepositoryImpl-->HandUpSensorTrigger onSensorChanged() ...");
                }
                producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
            }
        }
    }
}
