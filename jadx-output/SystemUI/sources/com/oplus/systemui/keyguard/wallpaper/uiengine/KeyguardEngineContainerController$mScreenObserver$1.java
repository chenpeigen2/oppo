package com.oplus.systemui.keyguard.wallpaper.uiengine;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardEngineContainerController$mScreenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ KeyguardEngineContainerController this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        OplusKeyguardCtrl oplusKeyguardCtrl = this.this$0.mOplusKeyguard;
        if (oplusKeyguardCtrl != null) {
            oplusKeyguardCtrl.onScreenTurnedOff();
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        if (keyguardEngineContainerController.isNeedShow$2()) {
            KeyguardEngineContainerController.access$updateVisibilityState(keyguardEngineContainerController, true);
        } else {
            keyguardEngineContainerController.onVisibilityChange$1(false);
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOff() {
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onScreenTurningOff mReloadOplusKeyguardLater:", "KeyguardEngineContainer", keyguardEngineContainerController.mReloadOplusKeyguardLater);
        if (!keyguardEngineContainerController.mReloadOplusKeyguardLater) {
            keyguardEngineContainerController.needReloadOplusKeyguard();
        } else {
            keyguardEngineContainerController.getMHandler().removeCallbacks(keyguardEngineContainerController.mReloadOplusKeyguardTask);
            keyguardEngineContainerController.getMHandler().postDelayed(keyguardEngineContainerController.mReloadOplusKeyguardTask, 100L);
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        OplusKeyguardCtrl oplusKeyguardCtrl;
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        if (((OplusKeyguardClockViewModel.ClockSizeState) ((OplusKeyguardClockViewModel) keyguardEngineContainerController.keyguardClockViewModel.get()).getClockSizeStateFlow().getValue()).getClockSize() == ClockSize.IMMERSED || (oplusKeyguardCtrl = keyguardEngineContainerController.mOplusKeyguard) == null) {
            return;
        }
        oplusKeyguardCtrl.onScreenTurnedOn();
    }
}
