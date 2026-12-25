package androidx.compose.ui.semantics;

import androidx.compose.ui.geometry.Rect;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TopBottomBoundsComparator implements Comparator {
    public static final TopBottomBoundsComparator INSTANCE = new TopBottomBoundsComparator();

    @Override // java.util.Comparator
    public int compare(Pair<Rect, ? extends List<SemanticsNode>> pair, Pair<Rect, ? extends List<SemanticsNode>> pair2) {
        int iCompare = Float.compare(pair.getFirst().getTop(), pair2.getFirst().getTop());
        return iCompare != 0 ? iCompare : Float.compare(pair.getFirst().getBottom(), pair2.getFirst().getBottom());
    }
}
