package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Density;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.SwipeDetector;
import com.android.compose.animation.scene.SwipeSource;
import com.android.compose.animation.scene.SwipeSourceDetector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalSwipeDetector implements SwipeSourceDetector, SwipeDetector {
    public static final Companion Companion = new Companion();
    private SwipeSource.Resolved lastDirection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CommunalSwipeDetector(SwipeSource.Resolved resolved) {
        this.lastDirection = resolved;
    }

    @Override // com.android.compose.animation.scene.SwipeDetector
    public boolean detectSwipe(PointerInputChange pointerInputChange) {
        if (Float.intBitsToFloat((int) (PointerEventKt.positionChange(pointerInputChange) & 4294967295L)) >= 0.0f || Math.abs(Float.intBitsToFloat((int) (PointerEventKt.positionChange(pointerInputChange) & 4294967295L)) / Float.intBitsToFloat((int) (PointerEventKt.positionChange(pointerInputChange) >> 32))) <= 0.5f) {
            this.lastDirection = Float.intBitsToFloat((int) (PointerEventKt.positionChange(pointerInputChange) >> 32)) > 0.0f ? Edge.Resolved.Left : Edge.Resolved.Right;
            return Math.abs(Float.intBitsToFloat((int) (PointerEventKt.positionChange(pointerInputChange) >> 32)) / Float.intBitsToFloat((int) (PointerEventKt.positionChange(pointerInputChange) & 4294967295L))) > 0.5f;
        }
        this.lastDirection = Edge.Resolved.Bottom;
        return true;
    }

    @Override // com.android.compose.animation.scene.SwipeDetector
    /* renamed from: getVelocityThreshold-D9Ej5fM */
    public /* bridge */ /* synthetic */ float mo4898getVelocityThresholdD9Ej5fM() {
        return super.mo4898getVelocityThresholdD9Ej5fM();
    }

    @Override // com.android.compose.animation.scene.SwipeSourceDetector
    /* renamed from: source-NDhlJko */
    public SwipeSource.Resolved mo4873sourceNDhlJko(long j, long j2, Density density, Orientation orientation) {
        return this.lastDirection;
    }
}
