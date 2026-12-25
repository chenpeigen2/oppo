package com.oplus.systemui.subdisplay;

import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayUiController$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ SubDisplayUiController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        OplusPuttUtils.unregisterPuttObserver();
        SubDisplayUiController.showOrHideBouncer$default(this.this$0, false);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        OplusPuttUtils.registerPuttObserver();
    }
}
