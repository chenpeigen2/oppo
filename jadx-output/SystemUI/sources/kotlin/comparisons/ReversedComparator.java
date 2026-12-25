package kotlin.comparisons;

import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ReversedComparator implements Comparator {
    private final Comparator<Object> comparator;

    public ReversedComparator(Comparator<Object> comparator) {
        this.comparator = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.comparator.compare(obj2, obj);
    }

    public final Comparator<Object> getComparator() {
        return this.comparator;
    }

    @Override // java.util.Comparator
    public final Comparator<Object> reversed() {
        return this.comparator;
    }
}
