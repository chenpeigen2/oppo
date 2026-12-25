package androidx.compose.foundation.lazy.layout;

import androidx.collection.IntList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyLayoutStickyItemsKt {
    public static final <T extends LazyLayoutMeasuredItem> List<T> applyStickyItems(StickyItemsPlacement stickyItemsPlacement, int i, int i2, List<T> list, IntList intList, int i3, int i4, int i5, int i6, Function1 function1) {
        int i7;
        if (stickyItemsPlacement == null || list.isEmpty() || intList._size == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        StickyItemsPlacement$Companion$StickToTopPlacement$1 stickyItemsPlacement$Companion$StickToTopPlacement$1 = (StickyItemsPlacement$Companion$StickToTopPlacement$1) stickyItemsPlacement;
        IntList stickingIndices = stickyItemsPlacement$Companion$StickToTopPlacement$1.getStickingIndices(i, i2, intList);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list.size());
        int size = list.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            T t = list.get(i9);
            if (intList.contains(t.getIndex())) {
                arrayList2.add(t);
            }
        }
        int[] iArr = stickingIndices.content;
        int i10 = stickingIndices._size;
        int i11 = 0;
        while (i11 < i10) {
            int i12 = iArr[i11];
            Iterator<T> it = list.iterator();
            int i13 = i8;
            while (true) {
                if (!it.hasNext()) {
                    i13 = -1;
                    break;
                }
                if (it.next().getIndex() == i12) {
                    break;
                }
                i13++;
            }
            T tRemove = i13 == -1 ? (LazyLayoutMeasuredItem) function1.invoke(Integer.valueOf(i12)) : list.remove(i13);
            int mainAxisSizeWithSpacings = tRemove.getMainAxisSizeWithSpacings();
            if (i13 == -1) {
                i7 = Integer.MIN_VALUE;
            } else {
                long jMo550getOffsetBjo55l4 = tRemove.mo550getOffsetBjo55l4(i8);
                i7 = (int) (tRemove.isVertical() ? jMo550getOffsetBjo55l4 & 4294967295L : jMo550getOffsetBjo55l4 >> 32);
            }
            LazyLayoutMeasuredItem lazyLayoutMeasuredItem = tRemove;
            int iCalculateStickingItemOffset = stickyItemsPlacement$Companion$StickToTopPlacement$1.calculateStickingItemOffset(arrayList2, i12, mainAxisSizeWithSpacings, i7, i3, i4, i5, i6);
            lazyLayoutMeasuredItem.setNonScrollableItem(true);
            lazyLayoutMeasuredItem.position(iCalculateStickingItemOffset, 0, i5, i6);
            arrayList.add(lazyLayoutMeasuredItem);
            i11++;
            i8 = 0;
        }
        return arrayList;
    }
}
