package com.android.systemui.qs.tiles;

import android.app.AlarmManager;
import com.android.systemui.statusbar.policy.NextAlarmController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AlarmTile$callback$1 implements NextAlarmController.NextAlarmChangeCallback {
    public /* synthetic */ AlarmTile this$0;

    @Override // com.android.systemui.statusbar.policy.NextAlarmController.NextAlarmChangeCallback
    public final void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) {
        AlarmTile alarmTile = this.this$0;
        alarmTile.lastAlarmInfo = alarmClockInfo;
        alarmTile.refreshState(null);
    }
}
