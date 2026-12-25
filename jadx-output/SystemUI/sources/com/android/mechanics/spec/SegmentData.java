package com.android.mechanics.spec;

import com.android.mechanics.haptics.SegmentHaptics;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SegmentData {
    private final InputDirection direction;
    private final SegmentHaptics haptics;
    private final SegmentKey key;
    private final Mapping mapping;
    private final Breakpoint maxBreakpoint;
    private final Breakpoint minBreakpoint;
    private final MotionSpec spec;

    public SegmentData(MotionSpec motionSpec, Breakpoint breakpoint, Breakpoint breakpoint2, InputDirection inputDirection, Mapping mapping, SegmentHaptics segmentHaptics) {
        this.spec = motionSpec;
        this.minBreakpoint = breakpoint;
        this.maxBreakpoint = breakpoint2;
        this.direction = inputDirection;
        this.mapping = mapping;
        this.haptics = segmentHaptics;
        this.key = new SegmentKey(breakpoint.getKey(), breakpoint2.getKey(), inputDirection);
    }

    public final MotionSpec component1() {
        return this.spec;
    }

    public final Breakpoint component2() {
        return this.minBreakpoint;
    }

    public final Breakpoint component3() {
        return this.maxBreakpoint;
    }

    public final InputDirection component4() {
        return this.direction;
    }

    public final Mapping component5() {
        return this.mapping;
    }

    public final SegmentHaptics component6() {
        return this.haptics;
    }

    public final SegmentData copy(MotionSpec motionSpec, Breakpoint breakpoint, Breakpoint breakpoint2, InputDirection inputDirection, Mapping mapping, SegmentHaptics segmentHaptics) {
        return new SegmentData(motionSpec, breakpoint, breakpoint2, inputDirection, mapping, segmentHaptics);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SegmentData)) {
            return false;
        }
        SegmentData segmentData = (SegmentData) obj;
        return Intrinsics.areEqual(this.spec, segmentData.spec) && Intrinsics.areEqual(this.minBreakpoint, segmentData.minBreakpoint) && Intrinsics.areEqual(this.maxBreakpoint, segmentData.maxBreakpoint) && this.direction == segmentData.direction && Intrinsics.areEqual(this.mapping, segmentData.mapping) && Intrinsics.areEqual(this.haptics, segmentData.haptics);
    }

    public final InputDirection getDirection() {
        return this.direction;
    }

    public final Breakpoint getEntryBreakpoint() {
        int iOrdinal = this.direction.ordinal();
        if (iOrdinal == 0) {
            return this.maxBreakpoint;
        }
        if (iOrdinal == 1) {
            return this.minBreakpoint;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final SegmentHaptics getHaptics() {
        return this.haptics;
    }

    public final SegmentKey getKey() {
        return this.key;
    }

    public final Mapping getMapping() {
        return this.mapping;
    }

    public final Breakpoint getMaxBreakpoint() {
        return this.maxBreakpoint;
    }

    public final Breakpoint getMinBreakpoint() {
        return this.minBreakpoint;
    }

    public final ClosedFloatingPointRange getRange() {
        return RangesKt__RangesKt.rangeTo(this.minBreakpoint.getPosition(), this.maxBreakpoint.getPosition());
    }

    public final MotionSpec getSpec() {
        return this.spec;
    }

    public final int hashCode() {
        return this.haptics.hashCode() + ((this.mapping.hashCode() + ((this.direction.hashCode() + ((this.maxBreakpoint.hashCode() + ((this.minBreakpoint.hashCode() + (this.spec.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final boolean isValidForInput(float f, InputDirection inputDirection) {
        if (inputDirection != this.direction) {
            return false;
        }
        int iOrdinal = inputDirection.ordinal();
        if (iOrdinal == 0) {
            return f > this.minBreakpoint.getPosition();
        }
        if (iOrdinal == 1) {
            return f < this.maxBreakpoint.getPosition();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    public final <T> T semantic(SemanticKey semanticKey) {
        return (T) this.spec.semanticState(semanticKey, this.key);
    }

    public String toString() {
        return "SegmentData(key=" + this.key + ", range=" + getRange() + ", mapping=" + this.mapping + ", segmentHaptics: " + this.haptics + ")";
    }
}
