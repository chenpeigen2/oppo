package com.android.keyguard;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventController$mWakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        ClockEvents events;
        ClockController clock = this.this$0.getClock();
        if (clock == null || (events = clock.getEvents()) == null) {
            return;
        }
        events.onFinishedGoingToSleep();
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        ClockEvents events;
        ClockController clock = this.this$0.getClock();
        if (clock == null || (events = clock.getEvents()) == null) {
            return;
        }
        events.onFinishedWakingUp();
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        ClockEvents events;
        ClockController clock = this.this$0.getClock();
        if (clock == null || (events = clock.getEvents()) == null) {
            return;
        }
        events.onStartedGoingToSleep();
    }
}
