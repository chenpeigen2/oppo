package com.oplus.systemui.statusbar.notification.stack;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationStackScrollLayoutControllerExtImpl$resetScrollState$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationStackScrollLayoutControllerExtImpl this$0;

    public /* synthetic */ NotificationStackScrollLayoutControllerExtImpl$resetScrollState$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (this.this$0.isScrolling) {
                    LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationStackScrollLayoutControllerExtImpl", "scroll timeout, reset isScrolling false", null, 8);
                    this.this$0.isScrolling = false;
                    break;
                }
                break;
            default:
                NotificationStackScrollLayoutControllerExtImpl notificationStackScrollLayoutControllerExtImpl = this.this$0;
                if (!notificationStackScrollLayoutControllerExtImpl.isScrolling) {
                    notificationStackScrollLayoutControllerExtImpl.getStrategy().stopWaitAction(5);
                    break;
                }
                break;
        }
    }
}
