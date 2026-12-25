package com.android.systemui.smartspace.preconditions;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenPrecondition$deviceProvisionedListener$1 implements DeviceProvisionedController.DeviceProvisionedListener {
    public /* synthetic */ LockscreenPrecondition this$0;

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onDeviceProvisionedChanged() {
        this.this$0.updateDeviceReadiness();
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onUserSetupChanged() {
        this.this$0.updateDeviceReadiness();
    }
}
