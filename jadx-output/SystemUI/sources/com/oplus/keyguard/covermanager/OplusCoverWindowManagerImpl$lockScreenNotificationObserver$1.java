package com.oplus.keyguard.covermanager;

import com.android.systemui.statusbar.LockScreenNotificationDispatcher;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusCoverWindowManagerImpl$lockScreenNotificationObserver$1 implements LockScreenNotificationDispatcher.LockScreenNotificationObserver {
    public /* synthetic */ OplusCoverWindowManagerImpl this$0;

    @Override // com.android.systemui.statusbar.LockScreenNotificationDispatcher.LockScreenNotificationObserver
    public final void updateLockScreenNotifications(List list, int i) {
        if (i == 2) {
            OplusNotificationLogger.logCoverMediaPanel("OplusCoverWindowManagerImpl", "updateLockScreenNotifications Changed, notification size:" + list.size());
            OplusCoverNotificationView oplusCoverNotificationView = this.this$0.mNotificationIcons;
            if (oplusCoverNotificationView != null) {
                oplusCoverNotificationView.notifyNotificationChanged((ArrayList) list);
            }
        }
    }
}
