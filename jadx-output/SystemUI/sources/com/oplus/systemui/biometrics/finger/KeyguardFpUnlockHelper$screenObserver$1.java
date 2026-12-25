package com.oplus.systemui.biometrics.finger;

import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardFpUnlockHelper$screenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ KeyguardFpUnlockHelper this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        BaseFpControl baseFpControl = this.this$0.fpControl;
        if (baseFpControl != null) {
            baseFpControl.notifyOnScreenTurnedOff();
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        BaseFpControl baseFpControl = keyguardFpUnlockHelper.fpControl;
        if (baseFpControl != null) {
            baseFpControl.notifyOnScreenTurnedOn();
        }
        ((StatusBarKeyguardViewManager) keyguardFpUnlockHelper.statusBarKeyguardViewManagerLazy.get()).mPrimaryBouncerInteractor.finishFingerprintFailureBouncerPending();
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        BaseFpControl baseFpControl = this.this$0.fpControl;
        if (baseFpControl != null) {
            baseFpControl.notifyOnScreenTurningOn();
        }
    }
}
