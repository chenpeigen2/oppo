package com.android.compose.animation.scene;

import androidx.compose.ui.input.pointer.PointerInputChange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PassthroughSwipeDetector implements SwipeDetector {
    public float velocityThreshold;

    @Override // com.android.compose.animation.scene.SwipeDetector
    public boolean detectSwipe(PointerInputChange pointerInputChange) {
        return true;
    }

    @Override // com.android.compose.animation.scene.SwipeDetector
    /* renamed from: getVelocityThreshold-D9Ej5fM, reason: not valid java name */
    public float mo4898getVelocityThresholdD9Ej5fM() {
        return this.velocityThreshold;
    }
}
