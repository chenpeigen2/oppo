package androidx.compose.foundation.lazy.layout;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent;
import androidx.compose.runtime.collection.MutableVector;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MutableIntervalList implements IntervalList {
    private final MutableVector intervals = new MutableVector(new IntervalList.Interval[16], 0);
    private IntervalList.Interval lastInterval;
    public int size;

    public final void addInterval(int i, LazyLayoutIntervalContent.Interval interval) {
        if (i < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        int size = getSize();
        IntervalList.Interval interval2 = new IntervalList.Interval();
        interval2.startIndex = size;
        interval2.size = i;
        interval2.value = interval;
        if (size < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("startIndex should be >= 0");
        }
        if (i <= 0) {
            InlineClassHelperKt.throwIllegalArgumentException("size should be > 0");
        }
        VarHandle.storeStoreFence();
        this.size = getSize() + i;
        this.intervals.add(interval2);
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public void forEach(int i, int i2, Function1 function1) {
        if (i < 0 || i >= getSize()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Index ", ", size ");
            sbM.append(getSize());
            InlineClassHelperKt.throwIndexOutOfBoundsException(sbM.toString());
        }
        if (i2 < 0 || i2 >= getSize()) {
            StringBuilder sbM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Index ", ", size ");
            sbM2.append(getSize());
            InlineClassHelperKt.throwIndexOutOfBoundsException(sbM2.toString());
        }
        if (!(i2 >= i)) {
            InlineClassHelperKt.throwIllegalArgumentException("toIndex (" + i2 + ") should be not smaller than fromIndex (" + i + ')');
        }
        int iAccess$binarySearch = IntervalListKt.access$binarySearch(i, this.intervals);
        int startIndex = ((IntervalList.Interval) this.intervals.content[iAccess$binarySearch]).getStartIndex();
        while (startIndex <= i2) {
            IntervalList.Interval interval = (IntervalList.Interval) this.intervals.content[iAccess$binarySearch];
            function1.invoke(interval);
            startIndex += interval.getSize();
            iAccess$binarySearch++;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public IntervalList.Interval get(int i) {
        if (i < 0 || i >= getSize()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Index ", ", size ");
            sbM.append(getSize());
            InlineClassHelperKt.throwIndexOutOfBoundsException(sbM.toString());
        }
        IntervalList.Interval interval = this.lastInterval;
        if (interval != null) {
            int startIndex = interval.getStartIndex();
            if (i < interval.getSize() + interval.getStartIndex() && startIndex <= i) {
                return interval;
            }
        }
        MutableVector mutableVector = this.intervals;
        IntervalList.Interval interval2 = (IntervalList.Interval) mutableVector.content[IntervalListKt.access$binarySearch(i, mutableVector)];
        this.lastInterval = interval2;
        return interval2;
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public int getSize() {
        return this.size;
    }
}
