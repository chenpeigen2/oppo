package com.coui.animatekit.progressive.internal;

import java.util.Comparator;
import kotlin.Triple;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ProgressiveAnimationController$findAlignPeer$findAt$$inlined$compareByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues((Comparable) ((Triple) obj2).getSecond(), (Comparable) ((Triple) obj).getSecond());
    }
}
