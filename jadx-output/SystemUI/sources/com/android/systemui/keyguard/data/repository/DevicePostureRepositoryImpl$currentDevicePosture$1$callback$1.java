package com.android.systemui.keyguard.data.repository;

import com.android.systemui.statusbar.policy.DevicePostureController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DevicePostureRepositoryImpl$currentDevicePosture$1$callback$1 implements DevicePostureController.Callback {
    public /* synthetic */ DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0 $sendPostureUpdate;

    @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
    public final void onPostureChanged(int i) {
        this.$sendPostureUpdate.invoke(Integer.valueOf(i));
    }
}
