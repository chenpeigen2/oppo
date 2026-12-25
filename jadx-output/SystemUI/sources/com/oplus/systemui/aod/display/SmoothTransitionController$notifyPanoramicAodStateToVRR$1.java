package com.oplus.systemui.aod.display;

import com.oplus.keyguard.utils.OplusAdfrRefreshRateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothTransitionController$notifyPanoramicAodStateToVRR$1 implements Runnable {
    public /* synthetic */ boolean $forceNotify;
    public /* synthetic */ boolean $isGoingToSleep;
    public /* synthetic */ SmoothTransitionController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        if ((this.this$0.getAodDisplayUtil().isPanoramicPerformType() || this.$forceNotify) && (z = this.$isGoingToSleep) != this.this$0.mNotifyADFRState) {
            OplusAdfrRefreshRateController.INSTANCE.notifyPanoramicAodMode(z);
            this.this$0.mNotifyADFRState = this.$isGoingToSleep;
        }
    }
}
