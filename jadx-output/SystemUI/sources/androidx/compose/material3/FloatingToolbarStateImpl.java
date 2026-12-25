package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FloatingToolbarStateImpl implements FloatingToolbarState {
    private MutableFloatState _offset;
    private final MutableFloatState contentOffset$delegate;
    private final MutableFloatState offsetLimit$delegate;

    public FloatingToolbarStateImpl(float f, float f2, float f3) {
        this.offsetLimit$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
        this.contentOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f3);
        this._offset = PrimitiveSnapshotStateKt.mutableFloatStateOf(f2);
    }

    @Override // androidx.compose.material3.FloatingToolbarState
    public float getContentOffset() {
        return this.contentOffset$delegate.getFloatValue();
    }

    @Override // androidx.compose.material3.FloatingToolbarState
    public float getOffset() {
        return ((SnapshotMutableFloatStateImpl) this._offset).getFloatValue();
    }

    @Override // androidx.compose.material3.FloatingToolbarState
    public float getOffsetLimit() {
        return this.offsetLimit$delegate.getFloatValue();
    }

    @Override // androidx.compose.material3.FloatingToolbarState
    public void setContentOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this.contentOffset$delegate).setFloatValue(f);
    }

    @Override // androidx.compose.material3.FloatingToolbarState
    public void setOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this._offset).setFloatValue(RangesKt___RangesKt.coerceIn(f, getOffsetLimit(), 0.0f));
    }

    @Override // androidx.compose.material3.FloatingToolbarState
    public void setOffsetLimit(float f) {
        ((SnapshotMutableFloatStateImpl) this.offsetLimit$delegate).setFloatValue(f);
    }
}
