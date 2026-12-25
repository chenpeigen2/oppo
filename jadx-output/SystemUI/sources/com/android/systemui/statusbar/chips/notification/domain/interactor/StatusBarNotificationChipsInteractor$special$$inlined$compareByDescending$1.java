package com.android.systemui.statusbar.chips.notification.domain.interactor;

import com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarNotificationChipsInteractor$special$$inlined$compareByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        NotificationChipModel notificationChipModel = (NotificationChipModel) obj2;
        long creationTime = notificationChipModel.getCreationTime();
        Long lastAppVisibleTime = notificationChipModel.getLastAppVisibleTime();
        Long lValueOf = Long.valueOf(Math.max(creationTime, lastAppVisibleTime != null ? lastAppVisibleTime.longValue() : Long.MIN_VALUE));
        NotificationChipModel notificationChipModel2 = (NotificationChipModel) obj;
        long creationTime2 = notificationChipModel2.getCreationTime();
        Long lastAppVisibleTime2 = notificationChipModel2.getLastAppVisibleTime();
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(Math.max(creationTime2, lastAppVisibleTime2 != null ? lastAppVisibleTime2.longValue() : Long.MIN_VALUE)));
    }
}
