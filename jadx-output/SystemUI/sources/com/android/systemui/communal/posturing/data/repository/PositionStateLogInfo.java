package com.android.systemui.communal.posturing.data.repository;

import com.android.systemui.communal.posturing.data.model.PositionState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PositionStateLogInfo {
    private final OrientationState orientation;
    private final PositionState positionState;

    public PositionStateLogInfo(PositionState positionState, OrientationState orientationState) {
        this.positionState = positionState;
        this.orientation = orientationState;
    }

    public final PositionState component1() {
        return this.positionState;
    }

    public final OrientationState component2() {
        return this.orientation;
    }

    public final PositionStateLogInfo copy(PositionState positionState, OrientationState orientationState) {
        return new PositionStateLogInfo(positionState, orientationState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PositionStateLogInfo)) {
            return false;
        }
        PositionStateLogInfo positionStateLogInfo = (PositionStateLogInfo) obj;
        return Intrinsics.areEqual(this.positionState, positionStateLogInfo.positionState) && this.orientation == positionStateLogInfo.orientation;
    }

    public final OrientationState getOrientation() {
        return this.orientation;
    }

    public final PositionState getPositionState() {
        return this.positionState;
    }

    public final int hashCode() {
        return this.orientation.hashCode() + (this.positionState.hashCode() * 31);
    }

    public String toString() {
        return "PositionStateLogInfo(positionState=" + this.positionState + ", orientation=" + this.orientation + ")";
    }
}
