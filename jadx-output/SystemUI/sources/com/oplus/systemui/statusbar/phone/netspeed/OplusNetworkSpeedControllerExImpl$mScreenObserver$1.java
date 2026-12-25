package com.oplus.systemui.statusbar.phone.netspeed;

import android.util.Log;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNetworkSpeedControllerExImpl$mScreenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ OplusNetworkSpeedControllerExImpl this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOff() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusNetworkSpeedControllExImpl-->SCREEN_OFF");
        }
        OplusNetworkSpeedControllerExImpl oplusNetworkSpeedControllerExImpl = this.this$0;
        oplusNetworkSpeedControllerExImpl.isPause = true;
        oplusNetworkSpeedControllerExImpl.bgHandler.removeMessages(100001);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusNetworkSpeedControllExImpl-->SCREEN_ON");
        }
        OplusNetworkSpeedControllerExImpl oplusNetworkSpeedControllerExImpl = this.this$0;
        oplusNetworkSpeedControllerExImpl.isPause = false;
        oplusNetworkSpeedControllerExImpl.postUpdateNetworkSpeedDelay(0L);
    }
}
