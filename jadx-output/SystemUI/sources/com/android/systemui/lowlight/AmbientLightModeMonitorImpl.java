package com.android.systemui.lowlight;

import android.hardware.SensorEventListener;
import android.util.Log;
import com.android.systemui.lowlight.AmbientLightModeMonitor;
import com.android.systemui.lowlight.shared.model.LightSensor;
import com.android.systemui.util.sensors.AsyncSensorManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AmbientLightModeMonitorImpl implements AmbientLightModeMonitor {
    private final LightSensor lightSensor;
    private final SensorEventListener mSensorEventListener;
    private final AsyncSensorManager sensorManager;
    public static final Companion Companion = new Companion();
    private static final String TAG = "AmbientLightModeMonitor";
    public static final boolean DEBUG = Log.isLoggable(TAG, 3);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AmbientLightModeMonitorImpl(AsyncSensorManager asyncSensorManager, LightSensor lightSensor) {
        this.sensorManager = asyncSensorManager;
        this.lightSensor = lightSensor;
        AmbientLightModeMonitorImpl$mSensorEventListener$1 ambientLightModeMonitorImpl$mSensorEventListener$1 = new AmbientLightModeMonitorImpl$mSensorEventListener$1();
        ambientLightModeMonitorImpl$mSensorEventListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSensorEventListener = ambientLightModeMonitorImpl$mSensorEventListener$1;
    }

    @Override // com.android.systemui.lowlight.AmbientLightModeMonitor
    public void start(AmbientLightModeMonitor.Callback callback) {
        if (DEBUG) {
            Log.d(TAG, "start monitoring ambient light mode");
        }
        LightSensor lightSensor = this.lightSensor;
        lightSensor.getAlgorithm().start(callback);
        this.sensorManager.registerListener(this.mSensorEventListener, lightSensor.getSensor(), 3);
    }

    public final void stop() {
        if (DEBUG) {
            Log.d(TAG, "stop monitoring ambient light mode");
        }
        this.lightSensor.getAlgorithm().stop();
        this.sensorManager.unregisterListener(this.mSensorEventListener);
    }
}
