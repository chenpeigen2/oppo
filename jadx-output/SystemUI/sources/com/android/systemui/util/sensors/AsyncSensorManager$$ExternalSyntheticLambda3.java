package com.android.systemui.util.sensors;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class AsyncSensorManager$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AsyncSensorManager f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AsyncSensorManager asyncSensorManager = this.f$0;
                Sensor sensor = (Sensor) this.f$1;
                SensorEventListener sensorEventListener = (SensorEventListener) this.f$2;
                SensorManager sensorManager = asyncSensorManager.mInner;
                if (sensor != null) {
                    sensorManager.unregisterListener(sensorEventListener, sensor);
                    break;
                } else {
                    sensorManager.unregisterListener(sensorEventListener);
                    break;
                }
            default:
                AsyncSensorManager asyncSensorManager2 = this.f$0;
                asyncSensorManager2.mInner.registerDynamicSensorCallback((SensorManager.DynamicSensorCallback) this.f$1, (Handler) this.f$2);
                break;
        }
    }
}
