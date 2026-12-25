package com.android.systemui.util.sensors;

import com.android.systemui.plugins.SensorManagerPlugin;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AsyncSensorManager$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AsyncSensorManager f$0;
    public /* synthetic */ SensorManagerPlugin.Sensor f$1;
    public /* synthetic */ SensorManagerPlugin.SensorEventListener f$2;

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                AsyncSensorManager asyncSensorManager = this.f$0;
                SensorManagerPlugin.Sensor sensor = this.f$1;
                SensorManagerPlugin.SensorEventListener sensorEventListener = this.f$2;
                while (i < ((ArrayList) asyncSensorManager.mPlugins).size()) {
                    ((SensorManagerPlugin) ((ArrayList) asyncSensorManager.mPlugins).get(i)).unregisterListener(sensor, sensorEventListener);
                    i++;
                }
                break;
            default:
                AsyncSensorManager asyncSensorManager2 = this.f$0;
                SensorManagerPlugin.Sensor sensor2 = this.f$1;
                SensorManagerPlugin.SensorEventListener sensorEventListener2 = this.f$2;
                while (i < ((ArrayList) asyncSensorManager2.mPlugins).size()) {
                    ((SensorManagerPlugin) ((ArrayList) asyncSensorManager2.mPlugins).get(i)).registerListener(sensor2, sensorEventListener2);
                    i++;
                }
                break;
        }
    }
}
