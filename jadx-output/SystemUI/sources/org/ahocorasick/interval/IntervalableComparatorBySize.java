package org.ahocorasick.interval;

import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IntervalableComparatorBySize implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Interval interval = (Interval) ((Intervalable) obj2);
        Interval interval2 = (Interval) ((Intervalable) obj);
        int size = interval.size() - interval2.size();
        return size == 0 ? interval2.getStart() - interval.getStart() : size;
    }
}
