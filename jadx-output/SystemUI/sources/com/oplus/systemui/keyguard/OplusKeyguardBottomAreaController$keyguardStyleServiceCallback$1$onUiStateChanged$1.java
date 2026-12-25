package com.oplus.systemui.keyguard;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.systemui.aod.display.SmoothTransitionController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardBottomAreaController$keyguardStyleServiceCallback$1$onUiStateChanged$1 implements Runnable {
    public /* synthetic */ SmoothTransitionController.SmoothTransitionUiState $uiState;
    public /* synthetic */ OplusKeyguardBottomAreaController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (SmoothTransitionController.Companion.isPanoramicAodEnable(this.this$0.context) && this.$uiState == SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD) {
            ((KeyguardStateController) this.this$0.keyguardStateController.get()).getEx().clearKeyguardFpSuppressionFlags(1);
        }
    }
}
