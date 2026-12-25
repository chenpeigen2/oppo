package com.android.systemui.util.sensors;

import com.android.systemui.util.sensors.ThresholdSensor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ProximitySensorImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ThresholdSensorEvent f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ThresholdSensorEvent thresholdSensorEvent = this.f$0;
        boolean z = ProximitySensorImpl.DEBUG;
        ((ThresholdSensor.Listener) obj).onThresholdCrossed(thresholdSensorEvent);
    }
}
