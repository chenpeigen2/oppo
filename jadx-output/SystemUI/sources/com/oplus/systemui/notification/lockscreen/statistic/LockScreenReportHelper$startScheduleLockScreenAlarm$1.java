package com.oplus.systemui.notification.lockscreen.statistic;

import android.app.AlarmManager;
import android.content.Context;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LockScreenReportHelper$startScheduleLockScreenAlarm$1 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ Context $context;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() throws JSONException {
        LockScreenReportHelper lockScreenReportHelper = LockScreenReportHelper.INSTANCE;
        Context context = this.$context;
        lockScreenReportHelper.getClass();
        LockScreenReportHelper.scheduleLockScreenAlarm();
        LockScreenStatisticUtil.reportSwitchCount(context);
        LockScreenStatisticUtil.reportImmerseStateStatistics(context);
        LockScreenStatisticUtil.reportSinkEvent(context);
    }
}
