package com.oplus.systemui.notification.icon;

import android.app.AlarmManager;
import android.util.Log;
import com.oplus.systemui.notification.icon.SharedIconManagerImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SharedIconManagerImpl$reconcileAlarm$1 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ SharedIconManagerImpl this$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        try {
            if (this.this$0.screenLifecycle.getScreenState() == 0) {
                SharedIconManagerImpl.access$reconcileCache(this.this$0);
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "SharedIconManagerImpl-->skip cache reconcile: screen is on");
            }
            this.this$0.scheduleNextReconcile();
        } catch (Throwable th) {
            SharedIconManagerImpl sharedIconManagerImpl = this.this$0;
            SharedIconManagerImpl.Companion companion = SharedIconManagerImpl.Companion;
            sharedIconManagerImpl.scheduleNextReconcile();
            throw th;
        }
    }
}
