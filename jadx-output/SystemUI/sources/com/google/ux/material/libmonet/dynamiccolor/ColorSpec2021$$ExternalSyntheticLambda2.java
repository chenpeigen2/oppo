package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda2 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double dLerp;
        double d;
        double dLerp2;
        double dLerp3;
        double dLerp4;
        switch (this.$r8$classId) {
            case 0:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean z = dynamicScheme.isDark;
                double d2 = dynamicScheme.contrastLevel;
                if (z) {
                    dLerp = 17.0d;
                    if (d2 > -1.0d) {
                        if (d2 < 0.0d) {
                            dLerp = MathUtils.lerp(17.0d, 17.0d, (d2 - (-1.0d)) / 1.0d);
                        } else if (d2 < 0.5d) {
                            dLerp = MathUtils.lerp(17.0d, 21.0d, (d2 - 0.0d) / 0.5d);
                        } else {
                            d = 25.0d;
                            dLerp = d2 < 1.0d ? MathUtils.lerp(21.0d, 25.0d, (d2 - 0.5d) / 0.5d) : d;
                        }
                    }
                } else {
                    dLerp = 92.0d;
                    if (d2 > -1.0d) {
                        if (d2 < 0.0d) {
                            dLerp2 = MathUtils.lerp(92.0d, 92.0d, (d2 - (-1.0d)) / 1.0d);
                        } else if (d2 < 0.5d) {
                            dLerp2 = MathUtils.lerp(92.0d, 88.0d, (d2 - 0.0d) / 0.5d);
                        } else {
                            d = 85.0d;
                            if (d2 < 1.0d) {
                                dLerp2 = MathUtils.lerp(88.0d, 85.0d, (d2 - 0.5d) / 0.5d);
                            }
                        }
                        dLerp = dLerp2;
                    }
                }
                return Double.valueOf(dLerp);
            case 1:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                boolean zIsMonochrome = ColorSpec2021.isMonochrome(dynamicScheme2);
                boolean z2 = dynamicScheme2.isDark;
                if (zIsMonochrome) {
                    return Double.valueOf(z2 ? 90.0d : 10.0d);
                }
                return Double.valueOf(z2 ? 90.0d : 30.0d);
            case 2:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 3:
                return ((DynamicScheme) obj).neutralPalette;
            case 4:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                if (!dynamicScheme3.isDark) {
                    double d3 = dynamicScheme3.contrastLevel;
                    if (d3 <= -1.0d) {
                        d = 87.0d;
                    } else {
                        if (d3 < 0.0d) {
                            dLerp3 = MathUtils.lerp(87.0d, 87.0d, (d3 - (-1.0d)) / 1.0d);
                        } else if (d3 < 0.5d) {
                            dLerp3 = MathUtils.lerp(87.0d, 80.0d, (d3 - 0.0d) / 0.5d);
                        } else if (d3 < 1.0d) {
                            dLerp3 = MathUtils.lerp(80.0d, 75.0d, (d3 - 0.5d) / 0.5d);
                        } else {
                            d = 75.0d;
                        }
                        d = dLerp3;
                    }
                }
                return Double.valueOf(d);
            case 5:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 6:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 30.0d : 80.0d);
            case 7:
                return ((DynamicScheme) obj).neutralPalette;
            case 8:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 10.0d : 90.0d);
            case 9:
                return ((DynamicScheme) obj).neutralPalette;
            case 10:
                return ((DynamicScheme) obj).neutralPalette;
            case 11:
                DynamicScheme dynamicScheme4 = (DynamicScheme) obj;
                if (dynamicScheme4.isDark) {
                    double d4 = dynamicScheme4.contrastLevel;
                    if (d4 <= -1.0d) {
                        d = 4.0d;
                    } else {
                        if (d4 < 0.0d) {
                            dLerp4 = MathUtils.lerp(4.0d, 4.0d, (d4 - (-1.0d)) / 1.0d);
                        } else if (d4 < 0.5d) {
                            dLerp4 = MathUtils.lerp(4.0d, 2.0d, (d4 - 0.0d) / 0.5d);
                        } else if (d4 < 1.0d) {
                            dLerp4 = MathUtils.lerp(2.0d, 0.0d, (d4 - 0.5d) / 0.5d);
                        } else {
                            d = 0.0d;
                        }
                        d = dLerp4;
                    }
                }
                return Double.valueOf(d);
            case 12:
                return ((DynamicScheme) obj).neutralPalette;
            case 13:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 90.0d : 10.0d);
            case 14:
                return new ContrastCurve(3.0d, 3.0d, 4.5d, 7.0d);
            case 15:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 16:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 40.0d : 90.0d);
            case 17:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 18:
                return ((DynamicScheme) obj).secondaryPalette;
            case 19:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 6.0d : 98.0d);
            case 20:
                DynamicScheme dynamicScheme5 = (DynamicScheme) obj;
                boolean zIsMonochrome2 = ColorSpec2021.isMonochrome(dynamicScheme5);
                boolean z3 = dynamicScheme5.isDark;
                if (zIsMonochrome2) {
                    return Double.valueOf(z3 ? 10.0d : 100.0d);
                }
                return Double.valueOf(z3 ? 20.0d : 100.0d);
            case 21:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 22:
                return ((DynamicScheme) obj).neutralPalette;
            case 23:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 10.0d : 90.0d);
            case 24:
                return ((DynamicScheme) obj).primaryPalette;
            case 25:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 30.0d : 90.0d);
            case 26:
                return ((DynamicScheme) obj).neutralPalette;
            case 27:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 90.0d : 20.0d);
            case 28:
                return ((DynamicScheme) obj).primaryPalette;
            default:
                return ((DynamicScheme) obj).tertiaryPalette;
        }
    }
}
