package kotlin.collections;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CollectionsKt__ReversedViewsKt extends CollectionsKt__MutableCollectionsKt {
    public static final int access$reverseElementIndex(int i, List list) {
        if (i >= 0 && i <= CollectionsKt__CollectionsKt.getLastIndex(list)) {
            return CollectionsKt__CollectionsKt.getLastIndex(list) - i;
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Element index ", " must be in range [");
        sbM.append(new IntRange(0, CollectionsKt__CollectionsKt.getLastIndex(list), 1));
        sbM.append("].");
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    public static final int access$reversePositionIndex(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Position index ", " must be in range [");
        sbM.append(new IntRange(0, list.size(), 1));
        sbM.append("].");
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    public static <T> List<T> asReversed(List<? extends T> list) {
        return new ReversedListReadOnly(list);
    }

    public static final <T> List<T> asReversedMutable(List<T> list) {
        return new ReversedList(list);
    }
}
