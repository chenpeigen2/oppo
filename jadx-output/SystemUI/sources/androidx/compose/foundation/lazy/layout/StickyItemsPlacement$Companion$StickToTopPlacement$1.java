package androidx.compose.foundation.lazy.layout;

import androidx.collection.IntList;
import androidx.collection.IntListKt;
import java.util.List;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StickyItemsPlacement$Companion$StickToTopPlacement$1 implements StickyItemsPlacement {
    @Override // androidx.compose.foundation.lazy.layout.StickyItemsPlacement
    public final int calculateStickingItemOffset(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        Object obj;
        int i8;
        int size = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i9);
            if (((LazyLayoutMeasuredItem) obj).getIndex() != i) {
                break;
            }
            i9++;
        }
        LazyLayoutMeasuredItem lazyLayoutMeasuredItem = (LazyLayoutMeasuredItem) obj;
        if (lazyLayoutMeasuredItem != null) {
            long jMo550getOffsetBjo55l4 = lazyLayoutMeasuredItem.mo550getOffsetBjo55l4(0);
            i8 = (int) (lazyLayoutMeasuredItem.isVertical() ? jMo550getOffsetBjo55l4 & 4294967295L : jMo550getOffsetBjo55l4 >> 32);
        } else {
            i8 = Integer.MIN_VALUE;
        }
        int iMax = i3 == Integer.MIN_VALUE ? -i4 : Math.max(-i4, i3);
        return i8 != Integer.MIN_VALUE ? Math.min(iMax, i8 - i2) : iMax;
    }

    @Override // androidx.compose.foundation.lazy.layout.StickyItemsPlacement
    public final IntList getStickingIndices(int i, int i2, IntList intList) {
        int i3;
        if (i2 - i < 0 || (i3 = intList._size) == 0) {
            return IntListKt.emptyIntList();
        }
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, i3);
        int first = intRangeUntil.getFirst();
        int last = intRangeUntil.getLast();
        int i4 = -1;
        if (first <= last) {
            while (intList.get(first) <= i) {
                i4 = intList.get(first);
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        return i4 == -1 ? IntListKt.emptyIntList() : IntListKt.intListOf(i4);
    }
}
