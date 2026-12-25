package com.android.keyguard;

import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ClockEventController$handleZenMode$3$1 implements Runnable {
    public /* synthetic */ Object $data;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClockEventController this$0;

    public /* synthetic */ ClockEventController$handleZenMode$3$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ClockController clock = this.this$0.getClock();
                if (clock != null) {
                    clock.getEvents().onZenDataChanged((ZenData) this.$data);
                    break;
                }
                break;
            default:
                ClockController clock2 = this.this$0.getClock();
                if (clock2 != null) {
                    clock2.getEvents().onAlarmDataChanged((AlarmData) this.$data);
                    break;
                }
                break;
        }
    }
}
