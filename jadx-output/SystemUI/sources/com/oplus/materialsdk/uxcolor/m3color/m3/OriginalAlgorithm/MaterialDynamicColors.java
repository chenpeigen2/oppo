package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MaterialDynamicColors {
    public static double performAlbers(Hct hct, DynamicScheme dynamicScheme) {
        ViewingConditions viewingConditionsDefaultWithBackgroundLstar = ViewingConditions.defaultWithBackgroundLstar(dynamicScheme.isDark ? 30.0d : 80.0d);
        Cam16 cam16FromInt = Cam16.fromInt(hct.argb);
        double dPow = Math.pow(((cam16FromInt.getChroma() == 0.0d || cam16FromInt.getJ() == 0.0d) ? 0.0d : cam16FromInt.getChroma() / Math.sqrt(cam16FromInt.getJ() / 100.0d)) / Math.pow(1.64d - Math.pow(0.29d, viewingConditionsDefaultWithBackgroundLstar.getN()), 0.73d), 1.1111111111111112d);
        double radians = Math.toRadians(cam16FromInt.getHue());
        double dCos = (Math.cos(2.0d + radians) + 3.8d) * 0.25d;
        double dPow2 = Math.pow(cam16FromInt.getJ() / 100.0d, (1.0d / viewingConditionsDefaultWithBackgroundLstar.getC()) / viewingConditionsDefaultWithBackgroundLstar.getZ()) * viewingConditionsDefaultWithBackgroundLstar.getAw();
        double ncb = viewingConditionsDefaultWithBackgroundLstar.getNcb() * viewingConditionsDefaultWithBackgroundLstar.getNc() * dCos * 3846.153846153846d;
        double nbb = dPow2 / viewingConditionsDefaultWithBackgroundLstar.getNbb();
        double dSin = Math.sin(radians);
        double dCos2 = Math.cos(radians);
        double dM = (((0.305d + nbb) * 23.0d) * dPow) / (((dPow * 108.0d) * dSin) + Cam$$ExternalSyntheticOutline0.m(dPow, 11.0d, dCos2, ncb * 23.0d));
        double d = dCos2 * dM;
        double d2 = dM * dSin;
        double d3 = nbb * 460.0d;
        double d4 = ((288.0d * d2) + ((451.0d * d) + d3)) / 1403.0d;
        double dM2 = MonoSpline$$ExternalSyntheticOutline0.m(d2, 261.0d, d3 - (891.0d * d), 1403.0d);
        double dM3 = MonoSpline$$ExternalSyntheticOutline0.m(d2, 6300.0d, d3 - (d * 220.0d), 1403.0d);
        double dPow3 = Math.pow(Math.max(0.0d, (Math.abs(d4) * 27.13d) / (400.0d - Math.abs(d4))), 2.380952380952381d) * (100.0d / viewingConditionsDefaultWithBackgroundLstar.getFl()) * Math.signum(d4);
        double dPow4 = Math.pow(Math.max(0.0d, (Math.abs(dM2) * 27.13d) / (400.0d - Math.abs(dM2))), 2.380952380952381d) * (100.0d / viewingConditionsDefaultWithBackgroundLstar.getFl()) * Math.signum(dM2);
        double dPow5 = Math.pow(Math.max(0.0d, (Math.abs(dM3) * 27.13d) / (400.0d - Math.abs(dM3))), 2.380952380952381d) * (100.0d / viewingConditionsDefaultWithBackgroundLstar.getFl()) * Math.signum(dM3);
        double d5 = dPow3 / viewingConditionsDefaultWithBackgroundLstar.getRgbD()[0];
        double d6 = dPow4 / viewingConditionsDefaultWithBackgroundLstar.getRgbD()[1];
        double d7 = dPow5 / viewingConditionsDefaultWithBackgroundLstar.getRgbD()[2];
        double[][] dArr = Cam16.CAM16RGB_TO_XYZ;
        double[] dArr2 = dArr[0];
        double d8 = (dArr2[2] * d7) + (dArr2[1] * d6) + (dArr2[0] * d5);
        double[] dArr3 = dArr[1];
        double d9 = (dArr3[2] * d7) + (dArr3[1] * d6) + (dArr3[0] * d5);
        double[] dArr4 = dArr[2];
        double[] dArr5 = {d8, d9, (d7 * dArr4[2]) + (d6 * dArr4[1]) + (d5 * dArr4[0])};
        Cam16 cam16FromXyzInViewingConditions = Cam16.fromXyzInViewingConditions(dArr5[0], dArr5[1], dArr5[2], ViewingConditions.DEFAULT);
        Hct hctFrom = Hct.from(cam16FromXyzInViewingConditions.getHue(), cam16FromXyzInViewingConditions.getChroma(), (ColorUtils.labF(dArr5[1] / 100.0d) * 116.0d) - 16.0d);
        if (!DynamicColor.tonePrefersLightForeground(hct.getTone()) || Math.round(hctFrom.getTone()) <= 49) {
            double tone = hctFrom.getTone();
            if (!DynamicColor.tonePrefersLightForeground(tone) || Math.round(tone) <= 49) {
                return tone;
            }
            return 49.0d;
        }
        double tone2 = hct.getTone();
        if (!DynamicColor.tonePrefersLightForeground(tone2) || Math.round(tone2) <= 49) {
            return tone2;
        }
        return 49.0d;
    }

    public final DynamicColor onPrimaryContainer() {
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda0 = new MaterialDynamicColors$$ExternalSyntheticLambda0(14);
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda2 = new MaterialDynamicColors$$ExternalSyntheticLambda2(5);
        materialDynamicColors$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda22 = new MaterialDynamicColors$$ExternalSyntheticLambda2(6);
        materialDynamicColors$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        return new DynamicColor("on_primary_container", materialDynamicColors$$ExternalSyntheticLambda0, materialDynamicColors$$ExternalSyntheticLambda2, false, materialDynamicColors$$ExternalSyntheticLambda22, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    public final DynamicColor primary() {
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda0 = new MaterialDynamicColors$$ExternalSyntheticLambda0(15);
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda02 = new MaterialDynamicColors$$ExternalSyntheticLambda0(16);
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda2 = new MaterialDynamicColors$$ExternalSyntheticLambda2(0);
        materialDynamicColors$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        ContrastCurve contrastCurve = new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda22 = new MaterialDynamicColors$$ExternalSyntheticLambda2(7);
        materialDynamicColors$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        return new DynamicColor("primary", materialDynamicColors$$ExternalSyntheticLambda0, materialDynamicColors$$ExternalSyntheticLambda02, true, materialDynamicColors$$ExternalSyntheticLambda2, contrastCurve, materialDynamicColors$$ExternalSyntheticLambda22);
    }

    public final DynamicColor primaryContainer() {
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda0 = new MaterialDynamicColors$$ExternalSyntheticLambda0(10);
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda02 = new MaterialDynamicColors$$ExternalSyntheticLambda0(11);
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda2 = new MaterialDynamicColors$$ExternalSyntheticLambda2(0);
        materialDynamicColors$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        ContrastCurve contrastCurve = new ContrastCurve(1.0d, 1.0d, 3.0d, 7.0d);
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda22 = new MaterialDynamicColors$$ExternalSyntheticLambda2(3);
        materialDynamicColors$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        return new DynamicColor("primary_container", materialDynamicColors$$ExternalSyntheticLambda0, materialDynamicColors$$ExternalSyntheticLambda02, true, materialDynamicColors$$ExternalSyntheticLambda2, contrastCurve, materialDynamicColors$$ExternalSyntheticLambda22);
    }

    public final DynamicColor secondary() {
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda0 = new MaterialDynamicColors$$ExternalSyntheticLambda0(5);
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda02 = new MaterialDynamicColors$$ExternalSyntheticLambda0(6);
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda2 = new MaterialDynamicColors$$ExternalSyntheticLambda2(0);
        materialDynamicColors$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        ContrastCurve contrastCurve = new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda22 = new MaterialDynamicColors$$ExternalSyntheticLambda2(2);
        materialDynamicColors$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        return new DynamicColor("secondary", materialDynamicColors$$ExternalSyntheticLambda0, materialDynamicColors$$ExternalSyntheticLambda02, true, materialDynamicColors$$ExternalSyntheticLambda2, contrastCurve, materialDynamicColors$$ExternalSyntheticLambda22);
    }

    public final DynamicColor secondaryContainer() {
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda0 = new MaterialDynamicColors$$ExternalSyntheticLambda0(0);
        MaterialDynamicColors$$ExternalSyntheticLambda0 materialDynamicColors$$ExternalSyntheticLambda02 = new MaterialDynamicColors$$ExternalSyntheticLambda0(9);
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda2 = new MaterialDynamicColors$$ExternalSyntheticLambda2(0);
        materialDynamicColors$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        ContrastCurve contrastCurve = new ContrastCurve(1.0d, 1.0d, 3.0d, 7.0d);
        MaterialDynamicColors$$ExternalSyntheticLambda2 materialDynamicColors$$ExternalSyntheticLambda22 = new MaterialDynamicColors$$ExternalSyntheticLambda2(4);
        materialDynamicColors$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        return new DynamicColor("secondary_container", materialDynamicColors$$ExternalSyntheticLambda0, materialDynamicColors$$ExternalSyntheticLambda02, true, materialDynamicColors$$ExternalSyntheticLambda2, contrastCurve, materialDynamicColors$$ExternalSyntheticLambda22);
    }
}
