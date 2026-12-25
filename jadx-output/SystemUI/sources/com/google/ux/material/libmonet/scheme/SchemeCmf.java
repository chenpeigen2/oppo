package com.google.ux.material.libmonet.scheme;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SchemeCmf extends DynamicScheme {
    public static TonalPalette tertiaryPalette(List list) {
        Hct hct = (Hct) list.get(0);
        Hct hct2 = list.size() > 1 ? (Hct) list.get(1) : hct;
        return hct.argb == hct2.argb ? TonalPalette.fromHueAndChroma(hct.getHue(), hct.getChroma() * 0.75d) : TonalPalette.fromHueAndChroma(hct2.getHue(), hct2.getChroma());
    }
}
