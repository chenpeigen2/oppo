package com.android.systemui.keyguard.shared.model;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TransitionInfo {
    private final ValueAnimator animator;
    private final KeyguardState from;
    private final TransitionModeOnCanceled modeOnCanceled;
    private final String ownerName;
    private final KeyguardState to;

    public TransitionInfo(String str, KeyguardState keyguardState, KeyguardState keyguardState2, ValueAnimator valueAnimator, TransitionModeOnCanceled transitionModeOnCanceled) {
        this.ownerName = str;
        this.from = keyguardState;
        this.to = keyguardState2;
        this.animator = valueAnimator;
        this.modeOnCanceled = transitionModeOnCanceled;
    }

    public final String component1() {
        return this.ownerName;
    }

    public final KeyguardState component2() {
        return this.from;
    }

    public final KeyguardState component3() {
        return this.to;
    }

    public final ValueAnimator component4() {
        return this.animator;
    }

    public final TransitionModeOnCanceled component5() {
        return this.modeOnCanceled;
    }

    public final TransitionInfo copy(String str, KeyguardState keyguardState, KeyguardState keyguardState2, ValueAnimator valueAnimator, TransitionModeOnCanceled transitionModeOnCanceled) {
        return new TransitionInfo(str, keyguardState, keyguardState2, valueAnimator, transitionModeOnCanceled);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransitionInfo)) {
            return false;
        }
        TransitionInfo transitionInfo = (TransitionInfo) obj;
        return Intrinsics.areEqual(this.ownerName, transitionInfo.ownerName) && this.from == transitionInfo.from && this.to == transitionInfo.to && Intrinsics.areEqual(this.animator, transitionInfo.animator) && this.modeOnCanceled == transitionInfo.modeOnCanceled;
    }

    public final ValueAnimator getAnimator() {
        return this.animator;
    }

    public final KeyguardState getFrom() {
        return this.from;
    }

    public final TransitionModeOnCanceled getModeOnCanceled() {
        return this.modeOnCanceled;
    }

    public final String getOwnerName() {
        return this.ownerName;
    }

    public final KeyguardState getTo() {
        return this.to;
    }

    public final int hashCode() {
        int iHashCode = (this.to.hashCode() + ((this.from.hashCode() + (this.ownerName.hashCode() * 31)) * 31)) * 31;
        ValueAnimator valueAnimator = this.animator;
        return this.modeOnCanceled.hashCode() + ((iHashCode + (valueAnimator == null ? 0 : valueAnimator.hashCode())) * 31);
    }

    public String toString() {
        return "TransitionInfo(ownerName=" + this.ownerName + ", from=" + this.from + ", to=" + this.to + ", " + (this.animator != null ? "animated" : "manual") + ")";
    }

    public /* synthetic */ TransitionInfo(String str, KeyguardState keyguardState, ValueAnimator valueAnimator) {
        this(str, KeyguardState.OFF, keyguardState, valueAnimator, TransitionModeOnCanceled.LAST_VALUE);
    }
}
