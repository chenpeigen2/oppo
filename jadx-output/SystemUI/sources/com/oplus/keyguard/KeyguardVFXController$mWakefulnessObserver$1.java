package com.oplus.keyguard;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardVFXController$mWakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ KeyguardVFXController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() throws Throwable {
        OlockStateUtil$$ExternalSyntheticOutline0.m("SOA onFinishedWakingUp mDreaming: ", " mPowerBlock: ", "KeyguardVFXController", this.this$0.mDreaming, this.this$0.mPowerBlock);
        boolean z = this.this$0.mSleeping;
        this.this$0.mIsWakingUp = true;
        this.this$0.mIsBetweenStartedAndFinishedWakingUp = false;
        this.this$0.mSleeping = false;
        if (!this.this$0.mDoAnimBeforeOnFinishedWakingUp && !this.this$0.skipUnnecessaryWakingUpAnim(z)) {
            this.this$0.updateWakingUpState();
        }
        this.this$0.mDoAnimBeforeOnFinishedWakingUp = false;
    }
}
