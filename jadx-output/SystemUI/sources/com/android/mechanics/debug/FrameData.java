package com.android.mechanics.debug;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentData;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.SemanticValue;
import com.android.mechanics.spring.SpringState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FrameData {
    private final DiscontinuityAnimation animation;
    public final long frameTimeNanos;
    private final InputDirection gestureDirection;
    public final float gestureDragOffset;
    public final float input;
    public final boolean isOutputFixed;
    private final SegmentData segment;
    public final long springState;

    public FrameData(float f, InputDirection inputDirection, float f2, long j, long j2, SegmentData segmentData, DiscontinuityAnimation discontinuityAnimation, boolean z) {
        this.input = f;
        this.gestureDirection = inputDirection;
        this.gestureDragOffset = f2;
        this.frameTimeNanos = j;
        this.springState = j2;
        this.segment = segmentData;
        this.animation = discontinuityAnimation;
        this.isOutputFixed = z;
    }

    public final InputDirection component2() {
        return this.gestureDirection;
    }

    /* renamed from: copy-MgHQ8ks$frameworks__libs__systemui__mechanics__android_common__mechanics, reason: not valid java name */
    public final FrameData m5179x1827d24a(float f, InputDirection inputDirection, float f2, long j, long j2, SegmentData segmentData, DiscontinuityAnimation discontinuityAnimation, boolean z) {
        return new FrameData(f, inputDirection, f2, j, j2, segmentData, discontinuityAnimation, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameData)) {
            return false;
        }
        FrameData frameData = (FrameData) obj;
        return Float.compare(this.input, frameData.input) == 0 && this.gestureDirection == frameData.gestureDirection && Float.compare(this.gestureDragOffset, frameData.gestureDragOffset) == 0 && this.frameTimeNanos == frameData.frameTimeNanos && SpringState.m5284equalsimpl0(this.springState, frameData.springState) && Intrinsics.areEqual(this.segment, frameData.segment) && Intrinsics.areEqual(this.animation, frameData.animation) && this.isOutputFixed == frameData.isOutputFixed;
    }

    public final long getFrameTimeNanos() {
        return this.frameTimeNanos;
    }

    public final InputDirection getGestureDirection() {
        return this.gestureDirection;
    }

    public final float getGestureDragOffset() {
        return this.gestureDragOffset;
    }

    public final float getInput() {
        return this.input;
    }

    public final float getOutput() {
        return SpringState.m5285getDisplacementimpl(this.springState) + this.segment.getMapping().map(this.input);
    }

    public final float getOutputTarget() {
        return this.segment.getMapping().map(this.input);
    }

    public final SegmentKey getSegmentKey() {
        return this.segment.getKey();
    }

    public final List<SemanticValue> getSemantics() {
        SegmentData segmentData = this.segment;
        return segmentData.getSpec().semantics(segmentData.getKey());
    }

    public final MotionSpec getSpec() {
        return this.segment.getSpec();
    }

    /* renamed from: getSpringParameters-Xm82nJY, reason: not valid java name */
    public final long m5180getSpringParametersXm82nJY() {
        return this.animation.m5201getSpringParametersXm82nJY();
    }

    /* renamed from: getSpringState-cKNkDq8, reason: not valid java name */
    public final long m5181getSpringStatecKNkDq8() {
        return this.springState;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.gestureDragOffset, (this.gestureDirection.hashCode() + (Float.hashCode(this.input) * 31)) * 31, 31), 31, this.frameTimeNanos);
        SpringState.Companion companion = SpringState.Companion;
        return Boolean.hashCode(this.isOutputFixed) + ((this.animation.hashCode() + ((this.segment.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(iM, 31, this.springState)) * 31)) * 31);
    }

    public final <T> T semantic(SemanticKey semanticKey) {
        return (T) this.segment.semantic(semanticKey);
    }

    public String toString() {
        return "FrameData(input=" + this.input + ", gestureDirection=" + this.gestureDirection + ", gestureDragOffset=" + this.gestureDragOffset + ", frameTimeNanos=" + this.frameTimeNanos + ", springState=" + SpringState.m5287toStringimpl(this.springState) + ", segment=" + this.segment + ", animation=" + this.animation + ", isOutputFixed=" + this.isOutputFixed + ")";
    }
}
