package androidx.compose.foundation.lazy.layout;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.runtime.collection.MutableVector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class IntervalListKt {
    public static final int access$binarySearch(int i, MutableVector mutableVector) {
        int size = mutableVector.getSize() - 1;
        int i2 = 0;
        while (i2 < size) {
            int iM = ListPopupWindow$$ExternalSyntheticOutline0.m(size, i2, 2, i2);
            int startIndex = ((IntervalList.Interval) mutableVector.content[iM]).getStartIndex();
            if (startIndex != i) {
                if (startIndex < i) {
                    i2 = iM + 1;
                    if (i < ((IntervalList.Interval) mutableVector.content[i2]).getStartIndex()) {
                    }
                } else {
                    size = iM - 1;
                }
            }
            return iM;
        }
        return i2;
    }
}
