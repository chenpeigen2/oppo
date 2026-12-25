package com.oplus.systemui.keyguard.gradientmask;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardGradientMaskController$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusKeyguardGradientMaskController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardOccludeChange(boolean z, boolean z2) {
        OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
        oplusKeyguardGradientMaskController.renderingMaskState.setOcclude(z);
        oplusKeyguardGradientMaskController.renderingMaskState.setMaskAlpha(z ? 0.0f : oplusKeyguardGradientMaskController.lastestClockAlpha);
        oplusKeyguardGradientMaskController.updateMaskViewState("onKeyguardOccludeChange", true);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSuperPowerSaveChanged(boolean z) {
        OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
        oplusKeyguardGradientMaskController.renderingMaskState.setSuperPowerSave(z);
        oplusKeyguardGradientMaskController.updateMaskViewState("onSuperPowerSaveChanged", true);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
        oplusKeyguardGradientMaskController.renderingMaskState.setUserSwitching(false);
        oplusKeyguardGradientMaskController.updateMaskViewState("onUserSwitchComplete", true);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
        oplusKeyguardGradientMaskController.renderingMaskState.setUserSwitching(true);
        oplusKeyguardGradientMaskController.updateMaskViewState("onUserSwitching", true);
    }
}
