package com.android.systemui.statusbar;

import android.content.pm.UserInfo;
import android.util.SparseArray;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusNotificationLockscreenUserManagerEx {
    public void init(NotificationLockscreenUserManager notificationLockscreenUserManager) {
    }

    public boolean needsRedaction(NotificationEntry notificationEntry, int i, SparseArray<UserInfo> sparseArray) {
        return false;
    }

    public boolean updateLockscreenNotificationSetting(int i) {
        return false;
    }
}
