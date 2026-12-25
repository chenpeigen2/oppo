package com.google.ux.material.libmonet.hct;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.google.ux.material.libmonet.utils.ColorUtils;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Hct {
    public int argb;
    public double chroma;
    public double hue;
    public double tone;

    public Hct(int i) {
        setInternalState(i);
    }

    public static Hct from(double d, double d2, double d3) {
        return new Hct(HctSolver.solveToInt(d, d2, d3));
    }

    public static boolean isBlue(double d) {
        return d >= 250.0d && d < 270.0d;
    }

    public static boolean isCyan(double d) {
        return d >= 170.0d && d < 207.0d;
    }

    public static boolean isYellow(double d) {
        return d >= 105.0d && d < 125.0d;
    }

    private void setInternalState(int i) {
        this.argb = i;
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        int i2 = i & 255;
        double dLinearized = ColorUtils.linearized((16711680 & i) >> 16);
        double dLinearized2 = ColorUtils.linearized((65280 & i) >> 8);
        double dLinearized3 = ColorUtils.linearized(i2);
        double d = (0.18051042d * dLinearized3) + (0.35762064d * dLinearized2) + (0.41233895d * dLinearized);
        double d2 = (0.0722d * dLinearized3) + (0.7152d * dLinearized2) + (0.2126d * dLinearized);
        double d3 = (dLinearized3 * 0.95034478d) + (dLinearized2 * 0.11916382d) + (dLinearized * 0.01932141d);
        double[][] dArr = Cam16.XYZ_TO_CAM16RGB;
        double[] dArr2 = dArr[0];
        double d4 = (dArr2[2] * d3) + (dArr2[1] * d2) + (dArr2[0] * d);
        double[] dArr3 = dArr[1];
        double d5 = (dArr3[2] * d3) + (dArr3[1] * d2) + (dArr3[0] * d);
        double[] dArr4 = dArr[2];
        double d6 = (d3 * dArr4[2]) + (d2 * dArr4[1]) + (d * dArr4[0]);
        double d7 = viewingConditions.getRgbD()[0] * d4;
        double d8 = viewingConditions.getRgbD()[1] * d5;
        double d9 = viewingConditions.getRgbD()[2] * d6;
        double dPow = Math.pow((Math.abs(d7) * viewingConditions.getFl()) / 100.0d, 0.42d);
        double dPow2 = Math.pow((Math.abs(d8) * viewingConditions.getFl()) / 100.0d, 0.42d);
        double dPow3 = Math.pow((Math.abs(d9) * viewingConditions.getFl()) / 100.0d, 0.42d);
        double dSignum = ((Math.signum(d7) * 400.0d) * dPow) / (dPow + 27.13d);
        double dSignum2 = ((Math.signum(d8) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double dSignum3 = ((Math.signum(d9) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d10 = ((((-12.0d) * dSignum2) + (dSignum * 11.0d)) + dSignum3) / 11.0d;
        double dM = MonoSpline$$ExternalSyntheticOutline0.m(dSignum3, 2.0d, dSignum + dSignum2, 9.0d);
        double d11 = dSignum2 * 20.0d;
        double d12 = ((21.0d * dSignum3) + ((dSignum * 20.0d) + d11)) / 20.0d;
        double d13 = (((dSignum * 40.0d) + d11) + dSignum3) / 20.0d;
        double dSanitizeDegreesDouble = MathUtils.sanitizeDegreesDouble(Math.toDegrees(Math.atan2(dM, d10)));
        double radians = Math.toRadians(dSanitizeDegreesDouble);
        double dPow4 = Math.pow((viewingConditions.getNbb() * d13) / viewingConditions.getAw(), viewingConditions.getC() * viewingConditions.getZ()) * 100.0d;
        double d14 = dPow4 / 100.0d;
        double aw = (viewingConditions.getAw() + 4.0d) * Math.sqrt(d14) * (4.0d / viewingConditions.getC()) * viewingConditions.getFlRoot();
        double dPow5 = Math.pow((Math.hypot(d10, dM) * (viewingConditions.getNcb() * (viewingConditions.getNc() * (((Math.cos(Math.toRadians(dSanitizeDegreesDouble < 20.14d ? dSanitizeDegreesDouble + 360.0d : dSanitizeDegreesDouble) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d)))) / (d12 + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, viewingConditions.getN()), 0.73d);
        double dSqrt = Math.sqrt(d14) * dPow5;
        double flRoot = viewingConditions.getFlRoot() * dSqrt;
        double dSqrt2 = Math.sqrt((viewingConditions.getC() * dPow5) / (viewingConditions.getAw() + 4.0d)) * 50.0d;
        double dLog1p = Math.log1p(0.0228d * flRoot) * 43.859649122807014d;
        double dCos = Math.cos(radians) * dLog1p;
        double dSin = Math.sin(radians) * dLog1p;
        Cam16 cam16 = new Cam16();
        cam16.hue = dSanitizeDegreesDouble;
        cam16.chroma = dSqrt;
        cam16.j = dPow4;
        cam16.q = aw;
        cam16.m = flRoot;
        cam16.s = dSqrt2;
        cam16.jstar = (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d);
        cam16.astar = dCos;
        cam16.bstar = dSin;
        VarHandle.storeStoreFence();
        this.hue = cam16.getHue();
        this.chroma = cam16.getChroma();
        this.tone = (ColorUtils.labF(MathUtils.matrixMultiply(new double[]{ColorUtils.linearized((i >> 16) & 255), ColorUtils.linearized((i >> 8) & 255), ColorUtils.linearized(i2)}, ColorUtils.SRGB_TO_XYZ)[1] / 100.0d) * 116.0d) - 16.0d;
    }

    public double getChroma() {
        return this.chroma;
    }

    public double getHue() {
        return this.hue;
    }

    public double getTone() {
        return this.tone;
    }

    public void setChroma(double d) {
        setInternalState(HctSolver.solveToInt(this.hue, d, this.tone));
    }

    public void setHue(double d) {
        setInternalState(HctSolver.solveToInt(d, this.chroma, this.tone));
    }

    public void setTone(double d) {
        setInternalState(HctSolver.solveToInt(this.hue, this.chroma, d));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HCT(");
        sb.append((int) Math.round(this.hue));
        sb.append(", ");
        sb.append((int) Math.round(this.chroma));
        sb.append(", ");
        return SurfaceContainer$$ExternalSyntheticOutline0.m((int) Math.round(this.tone), ")", sb);
    }
}
