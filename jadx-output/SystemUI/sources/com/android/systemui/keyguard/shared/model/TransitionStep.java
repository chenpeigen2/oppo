package com.android.systemui.keyguard.shared.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TransitionStep {
    private final KeyguardState from;
    private final String ownerName;
    private final KeyguardState to;
    private final TransitionState transitionState;
    public final float value;

    public /* synthetic */ TransitionStep(KeyguardState keyguardState, KeyguardState keyguardState2, float f, TransitionState transitionState, int i) {
        this((i & 1) != 0 ? KeyguardState.OFF : keyguardState, (i & 2) != 0 ? KeyguardState.OFF : keyguardState2, (i & 4) != 0 ? 0.0f : f, (i & 8) != 0 ? TransitionState.FINISHED : transitionState, "");
    }

    public static /* synthetic */ TransitionStep copy$default(TransitionStep transitionStep, float f, TransitionState transitionState, int i) {
        KeyguardState keyguardState = transitionStep.from;
        KeyguardState keyguardState2 = transitionStep.to;
        if ((i & 8) != 0) {
            transitionState = transitionStep.transitionState;
        }
        return transitionStep.copy(keyguardState, keyguardState2, f, transitionState, transitionStep.ownerName);
    }

    public static /* synthetic */ boolean isTransitioning$default(TransitionStep transitionStep, KeyguardState keyguardState, int i) {
        KeyguardState keyguardState2 = KeyguardState.AOD;
        if ((i & 1) != 0) {
            keyguardState2 = null;
        }
        if ((i & 2) != 0) {
            keyguardState = null;
        }
        return transitionStep.isTransitioning(keyguardState2, keyguardState);
    }

    public final KeyguardState component1() {
        return this.from;
    }

    public final KeyguardState component2() {
        return this.to;
    }

    public final TransitionState component4() {
        return this.transitionState;
    }

    public final String component5() {
        return this.ownerName;
    }

    public final TransitionStep copy(KeyguardState keyguardState, KeyguardState keyguardState2, float f, TransitionState transitionState, String str) {
        return new TransitionStep(keyguardState, keyguardState2, f, transitionState, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransitionStep)) {
            return false;
        }
        TransitionStep transitionStep = (TransitionStep) obj;
        return this.from == transitionStep.from && this.to == transitionStep.to && Float.compare(this.value, transitionStep.value) == 0 && this.transitionState == transitionStep.transitionState && Intrinsics.areEqual(this.ownerName, transitionStep.ownerName);
    }

    public final KeyguardState getFrom() {
        return this.from;
    }

    public final String getOwnerName() {
        return this.ownerName;
    }

    public final KeyguardState getTo() {
        return this.to;
    }

    public final TransitionState getTransitionState() {
        return this.transitionState;
    }

    public final float getValue() {
        return this.value;
    }

    public final int hashCode() {
        return this.ownerName.hashCode() + ((this.transitionState.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.value, (this.to.hashCode() + (this.from.hashCode() * 31)) * 31, 31)) * 31);
    }

    public final boolean isFinishedIn(KeyguardState keyguardState) {
        return this.to == keyguardState && this.transitionState == TransitionState.FINISHED;
    }

    public final boolean isTransitioning(KeyguardState keyguardState, KeyguardState keyguardState2) {
        if (keyguardState == null || this.from == keyguardState) {
            return keyguardState2 == null || this.to == keyguardState2;
        }
        return false;
    }

    public String toString() {
        KeyguardState keyguardState = this.from;
        KeyguardState keyguardState2 = this.to;
        TransitionState transitionState = this.transitionState;
        String str = this.ownerName;
        StringBuilder sb = new StringBuilder("TransitionStep(from=");
        sb.append(keyguardState);
        sb.append(", to=");
        sb.append(keyguardState2);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", transitionState=");
        sb.append(transitionState);
        sb.append(", ownerName=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str, ")");
    }

    public TransitionStep(KeyguardState keyguardState, KeyguardState keyguardState2) {
        this(keyguardState, keyguardState2, 0.0f, (TransitionState) null, 28);
    }

    public TransitionStep(KeyguardState keyguardState, KeyguardState keyguardState2, float f) {
        this(keyguardState, keyguardState2, f, (TransitionState) null, 24);
    }

    public TransitionStep(KeyguardState keyguardState, KeyguardState keyguardState2, float f, TransitionState transitionState) {
        this(keyguardState, keyguardState2, f, transitionState, 16);
    }

    public TransitionStep(KeyguardState keyguardState, KeyguardState keyguardState2, float f, TransitionState transitionState, String str) {
        this.from = keyguardState;
        this.to = keyguardState2;
        this.value = f;
        this.transitionState = transitionState;
        this.ownerName = str;
    }

    public TransitionStep(KeyguardState keyguardState) {
        this(keyguardState, (KeyguardState) null, 0.0f, (TransitionState) null, 30);
    }

    public TransitionStep(TransitionInfo transitionInfo, float f, TransitionState transitionState) {
        this(transitionInfo.getFrom(), transitionInfo.getTo(), f, transitionState, transitionInfo.getOwnerName());
    }
}
