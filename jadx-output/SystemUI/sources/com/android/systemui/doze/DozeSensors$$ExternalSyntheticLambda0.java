package com.android.systemui.doze;

import com.android.systemui.doze.DozeSensors;
import com.android.systemui.statusbar.policy.DevicePostureController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeSensors$$ExternalSyntheticLambda0 implements DevicePostureController.Callback {
    public /* synthetic */ DozeSensors f$0;

    @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
    public final void onPostureChanged(int i) {
        DozeSensors dozeSensors = this.f$0;
        if (dozeSensors.mDevicePosture == i) {
            return;
        }
        dozeSensors.mDevicePosture = i;
        for (DozeSensors.TriggerSensor triggerSensor : dozeSensors.mTriggerSensors) {
            triggerSensor.setPosture(dozeSensors.mDevicePosture);
        }
    }
}
