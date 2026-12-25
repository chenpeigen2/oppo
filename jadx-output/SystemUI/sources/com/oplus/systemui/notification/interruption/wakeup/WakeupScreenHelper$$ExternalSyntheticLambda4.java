package com.oplus.systemui.notification.interruption.wakeup;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.KeyguardCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class WakeupScreenHelper$$ExternalSyntheticLambda4 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        NotifFilter excludingFilter;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        List list = WakeupScreenHelper.ONGOING_WAKEUP_PACKAGE_WHITE_LIST;
        return (notificationEntry == null || (excludingFilter = notificationEntry.getExcludingFilter()) == null || !KeyguardCoordinator.TAG.equals(excludingFilter.getName())) ? false : true;
    }
}
