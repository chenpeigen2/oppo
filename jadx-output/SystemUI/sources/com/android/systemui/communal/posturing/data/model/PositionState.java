package com.android.systemui.communal.posturing.data.model;

import com.android.systemui.communal.posturing.shared.model.ConfidenceLevel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PositionState {
    private final ConfidenceLevel postured;
    private final ConfidenceLevel stationary;

    public PositionState(ConfidenceLevel confidenceLevel, ConfidenceLevel confidenceLevel2) {
        this.stationary = confidenceLevel;
        this.postured = confidenceLevel2;
    }

    public final ConfidenceLevel component1() {
        return this.stationary;
    }

    public final ConfidenceLevel component2() {
        return this.postured;
    }

    public final PositionState copy(ConfidenceLevel confidenceLevel, ConfidenceLevel confidenceLevel2) {
        return new PositionState(confidenceLevel, confidenceLevel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PositionState)) {
            return false;
        }
        PositionState positionState = (PositionState) obj;
        return Intrinsics.areEqual(this.stationary, positionState.stationary) && Intrinsics.areEqual(this.postured, positionState.postured);
    }

    public final ConfidenceLevel getPostured() {
        return this.postured;
    }

    public final ConfidenceLevel getStationary() {
        return this.stationary;
    }

    public final int hashCode() {
        return this.postured.hashCode() + (this.stationary.hashCode() * 31);
    }

    public String toString() {
        return "PositionState(stationary=" + this.stationary + ", postured=" + this.postured + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PositionState() {
        ConfidenceLevel.Unknown unknown = ConfidenceLevel.Unknown.INSTANCE;
        this(unknown, unknown);
    }
}
