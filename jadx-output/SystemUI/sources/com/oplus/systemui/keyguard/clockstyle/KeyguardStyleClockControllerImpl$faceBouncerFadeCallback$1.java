package com.oplus.systemui.keyguard.clockstyle;

import com.android.systemui.statusbar.policy.KeyguardStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardStyleClockControllerImpl$faceBouncerFadeCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardFadingAwayChanged() {
        KeyguardStyleClockControllerImpl.access$updateFaceBouncerClockFade(this.this$0);
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardGoingAwayChanged() {
        KeyguardStyleClockControllerImpl.access$updateFaceBouncerClockFade(this.this$0);
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        KeyguardStyleClockControllerImpl.access$updateFaceBouncerClockFade(this.this$0);
    }
}
