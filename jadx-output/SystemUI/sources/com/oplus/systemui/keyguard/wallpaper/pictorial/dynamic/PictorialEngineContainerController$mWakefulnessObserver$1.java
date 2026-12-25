package com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic;

import com.android.keyguard.base.OplusKeyguardCtrl;
import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PictorialEngineContainerController$mWakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ PictorialEngineContainerController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        OplusKeyguardCtrl oplusKeyguardCtrl = this.this$0.mOplusKeyguard;
        if (oplusKeyguardCtrl != null) {
            oplusKeyguardCtrl.onFinishedWakingUp();
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        OplusKeyguardCtrl oplusKeyguardCtrl = this.this$0.mOplusKeyguard;
        if (oplusKeyguardCtrl != null) {
            oplusKeyguardCtrl.onStartedGoingToSleep();
        }
    }
}
