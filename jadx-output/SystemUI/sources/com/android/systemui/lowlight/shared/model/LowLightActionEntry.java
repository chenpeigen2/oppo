package com.android.systemui.lowlight.shared.model;

import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightActionEntry {
    private final Provider action;
    private final LowLightDisplayBehavior behavior;

    public LowLightActionEntry(LowLightDisplayBehavior lowLightDisplayBehavior, Provider provider) {
        this.behavior = lowLightDisplayBehavior;
        this.action = provider;
    }

    public final LowLightDisplayBehavior component1() {
        return this.behavior;
    }

    public final Provider component2() {
        return this.action;
    }

    public final LowLightActionEntry copy(LowLightDisplayBehavior lowLightDisplayBehavior, Provider provider) {
        return new LowLightActionEntry(lowLightDisplayBehavior, provider);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LowLightActionEntry)) {
            return false;
        }
        LowLightActionEntry lowLightActionEntry = (LowLightActionEntry) obj;
        return this.behavior == lowLightActionEntry.behavior && Intrinsics.areEqual(this.action, lowLightActionEntry.action);
    }

    public final Provider getAction() {
        return this.action;
    }

    public final LowLightDisplayBehavior getBehavior() {
        return this.behavior;
    }

    public final int hashCode() {
        return this.action.hashCode() + (this.behavior.hashCode() * 31);
    }

    public String toString() {
        return "LowLightActionEntry(behavior=" + this.behavior + ", action=" + this.action + ")";
    }
}
