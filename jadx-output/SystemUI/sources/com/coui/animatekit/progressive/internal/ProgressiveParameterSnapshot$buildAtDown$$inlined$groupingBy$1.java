package com.coui.animatekit.progressive.internal;

import java.util.Iterator;
import kotlin.collections.Grouping;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ProgressiveParameterSnapshot$buildAtDown$$inlined$groupingBy$1 implements Grouping {
    public /* synthetic */ Iterable $this_groupingBy;

    @Override // kotlin.collections.Grouping
    public final Object keyOf(Object obj) {
        return (Integer) obj;
    }

    @Override // kotlin.collections.Grouping
    public Iterator<Integer> sourceIterator() {
        return this.$this_groupingBy.iterator();
    }
}
