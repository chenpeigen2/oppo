package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4 implements FlowCollector {
    public /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Pair pair = (Pair) obj;
        OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
        NotificationEntry notificationEntry = (NotificationEntry) pair.component1();
        if (((Boolean) pair.component2()).booleanValue()) {
            originalUnseenKeyguardCoordinator.logger.logUnseenHun(notificationEntry.getKey());
            originalUnseenKeyguardCoordinator.unseenNotifications.remove(notificationEntry);
        }
        return Unit.INSTANCE;
    }
}
