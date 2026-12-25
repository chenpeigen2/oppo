package com.oplus.systemui.notification.notificationcenter;

import com.oplus.systemui.statusbar.notification.helper.DndAlertHelper;
import dagger.Lazy;
import dagger.MembersInjector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationCenterManager_MembersInjector implements MembersInjector {
    public static void injectMAonAuthManager(NotificationCenterManager notificationCenterManager, Lazy lazy) {
        notificationCenterManager.mAonAuthManager = lazy;
    }

    public static void injectMDndAlertHelper(NotificationCenterManager notificationCenterManager, DndAlertHelper dndAlertHelper) {
        notificationCenterManager.mDndAlertHelper = dndAlertHelper;
    }
}
