package com.oplus.systemui.statusbar.clock;

import com.android.systemui.keyguard.ScreenLifecycle;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClockSecondsController$screenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ ClockSecondsController this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        ClockSecondsController clockSecondsController = this.this$0;
        ClockSecondsController$$ExternalSyntheticLambda1 clockSecondsController$$ExternalSyntheticLambda1 = new ClockSecondsController$$ExternalSyntheticLambda1(1);
        clockSecondsController$$ExternalSyntheticLambda1.f$0 = clockSecondsController;
        VarHandle.storeStoreFence();
        clockSecondsController.runOnWorkHandler(clockSecondsController$$ExternalSyntheticLambda1);
    }
}
