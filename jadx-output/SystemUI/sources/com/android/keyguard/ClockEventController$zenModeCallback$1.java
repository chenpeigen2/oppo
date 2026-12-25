package com.android.keyguard;

import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventController$zenModeCallback$1 implements ZenModeController.Callback {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public final void onNextAlarmChanged() {
        ClockEventController clockEventController = this.this$0;
        long nextAlarm = clockEventController.zenModeController.getNextAlarm();
        AlarmData alarmData = new AlarmData(nextAlarm > 0 ? Long.valueOf(nextAlarm) : null, "status_bar_alarm");
        DelayableExecutor delayableExecutor = clockEventController.mainExecutor;
        ClockEventController$handleZenMode$3$1 clockEventController$handleZenMode$3$1 = new ClockEventController$handleZenMode$3$1(1);
        clockEventController$handleZenMode$3$1.this$0 = clockEventController;
        clockEventController$handleZenMode$3$1.$data = alarmData;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(clockEventController$handleZenMode$3$1);
        clockEventController.alarmData = alarmData;
    }
}
