package kotlin.ranges;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ClosedFloatingPointRange extends ClosedRange {
    @Override // kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
    boolean contains(Comparable<Object> comparable);

    @Override // kotlin.ranges.ClosedRange
    /* synthetic */ Comparable getEndInclusive();

    @Override // kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
    /* synthetic */ Comparable getStart();

    boolean lessThanOrEquals(Comparable<Object> comparable, Comparable<Object> comparable2);
}
