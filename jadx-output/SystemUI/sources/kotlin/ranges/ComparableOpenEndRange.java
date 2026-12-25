package kotlin.ranges;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.OpenEndRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ComparableOpenEndRange implements OpenEndRange {
    private final Comparable<Object> endExclusive;
    private final Comparable<Object> start;

    public ComparableOpenEndRange(Comparable<Object> comparable, Comparable<Object> comparable2) {
        this.start = comparable;
        this.endExclusive = comparable2;
    }

    @Override // kotlin.ranges.OpenEndRange
    public boolean contains(Comparable<Object> comparable) {
        return OpenEndRange.DefaultImpls.contains(this, comparable);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ComparableOpenEndRange)) {
            return false;
        }
        if (OpenEndRange.DefaultImpls.isEmpty(this) && OpenEndRange.DefaultImpls.isEmpty((ComparableOpenEndRange) obj)) {
            return true;
        }
        ComparableOpenEndRange comparableOpenEndRange = (ComparableOpenEndRange) obj;
        return Intrinsics.areEqual(getStart(), comparableOpenEndRange.getStart()) && Intrinsics.areEqual(getEndExclusive(), comparableOpenEndRange.getEndExclusive());
    }

    @Override // kotlin.ranges.OpenEndRange
    public Comparable<Object> getEndExclusive() {
        return this.endExclusive;
    }

    @Override // kotlin.ranges.OpenEndRange
    public Comparable<Object> getStart() {
        return this.start;
    }

    public final int hashCode() {
        if (OpenEndRange.DefaultImpls.isEmpty(this)) {
            return -1;
        }
        return getEndExclusive().hashCode() + (getStart().hashCode() * 31);
    }

    public String toString() {
        return getStart() + "..<" + getEndExclusive();
    }
}
