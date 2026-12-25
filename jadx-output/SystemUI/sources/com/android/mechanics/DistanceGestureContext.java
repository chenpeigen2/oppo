package com.android.mechanics;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.android.mechanics.spec.InputDirection;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DistanceGestureContext implements MutableDragOffsetGestureContext {
    private final MutableFloatState _directionChangeSlop$delegate;
    private final MutableFloatState _dragOffset$delegate;
    private final MutableState direction$delegate;
    private final MutableFloatState furthestDragOffset$delegate;

    public DistanceGestureContext(float f, InputDirection inputDirection, float f2) {
        if (f2 <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Protection$$ExternalSyntheticOutline0.m(f2, "directionChangeSlop must be greater than 0, was "));
            throw null;
        }
        this.direction$delegate = SnapshotStateKt.mutableStateOf(inputDirection, SnapshotStateKt.structuralEqualityPolicy());
        this.furthestDragOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
        this._dragOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
        this._directionChangeSlop$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f2);
    }

    private final float getFurthestDragOffset() {
        return this.furthestDragOffset$delegate.getFloatValue();
    }

    private final float get_directionChangeSlop() {
        return this._directionChangeSlop$delegate.getFloatValue();
    }

    private final float get_dragOffset() {
        return this._dragOffset$delegate.getFloatValue();
    }

    private void setDirection(InputDirection inputDirection) {
        this.direction$delegate.setValue(inputDirection);
    }

    private final void setFurthestDragOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this.furthestDragOffset$delegate).setFloatValue(f);
    }

    private final void set_directionChangeSlop(float f) {
        ((SnapshotMutableFloatStateImpl) this._directionChangeSlop$delegate).setFloatValue(f);
    }

    private final void set_dragOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this._dragOffset$delegate).setFloatValue(f);
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext, com.android.mechanics.GestureContext
    public InputDirection getDirection() {
        return (InputDirection) this.direction$delegate.getValue();
    }

    public final float getDirectionChangeSlop() {
        return get_directionChangeSlop();
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext, com.android.mechanics.GestureContext
    public float getDragOffset() {
        return get_dragOffset();
    }

    public final void reset(float f, InputDirection inputDirection) {
        setDragOffset(f);
        setDirection(inputDirection);
        setFurthestDragOffset(f);
    }

    public final void setDirectionChangeSlop(float f) {
        if (f <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Protection$$ExternalSyntheticOutline0.m(f, "directionChangeSlop must be greater than 0, was "));
            return;
        }
        set_directionChangeSlop(f);
        int iOrdinal = getDirection().ordinal();
        if (iOrdinal == 0) {
            if (getDragOffset() - getFurthestDragOffset() > getDirectionChangeSlop()) {
                setFurthestDragOffset(f);
                setDirection(InputDirection.Max);
                return;
            }
            return;
        }
        if (iOrdinal != 1) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        } else if (getFurthestDragOffset() - getDragOffset() > getDirectionChangeSlop()) {
            setFurthestDragOffset(getDragOffset());
            setDirection(InputDirection.Min);
        }
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public void setDragOffset(float f) {
        InputDirection inputDirection;
        set_dragOffset(f);
        int iOrdinal = getDirection().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            } else if (getFurthestDragOffset() - f > getDirectionChangeSlop()) {
                setFurthestDragOffset(f);
                inputDirection = InputDirection.Min;
            } else {
                setFurthestDragOffset(Math.max(f, getFurthestDragOffset()));
                inputDirection = InputDirection.Max;
            }
        } else if (f - getFurthestDragOffset() > getDirectionChangeSlop()) {
            setFurthestDragOffset(f);
            inputDirection = InputDirection.Max;
        } else {
            setFurthestDragOffset(Math.min(f, getFurthestDragOffset()));
            inputDirection = InputDirection.Min;
        }
        setDirection(inputDirection);
    }
}
