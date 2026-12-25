package com.android.systemui.util.ui;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimatableEvent {
    public final boolean startAnimating;
    public final Object value;

    public AnimatableEvent(Object obj, boolean z) {
        this.value = obj;
        this.startAnimating = z;
    }

    public final AnimatableEvent copy(Object obj, boolean z) {
        return new AnimatableEvent(obj, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimatableEvent)) {
            return false;
        }
        AnimatableEvent animatableEvent = (AnimatableEvent) obj;
        return Intrinsics.areEqual(this.value, animatableEvent.value) && this.startAnimating == animatableEvent.startAnimating;
    }

    public final boolean getStartAnimating() {
        return this.startAnimating;
    }

    public final Object getValue() {
        return this.value;
    }

    public final int hashCode() {
        Object obj = this.value;
        return Boolean.hashCode(this.startAnimating) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public String toString() {
        return "AnimatableEvent(value=" + this.value + ", startAnimating=" + this.startAnimating + ")";
    }
}
