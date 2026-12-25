package com.android.mechanics.spec;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SegmentKey {
    private final InputDirection direction;
    private final BreakpointKey maxBreakpoint;
    private final BreakpointKey minBreakpoint;

    public SegmentKey(BreakpointKey breakpointKey, BreakpointKey breakpointKey2, InputDirection inputDirection) {
        this.minBreakpoint = breakpointKey;
        this.maxBreakpoint = breakpointKey2;
        this.direction = inputDirection;
    }

    public final BreakpointKey component1() {
        return this.minBreakpoint;
    }

    public final BreakpointKey component2() {
        return this.maxBreakpoint;
    }

    public final InputDirection component3() {
        return this.direction;
    }

    public final SegmentKey copy(BreakpointKey breakpointKey, BreakpointKey breakpointKey2, InputDirection inputDirection) {
        return new SegmentKey(breakpointKey, breakpointKey2, inputDirection);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SegmentKey)) {
            return false;
        }
        SegmentKey segmentKey = (SegmentKey) obj;
        return Intrinsics.areEqual(this.minBreakpoint, segmentKey.minBreakpoint) && Intrinsics.areEqual(this.maxBreakpoint, segmentKey.maxBreakpoint) && this.direction == segmentKey.direction;
    }

    public final InputDirection getDirection() {
        return this.direction;
    }

    public final BreakpointKey getMaxBreakpoint() {
        return this.maxBreakpoint;
    }

    public final BreakpointKey getMinBreakpoint() {
        return this.minBreakpoint;
    }

    public final int hashCode() {
        return this.direction.hashCode() + ((this.maxBreakpoint.hashCode() + (this.minBreakpoint.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "SegmentKey(min=" + this.minBreakpoint + ", max=" + this.maxBreakpoint + ", direction=" + this.direction + ")";
    }
}
