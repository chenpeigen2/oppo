package com.coui.animatekit.progressive.internal;

import java.util.Comparator;
import kotlin.Triple;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ProgressiveAnimationController$findAlignPeer$findAt$$inlined$thenBy$1 implements Comparator {
    public /* synthetic */ ProgressiveAnimationController$findAlignPeer$findAt$$inlined$compareByDescending$1 $this_thenBy;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.$this_thenBy.compare(obj, obj2);
        return iCompare != 0 ? iCompare : ComparisonsKt__ComparisonsKt.compareValues((Comparable) ((Triple) obj).getThird(), (Comparable) ((Triple) obj2).getThird());
    }
}
