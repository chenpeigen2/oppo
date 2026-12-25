package com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic;

import android.os.Handler;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl;
import com.android.systemui.keyguard.ScreenLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PictorialEngineContainerController$mScreenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ PictorialEngineContainerController this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        OplusKeyguardCtrl oplusKeyguardCtrl = this.this$0.mOplusKeyguard;
        if (oplusKeyguardCtrl != null) {
            oplusKeyguardCtrl.onScreenTurnedOff();
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        this.this$0.showOrHideOplusKeyguard();
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOff() {
        PictorialEngineContainerController pictorialEngineContainerController = this.this$0;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onScreenTurningOff mReloadOplusKeyguardLater:", "PictorialEngineContainerController", pictorialEngineContainerController.mReloadOplusKeyguardLater);
        if (pictorialEngineContainerController.mReloadOplusKeyguardLater) {
            Handler handler = pictorialEngineContainerController.mHandler;
            if (handler != null) {
                handler.removeCallbacks(pictorialEngineContainerController.mReloadOplusKeyguardTask);
            }
            Handler handler2 = pictorialEngineContainerController.mHandler;
            if (handler2 != null) {
                handler2.postDelayed(pictorialEngineContainerController.mReloadOplusKeyguardTask, 100L);
            }
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        OplusKeyguardCtrl oplusKeyguardCtrl = this.this$0.mOplusKeyguard;
        if (oplusKeyguardCtrl != null) {
            oplusKeyguardCtrl.onScreenTurnedOn();
        }
    }
}
