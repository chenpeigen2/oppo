package com.oplus.systemui.keyguard.clockstyle;

import android.os.Bundle;
import android.util.Log;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.systemui.common.OplusHdrUIController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardStyleClockControllerImpl$wakeUpObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onFinishedGoingToSleep");
        }
        keyguardStyleClockControllerImpl.setSwipeUnlock(false);
        KeyguardPlugin keyguardPlugin = keyguardStyleClockControllerImpl.keyguardPlugin;
        keyguardPlugin.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("wakefulness", 0);
        keyguardPlugin.sendCommand("onWakefulnessChanged", bundle);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        keyguardStyleClockControllerImpl.isFullyAwake = true;
        KeyguardPlugin keyguardPlugin = keyguardStyleClockControllerImpl.keyguardPlugin;
        keyguardPlugin.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("wakefulness", 2);
        keyguardPlugin.sendCommand("onWakefulnessChanged", bundle);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        keyguardStyleClockControllerImpl.clearFaceBouncerClockFade("sleep");
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onStartedGoingToSleep");
        }
        keyguardStyleClockControllerImpl.isFullyAwake = false;
        keyguardStyleClockControllerImpl.hdrOffscreenRefreshPending = false;
        keyguardStyleClockControllerImpl.unregisterHdrSdrRatioListener();
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onStartedWakingUp");
        }
        keyguardStyleClockControllerImpl.updateSystemClockTime(System.currentTimeMillis());
        keyguardStyleClockControllerImpl.clockPlugin.setTime(System.currentTimeMillis());
        if (KeyguardStyleClockControllerImpl.access$needRefreshHdrOffscreenLayer(keyguardStyleClockControllerImpl) && ((OplusHdrUIController) keyguardStyleClockControllerImpl.oplusHdrUIController.get()).isHdrEffectEnabled()) {
            keyguardStyleClockControllerImpl.hdrOffscreenRefreshPending = true;
            KeyguardStyleClockControllerImpl.access$registerHdrSdrRatioListenerIfNeeded(keyguardStyleClockControllerImpl);
        }
    }
}
