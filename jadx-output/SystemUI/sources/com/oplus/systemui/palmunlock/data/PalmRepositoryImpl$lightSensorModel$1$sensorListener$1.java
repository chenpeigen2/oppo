package com.oplus.systemui.palmunlock.data;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PalmRepositoryImpl$lightSensorModel$1$sensorListener$1 implements SensorEventListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent != null) {
            ProducerScope producerScope = this.$$this$callbackFlow;
            float[] fArr = sensorEvent.values;
            if (fArr != null) {
                if (fArr.length == 0) {
                    return;
                }
                producerScope.mo11133trySendJP2dKIU(Float.valueOf(fArr[0]));
            }
        }
    }
}
