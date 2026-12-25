package com.google.ux.material.libmonet.hct;

import com.google.ux.material.libmonet.utils.ColorUtils;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewingConditions {
    public static final ViewingConditions DEFAULT;
    public double aw;
    public double c;
    public double fl;
    public double flRoot;
    public double n;
    public double nbb;
    public double nc;
    public double ncb;
    public double[] rgbD;
    public double z;

    static {
        double dYFromLstar = (ColorUtils.yFromLstar(50.0d) * 63.66197723675813d) / 100.0d;
        double dMax = Math.max(0.1d, 50.0d);
        double[] dArr = ColorUtils.WHITE_POINT_D65;
        double d = dArr[0];
        double[][] dArr2 = Cam16.XYZ_TO_CAM16RGB;
        double[] dArr3 = dArr2[0];
        double d2 = dArr3[0] * d;
        double d3 = dArr[1];
        double d4 = (dArr3[1] * d3) + d2;
        double d5 = dArr[2];
        double d6 = (dArr3[2] * d5) + d4;
        double[] dArr4 = dArr2[1];
        double d7 = (dArr4[2] * d5) + (dArr4[1] * d3) + (dArr4[0] * d);
        double[] dArr5 = dArr2[2];
        double d8 = (d5 * dArr5[2]) + (d3 * dArr5[1]) + (d * dArr5[0]);
        double dLerp = MathUtils.lerp(0.59d, 0.69d, 0.9999999999999998d);
        double dClampDouble = MathUtils.clampDouble(0.0d, 1.0d, (1.0d - (Math.exp(((-dYFromLstar) - 42.0d) / 92.0d) * 0.2777777777777778d)) * 1.0d);
        double[] dArr6 = {(((100.0d / d6) * dClampDouble) + 1.0d) - dClampDouble, (((100.0d / d7) * dClampDouble) + 1.0d) - dClampDouble, (((100.0d / d8) * dClampDouble) + 1.0d) - dClampDouble};
        double d9 = 5.0d * dYFromLstar;
        double d10 = 1.0d / (d9 + 1.0d);
        double d11 = d10 * d10 * d10 * d10;
        double d12 = 1.0d - d11;
        double dCbrt = (Math.cbrt(d9) * 0.1d * d12 * d12) + (d11 * dYFromLstar);
        double dYFromLstar2 = ColorUtils.yFromLstar(dMax) / dArr[1];
        double dSqrt = Math.sqrt(dYFromLstar2) + 1.48d;
        double dPow = 0.725d / Math.pow(dYFromLstar2, 0.2d);
        double[] dArr7 = {Math.pow(((dArr6[0] * dCbrt) * d6) / 100.0d, 0.42d), Math.pow(((dArr6[1] * dCbrt) * d7) / 100.0d, 0.42d), Math.pow(((dArr6[2] * dCbrt) * d8) / 100.0d, 0.42d)};
        double d13 = dArr7[0];
        double d14 = (d13 * 400.0d) / (d13 + 27.13d);
        double d15 = dArr7[1];
        double d16 = (d15 * 400.0d) / (d15 + 27.13d);
        double d17 = dArr7[2];
        double[] dArr8 = {d14, d16, (400.0d * d17) / (d17 + 27.13d)};
        double d18 = ((dArr8[2] * 0.05d) + (dArr8[0] * 2.0d) + dArr8[1]) * dPow;
        double dPow2 = Math.pow(dCbrt, 0.25d);
        ViewingConditions viewingConditions = new ViewingConditions();
        viewingConditions.n = dYFromLstar2;
        viewingConditions.aw = d18;
        viewingConditions.nbb = dPow;
        viewingConditions.ncb = dPow;
        viewingConditions.c = dLerp;
        viewingConditions.nc = 1.0d;
        viewingConditions.rgbD = dArr6;
        viewingConditions.fl = dCbrt;
        viewingConditions.flRoot = dPow2;
        viewingConditions.z = dSqrt;
        VarHandle.storeStoreFence();
        DEFAULT = viewingConditions;
    }

    public double getAw() {
        return this.aw;
    }

    public double getC() {
        return this.c;
    }

    public double getFl() {
        return this.fl;
    }

    public double getFlRoot() {
        return this.flRoot;
    }

    public double getN() {
        return this.n;
    }

    public double getNbb() {
        return this.nbb;
    }

    public double getNc() {
        return this.nc;
    }

    public double getNcb() {
        return this.ncb;
    }

    public double[] getRgbD() {
        return this.rgbD;
    }

    public double getZ() {
        return this.z;
    }
}
