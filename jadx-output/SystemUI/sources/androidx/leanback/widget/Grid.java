package androidx.leanback.widget;

import androidx.collection.CircularIntArray;
import androidx.recyclerview.widget.GapWorker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Grid {
    public int mFirstVisibleIndex;
    public int mLastVisibleIndex;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Location {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Provider {
        int getCount();

        int getMinIndex();
    }

    public abstract boolean appendVisibleItems(int i, boolean z);

    public abstract void collectAdjacentPrefetchPositions(int i, int i2, GapWorker.LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl);

    public abstract int findRowMax(int[] iArr);

    public abstract int findRowMin(int[] iArr);

    public abstract int getFirstVisibleIndex();

    public abstract CircularIntArray[] getItemPositionsInRows();

    public abstract CircularIntArray[] getItemPositionsInRows(int i, int i2);

    public abstract int getLastVisibleIndex();

    public abstract Location getLocation(int i);

    public abstract int getNumRows();

    public abstract boolean prependVisibleItems(int i, boolean z);

    public abstract void resetVisibleIndex();
}
