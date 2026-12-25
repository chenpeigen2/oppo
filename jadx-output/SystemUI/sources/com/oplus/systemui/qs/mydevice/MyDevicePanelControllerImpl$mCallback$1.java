package com.oplus.systemui.qs.mydevice;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.qs.QsPanelPlugin;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MyDevicePanelControllerImpl$mCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ MyDevicePanelControllerImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        MyDevicePanelControllerImpl myDevicePanelControllerImpl = this.this$0;
        float f = (z && myDevicePanelControllerImpl.mRemoved) ? 0.0f : 1.0f;
        myDevicePanelControllerImpl.updateViewState(f, f);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        PluginManager pluginManager;
        OplusNotificationLogger.logDevicePanel("MyDevicePanelControllerImpl", "onUserSwitchComplete userId: " + i + " onUserSwitchComplete");
        MyDevicePanelControllerImpl myDevicePanelControllerImpl = this.this$0;
        PluginListener pluginListener = myDevicePanelControllerImpl.mPluginListener;
        if (pluginListener == null || (pluginManager = myDevicePanelControllerImpl.mPluginManager) == null) {
            return;
        }
        pluginManager.addPluginListener(pluginListener, QsPanelPlugin.class, true);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        PluginManager pluginManager;
        OplusNotificationLogger.logDevicePanel("MyDevicePanelControllerImpl", "onUserSwitching userId: " + i + " removePluginListener");
        MyDevicePanelControllerImpl myDevicePanelControllerImpl = this.this$0;
        PluginListener<?> pluginListener = myDevicePanelControllerImpl.mPluginListener;
        if (pluginListener == null || (pluginManager = myDevicePanelControllerImpl.mPluginManager) == null) {
            return;
        }
        pluginManager.removePluginListener(pluginListener);
    }
}
