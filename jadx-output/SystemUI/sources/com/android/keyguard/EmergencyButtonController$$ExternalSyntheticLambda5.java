package com.android.keyguard;

import android.app.ActivityOptions;
import android.os.UserHandle;
import android.telecom.TelecomManager;
import android.util.Log;
import com.android.keyguard.EmergencyButtonController;
import com.android.systemui.util.Assert;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmergencyButtonController$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ EmergencyButtonController f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        EmergencyButtonController emergencyButtonController = this.f$0;
        boolean z = this.f$1;
        KeyguardUpdateMonitor keyguardUpdateMonitor = emergencyButtonController.mKeyguardUpdateMonitor;
        OplusEmergencyButtonControllerEx oplusEmergencyButtonControllerEx = emergencyButtonController.mOplusEmergencyButtonController;
        if (z) {
            emergencyButtonController.mTelecomManager.showInCallScreen(false);
            EmergencyButtonController.EmergencyButtonCallback emergencyButtonCallback = emergencyButtonController.mEmergencyButtonCallback;
            if (emergencyButtonCallback != null) {
                emergencyButtonCallback.onEmergencyButtonClickedWhenInCall();
                return;
            }
            return;
        }
        if (oplusEmergencyButtonControllerEx.shouldBlockLaunchEmergencyDialer()) {
            Log.d("EmergencyButton", "skip launch emergency dialer while keyguard unlocking");
            return;
        }
        keyguardUpdateMonitor.getClass();
        Assert.isMainThread();
        keyguardUpdateMonitor.handleReportEmergencyCallAction();
        TelecomManager telecomManager = emergencyButtonController.mTelecomManager;
        if (telecomManager == null) {
            Log.wtf("EmergencyButton", "TelecomManager was null, cannot launch emergency dialer");
            return;
        }
        try {
            emergencyButtonController.getContext().startActivityAsUser(oplusEmergencyButtonControllerEx.createLaunchEmergencyDialerIntent(telecomManager, emergencyButtonController.getContext()), ActivityOptions.makeCustomAnimation(emergencyButtonController.getContext(), 0, 0).toBundle(), new UserHandle(keyguardUpdateMonitor.getUserId()));
        } catch (Exception e) {
            Log.wtf("EmergencyButton", "startActivityAsUser error, cannot launch emergency dialer:" + e);
        }
    }
}
