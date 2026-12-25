package com.oplus.systemui.statusbar.notification.collection;

import android.content.Context;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.NotificationRowBinderExt;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.blur.ViewBlurManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationRowBinderExtImp extends NotificationRowBinderExt {
    private final ViewBlurManager viewBlurManager;

    public NotificationRowBinderExtImp(Context context, ViewBlurManager viewBlurManager) {
        super(context);
        this.viewBlurManager = viewBlurManager;
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotificationRowBinderExt
    public void bindRowForBlurController(ExpandableNotificationRow expandableNotificationRow, NotificationEntry notificationEntry) {
        ViewBlurManager.requireBlurProxyForView$default(this.viewBlurManager, expandableNotificationRow.mBackgroundNormal, ViewBlurManager.CardType.NOTIFICATION, 0.0f, expandableNotificationRow.mRowEx.getNotificationBlurMode(), 4);
    }
}
