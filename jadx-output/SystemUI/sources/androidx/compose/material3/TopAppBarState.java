package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TopAppBarState {
    public static final Companion Companion = new Companion();
    private static final Saver Saver = ListSaverKt.listSaver(new TopAppBarState$$ExternalSyntheticLambda0(), new TopAppBarState$$ExternalSyntheticLambda1());
    private MutableFloatState _heightOffset;
    private final MutableFloatState contentOffset$delegate;
    public float heightOffsetLimit;
    private Function0 isScrollingContentAtStart = new TopAppBarState$$ExternalSyntheticLambda2();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver getSaver() {
            return TopAppBarState.Saver;
        }
    }

    public TopAppBarState(float f, float f2, float f3) {
        this.heightOffsetLimit = f;
        this.contentOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f3);
        this._heightOffset = PrimitiveSnapshotStateKt.mutableFloatStateOf(f2);
    }

    public final float getCollapsedFraction() {
        if (this.heightOffsetLimit == 0.0f) {
            return 0.0f;
        }
        return getHeightOffset() / this.heightOffsetLimit;
    }

    public final float getContentOffset() {
        return this.contentOffset$delegate.getFloatValue();
    }

    public final float getHeightOffset() {
        return ((SnapshotMutableFloatStateImpl) this._heightOffset).getFloatValue();
    }

    public final float getHeightOffsetLimit() {
        return this.heightOffsetLimit;
    }

    public final float getOverlappedFraction() {
        if (!((Boolean) this.isScrollingContentAtStart.invoke()).booleanValue() && getContentOffset() == 0.0f) {
            return 1.0f;
        }
        float f = this.heightOffsetLimit;
        if (f == 0.0f) {
            return 0.0f;
        }
        return 1.0f - (RangesKt___RangesKt.coerceIn(Math.abs(getContentOffset()) + f, this.heightOffsetLimit, 0.0f) / this.heightOffsetLimit);
    }

    public final Function0 isScrollingContentAtStart$material3() {
        return this.isScrollingContentAtStart;
    }

    public final void setContentOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this.contentOffset$delegate).setFloatValue(f);
    }

    public final void setHeightOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this._heightOffset).setFloatValue(RangesKt___RangesKt.coerceIn(f, this.heightOffsetLimit, 0.0f));
    }

    public final void setHeightOffsetLimit(float f) {
        this.heightOffsetLimit = f;
    }

    public final void setScrollingContentAtStart$material3(Function0 function0) {
        this.isScrollingContentAtStart = function0;
    }
}
