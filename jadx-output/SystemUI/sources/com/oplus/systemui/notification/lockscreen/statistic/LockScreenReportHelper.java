package com.oplus.systemui.notification.lockscreen.statistic;

import android.app.AlarmManager;
import android.content.Context;
import android.os.Handler;
import com.android.systemui.util.AlarmTimeout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LockScreenReportHelper {
    public static final LockScreenReportHelper INSTANCE = new LockScreenReportHelper();
    private static final String TAG = "LockScreenReportHelper";
    private static AlarmTimeout lockScreenAlarmTimeout;

    public static void scheduleLockScreenAlarm() {
        AlarmTimeout alarmTimeout = lockScreenAlarmTimeout;
        if (alarmTimeout != null) {
            alarmTimeout.schedule(2, 3, 86400000L);
        }
    }

    public final void init(Context context, Handler handler) {
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        LockScreenReportHelper$startScheduleLockScreenAlarm$1 lockScreenReportHelper$startScheduleLockScreenAlarm$1 = new LockScreenReportHelper$startScheduleLockScreenAlarm$1();
        lockScreenReportHelper$startScheduleLockScreenAlarm$1.$context = context;
        VarHandle.storeStoreFence();
        lockScreenAlarmTimeout = new AlarmTimeout(alarmManager, lockScreenReportHelper$startScheduleLockScreenAlarm$1, TAG, handler);
        scheduleLockScreenAlarm();
    }
}
