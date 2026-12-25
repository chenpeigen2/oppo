package com.oplus.systemui.aod.aodclock.off;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.SystemClock;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodUpdateManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodUpdateManager f$0;

    public /* synthetic */ AodUpdateManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PendingIntent pendingIntent;
        int i = this.$r8$classId;
        AodUpdateManager aodUpdateManager = this.f$0;
        switch (i) {
            case 0:
                PendingIntent pendingIntent2 = aodUpdateManager.mWakeupIntent;
                if (pendingIntent2 != null) {
                    aodUpdateManager.mAlarmManager.cancel(pendingIntent2);
                    break;
                }
                break;
            case 1:
                AlarmManager alarmManager = aodUpdateManager.mAlarmManager;
                if (alarmManager != null && (pendingIntent = aodUpdateManager.mUpdateIntent) != null) {
                    alarmManager.cancel(pendingIntent);
                    break;
                }
                break;
            case 2:
                LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "setHideAlarm: delayedTime-->5000");
                aodUpdateManager.mAlarmManager.setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + 5000, aodUpdateManager.mHideIntent);
                break;
            default:
                LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "cancel hide alarm");
                aodUpdateManager.mAlarmManager.cancel(aodUpdateManager.mHideIntent);
                break;
        }
    }
}
