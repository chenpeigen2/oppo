package com.android.systemui.shade;

import android.app.AlarmManager;
import com.android.systemui.statusbar.policy.NextAlarmController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeHeaderController$nextAlarmCallback$1 implements NextAlarmController.NextAlarmChangeCallback {
    public /* synthetic */ ShadeHeaderController this$0;

    @Override // com.android.systemui.statusbar.policy.NextAlarmController.NextAlarmChangeCallback
    public final void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) {
        this.this$0.nextAlarmIntent = alarmClockInfo != null ? alarmClockInfo.getShowIntent() : null;
    }
}
