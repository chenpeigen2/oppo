package com.android.mechanics.spec;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.BreakpointHaptics;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spring.SpringParameters;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Breakpoint implements Comparable {
    public static final Companion Companion = new Companion();
    private static final Breakpoint maxLimit;
    private static final Breakpoint minLimit;
    private final BreakpointHaptics breakpointHaptics;
    private final Guarantee guarantee;
    private final BreakpointKey key;
    public final float position;
    public final long spring;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: create-vb50M2U$frameworks__libs__systemui__mechanics__android_common__mechanics, reason: not valid java name */
        public final Breakpoint m5211xb11c5ed7(BreakpointKey breakpointKey, float f, long j, Guarantee guarantee, BreakpointHaptics breakpointHaptics) {
            BreakpointKey.Companion companion = BreakpointKey.Companion;
            return Intrinsics.areEqual(breakpointKey, companion.getMinLimit()) ? getMinLimit() : Intrinsics.areEqual(breakpointKey, companion.getMaxLimit()) ? getMaxLimit() : new Breakpoint(breakpointKey, f, j, guarantee, breakpointHaptics);
        }

        public final Breakpoint getMaxLimit() {
            return Breakpoint.maxLimit;
        }

        public final Breakpoint getMinLimit() {
            return Breakpoint.minLimit;
        }
    }

    static {
        BreakpointKey.Companion companion = BreakpointKey.Companion;
        BreakpointKey minLimit2 = companion.getMinLimit();
        SpringParameters.Companion companion2 = SpringParameters.Companion;
        long jM5283getSnapXm82nJY = companion2.m5283getSnapXm82nJY();
        Guarantee.None none = Guarantee.None.INSTANCE;
        BreakpointHaptics.None none2 = BreakpointHaptics.None.INSTANCE;
        minLimit = new Breakpoint(minLimit2, Float.NEGATIVE_INFINITY, jM5283getSnapXm82nJY, none, none2);
        maxLimit = new Breakpoint(companion.getMaxLimit(), Float.POSITIVE_INFINITY, companion2.m5283getSnapXm82nJY(), none, none2);
    }

    public Breakpoint(BreakpointKey breakpointKey, float f, long j, Guarantee guarantee, BreakpointHaptics breakpointHaptics) {
        this.key = breakpointKey;
        this.position = f;
        this.spring = j;
        this.guarantee = guarantee;
        this.breakpointHaptics = breakpointHaptics;
        BreakpointKey.Companion companion = BreakpointKey.Companion;
        if (Intrinsics.areEqual(breakpointKey, companion.getMinLimit())) {
            if (f == Float.NEGATIVE_INFINITY) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
        if (Intrinsics.areEqual(breakpointKey, companion.getMaxLimit())) {
            if (f == Float.POSITIVE_INFINITY) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
        if ((Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
        throw null;
    }

    @Override // java.lang.Comparable
    public int compareTo(Breakpoint breakpoint) {
        return Float.compare(this.position, breakpoint.position);
    }

    public final BreakpointKey component1() {
        return this.key;
    }

    public final Guarantee component4() {
        return this.guarantee;
    }

    public final BreakpointHaptics component5() {
        return this.breakpointHaptics;
    }

    /* renamed from: copy-vb50M2U, reason: not valid java name */
    public final Breakpoint m5209copyvb50M2U(BreakpointKey breakpointKey, float f, long j, Guarantee guarantee, BreakpointHaptics breakpointHaptics) {
        return new Breakpoint(breakpointKey, f, j, guarantee, breakpointHaptics);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Breakpoint)) {
            return false;
        }
        Breakpoint breakpoint = (Breakpoint) obj;
        return Intrinsics.areEqual(this.key, breakpoint.key) && Float.compare(this.position, breakpoint.position) == 0 && SpringParameters.m5279equalsimpl0(this.spring, breakpoint.spring) && Intrinsics.areEqual(this.guarantee, breakpoint.guarantee) && Intrinsics.areEqual(this.breakpointHaptics, breakpoint.breakpointHaptics);
    }

    public final BreakpointHaptics getBreakpointHaptics() {
        return this.breakpointHaptics;
    }

    public final Guarantee getGuarantee() {
        return this.guarantee;
    }

    public final BreakpointKey getKey() {
        return this.key;
    }

    public final float getPosition() {
        return this.position;
    }

    /* renamed from: getSpring-Xm82nJY, reason: not valid java name */
    public final long m5210getSpringXm82nJY() {
        return this.spring;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.position, this.key.hashCode() * 31, 31);
        long j = this.spring;
        SpringParameters.Companion companion = SpringParameters.Companion;
        return this.breakpointHaptics.hashCode() + ((this.guarantee.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(iM, 31, j)) * 31);
    }

    public String toString() {
        return "Breakpoint(key=" + this.key + ", position=" + this.position + ", spring=" + SpringParameters.m5282toStringimpl(this.spring) + ", guarantee=" + this.guarantee + ", breakpointHaptics=" + this.breakpointHaptics + ")";
    }
}
