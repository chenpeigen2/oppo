package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double dLerp;
        double d;
        double dLerp2;
        double dLerp3;
        double d2;
        double dLerp4;
        switch (this.$r8$classId) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            case 1:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 40.0d : 90.0d);
            case 2:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 3:
                return ((DynamicScheme) obj).neutralPalette;
            case 4:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 20.0d : 95.0d);
            case 5:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 6:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 7:
                return ((DynamicScheme) obj).primaryPalette;
            case 8:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 100.0d : 10.0d);
            case 9:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 10:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 11:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 12:
                return ((DynamicScheme) obj).neutralPalette;
            case 13:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean z = dynamicScheme.isDark;
                double d3 = dynamicScheme.contrastLevel;
                if (z) {
                    dLerp = 12.0d;
                    if (d3 > -1.0d) {
                        if (d3 < 0.0d) {
                            dLerp = MathUtils.lerp(12.0d, 12.0d, (d3 - (-1.0d)) / 1.0d);
                        } else if (d3 < 0.5d) {
                            dLerp = MathUtils.lerp(12.0d, 16.0d, (d3 - 0.0d) / 0.5d);
                        } else {
                            d = 20.0d;
                            dLerp = d3 < 1.0d ? MathUtils.lerp(16.0d, 20.0d, (d3 - 0.5d) / 0.5d) : d;
                        }
                    }
                } else {
                    dLerp = 94.0d;
                    if (d3 > -1.0d) {
                        if (d3 < 0.0d) {
                            dLerp2 = MathUtils.lerp(94.0d, 94.0d, (d3 - (-1.0d)) / 1.0d);
                        } else if (d3 < 0.5d) {
                            dLerp2 = MathUtils.lerp(94.0d, 92.0d, (d3 - 0.0d) / 0.5d);
                        } else {
                            d = 90.0d;
                            if (d3 < 1.0d) {
                                dLerp2 = MathUtils.lerp(92.0d, 90.0d, (d3 - 0.5d) / 0.5d);
                            }
                        }
                        dLerp = dLerp2;
                    }
                }
                return Double.valueOf(dLerp);
            case 14:
                return ((DynamicScheme) obj).neutralPalette;
            case 15:
                return Double.valueOf(((DynamicScheme) obj).neutralPalette.getKeyColor().getTone());
            case 16:
                return ((DynamicScheme) obj).neutralPalette;
            case 17:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                boolean z2 = dynamicScheme2.isDark;
                double d4 = dynamicScheme2.contrastLevel;
                if (z2) {
                    dLerp3 = 22.0d;
                    if (d4 > -1.0d) {
                        if (d4 < 0.0d) {
                            dLerp3 = MathUtils.lerp(22.0d, 22.0d, (d4 - (-1.0d)) / 1.0d);
                        } else if (d4 < 0.5d) {
                            dLerp3 = MathUtils.lerp(22.0d, 26.0d, (d4 - 0.0d) / 0.5d);
                        } else {
                            d2 = 30.0d;
                            dLerp3 = d4 < 1.0d ? MathUtils.lerp(26.0d, 30.0d, (d4 - 0.5d) / 0.5d) : d2;
                        }
                    }
                } else {
                    dLerp3 = 90.0d;
                    if (d4 > -1.0d) {
                        if (d4 < 0.0d) {
                            dLerp4 = MathUtils.lerp(90.0d, 90.0d, (d4 - (-1.0d)) / 1.0d);
                        } else if (d4 < 0.5d) {
                            dLerp4 = MathUtils.lerp(90.0d, 84.0d, (d4 - 0.0d) / 0.5d);
                        } else {
                            d2 = 80.0d;
                            if (d4 < 1.0d) {
                                dLerp4 = MathUtils.lerp(84.0d, 80.0d, (d4 - 0.5d) / 0.5d);
                            }
                        }
                        dLerp3 = dLerp4;
                    }
                }
                return Double.valueOf(dLerp3);
            case 18:
                return ((DynamicScheme) obj).errorPalette;
            case 19:
                return Double.valueOf(((DynamicScheme) obj).errorPalette.getKeyColor().getTone());
            case 20:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 21:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 80.0d : 30.0d);
            case 22:
                return ((DynamicScheme) obj).primaryPalette;
            case 23:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 40.0d : 80.0d);
            case 24:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
            case 25:
                return ((DynamicScheme) obj).neutralPalette;
            case 26:
                return ((DynamicScheme) obj).neutralPalette;
            case 27:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 100.0d : 0.0d);
            case 28:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 0.2d : 0.12d);
            default:
                return ((DynamicScheme) obj).errorPalette;
        }
    }
}
