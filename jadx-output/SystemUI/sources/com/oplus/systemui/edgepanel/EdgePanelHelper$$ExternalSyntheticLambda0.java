package com.oplus.systemui.edgepanel;

import android.content.Context;
import android.os.UserHandle;
import android.util.Log;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.oplus.systemui.edgepanel.EdgePanelHelper;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.multiuser.MultiUserManager;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class EdgePanelHelper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ EdgePanelHelper f$0;

    @Override // java.lang.Runnable
    public final void run() {
        EdgePanelHelper edgePanelHelper = this.f$0;
        EdgePanelHelper$$ExternalSyntheticLambda0 edgePanelHelper$$ExternalSyntheticLambda0 = edgePanelHelper.mBindService;
        DeviceProvisionedController deviceProvisionedController = edgePanelHelper.mDeviceProvisionedController;
        if (edgePanelHelper.mEdgePanelAction.isEmpty()) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "bindService");
        }
        edgePanelHelper.unbindService();
        EdgePanelHelper.AnonymousClass2 anonymousClass2 = edgePanelHelper.mDeviceProvisionedCallback;
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisionedController;
        deviceProvisionedControllerImpl.getClass();
        deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) anonymousClass2);
        MultiUserManager.getInstance().addListener(edgePanelHelper.mMultiUserListener);
        if (!deviceProvisionedControllerImpl.isCurrentUserSetup()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "Cannot attempt to connection, is setup " + deviceProvisionedControllerImpl.isCurrentUserSetup());
                return;
            }
            return;
        }
        edgePanelHelper.mHandler.removeCallbacks(edgePanelHelper$$ExternalSyntheticLambda0);
        boolean zBindServiceAsUser = false;
        try {
            Context context = edgePanelHelper.mContext;
            if (context != null && MultiUserContentHelper.isCurrentUserUnlocked(context)) {
                int currentUser = KeyguardUpdateMonitor.getCurrentUser();
                int i = -1;
                int secureIntValue = AbsSettingsValueProxy.getSecureIntValue(edgePanelHelper.mContext, "edge_panel_toggle", -1, currentUser);
                if (secureIntValue == 0 || secureIntValue == 1) {
                    i = secureIntValue;
                }
                if (i == 0) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "bindService: return for toggle is off,userid = " + currentUser);
                        return;
                    }
                    return;
                }
                UserHandle userHandle = new UserHandle(currentUser);
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "bindService() userId = " + currentUser + "; userHandle = " + userHandle);
                }
                zBindServiceAsUser = edgePanelHelper.mContext.bindServiceAsUser(edgePanelHelper.mIntent, edgePanelHelper.mEdgePanelConnection, 1, userHandle);
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "bindService() bound = " + zBindServiceAsUser);
            }
        } catch (Exception unused) {
            Log.w("EdgePanelHelper", "Service is bind failed.");
        }
        if (zBindServiceAsUser) {
            return;
        }
        int i2 = edgePanelHelper.mConnectionBackoffAttempts + 1;
        edgePanelHelper.mConnectionBackoffAttempts = i2;
        int i3 = i2 * 2000;
        edgePanelHelper.mHandler.postDelayed(edgePanelHelper$$ExternalSyntheticLambda0, i3);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", TimerSpan$$ExternalSyntheticOutline0.m(edgePanelHelper.mConnectionBackoffAttempts, i3, " will try again in ", "ms", new StringBuilder("Failed to connect on attempt ")));
        }
    }
}
