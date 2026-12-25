package com.heytap.mcs.extend.hangviews.decision;

import android.service.notification.StatusBarNotification;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HangViewsGroupAnalyzer {
    public static int countContentNotifications(List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            StatusBarNotification statusBarNotification = (StatusBarNotification) it.next();
            if (statusBarNotification != null && (statusBarNotification.getNotification() == null || (statusBarNotification.getNotification().flags & 512) == 0)) {
                i++;
            }
        }
        return i;
    }
}
