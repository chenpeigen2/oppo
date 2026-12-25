package com.android.mechanics.impl;

import com.android.mechanics.spec.SegmentData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LastFrameState {
    float getDirectMappedVelocity();

    DiscontinuityAnimation getLastAnimation();

    long getLastFrameTimeNanos();

    float getLastGestureDragOffset();

    /* renamed from: getLastGuaranteeState-uOrO5Yk */
    long mo5144getLastGuaranteeStateuOrO5Yk();

    long getLastHapticsTimeNanos();

    float getLastInput();

    SegmentData getLastSegment();

    /* renamed from: getLastSpringState-cKNkDq8 */
    long mo5145getLastSpringStatecKNkDq8();

    void setLastHapticsTimeNanos(long j);
}
