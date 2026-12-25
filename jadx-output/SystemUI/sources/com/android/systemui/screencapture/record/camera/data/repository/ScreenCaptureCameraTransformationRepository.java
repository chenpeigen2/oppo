package com.android.systemui.screencapture.record.camera.data.repository;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotStateKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureCameraTransformationRepository {
    private final MutableState isTransforming$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableFloatState offsetX$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    private final MutableFloatState offsetY$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    private final MutableFloatState scale$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.5f);
    private final MutableFloatState rotation$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);

    public final float getOffsetX() {
        return this.offsetX$delegate.getFloatValue();
    }

    public final float getOffsetY() {
        return this.offsetY$delegate.getFloatValue();
    }

    public final float getRotation() {
        return this.rotation$delegate.getFloatValue();
    }

    public final float getScale() {
        return this.scale$delegate.getFloatValue();
    }

    public final boolean isTransforming() {
        return ((Boolean) this.isTransforming$delegate.getValue()).booleanValue();
    }

    public final void setOffsetX(float f) {
        ((SnapshotMutableFloatStateImpl) this.offsetX$delegate).setFloatValue(f);
    }

    public final void setOffsetY(float f) {
        ((SnapshotMutableFloatStateImpl) this.offsetY$delegate).setFloatValue(f);
    }

    public final void setRotation(float f) {
        ((SnapshotMutableFloatStateImpl) this.rotation$delegate).setFloatValue(f);
    }

    public final void setScale(float f) {
        ((SnapshotMutableFloatStateImpl) this.scale$delegate).setFloatValue(f);
    }

    public final void setTransforming(boolean z) {
        this.isTransforming$delegate.setValue(Boolean.valueOf(z));
    }
}
