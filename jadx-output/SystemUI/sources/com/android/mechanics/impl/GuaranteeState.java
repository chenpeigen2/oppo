package com.android.mechanics.impl;

import androidx.compose.ui.util.MathHelpersKt;
import com.android.mechanics.spec.Breakpoint;
import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spring.SpringParameters;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class GuaranteeState {
    public static final Companion Companion = new Companion();
    public static final long Inactive = (Float.floatToRawIntBits(Float.NaN) << 32) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: withStartValue-5MRF5nw, reason: not valid java name */
        public static long m5206withStartValue5MRF5nw(float f) {
            return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        }

        /* renamed from: getInactive-uOrO5Yk, reason: not valid java name */
        public final long m5207getInactiveuOrO5Yk() {
            return GuaranteeState.Inactive;
        }
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5203equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: updatedSpringParameters-5LmQg-g, reason: not valid java name */
    public static final long m5204updatedSpringParameters5LmQgg(long j, Breakpoint breakpoint) {
        if (m5203equalsimpl0(j, Inactive)) {
            return breakpoint.m5210getSpringXm82nJY();
        }
        Guarantee guarantee = breakpoint.getGuarantee();
        if (guarantee instanceof Guarantee.None) {
            return breakpoint.m5210getSpringXm82nJY();
        }
        if (!(guarantee instanceof Guarantee.InputDelta)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L)) / ((Guarantee.InputDelta) guarantee).getDelta();
        long jM5210getSpringXm82nJY = breakpoint.m5210getSpringXm82nJY();
        long jM5283getSnapXm82nJY = SpringParameters.Companion.m5283getSnapXm82nJY();
        if (fIntBitsToFloat < 0.0f) {
            fIntBitsToFloat = 0.0f;
        }
        if (fIntBitsToFloat > 1.0f) {
            fIntBitsToFloat = 1.0f;
        }
        float fPow = ((float) Math.pow(SpringParameters.m5281getStiffnessimpl(jM5210getSpringXm82nJY), 1.0f - fIntBitsToFloat)) * ((float) Math.pow(SpringParameters.m5281getStiffnessimpl(jM5283getSnapXm82nJY), fIntBitsToFloat));
        float fLerp = MathHelpersKt.lerp(SpringParameters.m5280getDampingRatioimpl(jM5210getSpringXm82nJY), SpringParameters.m5280getDampingRatioimpl(jM5283getSnapXm82nJY), fIntBitsToFloat);
        return (Float.floatToRawIntBits(fPow) << 32) | (Float.floatToRawIntBits(fLerp) & 4294967295L);
    }

    /* renamed from: withCurrentValue-TWaWS6g, reason: not valid java name */
    public static final long m5205withCurrentValueTWaWS6g(long j, float f, InputDirection inputDirection) {
        long j2 = Inactive;
        if (m5203equalsimpl0(j, j2)) {
            return j2;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = (f - Float.intBitsToFloat(i)) * inputDirection.getSign();
        if (fIntBitsToFloat < 0.0f) {
            fIntBitsToFloat = 0.0f;
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat(i);
        float fMax = Math.max(fIntBitsToFloat, Float.intBitsToFloat((int) (j & 4294967295L)));
        return (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L);
    }
}
