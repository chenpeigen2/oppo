package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1 implements Predicate {
    public /* synthetic */ String $key;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Intrinsics.areEqual(((NotificationEntry) obj).getKey(), this.$key);
    }
}
