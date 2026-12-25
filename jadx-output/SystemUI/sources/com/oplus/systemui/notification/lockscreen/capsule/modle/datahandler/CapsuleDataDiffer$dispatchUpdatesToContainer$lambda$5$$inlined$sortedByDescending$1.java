package com.oplus.systemui.notification.lockscreen.capsule.modle.datahandler;

import com.oplus.systemui.notification.lockscreen.capsule.modle.CapsuleItemData;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CapsuleDataDiffer$dispatchUpdatesToContainer$lambda$5$$inlined$sortedByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((CapsuleItemData) obj2).getOrderPriority()), Integer.valueOf(((CapsuleItemData) obj).getOrderPriority()));
    }
}
