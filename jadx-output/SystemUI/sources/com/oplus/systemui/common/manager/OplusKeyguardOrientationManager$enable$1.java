package com.oplus.systemui.common.manager;

import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardOrientationManager$enable$1 implements Runnable {
    public /* synthetic */ OplusKeyguardOrientationManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ConfigurationController configurationController = this.this$0.configurationController;
        if (configurationController != null) {
            configurationController.addCallback(this.this$0.configurationListener);
        }
        this.this$0.getKeyguardUpdateMonitor().registerCallback(this.this$0.keyguardUpdateMonitorCallback);
    }
}
