package com.android.systemui.clock.data.repository;

import android.app.PendingIntent;
import com.android.systemui.statusbar.policy.NextAlarmController;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClockRepository {
    private final NextAlarmController.NextAlarmChangeCallback nextAlarmCallback;
    private PendingIntent nextAlarmIntent;

    public ClockRepository(NextAlarmController nextAlarmController) {
        ClockRepository$nextAlarmCallback$1 clockRepository$nextAlarmCallback$1 = new ClockRepository$nextAlarmCallback$1();
        clockRepository$nextAlarmCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.nextAlarmCallback = clockRepository$nextAlarmCallback$1;
        ((NextAlarmControllerImpl) nextAlarmController).addCallback(clockRepository$nextAlarmCallback$1);
    }

    public final PendingIntent getNextAlarmIntent() {
        return this.nextAlarmIntent;
    }
}
