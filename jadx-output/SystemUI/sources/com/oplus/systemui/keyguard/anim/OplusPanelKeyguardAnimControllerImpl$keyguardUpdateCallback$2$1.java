package com.oplus.systemui.keyguard.anim;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPanelKeyguardAnimControllerImpl$keyguardUpdateCallback$2$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusPanelKeyguardAnimControllerImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = this.this$0;
        if (oplusPanelKeyguardAnimControllerImpl.getPanelKgdAnimationRunning() || oplusPanelKeyguardAnimControllerImpl.curUiState == OplusPanelKeyguardAnimControllerImpl.PanelUiState.UNLOCK) {
            return;
        }
        if (((PowerInteractor) oplusPanelKeyguardAnimControllerImpl.powerInteractor.get()).getScreenPowerState().getValue() != ScreenPowerState.SCREEN_ON) {
            oplusPanelKeyguardAnimControllerImpl.hideComponentWhenScreenOff(true);
        } else {
            if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusSwitchUserUtil().onUserSwitchingByQuick()) {
                return;
            }
            oplusPanelKeyguardAnimControllerImpl.resetAllAnimDataState();
        }
    }
}
