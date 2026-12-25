package com.oplus.systemui.panelanimation.notification;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNotificationRowShowAnimationExImpl$getUpdateNegSpacing$1$1 implements Runnable {
    public /* synthetic */ OplusNotificationRowShowAnimationExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationStackScrollLayout view = ((NotificationStackScrollLayoutExtImpl) this.this$0.notificationStackScrollLayoutExtImpl.get()).getView();
        if (view != null) {
            view.requestChildrenUpdate$1();
        }
    }
}
