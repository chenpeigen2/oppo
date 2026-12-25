package com.android.systemui.monet;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.AbstractMap;
import java.util.Map;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda3 implements Function {
    public /* synthetic */ Map f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double chroma;
        double d;
        Map map = this.f$0;
        Map.Entry entry = (Map.Entry) obj;
        Integer num = (Integer) entry.getKey();
        Hct hct = (Hct) entry.getValue();
        double dDoubleValue = ((Double) map.get(entry.getKey())).doubleValue() * 70.0d;
        if (hct.getChroma() < 48.0d) {
            chroma = hct.getChroma() - 48.0d;
            d = 0.1d;
        } else {
            chroma = hct.getChroma() - 48.0d;
            d = 0.3d;
        }
        return new AbstractMap.SimpleEntry(num, Double.valueOf((chroma * d) + dDoubleValue));
    }
}
