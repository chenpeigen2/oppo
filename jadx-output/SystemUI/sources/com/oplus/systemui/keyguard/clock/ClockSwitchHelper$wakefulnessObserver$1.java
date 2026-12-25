package com.oplus.systemui.keyguard.clock;

import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.keyguard.clock.ClockSwitchHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClockSwitchHelper$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ ClockSwitchHelper this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        KgdLogUtil.i("ClockSwitchHelper", "onFinishedGoingToSleep");
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        KgdLogUtil.i("ClockSwitchHelper", "onFinishedWakingUp");
        ClockSwitchHelper clockSwitchHelper = this.this$0;
        ClockSwitchHelper.AnonymousClass1 anonymousClass1 = new ClockSwitchHelper.AnonymousClass1(11);
        anonymousClass1.this$0 = clockSwitchHelper;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(anonymousClass1);
    }
}
