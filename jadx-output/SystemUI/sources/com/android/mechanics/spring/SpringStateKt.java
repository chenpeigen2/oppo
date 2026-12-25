package com.android.mechanics.spring;

import com.android.mechanics.spring.SpringState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SpringStateKt {
    public static final long SpringState(float f, float f2) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        SpringState.Companion companion = SpringState.Companion;
        return jFloatToRawIntBits;
    }

    /* renamed from: calculateUpdatedState-HmwrNDQ, reason: not valid java name */
    public static final long m5289calculateUpdatedStateHmwrNDQ(long j, long j2, long j3) {
        double dSin;
        double dCos;
        if ((SpringParameters.m5281getStiffnessimpl(j3) >= 100000.0f && SpringParameters.m5280getDampingRatioimpl(j3) == 1.0f) || SpringState.m5284equalsimpl0(j, SpringState.Companion.m5288getAtRestcKNkDq8())) {
            return SpringState.Companion.m5288getAtRestcKNkDq8();
        }
        double dSqrt = Math.sqrt(SpringParameters.m5281getStiffnessimpl(j3));
        float fM5280getDampingRatioimpl = SpringParameters.m5280getDampingRatioimpl(j3);
        float fM5285getDisplacementimpl = SpringState.m5285getDisplacementimpl(j);
        float fM5286getVelocityimpl = SpringState.m5286getVelocityimpl(j);
        double d = j2 / 1.0E9d;
        double d2 = fM5280getDampingRatioimpl;
        double d3 = d2 * d2;
        double d4 = (-fM5280getDampingRatioimpl) * dSqrt;
        if (fM5280getDampingRatioimpl > 1.0f) {
            double dSqrt2 = Math.sqrt(d3 - 1.0d) * dSqrt;
            double d5 = d4 + dSqrt2;
            double d6 = d4 - dSqrt2;
            double d7 = fM5285getDisplacementimpl;
            double d8 = ((d6 * d7) - fM5286getVelocityimpl) / (d6 - d5);
            double d9 = d7 - d8;
            double d10 = d6 * d;
            double d11 = d * d5;
            dSin = (Math.exp(d11) * d8) + (Math.exp(d10) * d9);
            dCos = (Math.exp(d11) * d8 * d5) + (Math.exp(d10) * d9 * d6);
        } else if (fM5280getDampingRatioimpl == 1.0f) {
            double d12 = fM5286getVelocityimpl;
            double d13 = fM5285getDisplacementimpl;
            double d14 = (dSqrt * d13) + d12;
            double d15 = -dSqrt;
            double d16 = d15 * d;
            double d17 = (d * d14) + d13;
            dSin = Math.exp(d16) * d17;
            dCos = (Math.exp(d16) * d14) + (Math.exp(d16) * d17 * d15);
        } else {
            double dSqrt3 = Math.sqrt(1.0d - d3) * dSqrt;
            double d18 = fM5285getDisplacementimpl;
            double d19 = (((-d4) * d18) + fM5286getVelocityimpl) * (1.0d / dSqrt3);
            double d20 = dSqrt3 * d;
            double d21 = d * d4;
            dSin = ((Math.sin(d20) * d19) + (Math.cos(d20) * d18)) * Math.exp(d21);
            dCos = (((Math.cos(d20) * dSqrt3 * d19) + (Math.sin(d20) * (-dSqrt3) * d18)) * Math.exp(d21)) + (d4 * dSin);
        }
        return SpringState((float) dSin, (float) dCos);
    }
}
