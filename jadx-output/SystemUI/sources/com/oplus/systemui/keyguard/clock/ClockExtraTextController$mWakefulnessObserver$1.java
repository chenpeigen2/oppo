package com.oplus.systemui.keyguard.clock;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.keyguard.clock.ClockExtraTextController;
import com.oplus.systemui.keyguard.view.ClockExtraTextView$mCallback$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockExtraTextController$mWakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ ClockExtraTextController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        ClockExtraTextController.ClockExtraTextCallback clockExtraTextCallback = this.this$0.mCockExtraTextCallback;
        if (clockExtraTextCallback != null) {
            ((ClockExtraTextView$mCallback$1) clockExtraTextCallback).this$0.setSelected(true);
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        ClockExtraTextController.ClockExtraTextCallback clockExtraTextCallback = this.this$0.mCockExtraTextCallback;
        if (clockExtraTextCallback != null) {
            ((ClockExtraTextView$mCallback$1) clockExtraTextCallback).this$0.setSelected(false);
        }
    }
}
