package com.oplus.systemui.biometrics.finger;

import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardFpUnlockHelper$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ KeyguardFpUnlockHelper this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        keyguardFpUnlockHelper.isQsExpanded = false;
        keyguardFpUnlockHelper.exeDismiss = false;
        keyguardFpUnlockHelper.isAffordanceSwiping = false;
    }
}
