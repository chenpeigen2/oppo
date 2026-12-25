package com.oplus.systemui.notification.extend;

import com.android.systemui.notification.NotificationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface OplusNotificationEx extends NotificationEx {
    @Override // com.android.systemui.notification.NotificationEx
    default boolean isOplusLogic() {
        return true;
    }
}
