package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

import java.util.HashMap;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DynamicColor {
    public final Function background;
    public final ContrastCurve contrastCurve;
    public final HashMap hctCache = new HashMap();
    public final boolean isBackground;
    public final String name;
    public final Function palette;
    public final Function tone;
    public final Function toneDeltaPair;

    public DynamicColor(String str, Function function, Function function2, boolean z, Function function3, ContrastCurve contrastCurve, Function function4) {
        this.name = str;
        this.palette = function;
        this.tone = function2;
        this.isBackground = z;
        this.background = function3;
        this.contrastCurve = contrastCurve;
        this.toneDeltaPair = function4;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f3 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double foregroundTone(double r16, double r18) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.DynamicColor.foregroundTone(double, double):double");
    }

    public static DynamicColor fromPalette(String str, Function function, Function function2) {
        return new DynamicColor(str, function, function2, false, null, null, null);
    }

    public static boolean tonePrefersLightForeground(double d) {
        return Math.round(d) < 60;
    }

    public final int getArgb(DynamicScheme dynamicScheme) {
        Hct hctFrom = (Hct) this.hctCache.get(dynamicScheme);
        if (hctFrom == null) {
            double tone = getTone(dynamicScheme);
            TonalPalette tonalPalette = (TonalPalette) this.palette.apply(dynamicScheme);
            hctFrom = Hct.from(tonalPalette.hue, tonalPalette.chroma, tone);
            if (this.hctCache.size() > 4) {
                this.hctCache.clear();
            }
            this.hctCache.put(dynamicScheme, hctFrom);
        }
        return hctFrom.argb;
    }

    public final double getTone(DynamicScheme dynamicScheme) {
        double dMax;
        double dMin;
        double d = dynamicScheme.contrastLevel;
        boolean z = dynamicScheme.isDark;
        boolean z2 = d < 0.0d;
        Function function = this.toneDeltaPair;
        if (function == null) {
            double dDoubleValue = ((Double) this.tone.apply(dynamicScheme)).doubleValue();
            Function function2 = this.background;
            if (function2 == null) {
                return dDoubleValue;
            }
            double tone = ((DynamicColor) function2.apply(dynamicScheme)).getTone(dynamicScheme);
            double contrast = this.contrastCurve.getContrast(d);
            if (Contrast.ratioOfTones(tone, dDoubleValue) < contrast) {
                dDoubleValue = foregroundTone(tone, contrast);
            }
            if (z2) {
                dDoubleValue = foregroundTone(tone, contrast);
            }
            return (!this.isBackground || 50.0d > dDoubleValue || dDoubleValue >= 60.0d) ? dDoubleValue : Contrast.ratioOfTones(49.0d, tone) >= contrast ? 49.0d : 60.0d;
        }
        ToneDeltaPair toneDeltaPair = (ToneDeltaPair) function.apply(dynamicScheme);
        DynamicColor roleA = toneDeltaPair.getRoleA();
        DynamicColor roleB = toneDeltaPair.getRoleB();
        double delta = toneDeltaPair.getDelta();
        TonePolarity polarity = toneDeltaPair.getPolarity();
        boolean stayTogether = toneDeltaPair.getStayTogether();
        double tone2 = ((DynamicColor) this.background.apply(dynamicScheme)).getTone(dynamicScheme);
        boolean z3 = polarity == TonePolarity.NEARER || (polarity == TonePolarity.LIGHTER && !z) || (polarity == TonePolarity.DARKER && z);
        DynamicColor dynamicColor = z3 ? roleA : roleB;
        DynamicColor dynamicColor2 = z3 ? roleB : roleA;
        boolean zEquals = this.name.equals(dynamicColor.name);
        double d2 = z ? 1.0d : -1.0d;
        double contrast2 = dynamicColor.contrastCurve.getContrast(d);
        double contrast3 = dynamicColor2.contrastCurve.getContrast(d);
        double dDoubleValue2 = ((Double) dynamicColor.tone.apply(dynamicScheme)).doubleValue();
        if (Contrast.ratioOfTones(tone2, dDoubleValue2) < contrast2) {
            dDoubleValue2 = foregroundTone(tone2, contrast2);
        }
        double dDoubleValue3 = ((Double) dynamicColor2.tone.apply(dynamicScheme)).doubleValue();
        if (Contrast.ratioOfTones(tone2, dDoubleValue3) < contrast3) {
            dDoubleValue3 = foregroundTone(tone2, contrast3);
        }
        if (z2) {
            dDoubleValue2 = foregroundTone(tone2, contrast2);
            dDoubleValue3 = foregroundTone(tone2, contrast3);
        }
        if ((dDoubleValue3 - dDoubleValue2) * d2 < delta) {
            double d3 = delta * d2;
            double d4 = dDoubleValue2 + d3;
            if (d4 < 0.0d) {
                d4 = 0.0d;
            } else if (d4 > 100.0d) {
                d4 = 100.0d;
            }
            if ((d4 - dDoubleValue2) * d2 < delta) {
                double d5 = d4 - d3;
                dDoubleValue2 = d5 < 0.0d ? 0.0d : d5 > 100.0d ? 100.0d : d5;
            }
            dDoubleValue3 = d4;
        }
        if (50.0d > dDoubleValue2 || dDoubleValue2 >= 60.0d) {
            if (50.0d > dDoubleValue3 || dDoubleValue3 >= 60.0d) {
                dMax = dDoubleValue3;
            } else if (!stayTogether) {
                dMax = d2 > 0.0d ? 60.0d : 49.0d;
            } else if (d2 > 0.0d) {
                dMax = Math.max(dDoubleValue3, (delta * d2) + 60.0d);
                dDoubleValue2 = 60.0d;
            } else {
                dMin = Math.min(dDoubleValue3, (delta * d2) + 49.0d);
                dMax = dMin;
                dDoubleValue2 = 49.0d;
            }
        } else if (d2 > 0.0d) {
            dMax = Math.max(dDoubleValue3, (delta * d2) + 60.0d);
            dDoubleValue2 = 60.0d;
        } else {
            dMin = Math.min(dDoubleValue3, (delta * d2) + 49.0d);
            dMax = dMin;
            dDoubleValue2 = 49.0d;
        }
        return zEquals ? dDoubleValue2 : dMax;
    }
}
