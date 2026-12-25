package com.oplus.systemui.aod.aodclock.util;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class DeviceLightUtils {
    public static SensorManager sSensorManager;

    public static void registerLightSensor(Context context, SensorEventListener sensorEventListener) {
        if (context == null || sensorEventListener == null) {
            return;
        }
        if (sSensorManager == null) {
            sSensorManager = (SensorManager) context.getSystemService("sensor");
        }
        Sensor defaultSensor = sSensorManager.getDefaultSensor(5);
        if (defaultSensor != null) {
            sSensorManager.registerListener(sensorEventListener, defaultSensor, 3);
        }
    }
}
