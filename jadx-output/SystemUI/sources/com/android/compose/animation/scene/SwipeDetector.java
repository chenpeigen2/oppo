package com.android.compose.animation.scene;

import androidx.compose.ui.input.pointer.PointerInputChange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface SwipeDetector {
    boolean detectSwipe(PointerInputChange pointerInputChange);

    /* renamed from: getVelocityThreshold-D9Ej5fM */
    default float mo4898getVelocityThresholdD9Ej5fM() {
        return SwipeDetectorDefaults.INSTANCE.m4924getVelocityThresholdD9Ej5fM();
    }
}
