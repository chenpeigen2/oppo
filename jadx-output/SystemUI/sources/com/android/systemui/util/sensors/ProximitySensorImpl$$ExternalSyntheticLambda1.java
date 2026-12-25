package com.android.systemui.util.sensors;

import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.sensors.ThresholdSensor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ProximitySensorImpl$$ExternalSyntheticLambda1 implements ThresholdSensor.Listener {
    public /* synthetic */ ProximitySensorImpl f$0;

    @Override // com.android.systemui.util.sensors.ThresholdSensor.Listener
    public final void onThresholdCrossed(ThresholdSensorEvent thresholdSensorEvent) {
        ProximitySensorImpl proximitySensorImpl = this.f$0;
        ((ExecutionImpl) proximitySensorImpl.mExecution).assertIsMainThread();
        if (proximitySensorImpl.mLastPrimaryEvent == null || thresholdSensorEvent.getBelow() != proximitySensorImpl.mLastPrimaryEvent.getBelow()) {
            proximitySensorImpl.mLastPrimaryEvent = thresholdSensorEvent;
            if (proximitySensorImpl.mSecondarySafe && proximitySensorImpl.mSecondaryThresholdSensor.isLoaded()) {
                StringBuilder sb = new StringBuilder("Primary sensor reported ");
                sb.append(thresholdSensorEvent.getBelow() ? "near" : "far");
                sb.append(". Checking secondary.");
                proximitySensorImpl.logDebug(sb.toString());
                if (proximitySensorImpl.mCancelSecondaryRunnable == null) {
                    proximitySensorImpl.mSecondaryThresholdSensor.resume();
                    return;
                }
                return;
            }
            if (!proximitySensorImpl.mSecondaryThresholdSensor.isLoaded()) {
                proximitySensorImpl.logDebug("Primary sensor event: " + thresholdSensorEvent.getBelow() + ". No secondary.");
                proximitySensorImpl.onSensorEvent(thresholdSensorEvent);
                return;
            }
            if (!thresholdSensorEvent.getBelow()) {
                proximitySensorImpl.onSensorEvent(thresholdSensorEvent);
                return;
            }
            proximitySensorImpl.logDebug("Primary sensor event: " + thresholdSensorEvent.getBelow() + ". Checking secondary.");
            ExecutorImpl.ExecutionToken executionToken = proximitySensorImpl.mCancelSecondaryRunnable;
            if (executionToken != null) {
                executionToken.run();
            }
            proximitySensorImpl.mSecondaryThresholdSensor.resume();
        }
    }
}
