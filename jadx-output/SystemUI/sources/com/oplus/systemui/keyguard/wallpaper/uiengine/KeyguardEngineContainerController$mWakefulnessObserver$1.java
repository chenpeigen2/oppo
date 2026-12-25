package com.oplus.systemui.keyguard.wallpaper.uiengine;

import com.android.keyguard.base.OplusKeyguardCtrl;
import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardEngineContainerController$mWakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ KeyguardEngineContainerController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        OplusKeyguardCtrl oplusKeyguardCtrl = keyguardEngineContainerController.mOplusKeyguard;
        if (oplusKeyguardCtrl != null) {
            oplusKeyguardCtrl.onFinishedWakingUp();
        }
        if (keyguardEngineContainerController.isNeedShow$2()) {
            KeyguardEngineContainerController.access$updateVisibilityState(keyguardEngineContainerController, true);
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
