package androidx.compose.foundation.lazy.layout;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyLayoutBeyondBoundsInfo {
    private final MutableVector beyondBoundsItems = new MutableVector(new Interval[16], 0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Interval {
        public final int end;
        public final int start;

        public Interval(int i, int i2) {
            this.start = i;
            this.end = i2;
            if (!(i >= 0)) {
                InlineClassHelperKt.throwIllegalArgumentException("negative start index");
            }
            if (i2 >= i) {
                return;
            }
            InlineClassHelperKt.throwIllegalArgumentException("end index greater than start");
        }

        public final Interval copy(int i, int i2) {
            return new Interval(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Interval)) {
                return false;
            }
            Interval interval = (Interval) obj;
            return this.start == interval.start && this.end == interval.end;
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getStart() {
            return this.start;
        }

        public final int hashCode() {
            return Integer.hashCode(this.end) + (Integer.hashCode(this.start) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Interval(start=");
            sb.append(this.start);
            sb.append(", end=");
            return FloatList$$ExternalSyntheticOutline0.m(sb, this.end, ')');
        }
    }

    public final Interval addInterval(int i, int i2) {
        Interval interval = new Interval(i, i2);
        this.beyondBoundsItems.add(interval);
        return interval;
    }

    public final int getEnd() {
        MutableVector mutableVector = this.beyondBoundsItems;
        if (mutableVector.getSize() == 0) {
            mutableVector.throwNoSuchElementException("MutableVector is empty.");
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return 0;
        }
        int end = ((Interval) mutableVector.content[0]).getEnd();
        MutableVector mutableVector2 = this.beyondBoundsItems;
        Object[] objArr = mutableVector2.content;
        int size = mutableVector2.getSize();
        for (int i = 0; i < size; i++) {
            Interval interval = (Interval) objArr[i];
            if (interval.getEnd() > end) {
                end = interval.getEnd();
            }
        }
        return end;
    }

    public final int getStart() {
        MutableVector mutableVector = this.beyondBoundsItems;
        if (mutableVector.getSize() == 0) {
            mutableVector.throwNoSuchElementException("MutableVector is empty.");
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return 0;
        }
        int start = ((Interval) mutableVector.content[0]).getStart();
        MutableVector mutableVector2 = this.beyondBoundsItems;
        Object[] objArr = mutableVector2.content;
        int size = mutableVector2.getSize();
        for (int i = 0; i < size; i++) {
            Interval interval = (Interval) objArr[i];
            if (interval.getStart() < start) {
                start = interval.getStart();
            }
        }
        if (start >= 0) {
            return start;
        }
        InlineClassHelperKt.throwIllegalArgumentException("negative minIndex");
        return start;
    }

    public final boolean hasIntervals() {
        return this.beyondBoundsItems.getSize() != 0;
    }

    public final void removeInterval(Interval interval) {
        this.beyondBoundsItems.remove(interval);
    }
}
