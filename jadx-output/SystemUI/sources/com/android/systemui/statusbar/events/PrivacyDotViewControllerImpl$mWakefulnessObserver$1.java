package com.android.systemui.statusbar.events;

import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyDotViewControllerImpl$mWakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        PrivacyDotViewControllerKt.access$dlog("onFinishedWakingUp wakeAllowsPrivacyDot=true");
        Object obj = this.this$0.lock;
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        synchronized (obj) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, 0, false, false, true, false, null, null, null, null, false, 0, 0, 0, null, null, null, 0, 0, 8388479));
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        PrivacyDotViewControllerKt.access$dlog("onStartedGoingToSleep, wakeAllowsPrivacyDot=false");
        Object obj = this.this$0.lock;
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        synchronized (obj) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, 0, false, false, false, false, null, null, null, null, false, 0, 0, 0, null, null, null, 0, 0, 8388479));
        }
    }
}
