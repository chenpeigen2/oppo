package com.android.systemui.util.kotlin;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SimpleFlowDumper$dumpFlows$$inlined$thenBy$1 implements Comparator {
    public /* synthetic */ SimpleFlowDumper$dumpFlows$$inlined$compareBy$1 $this_thenBy;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.$this_thenBy.compare(obj, obj2);
        return iCompare != 0 ? iCompare : ComparisonsKt__ComparisonsKt.compareValues((Comparable) ((Pair) obj).getSecond(), (Comparable) ((Pair) obj2).getSecond());
    }
}
