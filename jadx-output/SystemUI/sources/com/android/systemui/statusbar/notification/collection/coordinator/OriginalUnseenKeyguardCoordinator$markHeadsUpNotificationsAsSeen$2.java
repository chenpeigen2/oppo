package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$2 implements Predicate {
    public static final OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$2 INSTANCE = new OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$2();

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((NotificationEntry) obj).isRowPinned();
    }
}
