package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda13 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2021$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double dLerp;
        double dLerp2;
        double d;
        double dLerp3;
        switch (this.$r8$classId) {
            case 0:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 60.0d : 50.0d);
            case 1:
                return ((DynamicScheme) obj).neutralPalette;
            case 2:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 6.0d : 98.0d);
            case 3:
                return ((DynamicScheme) obj).primaryPalette;
            case 4:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 5:
                return ((DynamicScheme) obj).neutralPalette;
            case 6:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                if (dynamicScheme.isDark) {
                    double d2 = dynamicScheme.contrastLevel;
                    if (d2 <= -1.0d) {
                        d = 24.0d;
                    } else {
                        if (d2 < 0.0d) {
                            dLerp = MathUtils.lerp(24.0d, 24.0d, (d2 - (-1.0d)) / 1.0d);
                        } else if (d2 < 0.5d) {
                            dLerp = MathUtils.lerp(24.0d, 29.0d, (d2 - 0.0d) / 0.5d);
                        } else if (d2 < 1.0d) {
                            dLerp = MathUtils.lerp(29.0d, 34.0d, (d2 - 0.5d) / 0.5d);
                        } else {
                            d = 34.0d;
                        }
                        d = dLerp;
                    }
                }
                return Double.valueOf(d);
            case 7:
                return ((DynamicScheme) obj).neutralPalette;
            case 8:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                boolean z = dynamicScheme2.isDark;
                double d3 = dynamicScheme2.contrastLevel;
                if (z) {
                    dLerp2 = 10.0d;
                    if (d3 > -1.0d) {
                        if (d3 < 0.0d) {
                            dLerp2 = MathUtils.lerp(10.0d, 10.0d, (d3 - (-1.0d)) / 1.0d);
                        } else if (d3 < 0.5d) {
                            dLerp2 = MathUtils.lerp(10.0d, 11.0d, (d3 - 0.0d) / 0.5d);
                        } else {
                            d = 12.0d;
                            dLerp2 = d3 < 1.0d ? MathUtils.lerp(11.0d, 12.0d, (d3 - 0.5d) / 0.5d) : d;
                        }
                    }
                } else {
                    dLerp2 = 96.0d;
                    if (d3 > -1.0d) {
                        if (d3 < 0.0d) {
                            dLerp3 = MathUtils.lerp(96.0d, 96.0d, (d3 - (-1.0d)) / 1.0d);
                        } else if (d3 < 0.5d) {
                            dLerp3 = MathUtils.lerp(96.0d, 96.0d, (d3 - 0.0d) / 0.5d);
                        } else {
                            d = 95.0d;
                            if (d3 < 1.0d) {
                                dLerp3 = MathUtils.lerp(96.0d, 95.0d, (d3 - 0.5d) / 0.5d);
                            }
                        }
                        dLerp2 = dLerp3;
                    }
                }
                return Double.valueOf(dLerp2);
            case 9:
                return ((DynamicScheme) obj).secondaryPalette;
            case 10:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 25.0d : 30.0d);
            case 11:
                return new ContrastCurve(1.5d, 3.0d, 4.5d, 7.0d);
            case 12:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 13:
                return ((DynamicScheme) obj).errorPalette;
            case 14:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 20.0d : 100.0d);
            case 15:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 16:
                return ((DynamicScheme) obj).neutralPalette;
            case 17:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 90.0d : 10.0d);
            case 18:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 19:
                return ((DynamicScheme) obj).secondaryPalette;
            case 20:
                return ((DynamicScheme) obj).secondaryPalette;
            case 21:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 80.0d : 90.0d);
            case 22:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 23:
                return ((DynamicScheme) obj).primaryPalette;
            case 24:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                boolean zIsMonochrome = ColorSpec2021.isMonochrome(dynamicScheme3);
                boolean z2 = dynamicScheme3.isDark;
                if (zIsMonochrome) {
                    return Double.valueOf(z2 ? 100.0d : 0.0d);
                }
                return Double.valueOf(z2 ? 80.0d : 40.0d);
            case 25:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
            case 26:
                return ((DynamicScheme) obj).secondaryPalette;
            case 27:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 70.0d : 80.0d);
            case 28:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            default:
                return ((DynamicScheme) obj).primaryPalette;
        }
    }
}
