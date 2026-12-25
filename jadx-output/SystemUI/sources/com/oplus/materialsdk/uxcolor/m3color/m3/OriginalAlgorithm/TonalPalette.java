package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TonalPalette {
    public final double chroma;
    public final double hue;
    public final Hct keyColor;

    public TonalPalette(double d, double d2, Hct hct) {
        new HashMap();
        this.hue = d;
        this.chroma = d2;
        this.keyColor = hct;
    }

    public static TonalPalette fromHueAndChroma(double d, double d2) {
        Hct hctFrom = Hct.from(d, d2, 50.0d);
        double dAbs = Math.abs(hctFrom.getChroma() - d2);
        for (double d3 = 1.0d; d3 < 50.0d && Math.round(d2) != Math.round(hctFrom.getChroma()); d3 += 1.0d) {
            Hct hctFrom2 = Hct.from(d, d2, 50.0d + d3);
            double dAbs2 = Math.abs(hctFrom2.getChroma() - d2);
            if (dAbs2 < dAbs) {
                dAbs = dAbs2;
                hctFrom = hctFrom2;
            }
            Hct hctFrom3 = Hct.from(d, d2, 50.0d - d3);
            double dAbs3 = Math.abs(hctFrom3.getChroma() - d2);
            if (dAbs3 < dAbs) {
                dAbs = dAbs3;
                hctFrom = hctFrom3;
            }
        }
        return new TonalPalette(d, d2, hctFrom);
    }

    public double getChroma() {
        return this.chroma;
    }

    public double getHue() {
        return this.hue;
    }

    public Hct getKeyColor() {
        return this.keyColor;
    }
}
