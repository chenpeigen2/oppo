package com.coui.appcompat.animation.touchanimation;

import com.coui.appcompat.animation.touchanimation.param.DeformRestDistanceMode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TouchMotionDebugFlags {
    public static final String TAG_HAND_UP = "TouchMotionHandUp";
    public static boolean clearDragSpringVelocityOnHandUp = false;
    public static boolean logHandUpKinematics = false;
    public static boolean useNormalizedHandUpVelocity = true;
    public static final TouchMotionDebugFlags INSTANCE = new TouchMotionDebugFlags();
    public static DeformRestDistanceMode deformRestDistanceMode = DeformRestDistanceMode.INVERSE_EFFECTIVE;
    public static float handUpBounceGain = 1.0f;
    public static float velocityTrackerScale = 0.3f;

    public static final void applyFromOlive(boolean z, boolean z2, DeformRestDistanceMode deformRestDistanceMode2, boolean z3, boolean z4, float f, float f2) {
        useNormalizedHandUpVelocity = z;
        clearDragSpringVelocityOnHandUp = z2;
        deformRestDistanceMode = deformRestDistanceMode2;
        logHandUpKinematics = z4;
        handUpBounceGain = f;
        velocityTrackerScale = f2;
    }
}
