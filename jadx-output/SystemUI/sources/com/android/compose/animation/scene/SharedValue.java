package com.android.compose.animation.scene;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.android.compose.animation.scene.content.state.TransitionState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedValue {
    private TransitionState.Transition lastTransition;
    public Object lastValue;
    private final SnapshotStateMap targetValues = new SnapshotStateMap();
    private final SharedValueType type;
    public Object valueBeforeInterruption;
    public Object valueInterruptionDelta;

    public SharedValue(SharedValueType sharedValueType) {
        this.type = sharedValueType;
        this.lastValue = sharedValueType.getUnspecifiedValue();
        this.valueBeforeInterruption = sharedValueType.getUnspecifiedValue();
        this.valueInterruptionDelta = sharedValueType.getZeroDeltaValue();
    }

    public final TransitionState.Transition getLastTransition() {
        return this.lastTransition;
    }

    public final Object getLastValue() {
        return this.lastValue;
    }

    public final SnapshotStateMap getTargetValues() {
        return this.targetValues;
    }

    public final SharedValueType getType() {
        return this.type;
    }

    public final Object getValueBeforeInterruption() {
        return this.valueBeforeInterruption;
    }

    public final Object getValueInterruptionDelta() {
        return this.valueInterruptionDelta;
    }

    public final void setLastTransition(TransitionState.Transition transition) {
        this.lastTransition = transition;
    }

    public final void setLastValue(Object obj) {
        this.lastValue = obj;
    }

    public final void setValueBeforeInterruption(Object obj) {
        this.valueBeforeInterruption = obj;
    }

    public final void setValueInterruptionDelta(Object obj) {
        this.valueInterruptionDelta = obj;
    }
}
