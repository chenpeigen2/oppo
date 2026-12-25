package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HeadsUpCoordinator$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ HeadsUpCoordinator$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(((HeadsUpCoordinator$onBeforeFinalizeFilter$1$1$4) ((Function1) obj2)).invoke(((NotificationEntry) obj).getKey()) != GroupLocation.Detached);
            case 1:
                return Boolean.valueOf(((Map) obj2).containsKey(((NotificationEntry) obj).getSbn().getGroupKey()));
            case 2:
                return Boolean.valueOf(!Intrinsics.areEqual(((HeadsUpCoordinator.PostedEntry) obj).getKey(), ((NotificationEntry) obj2).getKey()));
            default:
                HeadsUpCoordinator headsUpCoordinator = (HeadsUpCoordinator) obj2;
                NotificationEntry notificationEntry = (NotificationEntry) obj;
                return Boolean.valueOf(!headsUpCoordinator.mPostedEntries.containsKey(notificationEntry.getKey()));
        }
    }
}
