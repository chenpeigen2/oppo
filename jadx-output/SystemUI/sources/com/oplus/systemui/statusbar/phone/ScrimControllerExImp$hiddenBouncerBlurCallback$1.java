package com.oplus.systemui.statusbar.phone;

import com.android.systemui.statusbar.policy.KeyguardStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScrimControllerExImp$hiddenBouncerBlurCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ ScrimControllerExImp this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardFadingAwayChanged() {
        this.this$0.scheduleHiddenBouncerBlurCheck();
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardGoingAwayChanged() {
        this.this$0.scheduleHiddenBouncerBlurCheck();
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        this.this$0.scheduleHiddenBouncerBlurCheck();
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onPrimaryBouncerShowingChanged() {
        this.this$0.scheduleHiddenBouncerBlurCheck();
    }
}
