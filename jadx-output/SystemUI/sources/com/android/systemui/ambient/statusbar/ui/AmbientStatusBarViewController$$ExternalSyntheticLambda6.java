package com.android.systemui.ambient.statusbar.ui;

import android.app.AlarmManager;
import android.content.res.Resources;
import com.android.systemui.statusbar.policy.NextAlarmController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda6 implements NextAlarmController.NextAlarmChangeCallback {
    public /* synthetic */ AmbientStatusBarViewController f$0;

    @Override // com.android.systemui.statusbar.policy.NextAlarmController.NextAlarmChangeCallback
    public final void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) throws Resources.NotFoundException {
        this.f$0.updateAlarmStatusIcon();
    }
}
