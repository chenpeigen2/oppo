package com.oplus.systemui.notification.row.menupanel.session;

import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OverlayMenuPrepareKt {
    public static final void resetExposedMenuView(NotificationSwipeHelper notificationSwipeHelper) {
        if (notificationSwipeHelper != null) {
            notificationSwipeHelper.resetExposedMenuView(true, true);
        }
    }
}
