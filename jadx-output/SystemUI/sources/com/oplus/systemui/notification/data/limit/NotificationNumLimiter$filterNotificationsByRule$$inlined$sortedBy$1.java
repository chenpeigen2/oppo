package com.oplus.systemui.notification.data.limit;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationNumLimiter$filterNotificationsByRule$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NotificationEntry) obj).getEx().getUpdateTime()), Long.valueOf(((NotificationEntry) obj2).getEx().getUpdateTime()));
    }
}
