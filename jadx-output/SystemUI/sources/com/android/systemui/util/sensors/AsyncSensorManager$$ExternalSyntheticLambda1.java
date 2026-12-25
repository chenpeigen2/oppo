package com.android.systemui.util.sensors;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.os.Handler;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class AsyncSensorManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ AsyncSensorManager f$0;
    public /* synthetic */ SensorEventListener f$1;
    public /* synthetic */ Sensor f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Handler f$5;

    @Override // java.lang.Runnable
    public final void run() {
        AsyncSensorManager asyncSensorManager = this.f$0;
        SensorEventListener sensorEventListener = this.f$1;
        Sensor sensor = this.f$2;
        if (asyncSensorManager.mInner.registerListener(sensorEventListener, sensor, this.f$3, this.f$4, this.f$5)) {
            return;
        }
        Log.e("AsyncSensorManager", "Registering " + sensorEventListener + " for " + sensor + " failed.");
    }
}
