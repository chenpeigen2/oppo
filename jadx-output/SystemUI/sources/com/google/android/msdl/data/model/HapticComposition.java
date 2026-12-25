package com.google.android.msdl.data.model;

import android.os.VibrationEffect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HapticComposition {
    private final VibrationEffect fallbackEffect;
    private final List<HapticCompositionPrimitive> primitives;

    public HapticComposition(List<HapticCompositionPrimitive> list, VibrationEffect vibrationEffect) {
        this.primitives = list;
        this.fallbackEffect = vibrationEffect;
    }

    public final List<HapticCompositionPrimitive> component1() {
        return this.primitives;
    }

    public final VibrationEffect component2() {
        return this.fallbackEffect;
    }

    public final HapticComposition copy(List<HapticCompositionPrimitive> list, VibrationEffect vibrationEffect) {
        return new HapticComposition(list, vibrationEffect);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HapticComposition)) {
            return false;
        }
        HapticComposition hapticComposition = (HapticComposition) obj;
        return Intrinsics.areEqual(this.primitives, hapticComposition.primitives) && Intrinsics.areEqual(this.fallbackEffect, hapticComposition.fallbackEffect);
    }

    public final VibrationEffect getFallbackEffect() {
        return this.fallbackEffect;
    }

    public final List<HapticCompositionPrimitive> getPrimitives() {
        return this.primitives;
    }

    public final int hashCode() {
        return this.fallbackEffect.hashCode() + (this.primitives.hashCode() * 31);
    }

    public String toString() {
        return "HapticComposition(primitives=" + this.primitives + ", fallbackEffect=" + this.fallbackEffect + ")";
    }
}
