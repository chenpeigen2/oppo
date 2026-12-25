package com.android.compose.animation.scene;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedTargetValue {
    private final SceneTransitionLayoutState sourceState;
    public final Object value;

    public SharedTargetValue(SceneTransitionLayoutState sceneTransitionLayoutState, Object obj) {
        this.sourceState = sceneTransitionLayoutState;
        this.value = obj;
    }

    public final SceneTransitionLayoutState component1() {
        return this.sourceState;
    }

    public final SharedTargetValue copy(SceneTransitionLayoutState sceneTransitionLayoutState, Object obj) {
        return new SharedTargetValue(sceneTransitionLayoutState, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedTargetValue)) {
            return false;
        }
        SharedTargetValue sharedTargetValue = (SharedTargetValue) obj;
        return Intrinsics.areEqual(this.sourceState, sharedTargetValue.sourceState) && Intrinsics.areEqual(this.value, sharedTargetValue.value);
    }

    public final SceneTransitionLayoutState getSourceState() {
        return this.sourceState;
    }

    public final Object getValue() {
        return this.value;
    }

    public final int hashCode() {
        int iHashCode = this.sourceState.hashCode() * 31;
        Object obj = this.value;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "SharedTargetValue(sourceState=" + this.sourceState + ", value=" + this.value + ")";
    }
}
