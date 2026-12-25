package com.android.systemui.util.sensors;

import com.android.systemui.util.sensors.ThresholdSensor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ProximityCheck$$ExternalSyntheticLambda1 implements ThresholdSensor.Listener {
    public /* synthetic */ ProximityCheck f$0;

    @Override // com.android.systemui.util.sensors.ThresholdSensor.Listener
    public final void onThresholdCrossed(ThresholdSensorEvent thresholdSensorEvent) {
        ProximityCheck proximityCheck = this.f$0;
        List list = proximityCheck.mCallbacks;
        proximityCheck.mCallbacks = new ArrayList();
        proximityCheck.mSensor.unregister(proximityCheck.mListener);
        proximityCheck.mRegistered.set(false);
        ProximityCheck$$ExternalSyntheticLambda0 proximityCheck$$ExternalSyntheticLambda0 = new ProximityCheck$$ExternalSyntheticLambda0();
        proximityCheck$$ExternalSyntheticLambda0.f$0 = thresholdSensorEvent;
        VarHandle.storeStoreFence();
        ((ArrayList) list).forEach(proximityCheck$$ExternalSyntheticLambda0);
    }
}
