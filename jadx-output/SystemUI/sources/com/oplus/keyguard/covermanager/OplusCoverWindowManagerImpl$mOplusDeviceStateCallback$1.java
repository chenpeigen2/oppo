package com.oplus.keyguard.covermanager;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.hardware.devicecase.OplusDeviceCaseStateCallback;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusCoverWindowManagerImpl$mOplusDeviceStateCallback$1 implements OplusDeviceCaseStateCallback {
    public /* synthetic */ OplusCoverWindowManagerImpl this$0;

    public final void onStateChanged(int i) {
        OplusNotificationLogger.logCoverMediaPanel("OplusCoverWindowManagerImpl", "DeviceCaseState Changed,state:" + i);
        OplusCoverWindowManagerImpl.access$notifyCoverStateChange(this.this$0, i);
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.mKeyguardUpdateMonitor;
        for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onOplusDeviceCaseStateChanged(i);
            }
        }
    }
}
