package com.android.compose.animation.scene;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SwipeDetectorKt {
    private static final PassthroughSwipeDetector DefaultSwipeDetector;

    static {
        float fM4924getVelocityThresholdD9Ej5fM = SwipeDetectorDefaults.INSTANCE.m4924getVelocityThresholdD9Ej5fM();
        PassthroughSwipeDetector passthroughSwipeDetector = new PassthroughSwipeDetector();
        passthroughSwipeDetector.velocityThreshold = fM4924getVelocityThresholdD9Ej5fM;
        VarHandle.storeStoreFence();
        DefaultSwipeDetector = passthroughSwipeDetector;
    }

    public static final PassthroughSwipeDetector getDefaultSwipeDetector() {
        return DefaultSwipeDetector;
    }
}
