package com.oplus.systemui.notification.headsup.nssl;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusHeadsUpRowChanger {
    void setHeadsUpDismissed(NotificationEntry notificationEntry);

    void setHeadsUpShowing(NotificationEntry notificationEntry, Function0 function0);

    void setTempHeadsUpViewVisibility(int i);
}
