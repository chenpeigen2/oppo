package com.oplus.systemui.notification.sort;

import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinTopCoordinator$userPinTopNotifSectioner$2$1 extends NotifSectioner {
    public NotificationTopListManage notificationTopListManage;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isInSection(com.android.systemui.statusbar.notification.collection.PipelineEntry r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            com.android.systemui.statusbar.notification.collection.ListEntry r4 = r4.asListEntry()
            r1 = -1
            if (r4 == 0) goto L37
            com.android.systemui.statusbar.notification.collection.NotificationEntry r4 = r4.getRepresentativeEntry()
            if (r4 == 0) goto L37
            android.service.notification.StatusBarNotification r4 = r4.getSbn()
            if (r4 != 0) goto L18
            goto L37
        L18:
            int r2 = r4.getUid()
            int r2 = android.os.UserHandle.getUserId(r2)
            java.lang.String r4 = r4.getPackageName()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r4 = com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopUtils.getNotificationTopKey(r4, r2)
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage r3 = r3.notificationTopListManage
            if (r3 == 0) goto L37
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl r3 = (com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl) r3
            int r3 = r3.getNotificationTopIndex(r4)
            goto L38
        L37:
            r3 = r1
        L38:
            if (r3 == r1) goto L3c
            r3 = 1
            return r3
        L3c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.sort.PinTopCoordinator$userPinTopNotifSectioner$2$1.isInSection(com.android.systemui.statusbar.notification.collection.PipelineEntry):boolean");
    }
}
