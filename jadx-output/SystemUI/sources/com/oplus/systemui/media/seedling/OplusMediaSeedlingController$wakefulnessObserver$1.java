package com.oplus.systemui.media.seedling;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaSeedlingController$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusMediaSeedlingController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        OplusNotificationLogger.logMediaSeedling("OplusMediaSeedlingController", "onFinishedGoingToSleep");
        this.this$0.setScreenOn(false);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        OplusNotificationLogger.logMediaSeedling("OplusMediaSeedlingController", "onStartedWakingUp");
        this.this$0.setScreenOn(true);
    }
}
