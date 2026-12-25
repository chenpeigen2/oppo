package com.android.systemui.people;

import android.app.Notification;
import android.content.pm.PackageManager;
import android.service.notification.StatusBarNotification;
import com.android.systemui.people.NotificationHelper;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Objects;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceUtils$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ PackageManager f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        PackageManager packageManager = this.f$0;
        String str = this.f$1;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        StatusBarNotification sbn = notificationEntry.getSbn();
        NotificationHelper.AnonymousClass1 anonymousClass1 = NotificationHelper.notificationEntryComparator;
        if (packageManager.checkPermission("android.permission.READ_CONTACTS", sbn.getPackageName()) == 0) {
            Notification notification = notificationEntry.getSbn().getNotification();
            if ((notification == null ? false : NotificationHelper.isMissedCall(notification)) && Objects.equals(str, NotificationHelper.getContactUri(notificationEntry.getSbn()))) {
                return true;
            }
        }
        return false;
    }
}
