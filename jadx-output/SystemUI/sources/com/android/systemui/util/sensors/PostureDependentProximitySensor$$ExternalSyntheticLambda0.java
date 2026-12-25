package com.android.systemui.util.sensors;

import com.android.systemui.statusbar.policy.DevicePostureController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PostureDependentProximitySensor$$ExternalSyntheticLambda0 implements DevicePostureController.Callback {
    public /* synthetic */ PostureDependentProximitySensor f$0;

    @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
    public final void onPostureChanged(int i) {
        PostureDependentProximitySensor postureDependentProximitySensor = this.f$0;
        int i2 = PostureDependentProximitySensor.$r8$clinit;
        if (postureDependentProximitySensor.mDevicePosture == i) {
            return;
        }
        postureDependentProximitySensor.mDevicePosture = i;
        postureDependentProximitySensor.chooseSensors();
    }
}
