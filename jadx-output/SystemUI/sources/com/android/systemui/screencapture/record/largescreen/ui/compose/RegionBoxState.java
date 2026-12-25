package com.android.systemui.screencapture.record.largescreen.ui.compose;

import android.graphics.Rect;
import android.view.MotionEvent;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RegionBoxState {
    private final MutableState captureButtonBounds$delegate;
    private final Density density;
    private final MutableState dragMode$delegate;
    private final MutableState hoveredZone$delegate;
    private final MutableState isHoveringBox$delegate;
    private final MutableState isHoveringButton$delegate;
    public final float minSizePx;
    private final MutableState newBoxStartOffset$delegate;
    private final MutableState pointerDevice$delegate;
    private final MutableState rect$delegate;
    private final MutableState resizeZone$delegate;
    private final MutableFloatState screenHeight$delegate;
    private final MutableFloatState screenWidth$delegate;

    public RegionBoxState(float f, Density density, Rect rect) {
        this.minSizePx = f;
        this.density = density;
        this.rect$delegate = SnapshotStateKt.mutableStateOf(rect != null ? new androidx.compose.ui.geometry.Rect(rect.left, rect.top, rect.right, rect.bottom) : null, SnapshotStateKt.structuralEqualityPolicy());
        this.dragMode$delegate = SnapshotStateKt.mutableStateOf(DragMode.NONE, SnapshotStateKt.structuralEqualityPolicy());
        this.pointerDevice$delegate = SnapshotStateKt.mutableStateOf(PointerDevice.Mouse, SnapshotStateKt.structuralEqualityPolicy());
        this.resizeZone$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.hoveredZone$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.captureButtonBounds$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        Boolean bool = Boolean.FALSE;
        this.isHoveringBox$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isHoveringButton$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.newBoxStartOffset$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(Offset.Companion.m2843getZeroF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
        this.screenWidth$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.screenHeight$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    }

    /* renamed from: adjustZone-Uv8p0NA, reason: not valid java name */
    public final void m6595adjustZoneUv8p0NA(ResizeZone resizeZone, long j) {
        androidx.compose.ui.geometry.Rect rect = getRect();
        if (rect == null) {
            return;
        }
        setRect(resizeZone.mo6599processResizeDragYqVAtuI(rect, j, this.minSizePx, getScreenWidth(), getScreenHeight()));
    }

    public final void dragEnd() {
        androidx.compose.ui.geometry.Rect rect = getRect();
        if (rect != null) {
            float right = rect.getRight() - rect.getLeft();
            float screenWidth = getScreenWidth();
            float f = this.minSizePx;
            float fCoerceIn = RangesKt___RangesKt.coerceIn(right, f, screenWidth);
            float fCoerceIn2 = RangesKt___RangesKt.coerceIn(rect.getBottom() - rect.getTop(), f, getScreenHeight());
            float left = rect.getLeft();
            float screenWidth2 = getScreenWidth() - fCoerceIn;
            if (left > screenWidth2) {
                left = screenWidth2;
            }
            float top = rect.getTop();
            float screenHeight = getScreenHeight() - fCoerceIn2;
            if (top > screenHeight) {
                top = screenHeight;
            }
            setRect(new androidx.compose.ui.geometry.Rect(left, top, fCoerceIn + left, fCoerceIn2 + top));
        }
        setDragMode(DragMode.NONE);
        setResizeZone(null);
    }

    public final androidx.compose.ui.geometry.Rect getCaptureButtonBounds() {
        return (androidx.compose.ui.geometry.Rect) this.captureButtonBounds$delegate.getValue();
    }

    public final DragMode getDragMode() {
        return (DragMode) this.dragMode$delegate.getValue();
    }

    public final ResizeZone getHoveredZone() {
        return (ResizeZone) this.hoveredZone$delegate.getValue();
    }

    /* renamed from: getNewBoxStartOffset-F1C5BW0, reason: not valid java name */
    public final long m6596getNewBoxStartOffsetF1C5BW0() {
        return ((Offset) this.newBoxStartOffset$delegate.getValue()).packedValue;
    }

    public final PointerDevice getPointerDevice() {
        return (PointerDevice) this.pointerDevice$delegate.getValue();
    }

    public final androidx.compose.ui.geometry.Rect getRect() {
        return (androidx.compose.ui.geometry.Rect) this.rect$delegate.getValue();
    }

    public final ResizeZone getResizeZone() {
        return (ResizeZone) this.resizeZone$delegate.getValue();
    }

    /* renamed from: getResizeZone-Uv8p0NA, reason: not valid java name */
    public final ResizeZone m6597getResizeZoneUv8p0NA(PointerDevice pointerDevice, long j) {
        androidx.compose.ui.geometry.Rect rect = getRect();
        if (rect == null) {
            return null;
        }
        float right = rect.getRight() - rect.getLeft();
        float bottom = rect.getBottom() - rect.getTop();
        long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(j, rect.m2856getTopLeftF1C5BW0());
        Density density = this.density;
        int iOrdinal = pointerDevice.ordinal();
        float fFloor = (float) Math.floor(density.mo239toPx0680j_4(Dp.m4514constructorimpl((iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 3) ? 24.0f : 48.0f)) / 2.0f);
        if (new androidx.compose.ui.geometry.Rect(0.0f, 0.0f, right, bottom).inflate(fFloor).m2847containsk4lQ0M(jM2834minusMKHz9U)) {
            float f = -fFloor;
            int i = (int) (4294967295L & jM2834minusMKHz9U);
            float fIntBitsToFloat = Float.intBitsToFloat(i);
            boolean z = f <= fIntBitsToFloat && fIntBitsToFloat <= fFloor;
            float f2 = bottom - fFloor;
            float f3 = bottom + fFloor;
            float fIntBitsToFloat2 = Float.intBitsToFloat(i);
            boolean z2 = f2 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f3;
            int i2 = (int) (jM2834minusMKHz9U >> 32);
            float fIntBitsToFloat3 = Float.intBitsToFloat(i2);
            boolean z3 = f <= fIntBitsToFloat3 && fIntBitsToFloat3 <= fFloor;
            float f4 = right - fFloor;
            float f5 = right + fFloor;
            float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
            boolean z4 = f4 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f5;
            if (z && z3) {
                return ResizeZone.Corner.TopLeft.INSTANCE;
            }
            if (z && z4) {
                return ResizeZone.Corner.TopRight.INSTANCE;
            }
            if (z2 && z3) {
                return ResizeZone.Corner.BottomLeft.INSTANCE;
            }
            if (z2 && z4) {
                return ResizeZone.Corner.BottomRight.INSTANCE;
            }
            if (z3) {
                return ResizeZone.Edge.Left.INSTANCE;
            }
            if (z) {
                return ResizeZone.Edge.Top.INSTANCE;
            }
            if (z4) {
                return ResizeZone.Edge.Right.INSTANCE;
            }
            if (z2) {
                return ResizeZone.Edge.Bottom.INSTANCE;
            }
        }
        return null;
    }

    public final float getScreenHeight() {
        return this.screenHeight$delegate.getFloatValue();
    }

    public final float getScreenWidth() {
        return this.screenWidth$delegate.getFloatValue();
    }

    public final boolean isHoveringBox() {
        return ((Boolean) this.isHoveringBox$delegate.getValue()).booleanValue();
    }

    public final boolean isHoveringButton() {
        return ((Boolean) this.isHoveringButton$delegate.getValue()).booleanValue();
    }

    public final void setCaptureButtonBounds(androidx.compose.ui.geometry.Rect rect) {
        this.captureButtonBounds$delegate.setValue(rect);
    }

    public final void setDragMode(DragMode dragMode) {
        this.dragMode$delegate.setValue(dragMode);
    }

    public final void setHoveredZone(ResizeZone resizeZone) {
        this.hoveredZone$delegate.setValue(resizeZone);
    }

    public final void setHoveringBox(boolean z) {
        this.isHoveringBox$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setHoveringButton(boolean z) {
        this.isHoveringButton$delegate.setValue(Boolean.valueOf(z));
    }

    /* renamed from: setNewBoxStartOffset-k-4lQ0M, reason: not valid java name */
    public final void m6598setNewBoxStartOffsetk4lQ0M(long j) {
        this.newBoxStartOffset$delegate.setValue(Offset.m2828boximpl(j));
    }

    public final void setPointerDevice(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        boolean z = false;
        int toolType = motionEvent.getToolType(0);
        boolean z2 = motionEvent.isFromSource(8194) && toolType == 3;
        if (motionEvent.isFromSource(8194) && toolType == 1) {
            z = true;
        }
        setPointerDevice(z2 ? PointerDevice.Mouse : z ? PointerDevice.Touchpad : motionEvent.isFromSource(4098) ? PointerDevice.Touchscreen : motionEvent.isFromSource(16386) ? PointerDevice.Stylus : PointerDevice.Other);
    }

    public final void setRect(androidx.compose.ui.geometry.Rect rect) {
        this.rect$delegate.setValue(rect);
    }

    public final void setResizeZone(ResizeZone resizeZone) {
        this.resizeZone$delegate.setValue(resizeZone);
    }

    public final void setScreenHeight(float f) {
        ((SnapshotMutableFloatStateImpl) this.screenHeight$delegate).setFloatValue(f);
    }

    public final void setScreenWidth(float f) {
        ((SnapshotMutableFloatStateImpl) this.screenWidth$delegate).setFloatValue(f);
    }

    public final void updateHoverState(PointerInputChange pointerInputChange) {
        androidx.compose.ui.geometry.Rect rect = getRect();
        if (rect == null || pointerInputChange.getPressed()) {
            return;
        }
        long jM3776getPositionF1C5BW0 = pointerInputChange.m3776getPositionF1C5BW0();
        setHoveredZone(m6597getResizeZoneUv8p0NA(getPointerDevice(), jM3776getPositionF1C5BW0));
        setHoveringBox(rect.m2847containsk4lQ0M(jM3776getPositionF1C5BW0));
        androidx.compose.ui.geometry.Rect captureButtonBounds = getCaptureButtonBounds();
        if (captureButtonBounds != null) {
            setHoveringButton(captureButtonBounds.m2858translatek4lQ0M(rect.m2856getTopLeftF1C5BW0()).m2847containsk4lQ0M(jM3776getPositionF1C5BW0));
        }
    }

    public final void setPointerDevice(PointerDevice pointerDevice) {
        this.pointerDevice$delegate.setValue(pointerDevice);
    }
}
