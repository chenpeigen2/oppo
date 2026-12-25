package com.oplus.systemui.preventmode;

import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPreventModeExImpl$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusPreventModeExImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onCoverViewAttachedStateChange(int i) {
        if (i == 1) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusPreventModeExImpl-->onCoverViewAttachedStateChange add cover view, hide prevent view");
            }
            this.this$0.hidePreventModeView(false);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onFinishedGoingToSleep(int i) {
        OplusPreventModeExImpl oplusPreventModeExImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onFinishedGoingToSleep: ", "OplusPreventModeExImpl-->", "SystemUi--Keyguard");
        }
        oplusPreventModeExImpl.setMScreenOn(false);
        oplusPreventModeExImpl.hidePreventModeView(false);
        oplusPreventModeExImpl.unregisterSensorListener();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStartedGoingToSleep(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onStartedGoingToSleep: ", "OplusPreventModeExImpl-->", "SystemUi--Keyguard");
        }
        this.this$0.setMScreenOn(false);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStartedWakingUp() {
        OplusPreventModeExImpl oplusPreventModeExImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusPreventModeExImpl-->onStartedWakingUp");
        }
        oplusPreventModeExImpl.setMScreenOn(true);
        oplusPreventModeExImpl.registerSensorListener();
    }
}
