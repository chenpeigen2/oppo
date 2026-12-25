package com.android.systemui.classifier;

import com.android.systemui.classifier.FalsingCollectorImpl;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.util.sensors.ThresholdSensor;
import com.android.systemui.util.sensors.ThresholdSensorEvent;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class FalsingCollectorImpl$$ExternalSyntheticLambda0 implements ThresholdSensor.Listener {
    public /* synthetic */ FalsingCollectorImpl f$0;

    @Override // com.android.systemui.util.sensors.ThresholdSensor.Listener
    public final void onThresholdCrossed(ThresholdSensorEvent thresholdSensorEvent) {
        FalsingManager falsingManager = this.f$0.mFalsingManager;
        FalsingCollectorImpl.ProximityEventImpl proximityEventImpl = new FalsingCollectorImpl.ProximityEventImpl();
        proximityEventImpl.mThresholdSensorEvent = thresholdSensorEvent;
        VarHandle.storeStoreFence();
        falsingManager.onProximityEvent(proximityEventImpl);
    }
}
