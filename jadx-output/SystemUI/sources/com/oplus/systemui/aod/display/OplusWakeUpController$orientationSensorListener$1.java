package com.oplus.systemui.aod.display;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusWakeUpController$orientationSensorListener$1 implements SensorEventListener {
    public /* synthetic */ OplusWakeUpController this$0;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i = (int) sensorEvent.values[0];
        ExifInterface$$ExternalSyntheticOutline1.m(i, "onSensorChanged Ori-val=", "OplusWakeUpController");
        boolean z = i == 2;
        if (this.this$0.lastReportedUpsideDown == null || !Intrinsics.areEqual(this.this$0.lastReportedUpsideDown, Boolean.valueOf(z))) {
            this.this$0.lastReportedUpsideDown = Boolean.valueOf(z);
            OplusWakeUpController oplusWakeUpController = this.this$0;
            oplusWakeUpController.notifyOrientationCallback(Intrinsics.areEqual(oplusWakeUpController.lastReportedUpsideDown, Boolean.TRUE));
        }
    }
}
