package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HideNotificationsBinder$bindHideState$1 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayoutController $this_bindHideState;

    @Override // java.lang.Runnable
    public final void run() {
        this.$this_bindHideState.updateNotificationsContainerVisibility(true, true);
    }
}
