package com.oplus.systemui.notification.lockscreen.notification;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CapsuleNotificationDataController$registerSystemStateListeners$2$onKeyguardShowingChanged$2 implements Runnable {
    public /* synthetic */ CapsuleNotificationDataController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.hasEnterKeyguard = false;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CapsuleNotificationDataController-->after 3s, hasEnterKeyguard = false");
        }
    }
}
