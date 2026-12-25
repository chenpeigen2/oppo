package com.android.systemui.util.sensors;

import com.android.systemui.util.sensors.ThresholdSensor;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ThresholdSensorImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ long f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z = this.f$0;
        long j = this.f$1;
        ThresholdSensorEvent thresholdSensorEvent = new ThresholdSensorEvent();
        thresholdSensorEvent.mBelow = z;
        thresholdSensorEvent.mTimestampNs = j;
        VarHandle.storeStoreFence();
        ((ThresholdSensor.Listener) obj).onThresholdCrossed(thresholdSensorEvent);
    }
}
