package com.android.systemui.keyguard.ui;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StateToValue {
    private final KeyguardState from;
    private final KeyguardState to;
    private final TransitionState transitionState;
    private final Float value;

    public /* synthetic */ StateToValue(Float f, int i) {
        this(null, (i & 2) != 0 ? null : KeyguardState.AOD, TransitionState.FINISHED, (i & 8) != 0 ? Float.valueOf(0.0f) : f);
    }

    public final KeyguardState component1() {
        return this.from;
    }

    public final KeyguardState component2() {
        return this.to;
    }

    public final TransitionState component3() {
        return this.transitionState;
    }

    public final Float component4() {
        return this.value;
    }

    public final StateToValue copy(KeyguardState keyguardState, KeyguardState keyguardState2, TransitionState transitionState, Float f) {
        return new StateToValue(keyguardState, keyguardState2, transitionState, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StateToValue)) {
            return false;
        }
        StateToValue stateToValue = (StateToValue) obj;
        return this.from == stateToValue.from && this.to == stateToValue.to && this.transitionState == stateToValue.transitionState && Intrinsics.areEqual((Object) this.value, (Object) stateToValue.value);
    }

    public final KeyguardState getFrom() {
        return this.from;
    }

    public final KeyguardState getTo() {
        return this.to;
    }

    public final TransitionState getTransitionState() {
        return this.transitionState;
    }

    public final Float getValue() {
        return this.value;
    }

    public final int hashCode() {
        KeyguardState keyguardState = this.from;
        int iHashCode = (keyguardState == null ? 0 : keyguardState.hashCode()) * 31;
        KeyguardState keyguardState2 = this.to;
        int iHashCode2 = (this.transitionState.hashCode() + ((iHashCode + (keyguardState2 == null ? 0 : keyguardState2.hashCode())) * 31)) * 31;
        Float f = this.value;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final boolean isToOrFrom(KeyguardState keyguardState) {
        return this.from == keyguardState || this.to == keyguardState;
    }

    public String toString() {
        return "StateToValue(from=" + this.from + ", to=" + this.to + ", transitionState=" + this.transitionState + ", value=" + this.value + ")";
    }

    public StateToValue(KeyguardState keyguardState, KeyguardState keyguardState2, TransitionState transitionState, Float f) {
        this.from = keyguardState;
        this.to = keyguardState2;
        this.transitionState = transitionState;
        this.value = f;
    }
}
