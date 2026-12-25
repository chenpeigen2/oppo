package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewConfigCoordinator$mKeyguardUpdateCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ViewConfigCoordinator this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        ViewConfigCoordinator viewConfigCoordinator = this.this$0;
        ColorUpdateLogger colorUpdateLogger = viewConfigCoordinator.colorUpdateLogger;
        int i2 = ColorUpdateLogger.$r8$clinit;
        colorUpdateLogger.logTriggerEvent("VCC.mKeyguardUpdateCallback.onUserSwitchComplete()", null);
        viewConfigCoordinator.mIsSwitchingUser = false;
        ViewConfigCoordinator.access$applyChangesOnUserSwitched(viewConfigCoordinator);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        ViewConfigCoordinator viewConfigCoordinator = this.this$0;
        ColorUpdateLogger colorUpdateLogger = viewConfigCoordinator.colorUpdateLogger;
        int i2 = ColorUpdateLogger.$r8$clinit;
        colorUpdateLogger.logTriggerEvent("VCC.mKeyguardUpdateCallback.onUserSwitching()", null);
        viewConfigCoordinator.mIsSwitchingUser = true;
    }
}
