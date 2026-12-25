package com.oplus.systemui.keyguard.anim;

import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWallpaperAnimControllerImpl$deviceProvisionedListener$1 implements DeviceProvisionedController.DeviceProvisionedListener {
    public /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onDeviceProvisionedChanged() {
        ((OplusKeyguardViewMediatorEx) this.this$0.oplusKeyguardViewMediatorEx.get()).setFlashReboot(true);
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onUserSetupChanged() {
        ((OplusKeyguardViewMediatorEx) this.this$0.oplusKeyguardViewMediatorEx.get()).setFlashReboot(true);
    }
}
