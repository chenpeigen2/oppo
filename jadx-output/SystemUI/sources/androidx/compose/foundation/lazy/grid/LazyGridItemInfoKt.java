package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyGridItemInfoKt {
    public static final int lineIndex(LazyGridItemInfo lazyGridItemInfo, Orientation orientation) {
        return orientation == Orientation.Vertical ? ((LazyGridMeasuredItem) lazyGridItemInfo).getRow() : ((LazyGridMeasuredItem) lazyGridItemInfo).getColumn();
    }
}
