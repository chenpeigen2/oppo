package kotlin.ranges;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OpenEndFloatRange implements OpenEndRange {
    public float _endExclusive;
    public float _start;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.OpenEndRange
    public final boolean contains(Comparable comparable) {
        float fFloatValue = ((Number) comparable).floatValue();
        return fFloatValue >= this._start && fFloatValue < this._endExclusive;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof OpenEndFloatRange)) {
            return false;
        }
        float f = this._start;
        float f2 = this._endExclusive;
        if (f >= f2) {
            OpenEndFloatRange openEndFloatRange = (OpenEndFloatRange) obj;
            if (openEndFloatRange._start >= openEndFloatRange._endExclusive) {
                return true;
            }
        }
        OpenEndFloatRange openEndFloatRange2 = (OpenEndFloatRange) obj;
        return f == openEndFloatRange2._start && f2 == openEndFloatRange2._endExclusive;
    }

    @Override // kotlin.ranges.OpenEndRange
    public Float getEndExclusive() {
        return Float.valueOf(this._endExclusive);
    }

    @Override // kotlin.ranges.OpenEndRange
    public Float getStart() {
        return Float.valueOf(this._start);
    }

    public final int hashCode() {
        float f = this._start;
        float f2 = this._endExclusive;
        if (f >= f2) {
            return -1;
        }
        return Float.hashCode(f2) + (Float.hashCode(f) * 31);
    }

    public String toString() {
        return this._start + "..<" + this._endExclusive;
    }
}
