package com.android.systemui.lowlight;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AmbientLightModeMonitorImpl$mSensorEventListener$1 implements SensorEventListener {
    public /* synthetic */ AmbientLightModeMonitorImpl this$0;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.values.length != 0) {
            this.this$0.lightSensor.getAlgorithm().onUpdateLightSensorEvent(sensorEvent.values[0]);
        } else if (AmbientLightModeMonitorImpl.DEBUG) {
            Log.w("AmbientLightModeMonitor", "SensorEvent doesn't have any value");
        }
    }
}
