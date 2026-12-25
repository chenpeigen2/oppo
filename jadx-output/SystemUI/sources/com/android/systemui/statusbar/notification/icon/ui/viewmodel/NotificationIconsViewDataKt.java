package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import android.graphics.drawable.Icon;
import com.android.systemui.statusbar.notification.icon.domain.interactor.ActiveNotificationIconModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationIconsViewDataKt {
    public static final NotificationIconInfo toIconInfo(ActiveNotificationIconModel activeNotificationIconModel, Icon icon) {
        if (icon != null) {
            return new NotificationIconInfo(icon, activeNotificationIconModel.getNotifKey(), activeNotificationIconModel.getGroupKey());
        }
        return null;
    }
}
