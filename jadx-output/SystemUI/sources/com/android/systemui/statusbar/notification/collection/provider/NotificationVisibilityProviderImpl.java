package com.android.systemui.statusbar.notification.collection.provider;

import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.stack.shared.NotificationLocationHelperKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationVisibilityProviderImpl implements NotificationVisibilityProvider {
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final CommonNotifCollection notifCollection;

    public NotificationVisibilityProviderImpl(ActiveNotificationsInteractor activeNotificationsInteractor, CommonNotifCollection commonNotifCollection) {
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.notifCollection = commonNotifCollection;
    }

    private final int getCount() {
        return this.activeNotificationsInteractor.getAllNotificationsCountValue();
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider
    public NotificationVisibility.NotificationLocation getLocation(String str) {
        return NotificationLocationHelperKt.getNotificationLocation(this.notifCollection.getEntry(str));
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider
    public NotificationVisibility obtain(NotificationEntry notificationEntry, boolean z) {
        int count = getCount();
        int rank = notificationEntry.getRanking().getRank();
        boolean z2 = false;
        boolean z3 = notificationEntry.getRow() != null;
        NotificationVisibility.NotificationLocation notificationLocation = NotificationLocationHelperKt.getNotificationLocation(notificationEntry);
        String key = notificationEntry.getKey();
        if (z && z3) {
            z2 = true;
        }
        return NotificationVisibility.obtain(key, rank, count, z2, notificationLocation);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider
    public NotificationVisibility obtain(String str, boolean z) {
        NotificationEntry entry = this.notifCollection.getEntry(str);
        if (entry != null) {
            return obtain(entry, z);
        }
        return NotificationVisibility.obtain(str, -1, getCount(), false);
    }
}
