package com.oplus.systemui.aod.aodclock.off;

import android.app.AlarmManager;
import android.app.PendingIntent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodUpdateManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ AodUpdateManager f$0;
    public /* synthetic */ long f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PendingIntent pendingIntent;
        AodUpdateManager aodUpdateManager = this.f$0;
        long j = this.f$1;
        AlarmManager alarmManager = aodUpdateManager.mAlarmManager;
        if (alarmManager == null || (pendingIntent = aodUpdateManager.mUpdateIntent) == null) {
            return;
        }
        alarmManager.setExactAndAllowWhileIdle(0, j, pendingIntent);
    }
}
