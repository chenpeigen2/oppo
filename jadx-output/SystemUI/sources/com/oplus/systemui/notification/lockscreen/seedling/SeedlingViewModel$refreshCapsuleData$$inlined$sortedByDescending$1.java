package com.oplus.systemui.notification.lockscreen.seedling;

import com.android.systemui.plugins.custom.CustomRowEntry;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeedlingViewModel$refreshCapsuleData$$inlined$sortedByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((CustomRowEntry) ((Pair) obj2).getFirst()).getMiniCardViewIndex()), Integer.valueOf(((CustomRowEntry) ((Pair) obj).getFirst()).getMiniCardViewIndex()));
    }
}
