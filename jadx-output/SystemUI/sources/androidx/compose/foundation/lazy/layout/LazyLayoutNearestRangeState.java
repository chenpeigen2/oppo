package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyLayoutNearestRangeState implements State {
    private static final Companion Companion = new Companion();
    public final int extraItemCount;
    public int lastFirstVisibleItem;
    public final int slidingWindowSize;
    private final MutableState value$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LazyLayoutNearestRangeState(int i, int i2, int i3) {
        this.slidingWindowSize = i2;
        this.extraItemCount = i3;
        Companion.getClass();
        int i4 = (i / i2) * i2;
        this.value$delegate = SnapshotStateKt.mutableStateOf(RangesKt___RangesKt.until(Math.max(i4 - i3, 0), i4 + i2 + i3), SnapshotStateKt.structuralEqualityPolicy());
        this.lastFirstVisibleItem = i;
    }

    private void setValue(IntRange intRange) {
        this.value$delegate.setValue(intRange);
    }

    @Override // androidx.compose.runtime.State
    public IntRange getValue() {
        return (IntRange) this.value$delegate.getValue();
    }

    public final void update(int i) {
        if (i != this.lastFirstVisibleItem) {
            this.lastFirstVisibleItem = i;
            Companion.getClass();
            int i2 = this.slidingWindowSize;
            int i3 = (i / i2) * i2;
            int i4 = this.extraItemCount;
            setValue(RangesKt___RangesKt.until(Math.max(i3 - i4, 0), i3 + i2 + i4));
        }
    }
}
