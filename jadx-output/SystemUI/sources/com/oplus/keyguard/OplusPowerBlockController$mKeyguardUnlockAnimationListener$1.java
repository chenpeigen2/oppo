package com.oplus.keyguard;

import com.android.systemui.keyguard.KeyguardUnlockAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPowerBlockController$mKeyguardUnlockAnimationListener$1 implements KeyguardUnlockAnimationController.KeyguardUnlockAnimationListener {
    public /* synthetic */ OplusPowerBlockController this$0;

    @Override // com.android.systemui.keyguard.KeyguardUnlockAnimationController.KeyguardUnlockAnimationListener
    public final void onUnlockAnimationFinished() {
        this.this$0.resetBiometricPowerBlock("onUnlockAnimationFinished");
    }

    @Override // com.android.systemui.keyguard.KeyguardUnlockAnimationController.KeyguardUnlockAnimationListener
    public final void onUnlockAnimationStarted(boolean z, boolean z2) {
        this.this$0.resetBiometricPowerBlock("UnlockAnimationStarted");
    }
}
