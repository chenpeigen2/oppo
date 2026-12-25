package com.android.mechanics.impl;

import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface CurrentFrameInput {
    long getCurrentAnimationTimeNanos();

    InputDirection getCurrentDirection();

    float getCurrentGestureDragOffset();

    float getCurrentInput();

    MotionSpec getSpec();
}
