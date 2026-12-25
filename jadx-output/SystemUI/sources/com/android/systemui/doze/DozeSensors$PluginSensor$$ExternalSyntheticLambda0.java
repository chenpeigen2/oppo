package com.android.systemui.doze;

import android.os.SystemClock;
import com.android.systemui.doze.DozeSensors;
import com.android.systemui.plugins.SensorManagerPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeSensors$PluginSensor$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DozeSensors.PluginSensor f$0;
    public /* synthetic */ SensorManagerPlugin.SensorEvent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DozeSensors.PluginSensor pluginSensor = this.f$0;
        SensorManagerPlugin.SensorEvent sensorEvent = this.f$1;
        int i = DozeSensors.PluginSensor.$r8$clinit;
        long jUptimeMillis = SystemClock.uptimeMillis();
        DozeSensors dozeSensors = DozeSensors.this;
        if (jUptimeMillis < dozeSensors.mDebounceFrom + pluginSensor.mDebounce) {
            DozeLog dozeLog = dozeSensors.mDozeLog;
            dozeLog.mLogger.logSensorEventDropped(pluginSensor.mPulseReason, "debounce");
        } else {
            DozeTriggers$$ExternalSyntheticLambda1 dozeTriggers$$ExternalSyntheticLambda1 = dozeSensors.mSensorCallback;
            dozeTriggers$$ExternalSyntheticLambda1.f$0.onSensor(pluginSensor.mPulseReason, -1.0f, -1.0f, sensorEvent.getValues());
        }
    }
}
