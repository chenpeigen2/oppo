package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewingConditions {
    public static final ViewingConditions DEFAULT = defaultWithBackgroundLstar(50.0d);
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

    public static ViewingConditions defaultWithBackgroundLstar(double d) {
        double dYFromLstar = (ColorUtils.yFromLstar(50.0d) * 63.66197723675813d) / 100.0d;
        double dMax = Math.max(0.1d, d);
        double[] dArr = ColorUtils.WHITE_POINT_D65;
        double d2 = dArr[0];
        double[][] dArr2 = Cam16.XYZ_TO_CAM16RGB;
        double[] dArr3 = dArr2[0];
        double d3 = dArr3[0] * d2;
        double d4 = dArr[1];
        double d5 = (dArr3[1] * d4) + d3;
        double d6 = dArr[2];
        double d7 = (dArr3[2] * d6) + d5;
        double[] dArr4 = dArr2[1];
        double d8 = (dArr4[2] * d6) + (dArr4[1] * d4) + (dArr4[0] * d2);
        double[] dArr5 = dArr2[2];
        double d9 = (d6 * dArr5[2]) + (d4 * dArr5[1]) + (d2 * dArr5[0]);
        double dExp = (1.0d - (Math.exp(((-dYFromLstar) - 42.0d) / 92.0d) * 0.2777777777777778d)) * 1.0d;
        if (dExp < 0.0d) {
            dExp = 0.0d;
        } else if (dExp > 1.0d) {
            dExp = 1.0d;
        }
        double[] dArr6 = {(((100.0d / d7) * dExp) + 1.0d) - dExp, (((100.0d / d8) * dExp) + 1.0d) - dExp, (((100.0d / d9) * dExp) + 1.0d) - dExp};
        double d10 = 5.0d * dYFromLstar;
        double d11 = 1.0d / (d10 + 1.0d);
        double d12 = d11 * d11 * d11 * d11;
        double d13 = 1.0d - d12;
        double dCbrt = (Math.cbrt(d10) * 0.1d * d13 * d13) + (d12 * dYFromLstar);
        double dYFromLstar2 = ColorUtils.yFromLstar(dMax) / dArr[1];
        double dSqrt = Math.sqrt(dYFromLstar2) + 1.48d;
        double dPow = 0.725d / Math.pow(dYFromLstar2, 0.2d);
        double[] dArr7 = {Math.pow(((dArr6[0] * dCbrt) * d7) / 100.0d, 0.42d), Math.pow(((dArr6[1] * dCbrt) * d8) / 100.0d, 0.42d), Math.pow(((dArr6[2] * dCbrt) * d9) / 100.0d, 0.42d)};
        double d14 = dArr7[0];
        double d15 = (d14 * 400.0d) / (d14 + 27.13d);
        double d16 = dArr7[1];
        double d17 = (d16 * 400.0d) / (d16 + 27.13d);
        double d18 = dArr7[2];
        double[] dArr8 = {d15, d17, (400.0d * d18) / (d18 + 27.13d)};
        double d19 = ((dArr8[2] * 0.05d) + (dArr8[0] * 2.0d) + dArr8[1]) * dPow;
        double dPow2 = Math.pow(dCbrt, 0.25d);
        ViewingConditions viewingConditions = new ViewingConditions();
        viewingConditions.n = dYFromLstar2;
        viewingConditions.aw = d19;
        viewingConditions.nbb = dPow;
        viewingConditions.ncb = dPow;
        viewingConditions.c = 0.69d;
        viewingConditions.nc = 1.0d;
        viewingConditions.rgbD = dArr6;
        viewingConditions.fl = dCbrt;
        viewingConditions.flRoot = dPow2;
        viewingConditions.z = dSqrt;
        VarHandle.storeStoreFence();
        return viewingConditions;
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
