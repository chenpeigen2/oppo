package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockScreenMinimalismCoordinator f$0;

    public /* synthetic */ LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zM6747$r8$lambda$yE6ExdSAaB2s69cMlIk2G7nsaY;
        int i = this.$r8$classId;
        LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.f$0;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        switch (i) {
            case 0:
                zM6747$r8$lambda$yE6ExdSAaB2s69cMlIk2G7nsaY = LockScreenMinimalismCoordinator.m6747$r8$lambda$yE6ExdSAaB2s69cMlIk2G7nsaY(lockScreenMinimalismCoordinator, notificationEntry);
                break;
            case 1:
                zM6747$r8$lambda$yE6ExdSAaB2s69cMlIk2G7nsaY = lockScreenMinimalismCoordinator.seenNotificationsInteractor.isTopOngoingNotification(notificationEntry);
                break;
            default:
                zM6747$r8$lambda$yE6ExdSAaB2s69cMlIk2G7nsaY = lockScreenMinimalismCoordinator.seenNotificationsInteractor.isTopUnseenNotification(notificationEntry);
                break;
        }
        return Boolean.valueOf(zM6747$r8$lambda$yE6ExdSAaB2s69cMlIk2G7nsaY);
    }
}
