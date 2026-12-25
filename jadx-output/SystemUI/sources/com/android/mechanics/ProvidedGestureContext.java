package com.android.mechanics;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.mechanics.spec.InputDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ProvidedGestureContext implements MutableDragOffsetGestureContext {
    private final MutableState direction$delegate;
    private final MutableFloatState dragOffset$delegate;

    public ProvidedGestureContext(float f, InputDirection inputDirection) {
        this.direction$delegate = SnapshotStateKt.mutableStateOf(inputDirection, SnapshotStateKt.structuralEqualityPolicy());
        this.dragOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext, com.android.mechanics.GestureContext
    public InputDirection getDirection() {
        return (InputDirection) this.direction$delegate.getValue();
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext, com.android.mechanics.GestureContext
    public float getDragOffset() {
        return this.dragOffset$delegate.getFloatValue();
    }

    public void setDirection(InputDirection inputDirection) {
        this.direction$delegate.setValue(inputDirection);
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public void setDragOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this.dragOffset$delegate).setFloatValue(f);
    }
}
