package kotlin.ranges;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OpenEndDoubleRange implements OpenEndRange {
    public double _endExclusive;
    public double _start;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.OpenEndRange
    public final boolean contains(Comparable comparable) {
        double dDoubleValue = ((Number) comparable).doubleValue();
        return dDoubleValue >= this._start && dDoubleValue < this._endExclusive;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof OpenEndDoubleRange)) {
            return false;
        }
        double d = this._start;
        double d2 = this._endExclusive;
        if (d >= d2) {
            OpenEndDoubleRange openEndDoubleRange = (OpenEndDoubleRange) obj;
            if (openEndDoubleRange._start >= openEndDoubleRange._endExclusive) {
                return true;
            }
        }
        OpenEndDoubleRange openEndDoubleRange2 = (OpenEndDoubleRange) obj;
        return d == openEndDoubleRange2._start && d2 == openEndDoubleRange2._endExclusive;
    }

    @Override // kotlin.ranges.OpenEndRange
    public Double getEndExclusive() {
        return Double.valueOf(this._endExclusive);
    }

    @Override // kotlin.ranges.OpenEndRange
    public Double getStart() {
        return Double.valueOf(this._start);
    }

    public final int hashCode() {
        double d = this._start;
        double d2 = this._endExclusive;
        if (d >= d2) {
            return -1;
        }
        return Double.hashCode(d2) + (Double.hashCode(d) * 31);
    }

    public String toString() {
        return this._start + "..<" + this._endExclusive;
    }
}
