package com.oplus.systemui.statusbar.notification.collection.inflation;

import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotifInflateDelayStrategyImpl$timeOut$1 implements Runnable {
    public /* synthetic */ NotifInflateDelayStrategyImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotifInflateDelayStrategyImpl notifInflateDelayStrategyImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(notifInflateDelayStrategyImpl.currentType, "timeOut:currentType=", "NotifInflateDelay-->", "SystemUi--Notification");
        }
        NotifInflateDelayStrategyImpl notifInflateDelayStrategyImpl2 = this.this$0;
        notifInflateDelayStrategyImpl2.isWait = false;
        notifInflateDelayStrategyImpl2.checkNext();
    }
}
