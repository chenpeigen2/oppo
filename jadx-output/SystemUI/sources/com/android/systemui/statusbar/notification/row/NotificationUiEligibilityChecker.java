package com.android.systemui.statusbar.notification.row;

import android.app.Notification;
import android.service.notification.StatusBarNotification;
import dagger.Lazy;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationUiEligibilityChecker {
    private final Lazy automationEligibilityCheckers;

    public NotificationUiEligibilityChecker(Lazy lazy) {
        this.automationEligibilityCheckers = lazy;
    }

    public final boolean eligibleForAutomationUi(StatusBarNotification statusBarNotification) {
        Notification notification = statusBarNotification != null ? statusBarNotification.getNotification() : null;
        if (notification == null) {
            return false;
        }
        Iterator it = ((Set) this.automationEligibilityCheckers.get()).iterator();
        while (it.hasNext()) {
            if (!((AutomationNotificationUiEligibilityChecker) it.next()).isEligible(notification)) {
                return false;
            }
        }
        return true;
    }
}
